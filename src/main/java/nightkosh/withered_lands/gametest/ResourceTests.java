package nightkosh.withered_lands.gametest;

import com.google.gson.JsonObject;
import com.google.gson.Strictness;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.mojang.serialization.JsonOps;
import net.minecraft.SharedConstants;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.tags.TagKey;
import net.minecraft.util.StrictJsonParser;
import net.neoforged.fml.ModList;
import nightkosh.withered_lands.core.WLConfigs;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class ResourceTests {

    static JsonObject json(String file) {
        try {
            var source = new String(GameTests.resources().get(file).readAllBytes(), StandardCharsets.UTF_8);
            // Gson's object tree silently replaces earlier values with the same key.
            try (var reader = new JsonReader(new StringReader(source))) {
                reader.setStrictness(Strictness.STRICT);
                checkKeys(reader);
            }
            return StrictJsonParser.parse(source).getAsJsonObject();
        } catch (Exception e) {
            throw new IllegalStateException("Cannot read " + file + ": " + e.getMessage(), e);
        }
    }

    private static void checkKeys(JsonReader reader) throws IOException {
        if (reader.peek() == JsonToken.BEGIN_OBJECT) {
            reader.beginObject();
            var names = new HashSet<String>();
            while (reader.hasNext()) {
                if (!names.add(reader.nextName())) throw new IOException("Duplicate key at " + reader.getPath());
                checkKeys(reader);
            }
            reader.endObject();
        } else if (reader.peek() == JsonToken.BEGIN_ARRAY) {
            reader.beginArray();
            while (reader.hasNext()) checkKeys(reader);
            reader.endArray();
        } else {
            reader.skipValue();
        }
    }

    private static void checkPack(GameTestHelper helper) {
        var pack = json("pack.mcmeta").getAsJsonObject("pack");
        for (var type : PackType.values()) {
            var metadata = PackMetadataSection.forPackType(type).codec().parse(JsonOps.INSTANCE, pack).getOrThrow();
            var version = SharedConstants.getCurrentVersion().packVersion(type);
            helper.assertTrue(metadata.supportedFormats().isValueInRange(version),
                    "pack.mcmeta does not support " + type + " " + version);
            helper.assertTrue(!metadata.description().getString().isBlank(), "Empty pack description");
        }
    }

    static void run(GameTestHelper helper) {
        checkPack(helper);
        var access = helper.getLevel().getServer().reloadableRegistries().lookup();
        var files = new TreeSet<String>();
        for (String root : new String[]{"data/", "assets/"}) {
            GameTests.resources().visitContent(root, (file, resource) -> {
                String[] parts = file.split("/", 3);
                if (parts.length != 3 || Identifier.tryBuild(parts[1], parts[2]) == null || file.endsWith(".json.json")) {
                    helper.fail("Invalid resource path: " + file);
                }
                if (file.endsWith(".json") || file.endsWith(".mcmeta")) files.add(file);
            });
        }
        var locked = new TreeSet<String>();
        var rewards = new TreeSet<String>();
        for (String file : files) {
            var data = json(file);
            if (file.endsWith(".mcmeta")) continue;
            if (file.startsWith("data/withered_lands/recipe/")) {
                locked.add(file.substring("data/withered_lands/recipe/".length(), file.length() - 5));
            }
            if (file.startsWith("data/withered_lands/advancement/")) {
                checkAdvancement(helper, files, rewards, file, data);
            }
            if (file.startsWith("data/minecraft/tags/")) {
                var path = Identifier.withDefaultNamespace(file.substring("data/minecraft/".length()));
                var stack = helper.getLevel().getServer().getResourceManager().getResourceStack(path);
                helper.assertTrue(stack.stream().anyMatch(r -> r.sourcePackId().equals("vanilla")),
                        "Tag no longer exists in vanilla: " + path);
            }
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
                boolean optionalFish = entry.key().equals(Registries.ITEM_MODIFIER) && id.getPath().startsWith("advanced_fishing_");
                boolean expected = !optionalFish || ModList.get().isLoaded("advanced_fishing");
                if (id.equals(GameTests.id("slime/slime_crown"))) expected = WLConfigs.SLIME_RAIN_CRAFTABLE_CROWN.get();
                helper.assertTrue(contains(entry, id) == expected, "Unexpected registration: " + file);
            }
        }
        locked.removeAll(rewards);
        helper.assertTrue(locked.isEmpty(), "Recipes without unlock advancements: " + locked);
        for (String fish : Set.of("pike", "piranha", "snowy_walleye")) {
            String modifier = "item_modifier/advanced_fishing_" + fish + ".json";
            for (String prefix : Set.of("", "tags/")) {
                helper.assertTrue(files.contains("data/withered_lands/" + prefix + modifier), "Missing " + prefix + modifier);
            }
        }
        helper.succeed();
    }

    private static void checkAdvancement(GameTestHelper helper, Set<String> files, Set<String> rewards,
                                         String file, JsonObject data) {
        if (data.has("parent")) {
            var parent = Identifier.parse(data.get("parent").getAsString());
            if (parent.getNamespace().equals("withered_lands")) {
                helper.assertTrue(files.contains("data/withered_lands/advancement/" + parent.getPath() + ".json"),
                        file + " missing parent " + parent);
            }
        }
        var reward = data.getAsJsonObject("rewards");
        if (reward == null || !reward.has("recipes")) return;
        for (var recipe : reward.getAsJsonArray("recipes")) {
            var id = Identifier.parse(recipe.getAsString());
            if (!id.getNamespace().equals("withered_lands")) continue;
            helper.assertTrue(files.contains("data/withered_lands/recipe/" + id.getPath() + ".json"),
                    file + " unlocks missing recipe " + id);
            rewards.add(id.getPath());
        }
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
