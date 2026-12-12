package nightkosh.withered_lands.core;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.Level;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nightkosh.withered_lands.entity.*;
import nightkosh.withered_lands.entity.bat.*;
import nightkosh.withered_lands.entity.breeze.Blizzard;
import nightkosh.withered_lands.entity.breeze.DirgeGale;
import nightkosh.withered_lands.entity.breeze.SandDevil;
import nightkosh.withered_lands.entity.breeze.Thunderstorm;
import nightkosh.withered_lands.entity.cat.SkeletonCat;
import nightkosh.withered_lands.entity.cat.ZombieCat;
import nightkosh.withered_lands.entity.crawler.*;
import nightkosh.withered_lands.entity.creeper.CaveCreeper;
import nightkosh.withered_lands.entity.creeper.DeepslateCreeper;
import nightkosh.withered_lands.entity.creeper.DesertCreeper;
import nightkosh.withered_lands.entity.creeper.SnowyCreeper;
import nightkosh.withered_lands.entity.desert.Mummy;
import nightkosh.withered_lands.entity.ghost.HollowStalker;
import nightkosh.withered_lands.entity.ghost.LostSoul;
import nightkosh.withered_lands.entity.giant.FrozenGiant;
import nightkosh.withered_lands.entity.giant.HillGiant;
import nightkosh.withered_lands.entity.horse.SkeletonHorse;
import nightkosh.withered_lands.entity.horse.ZombieHorse;
import nightkosh.withered_lands.entity.projectile.BlizzardWindCharge;
import nightkosh.withered_lands.entity.projectile.DirgeGaleWindCharge;
import nightkosh.withered_lands.entity.projectile.FrozenSnowball;
import nightkosh.withered_lands.entity.projectile.SandDevilWindCharge;
import nightkosh.withered_lands.entity.slime.*;
import nightkosh.withered_lands.entity.snow.Snowman;
import nightkosh.withered_lands.entity.spider.WLCaveSpider;
import nightkosh.withered_lands.entity.water.DrownedSailor;
import nightkosh.withered_lands.entity.swamp.GiantFrog;
import nightkosh.withered_lands.entity.water.PhantomDiver;
import nightkosh.withered_lands.entity.swamp.SwampThing;
import nightkosh.withered_lands.entity.water.fish.Minnow;
import nightkosh.withered_lands.entity.water.fish.Pike;
import nightkosh.withered_lands.entity.water.fish.SnowyWalleye;
import nightkosh.withered_lands.entity.water.jellyfish.*;
import nightkosh.withered_lands.entity.water.fish.Piranha;
import nightkosh.withered_lands.entity.wolf.Barghest;
import nightkosh.withered_lands.entity.wolf.SkeletonDog;
import nightkosh.withered_lands.entity.wolf.ZombieDog;

import static net.minecraft.resources.Identifier.fromNamespaceAndPath;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
public class WLEntities {

    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES_REGISTER =
            DeferredRegister.create(Registries.ENTITY_TYPE, ModInfo.ID);

