package nightkosh.withered_lands.gametest;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.Identifier;
import nightkosh.withered_lands.core.ModInfo;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.TreeSet;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class SoundTests {

    private static final String ROOT = "assets/" + ModInfo.ID + "/";

    static void run(GameTestHelper helper) {
        var definitions = ResourceTests.json(ROOT + "sounds.json");
        var events = BuiltInRegistries.SOUND_EVENT;
        var local = new TreeSet<String>();
        for (var key : events.keySet()) {
            if (!key.getNamespace().equals(ModInfo.ID)) continue;
            // Registry names and playback locations differ, e.g. drowned_growl vs entity.drowned.growl.
            var sound = events.get(key).orElseThrow().value().location();
            if (sound.getNamespace().equals(ModInfo.ID)) {
                helper.assertTrue(definitions.has(sound.getPath()), key + " missing sound " + sound);
                local.add(sound.getPath());
            } else {
                helper.assertTrue(events.get(sound).isPresent(), key + " unknown external sound " + sound);
            }
        }
        helper.assertTrue(!local.isEmpty(), "No local sound events registered");
        var unused = new TreeSet<String>();
        GameTests.resources().visitContent(ROOT + "sounds/", (file, resource) -> {
            if (file.endsWith(".ogg")) unused.add(file);
        });
        for (String name : definitions.keySet()) {
            helper.assertTrue(local.contains(name), "Unregistered sound " + name);
            var definition = definitions.getAsJsonObject(name);
            // LocalizationTests checks the actual translations in every language.
            helper.assertTrue(definition.has("subtitle") && ("sound." + name).equals(definition.get("subtitle").getAsString()),
                    "Expected subtitle sound." + name);
            var variants = definition.getAsJsonArray("sounds");
            helper.assertTrue(variants != null && !variants.isEmpty(), "No variants for " + name);
            for (var variant : variants) {
                var id = Identifier.parse(variant.isJsonObject()
                        ? variant.getAsJsonObject().get("name").getAsString() : variant.getAsString());
                helper.assertTrue(id.getNamespace().equals(ModInfo.ID), "Unexpected file namespace for " + id);
                String file = ROOT + "sounds/" + id.getPath() + ".ogg";
                helper.assertTrue(GameTests.resources().get(file) != null, name + " missing " + file);
                if (unused.remove(file)) checkVorbis(helper, file);
            }
        }
        helper.assertTrue(unused.isEmpty(), "Unused sound files: " + unused);
        helper.succeed();
    }

    // Read Ogg pages without loading the client audio engine on a dedicated server.
    private static void checkVorbis(GameTestHelper helper, String file) {
        ByteBuffer data;
        try {
            data = ByteBuffer.wrap(GameTests.resources().get(file).readAllBytes()).order(ByteOrder.LITTLE_ENDIAN);
        } catch (IOException e) {
            throw new IllegalStateException("Cannot read " + file, e);
        }
        boolean end = false;
        int page = 0;
        while (data.hasRemaining()) {
            int start = data.position();
            helper.assertTrue(!end && data.remaining() >= 27 && data.getInt() == 0x5367674f && data.get() == 0,
                    "Invalid Ogg page in " + file);
            int flags = data.get();
            long samples = data.getLong();
            end = (flags & 4) != 0;
            data.position(start + 26);
            int segments = Byte.toUnsignedInt(data.get());
            helper.assertTrue(data.remaining() >= segments, "Truncated Ogg segment table in " + file);
            int length = 0;
            for (int i = 0; i < segments; i++) length += Byte.toUnsignedInt(data.get());
            helper.assertTrue(data.remaining() >= length, "Truncated Ogg data in " + file);
            int next = data.position() + length;
            if (page++ == 0) {
                helper.assertTrue((flags & 2) != 0 && length >= 30 && data.get() == 1, "Missing Vorbis header in " + file);
                byte[] signature = new byte[6];
                data.get(signature);
                helper.assertTrue("vorbis".equals(new String(signature, StandardCharsets.US_ASCII)) && data.getInt() == 0,
                        "Expected Ogg Vorbis: " + file);
                helper.assertTrue(data.get() == 1, "Positional sound must be mono: " + file);
                helper.assertTrue(data.getInt() > 0, "Invalid sample rate in " + file);
            }
            if (end) helper.assertTrue(samples > 0, "Empty audio in " + file);
            data.position(next);
        }
        helper.assertTrue(end && page >= 3, "Incomplete Vorbis stream in " + file);
    }

}
