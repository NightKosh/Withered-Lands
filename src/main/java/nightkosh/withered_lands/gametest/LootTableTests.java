package nightkosh.withered_lands.gametest;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.fml.ModList;
import nightkosh.withered_lands.core.ModInfo;

import java.util.HashSet;
import java.util.List;

import static net.minecraft.world.level.storage.loot.parameters.LootContextParams.*;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class LootTableTests {

    private final GameTestHelper helper;
    private final ServerLevel level;
    private final ServerPlayer player;

    private LootTableTests(GameTestHelper helper) {
        this.helper = helper;
        level = helper.getLevel();
        player = (ServerPlayer) helper.makeMockServerPlayer(GameType.SURVIVAL);
    }

    static void run(GameTestHelper helper) {
        var tests = new LootTableTests(helper);
        tests.entities();
        tests.blocks();
        helper.succeed();
    }

    private record Drop(Identifier item, int min, int max) {
        Drop(String item, int min, int max) {
            this(Identifier.parse(item), min, max);
        }
    }

    private LootTable table(ResourceKey<LootTable> key) {
        var table = level.getServer().reloadableRegistries().getLootTable(key);
        helper.assertTrue(table != LootTable.EMPTY, "Missing loot table " + key.identifier());
        return table;
    }

    private ItemStack enchanted(ResourceKey<Enchantment> enchantment, int strength) {
        var stack = new ItemStack(Items.DIAMOND_SWORD);
        stack.enchant(level.registryAccess().getOrThrow(enchantment), strength);
        return stack;
    }

    private LootParams death(Entity victim, boolean byPlayer) {
        var source = byPlayer ? player.damageSources().playerAttack(player) : victim.damageSources().fall();
        var params = new LootParams.Builder(level)
                .withParameter(THIS_ENTITY, victim).withParameter(ORIGIN, victim.position())
                .withParameter(DAMAGE_SOURCE, source);
        if (byPlayer) {
            params.withParameter(ATTACKING_ENTITY, player).withParameter(DIRECT_ATTACKING_ENTITY, player)
                    .withParameter(LAST_DAMAGE_PLAYER, player);
        }
        return params.create(LootContextParamSets.ENTITY);
    }

    private void entities() {
        for (var id : BuiltInRegistries.ENTITY_TYPE.keySet()) {
            if (!id.getNamespace().equals(ModInfo.ID)) continue;
            var type = BuiltInRegistries.ENTITY_TYPE.get(id).orElseThrow().value();
            var name = id.getPath();
            if (name.startsWith("wind_charge_") || name.equals("frozen_snowball")) continue;
            var key = type.getDefaultLootTable().orElseThrow();
            if (name.equals("illusioner")) {
                helper.assertTrue(level.getServer().reloadableRegistries().getLootTable(key) == LootTable.EMPTY,
                        "Unexpected illusioner loot");
                continue;
            }
            var loot = table(key);
            var victim = type.create(level, EntitySpawnReason.COMMAND);
            helper.assertTrue(victim != null, "Cannot create " + id);
            player.setItemInHand(InteractionHand.MAIN_HAND, ItemStack.EMPTY);
            var kill = death(victim, true);
            if (victim instanceof nightkosh.withered_lands.entity.slime.SlimeToxicSludge sludge) {
                sludge.setSize(2, true);
                check(name + " large", loot, kill, List.of());
                sludge.setSize(1, true);
            }
            if (name.equals("mimic")) {
                helper.assertTrue(loot.getRandomItems(kill, 42L).stream().anyMatch(s -> s.is(Items.ENCHANTED_BOOK)),
                        "Mimic missing enchanted book");
                continue;
            }
            if (name.startsWith("fish_")) {
                fish(name, victim, loot, kill);
                continue;
            }
            var drops = expected(name);
            check(name, loot, kill, drops);
            if (name.equals("spider_cave")) {
                check("natural spider death", loot, death(victim, false), List.of(new Drop("string", 0, 2)));
                player.setItemInHand(InteractionHand.MAIN_HAND, enchanted(Enchantments.LOOTING, 3));
                check("Looting III", loot, kill, List.of(new Drop("string", 0, 5), new Drop("spider_eye", 0, 4)));
            }
        }
        var bat = EntityTypes.BAT.create(level, EntitySpawnReason.COMMAND);
        check("vanilla bat injection", table(EntityTypes.BAT.getDefaultLootTable().orElseThrow()),
                death(bat, false), List.of(new Drop("withered_lands:bat_wing", 0, 1)));
    }

    private void fish(String name, Entity victim, LootTable loot, LootParams kill) {
        boolean advanced = ModList.get().isLoaded("advanced_fishing") && !name.equals("fish_minnow");
        String raw = advanced ? "advanced_fishing:" + name.substring(5) : "cod";
        String cooked = advanced && name.equals("fish_pike") ? "advanced_fishing:cooked_pike" : "cooked_cod";
        check(name, loot, kill, List.of(new Drop(raw, 0, 1)));
        player.setItemInHand(InteractionHand.MAIN_HAND, enchanted(Enchantments.FIRE_ASPECT, 1));
        check(name + " Fire Aspect", loot, kill, List.of(new Drop(cooked, 0, 1)));
        victim.igniteForSeconds(2);
        check(name + " burning", loot, death(victim, false), List.of(new Drop(cooked, 0, 1)));
    }

    private void blocks() {
        for (var id : BuiltInRegistries.BLOCK.keySet()) {
            if (!id.getNamespace().equals(ModInfo.ID)) continue;
            var block = BuiltInRegistries.BLOCK.get(id).orElseThrow().value();
            var loot = table(block.getLootTable().orElseThrow());
            var name = id.getPath();
            boolean layer = name.startsWith("layer_");
            String item = name.startsWith("extinguished_") ? name.substring(13).replace("wall_", "") : id.toString();
            var params = new LootParams.Builder(level).withParameter(ORIGIN, player.position())
                    .withParameter(BLOCK_STATE, block.defaultBlockState()).withParameter(TOOL, ItemStack.EMPTY);
            String normal = layer ? (name.equals("layer_moss") ? "moss_block" : name.substring(6)) : item;
            check(name, loot, params.create(LootContextParamSets.BLOCK), List.of(new Drop(normal, layer ? 0 : 1, 1)));
            if (layer) {
                params.withParameter(TOOL, enchanted(Enchantments.SILK_TOUCH, 1));
                check(name + " Silk Touch", loot, params.create(LootContextParamSets.BLOCK), List.of(new Drop(item, 1, 1)));
            }
        }
    }

    // Fixed seeds exercise the real loot functions without depending on world RNG.
    private void check(String name, LootTable loot, LootParams params, List<Drop> drops) {
        var maxima = new HashSet<Identifier>();
        var minima = new HashSet<Identifier>();
        var seeds = new java.util.Random(42);
        for (int i = 0; i < 1024; i++) {
            long seed = seeds.nextLong();
            var stacks = loot.getRandomItems(params, seed);
            stacks.removeIf(ItemStack::isEmpty);
            for (var stack : stacks) {
                var item = BuiltInRegistries.ITEM.getKey(stack.getItem());
                helper.assertTrue(drops.stream().anyMatch(d -> d.item.equals(item)), name + " unexpected " + stack);
            }
            for (var drop : drops) {
                int count = 0;
                for (var stack : stacks) {
                    if (drop.item.equals(BuiltInRegistries.ITEM.getKey(stack.getItem()))) count += stack.getCount();
                }
                helper.assertTrue(count >= drop.min && count <= drop.max, name + " seed " + seed + ": " + drop + " got " + count);
                if (count == drop.max) maxima.add(drop.item);
                if (count == drop.min) minima.add(drop.item);
            }
            if (i >= 127 && maxima.size() == drops.size() && minima.size() == drops.size()) return;
        }
        for (var drop : drops) {
            helper.assertTrue(maxima.contains(drop.item), name + " never reached maximum " + drop);
            helper.assertTrue(minima.contains(drop.item), name + " never reached minimum " + drop);
        }
    }

    private static List<Drop> expected(String name) {
        return switch (name) {
            case "barghest" -> List.of(
                    new Drop("withered_lands:ethereal_dust", 1, 10));
            case "bat_blazing" -> List.of(
                    new Drop("withered_lands:bat_wing", 0, 1),
                    new Drop("blaze_powder", 0, 1));
            case "bat_cave", "bat_vampire" -> List.of(
                    new Drop("withered_lands:bat_wing", 0, 1));
            case "bat_chorus" -> List.of(
                    new Drop("withered_lands:bat_wing", 0, 1),
                    new Drop("chorus_fruit", 0, 1),
                    new Drop("ender_pearl", 0, 1));
            case "bat_flying_fox" -> List.of(
                    new Drop("withered_lands:bat_wing", 0, 1),
                    new Drop("melon_seeds", 0, 1),
                    new Drop("cocoa_beans", 0, 1));
            case "bat_ice" -> List.of(
                    new Drop("withered_lands:bat_wing", 0, 1),
                    new Drop("ice", 0, 1));
            case "bat_volatile" -> List.of(
                    new Drop("withered_lands:bat_wing", 0, 1),
                    new Drop("gunpowder", 0, 1));
            case "bat_withered" -> List.of(
                    new Drop("withered_lands:bat_wing", 0, 1),
                    new Drop("coal", 0, 1));
            case "breeze_blizzard" -> List.of(
                    new Drop("wind_charge", 2, 4),
                    new Drop("snowball", 0, 12));
            case "breeze_dirge_gale" -> List.of(
                    new Drop("wind_charge", 2, 4),
                    new Drop("withered_lands:ethereal_dust", 1, 4),
                    new Drop("skeleton_skull", 0, 1));
            case "breeze_sand_devil" -> List.of(
                    new Drop("wind_charge", 2, 4),
                    new Drop("sand", 0, 3));
            case "breeze_thunderstorm" -> List.of(
                    new Drop("wind_charge", 2, 4));
            case "creeper_cave", "creeper_deepslate", "creeper_desert", "creeper_snowy" -> List.of(
                    new Drop("gunpowder", 0, 2));
            case "drowned_sailor" -> List.of(
                    new Drop("rotten_flesh", 0, 2),
                    new Drop("kelp", 0, 1),
                    new Drop("nautilus_shell", 0, 1));
            case "ghost_hollow_stalker" -> List.of(
                    new Drop("withered_lands:ethereal_dust", 1, 1),
                    new Drop("iron_chain", 0, 2));
            case "ghost_lost_soul" -> List.of(
                    new Drop("withered_lands:ethereal_dust", 1, 1),
                    new Drop("skeleton_skull", 0, 1));
            case "giant_frog" -> List.of(
                    new Drop("rotten_flesh", 2, 5),
                    new Drop("moss_block", 0, 1));
            case "giant_frozen" -> List.of(
                    new Drop("rotten_flesh", 3, 7),
                    new Drop("snowball", 3, 8),
                    new Drop("ice", 1, 3));
            case "giant_hill" -> List.of(
                    new Drop("rotten_flesh", 3, 7),
                    new Drop("moss_block", 2, 5),
                    new Drop("mossy_cobblestone", 1, 3));
            case "horse_skeleton" -> List.of(
                    new Drop("bone", 0, 3));
            case "horse_zombie" -> List.of(
                    new Drop("rotten_flesh", 0, 3));
            case "jellyfish_blue", "jellyfish_pink", "jellyfish_purple", "jellyfish_yellow" -> List.of(
                    new Drop("withered_lands:slime_gel", 1, 2));
            case "jellyfish_green" -> List.of(
                    new Drop("withered_lands:slime_gel", 1, 1));
            case "jellyfish_red" -> List.of(
                    new Drop("rotten_flesh", 1, 1));
            case "jellyfish_white" -> List.of(
                    new Drop("withered_lands:slime_gel", 1, 5));
            case "killer_bunny" -> List.of(
                    new Drop("rabbit_hide", 0, 1),
                    new Drop("rabbit", 1, 1),
                    new Drop("rabbit_foot", 0, 1));
            case "mummy" -> List.of(
                    new Drop("rotten_flesh", 0, 3),
                    new Drop("gold_ingot", 0, 1),
                    new Drop("sand", 0, 1));
            case "phantom_diver" -> List.of(
                    new Drop("withered_lands:ethereal_dust", 1, 4),
                    new Drop("prismarine_crystals", 0, 1),
                    new Drop("nautilus_shell", 0, 1),
                    new Drop("heart_of_the_sea", 0, 1));
            case "possessed_armor" -> List.of(
                    new Drop("withered_lands:ethereal_dust", 1, 3));
            case "skeleton_cat", "skeleton_dog" -> List.of(
                    new Drop("bone", 0, 1));
            case "skeleton" -> List.of(
                    new Drop("bone", 0, 2));
            case "skull_crawler_bogged" -> List.of(
                    new Drop("bone", 0, 1),
                    new Drop("withered_lands:skull_bogged", 0, 1));
            case "skull_crawler_drowned" -> List.of(
                    new Drop("rotten_flesh", 0, 1),
                    new Drop("withered_lands:skull_drowned", 0, 1));
            case "skull_crawler_frostbite" -> List.of(
                    new Drop("rotten_flesh", 0, 1),
                    new Drop("withered_lands:skull_frostbite", 0, 1));
            case "skull_crawler_husk" -> List.of(
                    new Drop("rotten_flesh", 0, 1),
                    new Drop("withered_lands:skull_husk", 0, 1));
            case "skull_crawler_parched" -> List.of(
                    new Drop("bone", 0, 1),
                    new Drop("withered_lands:skull_parched", 0, 1));
            case "skull_crawler_piglin" -> List.of(
                    new Drop("rotten_flesh", 0, 1),
                    new Drop("withered_lands:skull_piglin", 0, 1));
            case "skull_crawler_skeleton" -> List.of(
                    new Drop("bone", 0, 1),
                    new Drop("skeleton_skull", 0, 1));
            case "skull_crawler_stray" -> List.of(
                    new Drop("bone", 0, 1),
                    new Drop("withered_lands:skull_stray", 0, 1));
            case "skull_crawler_wither" -> List.of(
                    new Drop("bone", 0, 1),
                    new Drop("wither_skeleton_skull", 0, 1));
            case "skull_crawler_zombie" -> List.of(
                    new Drop("rotten_flesh", 0, 1),
                    new Drop("zombie_head", 0, 1));
            case "slime_abyssal", "slime_cave", "slime_frozen", "slime_jungle", "slime_molten", "slime_mud", "slime_sandy", "slime_verdant" -> List.of(
                    new Drop("withered_lands:slime_gel", 0, 2));
            case "slime_toxic_sludge" -> List.of(
                    new Drop("withered_lands:slime_gel", 1, 1));
            case "snowman" -> List.of(
                    new Drop("snowball", 0, 15));
            case "spider_cave" -> List.of(
                    new Drop("string", 0, 2),
                    new Drop("spider_eye", 0, 1));
            case "swamp_thing" -> List.of(
                    new Drop("clay_ball", 0, 3),
                    new Drop("lily_pad", 0, 1),
                    new Drop("vine", 0, 1));
            case "zombie_cat", "zombie_dog" -> List.of(
                    new Drop("rotten_flesh", 0, 1));
            default -> throw new IllegalStateException("Missing loot expectations for " + name);
        };
    }

}