    // slimes
    public static final DeferredHolder<EntityType<?>, EntityType<SlimeVerdant>> SLIME_VERDANT =
            ENTITY_TYPES_REGISTER.register("slime_verdant",
                    () -> EntityType.Builder.of(SlimeVerdant::new, MobCategory.MONSTER)
                            .sized(0.52F, 0.52F)
                            .spawnDimensionsScale(4)
                            .eyeHeight(0.325F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "slime_verdant"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SlimeSandy>> SLIME_SANDY =
            ENTITY_TYPES_REGISTER.register("slime_sandy",
                    () -> EntityType.Builder.of(SlimeSandy::new, MobCategory.MONSTER)
                            .sized(0.52F, 0.52F)
                            .spawnDimensionsScale(4)
                            .eyeHeight(0.325F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "slime_sandy"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SlimeFrozen>> SLIME_FROZEN =
            ENTITY_TYPES_REGISTER.register("slime_frozen",
                    () -> EntityType.Builder.of(SlimeFrozen::new, MobCategory.MONSTER)
                            .sized(0.52F, 0.52F)
                            .immuneTo(BlockTags.SNOW_GOLEM_IMMUNE_TO)
                            .spawnDimensionsScale(4)
                            .eyeHeight(0.325F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "slime_frozen"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SlimeMud>> SLIME_MUD =
            ENTITY_TYPES_REGISTER.register("slime_mud",
                    () -> EntityType.Builder.of(SlimeMud::new, MobCategory.MONSTER)
                            .sized(0.52F, 0.52F)
                            .spawnDimensionsScale(4)
                            .eyeHeight(0.325F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "slime_mud"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SlimeJungle>> SLIME_JUNGLE =
            ENTITY_TYPES_REGISTER.register("slime_jungle",
                    () -> EntityType.Builder.of(SlimeJungle::new, MobCategory.MONSTER)
                            .sized(0.52F, 0.52F)
                            .spawnDimensionsScale(4)
                            .eyeHeight(0.325F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "slime_jungle"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SlimeCave>> SLIME_CAVE =
            ENTITY_TYPES_REGISTER.register("slime_cave",
                    () -> EntityType.Builder.of(SlimeCave::new, MobCategory.MONSTER)
                            .sized(0.52F, 0.52F)
                            .spawnDimensionsScale(4)
                            .eyeHeight(0.325F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "slime_cave"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SlimeAbyssal>> SLIME_ABYSSAL =
            ENTITY_TYPES_REGISTER.register("slime_abyssal",
                    () -> EntityType.Builder.of(SlimeAbyssal::new, MobCategory.MONSTER)
                            .sized(0.52F, 0.52F)
                            .spawnDimensionsScale(4)
                            .eyeHeight(0.325F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "slime_abyssal"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SlimeToxicSludge>> SLIME_TOXIC_SLUDGE =
            ENTITY_TYPES_REGISTER.register("slime_toxic_sludge",
                    () -> EntityType.Builder.of(SlimeToxicSludge::new, MobCategory.MONSTER)
                            .sized(0.52F, 0.52F)
                            .spawnDimensionsScale(4)
                            .eyeHeight(0.325F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "slime_toxic_sludge"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SlimeMolten>> SLIME_MOLTEN =
            ENTITY_TYPES_REGISTER.register("slime_molten",
                    () -> EntityType.Builder.of(SlimeMolten::new, MobCategory.MONSTER)
                            .sized(0.52F, 0.52F)
                            .spawnDimensionsScale(4)
                            .eyeHeight(0.325F)
                            .notInPeaceful()
                            .fireImmune()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "slime_molten"))));

    // bats
    public static final DeferredHolder<EntityType<?>, EntityType<BatCave>> BAT_CAVE =
            ENTITY_TYPES_REGISTER.register("bat_cave",
                    () -> EntityType.Builder.of(BatCave::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.9F)
                            .eyeHeight(0.45F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "bat_cave"))));

    public static final DeferredHolder<EntityType<?>, EntityType<BatVampire>> BAT_VAMPIRE =
            ENTITY_TYPES_REGISTER.register("bat_vampire",
                    () -> EntityType.Builder.of(BatVampire::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.9F)
                            .eyeHeight(0.45F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "bat_vampire"))));

    public static final DeferredHolder<EntityType<?>, EntityType<BatIce>> BAT_ICE =
            ENTITY_TYPES_REGISTER.register("bat_ice",
                    () -> EntityType.Builder.of(BatIce::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.9F)
                            .immuneTo(BlockTags.SNOW_GOLEM_IMMUNE_TO)
                            .eyeHeight(0.45F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "bat_ice"))));

    public static final DeferredHolder<EntityType<?>, EntityType<BatFlyingFox>> BAT_FLYING_FOX =
            ENTITY_TYPES_REGISTER.register("bat_flying_fox",
                    () -> EntityType.Builder.of(BatFlyingFox::new, MobCategory.MONSTER)
                            .sized(1.5F, 2.7F)
                            .eyeHeight(0.9F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "bat_flying_fox"))));

    public static final DeferredHolder<EntityType<?>, EntityType<BatBlazing>> BAT_BLAZING =
            ENTITY_TYPES_REGISTER.register("bat_blazing",
                    () -> EntityType.Builder.of(BatBlazing::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.9F)
                            .eyeHeight(0.45F)
                            .fireImmune()
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "bat_blazing"))));

    public static final DeferredHolder<EntityType<?>, EntityType<BatWithered>> BAT_WITHERED =
            ENTITY_TYPES_REGISTER.register("bat_withered",
                    () -> EntityType.Builder.of(BatWithered::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.9F)
                            .eyeHeight(0.45F)
                            .fireImmune()
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "bat_withered"))));

    public static final DeferredHolder<EntityType<?>, EntityType<BatVolatile>> BAT_VOLATILE =
            ENTITY_TYPES_REGISTER.register("bat_volatile",
                    () -> EntityType.Builder.of(BatVolatile::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.9F)
                            .eyeHeight(0.45F)
                            .fireImmune()
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "bat_volatile"))));

    public static final DeferredHolder<EntityType<?>, EntityType<BatChorus>> BAT_CHORUS =
            ENTITY_TYPES_REGISTER.register("bat_chorus",
                    () -> EntityType.Builder.of(BatChorus::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.9F)
                            .eyeHeight(0.45F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "bat_chorus"))));

    // crawlers
    public static final DeferredHolder<EntityType<?>, EntityType<SkullCrawlerSkeleton>> SKULL_CRAWLER_SKELETON =
            ENTITY_TYPES_REGISTER.register("skull_crawler_skeleton",
                    () -> EntityType.Builder.of(SkullCrawlerSkeleton::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.5F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skull_crawler_skeleton"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SkullCrawlerStray>> SKULL_CRAWLER_STRAY =
            ENTITY_TYPES_REGISTER.register("skull_crawler_stray",
                    () -> EntityType.Builder.of(SkullCrawlerStray::new, MobCategory.MONSTER)
                            .immuneTo(BlockTags.STRAY_IMMUNE_TO)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.5F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skull_crawler_stray"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SkullCrawlerBogged>> SKULL_CRAWLER_BOGGED =
            ENTITY_TYPES_REGISTER.register("skull_crawler_bogged",
                    () -> EntityType.Builder.of(SkullCrawlerBogged::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.5F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skull_crawler_bogged"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SkullCrawlerParched>> SKULL_CRAWLER_PARCHED =
            ENTITY_TYPES_REGISTER.register("skull_crawler_parched",
                    () -> EntityType.Builder.of(SkullCrawlerParched::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.5F)
                            .notInPeaceful()
                            .fireImmune()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skull_crawler_parched"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SkullCrawlerWither>> SKULL_CRAWLER_WITHER =
            ENTITY_TYPES_REGISTER.register("skull_crawler_wither",
                    () -> EntityType.Builder.of(SkullCrawlerWither::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.5F)
                            .notInPeaceful()
                            .fireImmune()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skull_crawler_wither"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SkullCrawlerZombie>> SKULL_CRAWLER_ZOMBIE =
            ENTITY_TYPES_REGISTER.register("skull_crawler_zombie",
                    () -> EntityType.Builder.of(SkullCrawlerZombie::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.5F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skull_crawler_zombie"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SkullCrawlerHusk>> SKULL_CRAWLER_HUSK =
            ENTITY_TYPES_REGISTER.register("skull_crawler_husk",
                    () -> EntityType.Builder.of(SkullCrawlerHusk::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.5F)
                            .notInPeaceful()
                            .fireImmune()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skull_crawler_husk"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SkullCrawlerFrostbite>> SKULL_CRAWLER_FROSTBITE =
            ENTITY_TYPES_REGISTER.register("skull_crawler_frostbite",
                    () -> EntityType.Builder.of(SkullCrawlerFrostbite::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.5F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skull_crawler_frostbite"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SkullCrawlerDrowned>> SKULL_CRAWLER_DROWNED =
            ENTITY_TYPES_REGISTER.register("skull_crawler_drowned",
                    () -> EntityType.Builder.of(SkullCrawlerDrowned::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.5F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skull_crawler_drowned"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SkullCrawlerPiglin>> SKULL_CRAWLER_PIGLIN =
            ENTITY_TYPES_REGISTER.register("skull_crawler_piglin",
                    () -> EntityType.Builder.of(SkullCrawlerPiglin::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.5F)
                            .notInPeaceful()
                            .fireImmune()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skull_crawler_piglin"))));

    // breeze
    public static final DeferredHolder<EntityType<?>, EntityType<Thunderstorm>> BREEZE_THUNDERSTORM =
            ENTITY_TYPES_REGISTER.register("breeze_thunderstorm",
                    () -> EntityType.Builder.of(Thunderstorm::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.77F)
                            .eyeHeight(1.3452F)
                            .notInPeaceful()
                            .fireImmune()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "breeze_thunderstorm"))));

    public static final DeferredHolder<EntityType<?>, EntityType<Blizzard>> BREEZE_BLIZZARD =
            ENTITY_TYPES_REGISTER.register("breeze_blizzard",
                    () -> EntityType.Builder.of(Blizzard::new, MobCategory.MONSTER)
                            .immuneTo(BlockTags.SNOW_GOLEM_IMMUNE_TO)
                            .sized(0.6F, 1.77F)
                            .eyeHeight(1.3452F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "breeze_blizzard"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SandDevil>> BREEZE_SAND_DEVIL =
            ENTITY_TYPES_REGISTER.register("breeze_sand_devil",
                    () -> EntityType.Builder.of(SandDevil::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.77F)
                            .eyeHeight(1.3452F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "breeze_sand_devil"))));

    public static final DeferredHolder<EntityType<?>, EntityType<DirgeGale>> BREEZE_DIRGE_GALE =
            ENTITY_TYPES_REGISTER.register("breeze_dirge_gale",
                    () -> EntityType.Builder.of(DirgeGale::new, MobCategory.MONSTER)
                            .immuneTo(BlockTags.WITHER_SKELETON_IMMUNE_TO)
                            .sized(0.6F, 1.77F)
                            .eyeHeight(1.3452F)
                            .notInPeaceful()
                            .fireImmune()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "breeze_dirge_gale"))));

    // ghosts
    public static final DeferredHolder<EntityType<?>, EntityType<HollowStalker>> GHOST_HOLLOW_STALKER =
            ENTITY_TYPES_REGISTER.register("ghost_hollow_stalker",
                    () -> EntityType.Builder.of(HollowStalker::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .eyeHeight(1.80F)
                            .notInPeaceful()
                            .fireImmune()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "ghost_hollow_stalker"))));

    public static final DeferredHolder<EntityType<?>, EntityType<LostSoul>> GHOST_LOST_SOUL =
            ENTITY_TYPES_REGISTER.register("ghost_lost_soul",
                    () -> EntityType.Builder.of(LostSoul::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.50F)
                            .notInPeaceful()
                            .fireImmune()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "ghost_lost_soul"))));

    // spiders
    public static final DeferredHolder<EntityType<?>, EntityType<WLCaveSpider>> SPIDER_CAVE =
            ENTITY_TYPES_REGISTER.register("spider_cave",
                    () -> EntityType.Builder.of(WLCaveSpider::new, MobCategory.MONSTER)
                            .sized(0.7F, 0.5F)
                            .eyeHeight(0.45F)
                            .notInPeaceful()
                            .clientTrackingRange(8)
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "spider_cave"))));

    // creepers
    public static final DeferredHolder<EntityType<?>, EntityType<DesertCreeper>> CREEPER_DESERT =
            ENTITY_TYPES_REGISTER.register("creeper_desert",
                    () -> EntityType.Builder.of(DesertCreeper::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.7F)
                            .clientTrackingRange(8)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "creeper_desert"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SnowyCreeper>> CREEPER_SNOWY =
            ENTITY_TYPES_REGISTER.register("creeper_snowy",
                    () -> EntityType.Builder.of(SnowyCreeper::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.7F)
                            .clientTrackingRange(8)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "creeper_snowy"))));

    public static final DeferredHolder<EntityType<?>, EntityType<CaveCreeper>> CREEPER_CAVE =
            ENTITY_TYPES_REGISTER.register("creeper_cave",
                    () -> EntityType.Builder.of(CaveCreeper::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.7F)
                            .clientTrackingRange(8)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "creeper_cave"))));

    public static final DeferredHolder<EntityType<?>, EntityType<DeepslateCreeper>> CREEPER_DEEPSLATE =
            ENTITY_TYPES_REGISTER.register("creeper_deepslate",
                    () -> EntityType.Builder.of(DeepslateCreeper::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.7F)
                            .clientTrackingRange(8)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "creeper_deepslate"))));

    // wolves
    public static final DeferredHolder<EntityType<?>, EntityType<SkeletonDog>> SKELETON_DOG =
            ENTITY_TYPES_REGISTER.register("skeleton_dog",
                    () -> EntityType.Builder.of(SkeletonDog::new, MobCategory.MONSTER)
                            .sized(0.6F, 0.85F)
                            .eyeHeight(0.68F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skeleton_dog"))));

    public static final DeferredHolder<EntityType<?>, EntityType<ZombieDog>> ZOMBIE_DOG =
            ENTITY_TYPES_REGISTER.register("zombie_dog",
                    () -> EntityType.Builder.of(ZombieDog::new, MobCategory.MONSTER)
                            .sized(0.6F, 0.85F)
                            .eyeHeight(0.68F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "zombie_dog"))));

    public static final DeferredHolder<EntityType<?>, EntityType<Barghest>> BARGHEST =
            ENTITY_TYPES_REGISTER.register("barghest",
                    () -> EntityType.Builder.of(Barghest::new, MobCategory.MONSTER)
                            .sized(1.2F, 1.7F)
                            .eyeHeight(1.36F)
                            .notInPeaceful()
                            .immuneTo(BlockTags.WITHER_SKELETON_IMMUNE_TO)
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "barghest"))));

    // cats
    public static final DeferredHolder<EntityType<?>, EntityType<SkeletonCat>> SKELETON_CAT =
            ENTITY_TYPES_REGISTER.register("skeleton_cat",
                    () -> EntityType.Builder.of(SkeletonCat::new, MobCategory.MONSTER)
                            .sized(0.6F, 0.7F)
                            .eyeHeight(0.35F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skeleton_cat"))));

    public static final DeferredHolder<EntityType<?>, EntityType<ZombieCat>> ZOMBIE_CAT =
            ENTITY_TYPES_REGISTER.register("zombie_cat",
                    () -> EntityType.Builder.of(ZombieCat::new, MobCategory.MONSTER)
                            .sized(0.6F, 0.7F)
                            .eyeHeight(0.35F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "zombie_cat"))));

    // horses
    public static final DeferredHolder<EntityType<?>, EntityType<SkeletonHorse>> HORSE_SKELETON =
            ENTITY_TYPES_REGISTER.register("horse_skeleton",
                    () -> EntityType.Builder.of(SkeletonHorse::new, MobCategory.MONSTER)
                            .passengerAttachments(1.31875F)
                            .sized(1.3964844F, 1.6F)
                            .eyeHeight(1.52F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "horse_skeleton"))));

    public static final DeferredHolder<EntityType<?>, EntityType<ZombieHorse>> HORSE_ZOMBIE =
            ENTITY_TYPES_REGISTER.register("horse_zombie",
                    () -> EntityType.Builder.of(ZombieHorse::new, MobCategory.MONSTER)
                            .passengerAttachments(1.31875F)
                            .sized(1.3964844F, 1.6F)
                            .eyeHeight(1.52F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "horse_zombie"))));

    // underwater mobs
    public static final DeferredHolder<EntityType<?>, EntityType<DrownedSailor>> DROWNED_SAILOR =
            ENTITY_TYPES_REGISTER.register("drowned_sailor",
                    () -> EntityType.Builder.of(DrownedSailor::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .eyeHeight(1.74F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "drowned_sailor"))));

    public static final DeferredHolder<EntityType<?>, EntityType<PhantomDiver>> PHANTOM_DIVER =
            ENTITY_TYPES_REGISTER.register("phantom_diver",
                    () -> EntityType.Builder.of(PhantomDiver::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .eyeHeight(1.74F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "phantom_diver"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SwampThing>> SWAMP_THING =
            ENTITY_TYPES_REGISTER.register("swamp_thing",
                    () -> EntityType.Builder.of(SwampThing::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .eyeHeight(1.74F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "swamp_thing"))));

    public static final DeferredHolder<EntityType<?>, EntityType<GiantFrog>> GIANT_FROG =
            ENTITY_TYPES_REGISTER.register("giant_frog",
                    () -> EntityType.Builder.of(GiantFrog::new, MobCategory.MONSTER)
                            .sized(2F, 2F)
                            .eyeHeight(2)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "giant_frog"))));

    // desert
    public static final DeferredHolder<EntityType<?>, EntityType<Mummy>> MUMMY =
            ENTITY_TYPES_REGISTER.register("mummy",
                    () -> EntityType.Builder.of(Mummy::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .eyeHeight(1.74F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "mummy"))));

    // snow
    public static final DeferredHolder<EntityType<?>, EntityType<Snowman>> SNOWMAN =
            ENTITY_TYPES_REGISTER.register("snowman",
                    () -> EntityType.Builder.of(Snowman::new, MobCategory.MONSTER)
                            .immuneTo(BlockTags.SNOW_GOLEM_IMMUNE_TO)
                            .sized(0.7F, 1.9F)
                            .eyeHeight(1.7F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "snowman"))));

    // giants
    public static final DeferredHolder<EntityType<?>, EntityType<HillGiant>> HILL_GIANT =
            ENTITY_TYPES_REGISTER.register("hill_giant",
                    () -> EntityType.Builder.of(HillGiant::new, MobCategory.MONSTER)
                            .sized(3.6F, 12)
                            .ridingOffset(-3.75F)
                            .eyeHeight(10.44F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "hill_giant"))));

    public static final DeferredHolder<EntityType<?>, EntityType<FrozenGiant>> FROZEN_GIANT =
            ENTITY_TYPES_REGISTER.register("frozen_giant",
                    () -> EntityType.Builder.of(FrozenGiant::new, MobCategory.MONSTER)
                            .immuneTo(BlockTags.SNOW_GOLEM_IMMUNE_TO)
                            .sized(3.6F, 12)
                            .ridingOffset(-3.75F)
                            .eyeHeight(10.44F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "frozen_giant"))));

    // fishes
    public static final DeferredHolder<EntityType<?>, EntityType<Minnow>> FISH_MINNOW =
            ENTITY_TYPES_REGISTER.register("fish_minnow",
                    () -> EntityType.Builder.of(Minnow::new, MobCategory.MONSTER)
                            .sized(0.5F, 0.3F)
                            .eyeHeight(0.195F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "fish_minnow"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SnowyWalleye>> FISH_SNOWY_WALLEYE =
            ENTITY_TYPES_REGISTER.register("fish_snowy_walleye",
                    () -> EntityType.Builder.of(SnowyWalleye::new, MobCategory.MONSTER)
                            .sized(0.5F, 0.3F)
                            .eyeHeight(0.195F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "fish_snowy_walleye"))));

    public static final DeferredHolder<EntityType<?>, EntityType<Piranha>> FISH_PIRANHA =
            ENTITY_TYPES_REGISTER.register("fish_piranha",
                    () -> EntityType.Builder.of(Piranha::new, MobCategory.MONSTER)
                            .sized(0.5F, 0.4F)
                            .eyeHeight(0.26F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "fish_piranha"))));

    public static final DeferredHolder<EntityType<?>, EntityType<Pike>> FISH_PIKE =
            ENTITY_TYPES_REGISTER.register("fish_pike",
                    () -> EntityType.Builder.of(Pike::new, MobCategory.MONSTER)
                            .sized(0.7F, 0.4F)
                            .eyeHeight(0.26F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "fish_pike"))));

    public static final DeferredHolder<EntityType<?>, EntityType<WhiteJellyfish>> JELLYFISH_WHITE =
            ENTITY_TYPES_REGISTER.register("jellyfish_white",
                    () -> EntityType.Builder.of(WhiteJellyfish::new, MobCategory.MONSTER)
                            .sized(2.5F, 4.3F)
                            .eyeHeight(3.5F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "jellyfish_white"))));

    public static final DeferredHolder<EntityType<?>, EntityType<BlueJellyfish>> JELLYFISH_BLUE =
            ENTITY_TYPES_REGISTER.register("jellyfish_blue",
                    () -> EntityType.Builder.of(BlueJellyfish::new, MobCategory.MONSTER)
                            .sized(1.1F, 1.9F)
                            .eyeHeight(1.5F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "jellyfish_blue"))));

    public static final DeferredHolder<EntityType<?>, EntityType<GreenJellyfish>> JELLYFISH_GREEN =
            ENTITY_TYPES_REGISTER.register("jellyfish_green",
                    () -> EntityType.Builder.of(GreenJellyfish::new, MobCategory.MONSTER)
                            .sized(0.5F, 1)
                            .eyeHeight(0.6F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "jellyfish_green"))));

    public static final DeferredHolder<EntityType<?>, EntityType<YellowJellyfish>> JELLYFISH_YELLOW =
            ENTITY_TYPES_REGISTER.register("jellyfish_yellow",
                    () -> EntityType.Builder.of(YellowJellyfish::new, MobCategory.MONSTER)
                            .sized(0.8F, 1.4F)
                            .eyeHeight(0.9F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "jellyfish_yellow"))));

    public static final DeferredHolder<EntityType<?>, EntityType<RedJellyfish>> JELLYFISH_RED =
            ENTITY_TYPES_REGISTER.register("jellyfish_red",
                    () -> EntityType.Builder.of(RedJellyfish::new, MobCategory.MONSTER)
                            .sized(0.8F, 1)//TODO
                            .eyeHeight(0.8F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "jellyfish_red"))));

    public static final DeferredHolder<EntityType<?>, EntityType<PinkJellyfish>> JELLYFISH_PINK =
            ENTITY_TYPES_REGISTER.register("jellyfish_pink",
                    () -> EntityType.Builder.of(PinkJellyfish::new, MobCategory.MONSTER)
                            .sized(0.8F, 1.1F)
                            .eyeHeight(0.8F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "jellyfish_pink"))));

    public static final DeferredHolder<EntityType<?>, EntityType<PurpleJellyfish>> JELLYFISH_PURPLE =
            ENTITY_TYPES_REGISTER.register("jellyfish_purple",
                    () -> EntityType.Builder.of(PurpleJellyfish::new, MobCategory.MONSTER)
                            .sized(1, 2.3F)
                            .eyeHeight(1.5F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "jellyfish_purple"))));

    // other
    public static final DeferredHolder<EntityType<?>, EntityType<PossessedArmor>> POSSESSED_ARMOR =
            ENTITY_TYPES_REGISTER.register("possessed_armor",
                    () -> EntityType.Builder.of(PossessedArmor::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.95F)
                            .eyeHeight(1.80F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "possessed_armor"))));

    public static final DeferredHolder<EntityType<?>, EntityType<Mimic>> MIMIC =
            ENTITY_TYPES_REGISTER.register("mimic",
                    () -> EntityType.Builder.of(Mimic::new, MobCategory.MONSTER)
                            .sized(0.8F, 0.8F)
                            .eyeHeight(0.7F)
                            .notInPeaceful()
                            .fireImmune()
                            .clientTrackingRange(8)
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "mimic"))));

    public static final DeferredHolder<EntityType<?>, EntityType<WLSkeleton>> SKELETON =
            ENTITY_TYPES_REGISTER.register("skeleton",
                    () -> EntityType.Builder.of(WLSkeleton::new, MobCategory.MONSTER)
                            .sized(0.6F, 1.99F)
                            .eyeHeight(1.74F)
                            .notInPeaceful()
                            .ridingOffset(-0.7F)
                            .clientTrackingRange(8)
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "skeleton"))));

    public static final DeferredHolder<EntityType<?>, EntityType<WLIllusioner>> ILLUSIONER =
            ENTITY_TYPES_REGISTER.register("illusioner",
                    () -> EntityType.Builder.of(WLIllusioner::new, MobCategory.MONSTER)
                            .passengerAttachments(2.0F)
                            .sized(0.6F, 1.95F)
                            .clientTrackingRange(8)
                            .ridingOffset(-0.6F)
                            .eyeHeight(1.80F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "illusioner"))));

    public static final DeferredHolder<EntityType<?>, EntityType<KillerBunny>> KILLER_BUNNY =
            ENTITY_TYPES_REGISTER.register("killer_bunny",
                    () -> EntityType.Builder.of(KillerBunny::new, MobCategory.MONSTER)
                            .sized(0.4F, 0.5F)
                            .notInPeaceful()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "killer_bunny"))));

    // projectiles
    public static final DeferredHolder<EntityType<?>, EntityType<FrozenSnowball>> FROZEN_SNOWBALL =
            ENTITY_TYPES_REGISTER.register("frozen_snowball",
                    () -> EntityType.Builder.of(
                            (EntityType<FrozenSnowball> entityType, Level level) -> new FrozenSnowball(entityType, level),
                                    MobCategory.MISC)
                            .sized(0.25F, 0.25F)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .noLootTable()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "frozen_snowball"))));

    public static final DeferredHolder<EntityType<?>, EntityType<BlizzardWindCharge>> WIND_CHARGE_BLIZZARD =
            ENTITY_TYPES_REGISTER.register("wind_charge_blizzard",
                    () -> EntityType.Builder.of(
                            (EntityType<BlizzardWindCharge> entityType, Level level) ->
                                    new BlizzardWindCharge(entityType, level),
                                    MobCategory.MISC)
                            .sized(0.3125F, 0.3125F)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .eyeHeight(0.0F)
                            .noLootTable()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "wind_charge_blizzard"))));

    public static final DeferredHolder<EntityType<?>, EntityType<SandDevilWindCharge>> WIND_CHARGE_SAND_DEVIL =
            ENTITY_TYPES_REGISTER.register("wind_charge_sand_devil",
                    () -> EntityType.Builder.of(
                            (EntityType<SandDevilWindCharge> entityType, Level level) ->
                                    new SandDevilWindCharge(entityType, level),
                                    MobCategory.MISC)
                            .sized(0.3125F, 0.3125F)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .eyeHeight(0.0F)
                            .noLootTable()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "wind_charge_sand_devil"))));

    public static final DeferredHolder<EntityType<?>, EntityType<DirgeGaleWindCharge>> WIND_CHARGE_DIRGE_GALE =
            ENTITY_TYPES_REGISTER.register("wind_charge_dirge_gale",
                    () -> EntityType.Builder.of(
                            (EntityType<DirgeGaleWindCharge> entityType, Level level) ->
                                    new DirgeGaleWindCharge(entityType, level),
                                    MobCategory.MISC)
                            .sized(0.3125F, 0.3125F)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .eyeHeight(0.0F)
                            .noLootTable()
                            .fireImmune()
                            .build(ResourceKey.create(
                                    Registries.ENTITY_TYPE,
                                    fromNamespaceAndPath(ModInfo.ID, "wind_charge_dirge_gale"))));

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES_REGISTER.register(eventBus);
    }

}
