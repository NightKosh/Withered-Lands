package nightkosh.withered_lands.gametest;

import net.minecraft.gametest.framework.GameTestHelper;
import com.google.gson.JsonObject;
import net.minecraft.core.HolderLookup;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.util.StrictJsonParser;
import net.neoforged.fml.ModList;
import nightkosh.withered_lands.core.WLConfigs;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.TreeSet;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class ResourceTests {

    static JsonObject json(String file) {
        try (var reader = new InputStreamReader(GameTests.resources().get(file).open(), StandardCharsets.UTF_8)) {
            return StrictJsonParser.parse(reader).getAsJsonObject();
        } catch (Exception e) {
            throw new IllegalStateException("Cannot read " + file, e);
        }
    }

    static void run(GameTestHelper helper) {
        var access = helper.getLevel().getServer().reloadableRegistries().lookup();
        var files = new TreeSet<String>();
        for (String root : new String[]{"data/", "assets/"}) {
            GameTests.resources().visitContent(root, (file, resource) -> {
                if (file.endsWith(".json")) files.add(file);
            });
        }
        helper.assertTrue(!files.isEmpty(), "No mod resources");
        for (String file : files) {
            var data = json(file);
            if (file.startsWith("assets/")) {
                if (file.startsWith("assets/withered_lands/items/")) {
                    var model = Identifier.parse(data.getAsJsonObject("model").get("model").getAsString());
                    if (!model.getNamespace().equals("withered_lands")) continue;
                    var path = "assets/" + model.getNamespace() + "/models/" + model.getPath() + ".json";
                    helper.assertTrue(files.contains(path), file + " references missing " + path);
                }
                continue;
            }
            var parts = file.substring(0, file.length() - 5).split("/", 3);
            boolean tag = parts[2].startsWith("tags/");
            var entry = access.listRegistries().filter(e -> parts[2].startsWith(
                    (tag ? Registries.tagsDirPath(e.key()) : Registries.elementsDirPath(e.key())) + "/"))
                    .findFirst().orElseThrow(() -> new IllegalStateException("Unknown registry: " + file));
            String dir = tag ? Registries.tagsDirPath(entry.key()) : Registries.elementsDirPath(entry.key());
            var id = Identifier.fromNamespaceAndPath(parts[1], parts[2].substring(dir.length() + 1));
            if (tag) {
                checkTag(helper, entry, id, data);
            } else {
                boolean expected = !entry.key().equals(Registries.ITEM_MODIFIER) || ModList.get().isLoaded("advanced_fishing");
                if (id.equals(GameTests.id("slime/slime_crown"))) expected = WLConfigs.SLIME_RAIN_CRAFTABLE_CROWN.get();
                helper.assertTrue(contains(entry, id) == expected, "Unexpected registration: " + file);
            }
        }
        helper.succeed();
    }

    private static <T> boolean contains(HolderLookup.RegistryLookup<T> registry, Identifier id) {
        return registry.get(ResourceKey.create(registry.key(), id)).isPresent();
    }

    private static <T> void checkTag(GameTestHelper helper, HolderLookup.RegistryLookup<T> registry, Identifier id, JsonObject data) {
        var tag = registry.get(TagKey.create(registry.key(), id)).orElseThrow(() -> new IllegalStateException("Missing tag " + id));
        for (var value : data.getAsJsonArray("values")) {
            String name = value.isJsonObject() ? value.getAsJsonObject().get("id").getAsString() : value.getAsString();
            if (name.startsWith("#")) {
                var nested = registry.get(TagKey.create(registry.key(), Identifier.parse(name.substring(1)))).orElseThrow();
                helper.assertTrue(nested.stream().allMatch(tag::contains), id + " missing contents of " + name);
                continue;
            }
            var element = registry.get(ResourceKey.create(registry.key(), Identifier.parse(name)));
            if (element.isEmpty() && value.isJsonObject() && value.getAsJsonObject().has("required")
                    && !value.getAsJsonObject().get("required").getAsBoolean()) continue;
            helper.assertTrue(element.isPresent() && tag.contains(element.get()), id + " missing " + name);
        }
    }

}
