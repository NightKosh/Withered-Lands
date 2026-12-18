package nightkosh.withered_lands.gametest;

import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StrictJsonParser;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.levelgen.structure.StructureSpawnOverride;
import nightkosh.withered_lands.core.ModInfo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class StructureTests {

    private static final String DIR = "data/minecraft/worldgen/structure/";

    private record Spawn(String mob, int weight, int min, int max) {}

    private static final Map<String, List<Spawn>> EXPECTED = Map.ofEntries(
            Map.entry("desert_pyramid", List.of(
                    new Spawn("mummy", 200, 3, 7),
                    new Spawn("slime_sandy", 100, 7, 10))),
            Map.entry("ocean_ruin_cold", List.of(
                    new Spawn("phantom_diver", 50, 1, 1),
                    new Spawn("fish_snowy_walleye", 70, 3, 5),
                    new Spawn("fish_minnow", 100, 3, 5),
                    new Spawn("jellyfish_white", 50, 1, 2),
                    new Spawn("jellyfish_blue", 100, 3, 5),
                    new Spawn("jellyfish_pink", 50, 3, 5))),
            Map.entry("ocean_ruin_warm", List.of(
                    new Spawn("phantom_diver", 50, 1, 1),
                    new Spawn("fish_piranha", 70, 3, 5),
                    new Spawn("fish_minnow", 100, 3, 5),
                    new Spawn("jellyfish_white", 50, 1, 2),
                    new Spawn("jellyfish_blue", 100, 3, 5),
                    new Spawn("jellyfish_green", 100, 3, 5),
                    new Spawn("jellyfish_yellow", 100, 3, 5),
                    new Spawn("jellyfish_pink", 100, 3, 5))),
            Map.entry("ruined_portal_desert", List.of(
                    new Spawn("slime_molten", 200, 7, 10))),
            Map.entry("ruined_portal_jungle", List.of(
                    new Spawn("slime_molten", 200, 7, 10))),
            Map.entry("ruined_portal_mountain", List.of(
                    new Spawn("slime_molten", 200, 7, 10))),
            Map.entry("ruined_portal_nether", List.of(
                    new Spawn("slime_molten", 200, 7, 10),
                    new Spawn("bat_blazing", 100, 5, 10))),
            Map.entry("ruined_portal_ocean", List.of(
                    new Spawn("phantom_diver", 50, 1, 2),
                    new Spawn("fish_piranha", 70, 3, 7),
                    new Spawn("fish_minnow", 100, 3, 5),
                    new Spawn("jellyfish_white", 50, 1, 2),
                    new Spawn("jellyfish_blue", 50, 2, 4),
                    new Spawn("jellyfish_green", 50, 3, 5),
                    new Spawn("jellyfish_yellow", 70, 3, 5),
                    new Spawn("jellyfish_pink", 70, 3, 5))),
            Map.entry("ruined_portal_swamp", List.of(
                    new Spawn("slime_molten", 200, 7, 10))),
            Map.entry("ruined_portal", List.of(
                    new Spawn("slime_molten", 200, 7, 10))),
            Map.entry("shipwreck", List.of(
                    new Spawn("drowned_sailor", 100, 2, 4),
                    new Spawn("phantom_diver", 100, 1, 2),
                    new Spawn("fish_piranha", 70, 3, 7),
                    new Spawn("fish_minnow", 100, 3, 5),
                    new Spawn("jellyfish_white", 50, 1, 2),
                    new Spawn("jellyfish_yellow", 70, 3, 5),
                    new Spawn("jellyfish_pink", 70, 3, 5))));

    static void run(GameTestHelper helper) {
        var structures = helper.getLevel().registryAccess().lookupOrThrow(Registries.STRUCTURE);
        var names = new TreeSet<String>();
        GameTests.resources().visitContent(DIR, (file, resource) -> {
            if (file.endsWith(".json")) names.add(file.substring(DIR.length(), file.length() - 5));
        });
        helper.assertTrue(names.equals(EXPECTED.keySet()), "Unexpected structure files: " + names);
        for (String name : names) {
            var id = Identifier.withDefaultNamespace(name);
            var structure = structures.get(id).orElseThrow().value();
            var overrides = structure.spawnOverrides();
            helper.assertTrue(overrides.keySet().equals(Set.of(MobCategory.MONSTER)), name + " wrong spawn categories");
            var monsters = overrides.get(MobCategory.MONSTER);
            helper.assertTrue(monsters.boundingBox() == StructureSpawnOverride.BoundingBoxType.PIECE,
                    name + " spawns should be restricted to structure pieces");
            var remaining = new ArrayList<>(EXPECTED.get(name));
            for (var weighted : monsters.spawns().unwrap()) {
                var spawn = weighted.value();
                var mob = BuiltInRegistries.ENTITY_TYPE.getKey(spawn.type());
                helper.assertTrue(mob.getNamespace().equals(ModInfo.ID), name + " unexpected mob " + mob);
                var actual = new Spawn(mob.getPath(), weighted.weight(), spawn.count().minInclusive(), spawn.count().maxInclusive());
                helper.assertTrue(remaining.remove(actual), name + " unexpected or duplicate spawn " + actual);
            }
            helper.assertTrue(remaining.isEmpty(), name + " missing spawns " + remaining);
            compareVanilla(helper, name);
        }
        helper.succeed();
    }

    private static void compareVanilla(GameTestHelper helper, String name) {
        var path = Identifier.withDefaultNamespace("worldgen/structure/" + name + ".json");
        var resources = helper.getLevel().getServer().getResourceManager().getResourceStack(path);
        var original = resources.stream().filter(r -> r.sourcePackId().equals("vanilla")).findFirst()
                .orElseThrow(() -> new IllegalStateException("Missing vanilla resource " + path));
        JsonObject vanilla;
        try (var reader = original.openAsReader()) {
            vanilla = StrictJsonParser.parse(reader).getAsJsonObject();
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read vanilla " + path, e);
        }
        var mod = ResourceTests.json(DIR + name + ".json");
        var overrides = mod.getAsJsonObject("spawn_overrides");
        helper.assertTrue(overrides.keySet().equals(Set.of("monster")), name + " unexpected spawn overrides");
        overrides.remove("monster");

        var fields = new TreeSet<>(vanilla.keySet());
        fields.addAll(mod.keySet());
        for (String field : fields) {
            if (!java.util.Objects.equals(vanilla.get(field), mod.get(field))) {
                helper.fail(name + "." + field + " differs from vanilla: " + vanilla.get(field) + " vs " + mod.get(field));
            }
        }
    }

}
