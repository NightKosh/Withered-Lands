package nightkosh.withered_lands.entity.bat;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.gameevent.GameEvent;
import net.neoforged.neoforge.event.EventHooks;
import nightkosh.withered_lands.core.WLConfigs;
import nightkosh.withered_lands.entity.ADayMonster;

import javax.annotation.Nonnull;

import static net.minecraft.tags.BlockTags.*;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
public class BatChorus extends AHostileBat {

    private static final int DIAMETER = 16;

    public BatChorus(EntityType<? extends AHostileBat> entityType, Level level) {
        super(entityType, level);
    }

    @Override
    protected void applyEffect(LivingEntity entity) {
        super.applyEffect(entity);
        if (WLConfigs.CHORUS_BAT_TELEPORTATION.get()) {
            teleport(entity.level(), entity);
        }
    }

    private void teleport(Level level, LivingEntity entity) {
        if (entity.isAlive()) {
            for (int i = 0; i < 16; i++) {

                double x = entity.getX() + (entity.getRandom().nextDouble() - 0.5) * DIAMETER;
                double y = Math.clamp(
                        entity.getY() + (entity.getRandom().nextDouble() - 0.5) * DIAMETER,
                        level.getMinY(),
                        level.getMinY() + ((ServerLevel) level).getLogicalHeight() - 1);
                double z = entity.getZ() + (entity.getRandom().nextDouble() - 0.5) * DIAMETER;
                if (entity.isPassenger()) {
                    entity.stopRiding();
                }

                var vec3 = entity.position();
                var event = EventHooks.onItemConsumptionTeleport(entity, new ItemStack(Items.CHORUS_FRUIT), x, y, z);
                if (!event.isCanceled() && entity.randomTeleport(event.getTargetX(), event.getTargetY(), event.getTargetZ(), true, CONSUMABLE_DOES_NOT_TELEPORT_TO)) {
                    level.gameEvent(GameEvent.TELEPORT, vec3, GameEvent.Context.of(entity));

                    level.playSound(entity, entity.getX(), entity.getY(), entity.getZ(),
                            SoundEvents.CHORUS_FRUIT_TELEPORT, SoundSource.PLAYERS);
                    entity.resetFallDistance();
                    if (entity instanceof Player player) {
                        player.resetCurrentImpulseContext();
                    }
                    break;
                }
            }
        }
    }

    @Override
    public boolean checkSpawnRules(@Nonnull LevelAccessor levelAccessor, @Nonnull EntitySpawnReason spawnReason) {
        return true;
    }

    public static boolean checkSpawnRules(
            EntityType<? extends AHostileBat> entityType, ServerLevelAccessor level,
            EntitySpawnReason spawnReason, BlockPos pos, RandomSource random) {
        return WLConfigs.CHORUS_BAT_SPAWN.get() &&
                ADayMonster.checkCommonSpawnRules(level, pos, random);
    }

}
