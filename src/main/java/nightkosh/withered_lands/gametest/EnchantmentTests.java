package nightkosh.withered_lands.gametest;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameType;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import nightkosh.withered_lands.core.WLEnchantments;
import nightkosh.withered_lands.helper.WLEnchantmentHelper;

import java.util.List;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class EnchantmentTests {

    static void run(GameTestHelper helper) {
        var curse = WLEnchantmentHelper.getEnchantmentHolder(helper.getLevel(), WLEnchantments.CURSE_OF_STARVATION);
        definition(helper, curse);
        effects(helper, curse);
        helper.succeed();
    }

    private static void definition(GameTestHelper helper, Holder<Enchantment> curse) {
        var enchantment = curse.value();
        helper.assertTrue(enchantment.getMinLevel() == 1 && enchantment.getMaxLevel() == 1, "Expected only level I");
        helper.assertTrue(enchantment.getWeight() == 1 && enchantment.getAnvilCost() == 8, "Unexpected weight or anvil cost");
        helper.assertTrue(enchantment.getMinCost(1) == 25 && enchantment.getMaxCost(1) == 50, "Wrong enchanting costs");
        for (var tag : List.of(EnchantmentTags.CURSE, EnchantmentTags.TREASURE,
                EnchantmentTags.ON_RANDOM_LOOT, EnchantmentTags.TRADEABLE)) {
            helper.assertTrue(curse.is(tag), "Starvation missing from " + tag);
        }
        helper.assertTrue(!curse.is(EnchantmentTags.NON_TREASURE), "Starvation must be treasure only");
        for (var slot : EquipmentSlot.values()) {
            helper.assertTrue(enchantment.matchingSlot(slot), "Unsupported slot " + slot);
        }
        var access = helper.getLevel().registryAccess();
        var supported = access.lookupOrThrow(Registries.ITEM).getOrThrow(ItemTags.VANISHING_ENCHANTABLE);
        var actual = enchantment.getSupportedItems();
        helper.assertTrue(actual.size() == supported.size() && supported.stream().allMatch(actual::contains),
                "Starvation must support the same items as Vanishing");
        for (var item : List.of(Items.DIAMOND_SWORD, Items.DIAMOND_CHESTPLATE, Items.SHIELD)) {
            helper.assertTrue(enchantment.canEnchant(new ItemStack(item)), "Cannot enchant " + item);
        }
        helper.assertTrue(!enchantment.canEnchant(new ItemStack(Items.DIRT)), "Dirt accepted the curse");
        helper.assertTrue(!Enchantment.areCompatible(curse, curse), "Duplicate curse accepted");
        for (var key : List.of(Enchantments.MENDING, Enchantments.PROTECTION, Enchantments.VANISHING_CURSE,
                Enchantments.BINDING_CURSE, Enchantments.UNBREAKING)) {
            helper.assertTrue(Enchantment.areCompatible(curse, access.getOrThrow(key)), "Incompatible with " + key);
        }
    }

    private static void effects(GameTestHelper helper, Holder<Enchantment> curse) {
        var player = helper.makeMockServerPlayerInLevel();
        // ServerPlayer ignores damage until the client has finished loading.
        player.connection.markClientLoaded();
        player.setGameMode(GameType.SURVIVAL);
        var sword = new ItemStack(Items.DIAMOND_SWORD);
        sword.enchant(curse, 1);
        player.getInventory().setItem(12, sword.copy());
        player.setItemSlot(EquipmentSlot.CHEST, new ItemStack(Items.DIAMOND_CHESTPLATE));
        float health = player.getHealth();
        postTick(player, 20, 0);
        helper.assertTrue(!player.hasEffect(MobEffects.HUNGER) && player.getHealth() == health,
                "Unequipped curse affected player");

        player.setItemSlot(EquipmentSlot.MAINHAND, sword);
        postTick(player, 39, 0);
        helper.assertTrue(!player.hasEffect(MobEffects.HUNGER), "Curse activated between checks");
        postTick(player, 40, 2);
        checkHunger(helper, player, 200);
        helper.assertTrue(player.getHealth() == health, "Curse dealt damage on a missed roll");

        var shield = new ItemStack(Items.SHIELD);
        shield.enchant(curse, 1);
        player.setItemSlot(EquipmentSlot.OFFHAND, shield);
        player.getItemBySlot(EquipmentSlot.CHEST).enchant(curse, 1);
        postTick(player, 60, 0);
        checkHunger(helper, player, 600);
        helper.assertTrue(player.getHealth() == health - 1.5F, "Expected 1.5 magic damage, got " + (health - player.getHealth()));

        player.removeEffect(MobEffects.HUNGER);
        for (var slot : List.of(EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND, EquipmentSlot.CHEST)) {
            player.setItemSlot(slot, ItemStack.EMPTY);
        }
        postTick(player, 80, 0);
        helper.assertTrue(!player.hasEffect(MobEffects.HUNGER), "Curse reapplied after unequipping");
    }

    private static void postTick(ServerPlayer player, int tick, long seed) {
        player.tickCount = tick;
        player.getRandom().setSeed(seed);
        NeoForge.EVENT_BUS.post(new EntityTickEvent.Post(player));
    }

    private static void checkHunger(GameTestHelper helper, ServerPlayer player, int ticks) {
        var effect = player.getEffect(MobEffects.HUNGER);
        helper.assertTrue(effect != null && effect.getAmplifier() == 0 && effect.getDuration() == ticks,
                "Expected Hunger I for " + ticks + " ticks, got " + effect);
    }

}
