package nightkosh.withered_lands.gametest;

import net.minecraft.gametest.framework.GameTestHelper;

import java.util.List;
import java.util.TreeSet;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class TagTests {

    private static final String FISH = "fish_minnow fish_snowy_walleye fish_piranha fish_pike";
    private static final String JELLYFISH = "jellyfish_white jellyfish_blue jellyfish_green jellyfish_yellow jellyfish_red jellyfish_pink " +
            "jellyfish_purple";
    private static final String CRAWLERS = "skull_crawler_skeleton skull_crawler_stray skull_crawler_bogged skull_crawler_parched " +
            "skull_crawler_wither skull_crawler_zombie skull_crawler_husk skull_crawler_frostbite " +
            "skull_crawler_drowned skull_crawler_piglin";
    private static final String SLIMES = "slime_verdant slime_sandy slime_frozen slime_mud slime_jungle slime_cave slime_abyssal " +
            "slime_toxic_sludge slime_molten";
    private static final String BREEZES = "breeze_thunderstorm breeze_blizzard breeze_sand_devil breeze_dirge_gale";
    private static final String ICE_WALKERS = "snowman bat_ice slime_frozen skull_crawler_stray skull_crawler_frostbite breeze_blizzard " +
            "creeper_snowy giant_frozen";
    private static final String GHOSTS = "ghost_hollow_stalker ghost_lost_soul";
    private static final String GIANTS = "giant_hill giant_frozen";
    private static final String CHARGES = "wind_charge_blizzard wind_charge_sand_devil wind_charge_dirge_gale";

    static void run(GameTestHelper helper) {
        check(helper, "minecraft/tags/entity_type/aquatic", FISH, JELLYFISH);
        check(helper, "minecraft/tags/entity_type/arthropod", "#skull_crawlers spider_cave");
        check(helper, "minecraft/tags/entity_type/axolotl_always_hostiles", "swamp_thing drowned_sailor " +
                "phantom_diver");
        check(helper, "minecraft/tags/entity_type/axolotl_hunt_targets", FISH, JELLYFISH);
        check(helper, "minecraft/tags/entity_type/burn_in_daylight", GHOSTS, GIANTS, "bat_vampire " +
                "skull_crawler_skeleton skull_crawler_stray skull_crawler_bogged skull_crawler_zombie " +
                "skull_crawler_frostbite skull_crawler_drowned skeleton_dog zombie_dog barghest skeleton_cat " +
                "zombie_cat horse_skeleton horse_zombie drowned_sailor phantom_diver mummy possessed_armor " +
                "skeleton");
        check(helper, "minecraft/tags/entity_type/can_breathe_under_water", FISH, JELLYFISH,
                "swamp_thing giant_frog");
        check(helper, "minecraft/tags/entity_type/cannot_be_pushed_onto_boats", FISH, JELLYFISH,
                GIANTS);
        check(helper, "minecraft/tags/entity_type/deflects_projectiles", BREEZES);
        check(helper, "minecraft/tags/entity_type/does_not_break_brittle_ice", ICE_WALKERS);
        check(helper, "minecraft/tags/entity_type/fall_damage_immune", SLIMES, BREEZES, GHOSTS, GIANTS,
                "bat_cave bat_vampire bat_ice bat_flying_fox bat_blazing bat_withered bat_volatile bat_chorus " +
                "skeleton_cat zombie_cat giant_frog");
        check(helper, "minecraft/tags/entity_type/freeze_hurts_extra_types", "slime_molten " +
                "bat_blazing");
        check(helper, "minecraft/tags/entity_type/frog_food", "slime_verdant slime_sandy slime_frozen " +
                "slime_mud slime_jungle slime_cave slime_abyssal slime_molten");
        check(helper, "minecraft/tags/entity_type/immune_to_freezing", ICE_WALKERS, GHOSTS,
                "fish_snowy_walleye");
        check(helper, "minecraft/tags/entity_type/immune_to_oozing", SLIMES);
        check(helper, "minecraft/tags/entity_type/immune_to_wither", "bat_withered");
        check(helper, "minecraft/tags/entity_type/impact_projectiles", CHARGES, "frozen_snowball");
        check(helper, "minecraft/tags/entity_type/no_anger_from_wind_charge", BREEZES);
        check(helper, "minecraft/tags/entity_type/non_controlling_rider", "#slimes");
        check(helper, "minecraft/tags/entity_type/not_scary_for_pufferfish", FISH, JELLYFISH);
        check(helper, "minecraft/tags/entity_type/powder_snow_walkable_mobs", ICE_WALKERS);
        check(helper, "minecraft/tags/entity_type/redirectable_projectile", CHARGES);
        check(helper, "minecraft/tags/entity_type/sensitive_to_impaling", FISH, JELLYFISH);
        check(helper, "minecraft/tags/entity_type/skeletons", "skull_crawler_skeleton " +
                "skull_crawler_stray skull_crawler_bogged skull_crawler_parched skull_crawler_wither " +
                "skeleton_dog skeleton_cat horse_skeleton skeleton");
        check(helper, "minecraft/tags/entity_type/undead", CRAWLERS, GHOSTS, GIANTS, "bat_vampire " +
                "bat_withered breeze_dirge_gale skeleton_dog zombie_dog barghest skeleton_cat zombie_cat " +
                "horse_skeleton horse_zombie drowned_sailor phantom_diver mummy possessed_armor skeleton");
        check(helper, "minecraft/tags/entity_type/zombies", GIANTS, "skull_crawler_zombie " +
                "skull_crawler_husk skull_crawler_frostbite skull_crawler_drowned skull_crawler_piglin " +
                "zombie_dog zombie_cat horse_zombie");
        check(helper, "withered_lands/tags/entity_type/fishes", FISH);
        check(helper, "withered_lands/tags/entity_type/jellyfishes", JELLYFISH);
        check(helper, "withered_lands/tags/entity_type/skull_crawlers", CRAWLERS);
        check(helper, "withered_lands/tags/entity_type/slimes", SLIMES);
        for (String tag : List.of("curse", "on_random_loot", "tradeable", "treasure")) {
            check(helper, "minecraft/tags/enchantment/" + tag, "curse_of_starvation");
        }
        for (String fish : List.of("pike", "piranha", "snowy_walleye")) {
            String modifier = "advanced_fishing_" + fish;
            check(helper, "withered_lands/tags/item_modifier/" + modifier, modifier);
        }
        helper.succeed();
    }

    // ResourceTests checks merged registry contents. Check our own contributions independently.
    private static void check(GameTestHelper helper, String path, String... groups) {
        String file = "data/" + path + ".json";
        helper.assertTrue(GameTests.resources().get(file) != null, "Missing tag file " + file);
        var data = ResourceTests.json(file);
        helper.assertTrue(!data.has("replace") || !data.get("replace").getAsBoolean(), file + " replaces existing entries");
        var missing = new TreeSet<String>();
        for (String group : groups) {
            for (String name : group.split(" ")) {
                missing.add(name.startsWith("#") ? "#" + GameTests.id(name.substring(1)) : GameTests.id(name).toString());
            }
        }
        boolean optional = path.startsWith("withered_lands/tags/item_modifier/advanced_fishing_");
        for (var value : data.getAsJsonArray("values")) {
            var object = value.isJsonObject() ? value.getAsJsonObject() : null;
            String id = object == null ? value.getAsString() : object.get("id").getAsString();
            boolean required = object == null || !object.has("required") || object.get("required").getAsBoolean();
            helper.assertTrue(required != optional, file + " wrong required flag for " + id);
            helper.assertTrue(missing.remove(id), file + " unexpected or duplicate entry " + id);
        }
        helper.assertTrue(missing.isEmpty(), file + " missing " + missing);
    }
}
