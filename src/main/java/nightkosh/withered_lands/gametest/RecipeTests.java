package nightkosh.withered_lands.gametest;

import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.ItemLike;
import nightkosh.withered_lands.core.WLItems;
import java.util.ArrayList;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class RecipeTests {

    static void run(GameTestHelper helper) {
        check(helper, "bat_wing_to_leather", Items.LEATHER, 1, 2,
                WLItems.BAT_WING.get(), WLItems.BAT_WING.get(), WLItems.BAT_WING.get(), WLItems.BAT_WING.get());
        check(helper, "ethereal_dust/andesite_to_tuff", Items.TUFF, 1, 2,
                Items.ANDESITE, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/brown_mushroom_to_warped_fungus", Items.WARPED_FUNGUS, 1, 2,
                Items.BROWN_MUSHROOM, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/deepslate_to_blackstone", Items.BLACKSTONE, 1, 2,
                Items.DEEPSLATE, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/diorite_to_calcite", Items.CALCITE, 1, 2,
                Items.DIORITE, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/dirt_to_soul_soil", Items.SOUL_SOIL, 1, 2,
                Items.DIRT, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/ethereal_ice_cream", WLItems.ETHEREAL_ICE_CREAM.get(), 1, 3,
                Items.SUGAR, Items.SNOWBALL, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/ink_sac_to_glow_ink_sac", Items.GLOW_INK_SAC, 1, 2,
                Items.INK_SAC, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/lantern_to_soul_lantern", Items.SOUL_LANTERN, 1, 2,
                Items.LANTERN, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/poisonous_potato_to_slime_ball", Items.SLIME_BALL, 1, 3,
                Items.POISONOUS_POTATO, WLItems.ETHEREAL_DUST.get(), Items.POISONOUS_POTATO, WLItems.ETHEREAL_DUST.get(), Items.POISONOUS_POTATO, WLItems.ETHEREAL_DUST.get(), Items.POISONOUS_POTATO, WLItems.ETHEREAL_DUST.get(), Items.POISONOUS_POTATO);
        check(helper, "ethereal_dust/red_mushroom_to_crimson_fungus", Items.CRIMSON_FUNGUS, 1, 2,
                Items.RED_MUSHROOM, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/redstone_to_glowstone_dust", Items.GLOWSTONE_DUST, 1, 3,
                Items.AIR, WLItems.ETHEREAL_DUST.get(), Items.AIR, WLItems.ETHEREAL_DUST.get(), Items.REDSTONE, WLItems.ETHEREAL_DUST.get(), Items.AIR, WLItems.ETHEREAL_DUST.get(), Items.AIR);
        check(helper, "ethereal_dust/sand_to_soul_sand", Items.SOUL_SAND, 1, 2,
                Items.SAND, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/snow_to_ice", Items.ICE, 1, 2,
                Items.SNOW_BLOCK, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/stone_to_deepslate", Items.DEEPSLATE, 1, 2,
                Items.STONE, WLItems.ETHEREAL_DUST.get());
        check(helper, "ethereal_dust/string_to_cobweb", Items.COBWEB, 1, 3,
                Items.STRING, WLItems.ETHEREAL_DUST.get(), Items.STRING, WLItems.ETHEREAL_DUST.get(), Items.STRING, WLItems.ETHEREAL_DUST.get(), Items.STRING, WLItems.ETHEREAL_DUST.get(), Items.STRING);
        check(helper, "ethereal_dust/torch_to_soul_torch", Items.SOUL_TORCH, 1, 2,
                Items.TORCH, WLItems.ETHEREAL_DUST.get());
        check(helper, "skulls/from_bogged", Items.SKELETON_SKULL, 1, 1,
                WLItems.SKULL_BOGGED.get());
        check(helper, "skulls/from_drowned", Items.ZOMBIE_HEAD, 1, 1,
                WLItems.SKULL_DROWNED.get());
        check(helper, "skulls/from_frostbite", Items.ZOMBIE_HEAD, 1, 1,
                WLItems.SKULL_FROSTBITE.get());
        check(helper, "skulls/from_husk", Items.ZOMBIE_HEAD, 1, 1,
                WLItems.SKULL_HUSK.get());
        check(helper, "skulls/from_parched", Items.SKELETON_SKULL, 1, 1,
                WLItems.SKULL_PARCHED.get());
        check(helper, "skulls/from_piglin", Items.ZOMBIE_HEAD, 1, 1,
                WLItems.SKULL_PIGLIN.get());
        check(helper, "skulls/from_stray", Items.SKELETON_SKULL, 1, 1,
                WLItems.SKULL_STRAY.get());
        check(helper, "slime/slime_chunk_to_gel", WLItems.SLIME_GEL.get(), 9, 1,
                WLItems.SLIME_GEL_CHUNK.get());
        check(helper, "slime/slime_crown", WLItems.SLIME_CROWN.get(), 1, 3,
                Items.EMERALD, Items.DIAMOND, Items.EMERALD, WLItems.SLIME_GEL.get(), Items.GOLD_BLOCK, WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get());
        check(helper, "slime/slime_gel_chunk", WLItems.SLIME_GEL_CHUNK.get(), 1, 3,
                WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get());
        check(helper, "slime/slime_gel_to_torch", Items.TORCH, 4, 2,
                WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), Items.STICK, Items.STICK);
        check(helper, "slime/slime_soup", WLItems.SLIME_SOUP.get(), 1, 3,
                Items.BOWL, WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get(), WLItems.SLIME_GEL.get());
        check(helper, "torch/copper_torch_to_extinguished_copper_torch", WLItems.EXTINGUISHED_COPPER_TORCH.get(), 8, 3,
                Items.COPPER_TORCH, Items.COPPER_TORCH, Items.COPPER_TORCH, Items.COPPER_TORCH, WLItems.ETHEREAL_DUST.get(), Items.COPPER_TORCH, Items.COPPER_TORCH, Items.COPPER_TORCH, Items.COPPER_TORCH);
        check(helper, "torch/soul_torch_to_extinguished_soul_torch", WLItems.EXTINGUISHED_SOUL_TORCH.get(), 8, 3,
                Items.SOUL_TORCH, Items.SOUL_TORCH, Items.SOUL_TORCH, Items.SOUL_TORCH, WLItems.ETHEREAL_DUST.get(), Items.SOUL_TORCH, Items.SOUL_TORCH, Items.SOUL_TORCH, Items.SOUL_TORCH);
        check(helper, "torch/torch_to_copper_torch", Items.COPPER_TORCH, 4, 3,
                Items.AIR, Items.COPPER_NUGGET, Items.AIR, Items.TORCH, Items.TORCH, Items.AIR, Items.TORCH, Items.TORCH, Items.AIR);
        check(helper, "torch/torch_to_extinguished_torch", WLItems.EXTINGUISHED_TORCH.get(), 8, 3,
                Items.TORCH, Items.TORCH, Items.TORCH, Items.TORCH, WLItems.ETHEREAL_DUST.get(), Items.TORCH, Items.TORCH, Items.TORCH, Items.TORCH);
        cooking(helper, "smelting", RecipeType.SMELTING);
        cooking(helper, "smoking", RecipeType.SMOKING);
        cooking(helper, "campfire", RecipeType.CAMPFIRE_COOKING);
        helper.succeed();
    }

    private static void cooking(GameTestHelper helper, String suffix, RecipeType<? extends AbstractCookingRecipe> type) {
        match(helper, "snow_to_water_" + suffix, type, new SingleRecipeInput(new ItemStack(Items.POWDER_SNOW_BUCKET)),
                Items.WATER_BUCKET, 1);
    }

    private static void check(GameTestHelper helper, String path, ItemLike output, int count, int width, ItemLike... items) {
        var slots = new ArrayList<ItemStack>();
        for (var item : items) slots.add(item == Items.AIR ? ItemStack.EMPTY : new ItemStack(item));
        while (slots.size() % width != 0) slots.add(ItemStack.EMPTY);
        match(helper, path, RecipeType.CRAFTING, CraftingInput.of(width, slots.size() / width, slots), output, count);
    }

    private static <I extends RecipeInput, R extends Recipe<I>> void match(GameTestHelper helper, String path,
            RecipeType<R> type, I input, ItemLike output, int count) {
        var level = helper.getLevel();
        var recipe = level.getServer().getRecipeManager().getRecipeFor(type, input, level);
        helper.assertTrue(recipe.isPresent(), "No match for " + path);
        var holder = recipe.orElseThrow();
        helper.assertTrue(holder.id().identifier().equals(GameTests.id(path)), path + " matched " + holder.id());
        var result = holder.value().assemble(input);
        helper.assertTrue(result.is(output.asItem()) && result.getCount() == count, path + " produced " + result);
    }

}
