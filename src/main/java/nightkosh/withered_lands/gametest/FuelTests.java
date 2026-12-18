package nightkosh.withered_lands.gametest;

import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.FurnaceBlockEntity;
import nightkosh.withered_lands.core.WLItems;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
final class FuelTests {

    static void run(GameTestHelper helper) {
        var furnace = new FurnaceBlockEntity(helper.absolutePos(BlockPos.ZERO), Blocks.FURNACE.defaultBlockState()) {
            void check(ItemStack fuel, int ticks) {
                helper.assertTrue(canPlaceItem(1, fuel), "Invalid furnace fuel: " + fuel);
                int actual = getBurnDuration(helper.getLevel(), fuel);
                helper.assertTrue(actual == ticks, fuel + " burned for " + actual + " ticks, expected " + ticks);
            }
        };
        furnace.check(new ItemStack(WLItems.SLIME_GEL.get()), 100);
        furnace.check(new ItemStack(WLItems.SLIME_GEL_CHUNK.get()), 1600);
        helper.succeed();
    }

}
