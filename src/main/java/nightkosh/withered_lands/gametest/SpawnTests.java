package nightkosh.withered_lands.gametest;

import com.google.gson.JsonElement;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.level.biome.MobSpawnSettings;
import net.minecraft.world.level.levelgen.Heightmap;
import nightkosh.withered_lands.core.ModInfo;

import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeMap;
import java.util.Set;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class SpawnTests {

    private static final Set<String> SURFACE = Set.of("slime_sandy", "slime_frozen", "slime_mud",
            "slime_jungle", "slime_molten", "giant_frog", "snowman", "giant_hill", "giant_frozen");

    private record Entry(Identifier biome, Identifier mob) {}
    private record Spawn(Entry entry, MobCategory category, int weight, int min, int max) {}

    static void run(GameTestHelper helper) {
        placements(helper);
        var biomes = helper.getLevel().registryAccess().lookupOrThrow(Registries.BIOME);
        // Pink and yellow jellyfish have both a general and a biome-specific spawn.
        var spawns = new HashSet<Spawn>();
        var costs = new HashMap<Entry, MobSpawnSettings.MobSpawnCost>();
        var files = new HashSet<String>();
        GameTests.resources().visitContent("data/withered_lands/neoforge/biome_modifier/", (file, resource) -> {
            if (!file.endsWith(".json")) return;
            files.add(file);
            var json = ResourceTests.json(file);
            var targets = resolve(biomes, json.get("biomes"));
            helper.assertTrue(!targets.isEmpty(), "No biomes for " + file);
            switch (json.get("type").getAsString()) {
                case "neoforge:add_spawns" -> {
                    for (var element : json.getAsJsonArray("spawners")) {
                        var data = element.getAsJsonObject();
                        var id = Identifier.parse(data.get("type").getAsString());
                        var type = BuiltInRegistries.ENTITY_TYPE.get(id).orElseThrow().value();
                        var count = data.get("count");
                        int min = count.isJsonObject() ? count.getAsJsonObject().get("min_inclusive").getAsInt() : count.getAsInt();
                        int max = count.isJsonObject() ? count.getAsJsonObject().get("max_inclusive").getAsInt() : count.getAsInt();
                        int weight = data.get("weight").getAsInt();
                        helper.assertTrue(weight > 0 && min > 0 && min <= max, "Invalid spawn in " + file);
                        for (var biome : targets) {
                            var spawn = new Spawn(new Entry(biome, id), type.getCategory(), weight, min, max);
                            if (!spawns.add(spawn)) helper.fail("Duplicate spawn in " + file + ": " + spawn);
                        }
                    }
                }
                case "neoforge:add_spawn_costs" -> {
                    var data = json.getAsJsonObject("spawn_cost");
                    var cost = new MobSpawnSettings.MobSpawnCost(data.get("energy_budget").getAsDouble(),
                            data.get("charge").getAsDouble());
                    var mobs = resolve(BuiltInRegistries.ENTITY_TYPE, json.get("entity_types"));
                    helper.assertTrue(!mobs.isEmpty(), "No mobs for " + file);
                    for (var biome : targets) {
                        for (var mob : mobs) {
                            var key = new Entry(biome, mob);
                            if (costs.putIfAbsent(key, cost) != null) helper.fail("Duplicate cost for " + key);
                        }
                    }
                }
                default -> helper.fail("Unhandled biome modifier " + file);
            }
        });
        helper.assertTrue(files.size() == 72, "Expected 72 biome modifiers, found " + files.size());

        var extraCosts = new TreeMap<Identifier, Integer>();
        // Compare both ways so an extra spawn in an unrelated biome also fails.
        for (var biomeId : biomes.keySet()) {
            var biome = biomes.get(biomeId).orElseThrow().value();
            var settings = biome.getModifiedEnvironmentAttributes().applyModifier(
                    EnvironmentAttributes.NATURAL_MOB_SPAWNS, MobSpawnSettings.EMPTY);
            for (var category : MobCategory.values()) {
                for (var weighted : settings.getMobsToSpawn(category).unwrap()) {
                    var data = weighted.value();
                    var id = BuiltInRegistries.ENTITY_TYPE.getKey(data.type());
                    if (!id.getNamespace().equals(ModInfo.ID)) continue;
                    var actual = new Spawn(new Entry(biomeId, id), category, weighted.weight(),
                            data.count().minInclusive(), data.count().maxInclusive());
                    if (!spawns.remove(actual)) helper.fail("Unexpected or duplicate spawn " + actual);
                }
            }
            settings.allSpawnCosts().forEach((type, cost) -> {
                var id = BuiltInRegistries.ENTITY_TYPE.getKey(type);
                if (!id.getNamespace().equals(ModInfo.ID)) return;
                var key = new Entry(biomeId, id);
                var expected = costs.remove(key);
                if (expected == null) {
                    // NeoForge 26.4.0.34-beta ignores the biome selector for add_spawn_costs.
                    extraCosts.merge(id, 1, Integer::sum);
                } else if (!cost.equals(expected)) {
                    helper.fail(key + " expected " + expected + ", got " + cost);
                }
            });
        }
        if (!extraCosts.isEmpty()) {
            nightkosh.withered_lands.WitheredLandsMod.LOGGER.warn(
                    "Spawn costs outside configured biomes (extra biome count per mob): {}", extraCosts);
        }
        if (!spawns.isEmpty()) helper.fail("Missing spawn " + spawns.iterator().next());
        if (!costs.isEmpty()) helper.fail("Missing spawn cost " + costs.entrySet().iterator().next());
        helper.succeed();
    }

    private static <T> Set<Identifier> resolve(Registry<T> registry, JsonElement selector) {
        var ids = new HashSet<Identifier>();
        if (selector.isJsonArray()) {
            for (var element : selector.getAsJsonArray()) ids.addAll(resolve(registry, element));
        } else {
            String name = selector.getAsString();
            if (name.startsWith("#")) {
                var key = TagKey.create(registry.key(), Identifier.parse(name.substring(1)));
                registry.get(key).orElseThrow().forEach(holder -> ids.add(registry.getKey(holder.value())));
            } else {
                var id = Identifier.parse(name);
                if (registry.get(id).isEmpty()) throw new IllegalStateException("Unknown spawn target " + id);
                ids.add(id);
            }
        }
        return ids;
    }

    private static void placements(GameTestHelper helper) {
        for (var id : BuiltInRegistries.ENTITY_TYPE.keySet()) {
            if (!id.getNamespace().equals(ModInfo.ID)) continue;
            var type = BuiltInRegistries.ENTITY_TYPE.get(id).orElseThrow().value();
            String name = id.getPath();
            if (name.startsWith("wind_charge_") || name.equals("frozen_snowball")) continue;
            helper.assertTrue(SpawnPlacements.hasPlacement(type), "Missing spawn placement for " + id);
            var placement = switch (name) {
                case "slime_frozen", "slime_molten" -> SpawnPlacementTypes.NO_RESTRICTIONS;
                case "drowned_sailor", "phantom_diver", "swamp_thing" -> SpawnPlacementTypes.IN_WATER;
                default -> name.startsWith("fish_") || name.startsWith("jellyfish_")
                        ? SpawnPlacementTypes.IN_WATER : SpawnPlacementTypes.ON_GROUND;
            };
            var height = SURFACE.contains(name) ? Heightmap.Types.WORLD_SURFACE : Heightmap.Types.MOTION_BLOCKING_NO_LEAVES;
            helper.assertTrue(SpawnPlacements.getPlacementType(type) == placement, "Wrong spawn placement for " + id);
            helper.assertTrue(SpawnPlacements.getHeightmapType(type) == height, "Wrong spawn heightmap for " + id);
        }
    }

}
