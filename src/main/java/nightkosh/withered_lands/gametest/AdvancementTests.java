package nightkosh.withered_lands.gametest;

import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import nightkosh.withered_lands.core.WLAdvancements;
import java.util.TreeSet;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class AdvancementTests {

    static void run(GameTestHelper helper) {
        var level = helper.getLevel();
        var player = helper.makeMockServerPlayerInLevel();
        var manager = level.getServer().getAdvancements();
        var ids = new TreeSet<Identifier>();
        String dir = "data/withered_lands/advancement/";
        GameTests.resources().visitContent(dir, (file, resource) -> {
            if (file.endsWith(".json")) ids.add(GameTests.id(file.substring(dir.length(), file.length() - 5)));
        });
        helper.assertTrue(ids.contains(WLAdvancements.ROOT), "Missing root advancement");
        for (var id : ids) {
            var advancement = manager.get(id);
            helper.assertTrue(advancement != null, "Missing " + id);
            helper.assertTrue(!player.getAdvancements().getOrStartProgress(advancement).isDone(), "Premature award " + id);
        }
        var killed = new TreeSet<String>();
        for (var id : ids) {
            var criteria = ResourceTests.json(dir + id.getPath() + ".json").getAsJsonObject("criteria");
            for (var key : criteria.keySet()) {
                var criterion = criteria.getAsJsonObject(key);
                switch (criterion.get("trigger").getAsString()) {
                    case "minecraft:tick" -> CriteriaTriggers.TICK.trigger(player);
                    case "minecraft:impossible" -> WLAdvancements.giveAdvancement(player, level, id);
                    case "minecraft:player_killed_entity" -> {
                        if (!killed.add(key)) continue;
                        var type = BuiltInRegistries.ENTITY_TYPE.get(Identifier.parse(key)).orElseThrow().value();
                        var victim = type.create(level, EntitySpawnReason.COMMAND);
                        helper.assertTrue(victim != null, "Cannot create " + key);
                        CriteriaTriggers.PLAYER_KILLED_ENTITY.trigger(player, victim, player.damageSources().playerAttack(player));
                    }
                    case "minecraft:inventory_changed" -> {
                        ItemStack stack;
                        if (id.equals(WLAdvancements.A_CURSED_REWARD)) {
                            stack = new ItemStack(Items.DIAMOND_CHESTPLATE);
                            stack.enchant(level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                                    .get(GameTests.id("curse_of_starvation")).orElseThrow(), 1);
                        } else {
                            String item = criterion.getAsJsonObject("conditions").getAsJsonArray("items").get(0)
                                    .getAsJsonObject().getAsJsonArray("items").get(0).getAsString();
                            stack = new ItemStack(BuiltInRegistries.ITEM.get(Identifier.parse(item)).orElseThrow());
                        }
                        player.getInventory().setItem(0, stack);
                        CriteriaTriggers.INVENTORY_CHANGED.trigger(player, player.getInventory(), stack);
                    }
                    default -> helper.fail("Unhandled trigger for " + id);
                }
            }
        }
        for (var id : ids) {
            helper.assertTrue(player.getAdvancements().getOrStartProgress(manager.get(id)).isDone(), "Not awarded " + id);
        }
        helper.succeed();
    }

}
