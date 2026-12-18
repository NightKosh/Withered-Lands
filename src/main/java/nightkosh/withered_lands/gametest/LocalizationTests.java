package nightkosh.withered_lands.gametest;

import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.Set;
import java.util.TreeSet;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class LocalizationTests {

    // These mobs override getTypeName() to use the vanilla entity's translation.
    private static final Set<String> VANILLA_NAMES = Set.of(
            "spider_cave", "creeper_desert", "creeper_snowy", "creeper_cave",
            "creeper_deepslate", "skeleton", "illusioner", "killer_bunny");

    // Layers use vanilla names, and advancement icons are internal items.
    private static final Set<String> ITEMS_WITHOUT_TRANSLATIONS = Set.of(
            "layer_moss", "layer_mud", "layer_sand",
            "advancement_call_of_the_abyss", "advancement_eyes_in_the_dark",
            "advancement_get_out_of_my_swamp", "advancement_rusted_away");

    static void run(GameTestHelper helper) {
        String dir = "assets/withered_lands/lang/";
        var keys = new TreeSet<String>();
        var files = new TreeSet<String>();
        files.add(dir + "en_us.json");
        files.add(dir + "ru_ru.json");
        GameTests.resources().visitContent(dir, (file, resource) -> {
            if (file.endsWith(".json")) files.add(file);
        });
        for (String file : files) keys.addAll(ResourceTests.json(file).keySet());
        for (var id : BuiltInRegistries.ENTITY_TYPE.keySet()) {
            if (id.getNamespace().equals("withered_lands") && !VANILLA_NAMES.contains(id.getPath())) {
                keys.add(id.toLanguageKey("entity"));
            }
        }
        GameTests.resources().visitContent("data/withered_lands/advancement/", (file, resource) -> {
            if (!file.endsWith(".json")) return;
            var display = ResourceTests.json(file).getAsJsonObject("display");
            if (display != null) {
                for (String field : new String[]{"title", "description"}) {
                    keys.add(display.getAsJsonObject(field).get("translate").getAsString());
                }
            }
        });
        for (var id : BuiltInRegistries.ITEM.keySet()) {
            if (id.getNamespace().equals("withered_lands") && !ITEMS_WITHOUT_TRANSLATIONS.contains(id.getPath())) {
                keys.add(id.toLanguageKey("item"));
            }
        }
        for (var id : BuiltInRegistries.MOB_EFFECT.keySet()) {
            if (id.getNamespace().equals("withered_lands")) keys.add(id.toLanguageKey("effect"));
        }
        ResourceTests.json("assets/withered_lands/sounds.json").entrySet().forEach(entry -> {
            var sound = entry.getValue().getAsJsonObject();
            if (sound.has("subtitle")) keys.add(sound.get("subtitle").getAsString());
        });
        var blankAllowed = java.util.Set.of("advancement.withered_lands.empty",
                "advancement.withered_lands.empty.desc", "advancement.withered_lands.root.desc");
        for (String file : files) {
            var translations = ResourceTests.json(file);
            for (String key : keys) {
                var value = translations.get(key);
                helper.assertTrue(value != null && value.isJsonPrimitive() && value.getAsJsonPrimitive().isString()
                        && (blankAllowed.contains(key) || !value.getAsString().isBlank()), file + ": missing or invalid " + key);
            }
        }
        helper.succeed();
    }

}
