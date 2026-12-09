package nightkosh.withered_lands.block;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.BaseTorchBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import nightkosh.withered_lands.core.WLAdvancements;
import org.jspecify.annotations.Nullable;

import javax.annotation.Nonnull;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
public class ExtinguishedTorchBlock extends BaseTorchBlock {

    public ExtinguishedTorchBlock(Properties properties) {
        super(properties);
    }

    public ExtinguishedTorchBlock(ResourceKey key) {
        this(BlockBehaviour.Properties.of()
                .noCollision()
                .instabreak()
                .sound(BlockSoundSets.WOOD)
                .pushReaction(PushReaction.POPPED)
                .setId(key));
    }

    @Override
    public void playerDestroy(
            @Nonnull ServerLevel level, @Nonnull ServerPlayer player, @Nonnull BlockPos pos, @Nonnull BlockState state,
            @Nullable BlockEntity blockEntity, @Nonnull ItemStack tool) {
        super.playerDestroy(level, player, pos, state, blockEntity, tool);

        WLAdvancements.giveAdvancement(player, level, WLAdvancements.LINGERING_SHADOW);
    }

}
