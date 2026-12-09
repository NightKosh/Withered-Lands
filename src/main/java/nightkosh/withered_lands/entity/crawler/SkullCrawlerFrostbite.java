package nightkosh.withered_lands.entity.crawler;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.pathfinder.PathType;
import nightkosh.withered_lands.helper.TimeHelper;

import javax.annotation.Nonnull;

import static nightkosh.withered_lands.compatibility.GravestoneExtendedCompatibility.*;


/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
public class SkullCrawlerFrostbite extends SkullCrawlerZombie {

    public SkullCrawlerFrostbite(EntityType<? extends ASkullCrawler> entityType, Level level) {
        super(entityType, level);
        this.setPathfindingMalus(PathType.POWDER_SNOW, 0);
        this.setPathfindingMalus(PathType.ON_TOP_OF_POWDER_SNOW, 0);
    }

    @Override
    public Block getPilesOfBones() {
        return PILE_OF_BONES_SKULL_FROSTBITE_CRAWLER;
    }

    @Override
    public Block getBoneSkullBlock() {
        return BONE_BLOCK_SKULL_FROSTBITE_CRAWLER;
    }

    @Override
    protected void applyEffect(LivingEntity entity) {
        entity.addEffect(new MobEffectInstance(MobEffects.FREEZING, TimeHelper.SECONDS_3), this);
    }

    @Override
    protected SoundEvent getAmbientSound() {
        return SoundEvents.FROSTBITE_AMBIENT;
    }

    @Nonnull
    @Override
    protected SoundEvent getHurtSound(DamageSource damageSource) {
        return SoundEvents.FROSTBITE_HURT;
    }

    @Nonnull
    @Override
    protected SoundEvent getDeathSound() {
        return SoundEvents.FROSTBITE_DEATH;
    }

    public static AttributeSupplier createAttributeSupplier() {
        return Mob.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 6)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.ATTACK_DAMAGE, 1)
                .build();
    }

}
