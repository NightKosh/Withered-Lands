package nightkosh.withered_lands.event;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.entity.*;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import nightkosh.withered_lands.core.ModInfo;
import nightkosh.withered_lands.core.WLConfigs;
import nightkosh.withered_lands.core.WLEntities;
import nightkosh.withered_lands.renderer.MimicRenderer;
import nightkosh.withered_lands.renderer.PossessedArmorRenderer;
import nightkosh.withered_lands.renderer.WLSkeletonRenderer;
import nightkosh.withered_lands.renderer.bat.*;
import nightkosh.withered_lands.renderer.breeze.BlizzardRenderer;
import nightkosh.withered_lands.renderer.breeze.DirgeGaleRenderer;
import nightkosh.withered_lands.renderer.breeze.SandDevilRenderer;
import nightkosh.withered_lands.renderer.breeze.ThunderstormRenderer;
import nightkosh.withered_lands.renderer.cat.SkeletonCatRenderer;
import nightkosh.withered_lands.renderer.cat.ZombieCatRenderer;
import nightkosh.withered_lands.renderer.crawler.*;
import nightkosh.withered_lands.renderer.creeper.CaveCreeperRenderer;
import nightkosh.withered_lands.renderer.creeper.DeepslateCreeperRenderer;
import nightkosh.withered_lands.renderer.creeper.DesertCreeperRenderer;
import nightkosh.withered_lands.renderer.creeper.SnowyCreeperRenderer;
import nightkosh.withered_lands.renderer.desert.MummyRenderer;
import nightkosh.withered_lands.renderer.ghost.HollowStalkerRenderer;
import nightkosh.withered_lands.renderer.ghost.LostSoulRenderer;
import nightkosh.withered_lands.renderer.giant.FrozenGiantRenderer;
import nightkosh.withered_lands.renderer.giant.HillGiantRenderer;
import nightkosh.withered_lands.renderer.horse.SkeletonHorseRenderer;
import nightkosh.withered_lands.renderer.horse.ZombieHorseRenderer;
import nightkosh.withered_lands.renderer.model.*;
import nightkosh.withered_lands.renderer.model.jellyfish.*;
import nightkosh.withered_lands.renderer.slime.*;
import nightkosh.withered_lands.renderer.snow.SnowmanRenderer;
import nightkosh.withered_lands.renderer.water.DrownedSailorRenderer;
import nightkosh.withered_lands.renderer.swamp.GiantFrogRenderer;
import nightkosh.withered_lands.renderer.water.PhantomDiverRenderer;
import nightkosh.withered_lands.renderer.swamp.SwampThingRenderer;
import nightkosh.withered_lands.renderer.water.fish.MinnowRenderer;
import nightkosh.withered_lands.renderer.water.fish.PikeRenderer;
import nightkosh.withered_lands.renderer.water.fish.SnowyWalleyeRenderer;
import nightkosh.withered_lands.renderer.water.fish.PiranhaRenderer;
import nightkosh.withered_lands.renderer.water.jellyfish.*;
import nightkosh.withered_lands.renderer.wolf.BarghestRenderer;
import nightkosh.withered_lands.renderer.wolf.SkeletonDogRenderer;
import nightkosh.withered_lands.renderer.wolf.ZombieDogRenderer;

import static nightkosh.withered_lands.WitheredLandsMod.LOGGER;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
@EventBusSubscriber(modid = ModInfo.ID, value = Dist.CLIENT)
public class WLEventsClient {

    @SubscribeEvent
    public static void onRegisterRenderers(RegisterEvent event) {
        event.register(ClientRegistries.ENTITY_RENDERER, helper -> {
            // slimes
            registerEntityRenderer(helper, WLEntities.SLIME_VERDANT, SlimeVerdantRenderer::new);
            registerEntityRenderer(helper, WLEntities.SLIME_SANDY, SlimeSandyRenderer::new);
            registerEntityRenderer(helper, WLEntities.SLIME_FROZEN, SlimeFrozenRenderer::new);
            registerEntityRenderer(helper, WLEntities.SLIME_MUD, SlimeMudRenderer::new);
            registerEntityRenderer(helper, WLEntities.SLIME_JUNGLE, SlimeJungleRenderer::new);
            registerEntityRenderer(helper, WLEntities.SLIME_CAVE, SlimeCaveRenderer::new);
            registerEntityRenderer(helper, WLEntities.SLIME_ABYSSAL, SlimeAbyssalRenderer::new);
            registerEntityRenderer(helper, WLEntities.SLIME_TOXIC_SLUDGE, SlimeToxicSludgeRenderer::new);
            registerEntityRenderer(helper, WLEntities.SLIME_MOLTEN, SlimeMoltenRenderer::new);
            // bats
            registerEntityRenderer(helper, WLEntities.BAT_CAVE, BatCaveRenderer::new);
            registerEntityRenderer(helper, WLEntities.BAT_VAMPIRE, BatVampireRenderer::new);
            registerEntityRenderer(helper, WLEntities.BAT_ICE, BatIceRenderer::new);
            registerEntityRenderer(helper, WLEntities.BAT_FLYING_FOX, BatFlyingFoxRenderer::new);
            registerEntityRenderer(helper, WLEntities.BAT_BLAZING, BatBlazingRenderer::new);
            registerEntityRenderer(helper, WLEntities.BAT_WITHERED, BatWitheredRenderer::new);
            registerEntityRenderer(helper, WLEntities.BAT_VOLATILE, BatVolatileRenderer::new);
            registerEntityRenderer(helper, WLEntities.BAT_CHORUS, BatChorusRenderer::new);
            // crawlers
            registerEntityRenderer(helper, WLEntities.SKULL_CRAWLER_SKELETON, SkullCrawlerSkeletonRenderer::new);
            registerEntityRenderer(helper, WLEntities.SKULL_CRAWLER_STRAY, SkullCrawlerStrayRenderer::new);
            registerEntityRenderer(helper, WLEntities.SKULL_CRAWLER_BOGGED, SkullCrawlerBoggedRenderer::new);
            registerEntityRenderer(helper, WLEntities.SKULL_CRAWLER_PARCHED, SkullCrawlerParchedRenderer::new);
            registerEntityRenderer(helper, WLEntities.SKULL_CRAWLER_WITHER, SkullCrawlerWitherRenderer::new);
            registerEntityRenderer(helper, WLEntities.SKULL_CRAWLER_ZOMBIE, SkullCrawlerZombieRenderer::new);
            registerEntityRenderer(helper, WLEntities.SKULL_CRAWLER_HUSK, SkullCrawlerHuskRenderer::new);
            registerEntityRenderer(helper, WLEntities.SKULL_CRAWLER_FROSTBITE, SkullCrawlerFrostbiteRenderer::new);
            registerEntityRenderer(helper, WLEntities.SKULL_CRAWLER_DROWNED, SkullCrawlerDrownedRenderer::new);
            registerEntityRenderer(helper, WLEntities.SKULL_CRAWLER_PIGLIN, SkullCrawlerPiglinRenderer::new);
            // breeze
            registerEntityRenderer(helper, WLEntities.BREEZE_THUNDERSTORM, ThunderstormRenderer::new);
            registerEntityRenderer(helper, WLEntities.BREEZE_BLIZZARD, BlizzardRenderer::new);
            registerEntityRenderer(helper, WLEntities.BREEZE_SAND_DEVIL, SandDevilRenderer::new);
            registerEntityRenderer(helper, WLEntities.BREEZE_DIRGE_GALE, DirgeGaleRenderer::new);
            // ghosts
            registerEntityRenderer(helper, WLEntities.GHOST_HOLLOW_STALKER, HollowStalkerRenderer::new);
            registerEntityRenderer(helper, WLEntities.GHOST_LOST_SOUL, LostSoulRenderer::new);
            // spiders
            registerEntityRenderer(helper, WLEntities.SPIDER_CAVE, CaveSpiderRenderer::new);
            // creepers
            registerEntityRenderer(helper, WLEntities.CREEPER_DESERT, DesertCreeperRenderer::new);
            registerEntityRenderer(helper, WLEntities.CREEPER_SNOWY, SnowyCreeperRenderer::new);
            registerEntityRenderer(helper, WLEntities.CREEPER_CAVE, CaveCreeperRenderer::new);
            registerEntityRenderer(helper, WLEntities.CREEPER_DEEPSLATE, DeepslateCreeperRenderer::new);
            // wolves
            registerEntityRenderer(helper, WLEntities.SKELETON_DOG, SkeletonDogRenderer::new);
            registerEntityRenderer(helper, WLEntities.ZOMBIE_DOG, ZombieDogRenderer::new);
            registerEntityRenderer(helper, WLEntities.BARGHEST, BarghestRenderer::new);
            // cats
            registerEntityRenderer(helper, WLEntities.SKELETON_CAT, SkeletonCatRenderer::new);
            registerEntityRenderer(helper, WLEntities.ZOMBIE_CAT, ZombieCatRenderer::new);
            // horses
            registerEntityRenderer(helper, WLEntities.HORSE_SKELETON, SkeletonHorseRenderer::new);
            registerEntityRenderer(helper, WLEntities.HORSE_ZOMBIE, ZombieHorseRenderer::new);
            // underwater mobs
            registerEntityRenderer(helper, WLEntities.DROWNED_SAILOR, DrownedSailorRenderer::new);
            registerEntityRenderer(helper, WLEntities.PHANTOM_DIVER, PhantomDiverRenderer::new);
            registerEntityRenderer(helper, WLEntities.SWAMP_THING, SwampThingRenderer::new);
            registerEntityRenderer(helper, WLEntities.GIANT_FROG, GiantFrogRenderer::new);
            // fishes
            registerEntityRenderer(helper, WLEntities.FISH_MINNOW, MinnowRenderer::new);
            registerEntityRenderer(helper, WLEntities.FISH_SNOWY_WALLEYE, SnowyWalleyeRenderer::new);
            registerEntityRenderer(helper, WLEntities.FISH_PIRANHA, PiranhaRenderer::new);
            registerEntityRenderer(helper, WLEntities.FISH_PIKE, PikeRenderer::new);
            registerEntityRenderer(helper, WLEntities.JELLYFISH_WHITE, WhiteJellyfishRenderer::new);
            registerEntityRenderer(helper, WLEntities.JELLYFISH_BLUE, BlueJellyfishRenderer::new);
            registerEntityRenderer(helper, WLEntities.JELLYFISH_GREEN, GreenJellyfishRenderer::new);
            registerEntityRenderer(helper, WLEntities.JELLYFISH_YELLOW, YellowJellyfishRenderer::new);
            registerEntityRenderer(helper, WLEntities.JELLYFISH_RED, RedJellyfishRenderer::new);
            registerEntityRenderer(helper, WLEntities.JELLYFISH_PINK, PinkJellyfishRenderer::new);
            registerEntityRenderer(helper, WLEntities.JELLYFISH_PURPLE, PurpleJellyfishRenderer::new);
            // desert
            registerEntityRenderer(helper, WLEntities.MUMMY, MummyRenderer::new);
            // snow
            registerEntityRenderer(helper, WLEntities.SNOWMAN, SnowmanRenderer::new);
            // giant
            registerEntityRenderer(helper, WLEntities.HILL_GIANT, HillGiantRenderer::new);
            registerEntityRenderer(helper, WLEntities.FROZEN_GIANT, FrozenGiantRenderer::new);
            // other
            registerEntityRenderer(helper, WLEntities.POSSESSED_ARMOR, PossessedArmorRenderer::new);
            registerEntityRenderer(helper, WLEntities.MIMIC, MimicRenderer::new);
            registerEntityRenderer(helper, WLEntities.SKELETON, WLSkeletonRenderer::new);
            registerEntityRenderer(helper, WLEntities.ILLUSIONER, IllusionerRenderer::new);
            registerEntityRenderer(helper, WLEntities.KILLER_BUNNY, RabbitRenderer::new);

            // projectiles
            registerEntityRenderer(helper, WLEntities.FROZEN_SNOWBALL, ThrownItemRenderer::new);
            registerEntityRenderer(helper, WLEntities.WIND_CHARGE_BLIZZARD, ThrownItemRenderer::new);
            registerEntityRenderer(helper, WLEntities.WIND_CHARGE_SAND_DEVIL, ThrownItemRenderer::new);
            registerEntityRenderer(helper, WLEntities.WIND_CHARGE_DIRGE_GALE, ThrownItemRenderer::new);
        });
    }

    private static <T extends Entity> void registerEntityRenderer(
            RegisterEvent.RegisterHelper<EntityRendererProvider<?>> helper,
            DeferredHolder<EntityType<?>, ? extends EntityType<? extends T>> entityType, EntityRendererProvider<T> renderer) {
        helper.register(entityType.getId(), renderer);
    }

    @SubscribeEvent
    public static void onRegisterLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        if (WLConfigs.DEBUG_MODE.get()) {
            LOGGER.info("EntityRenderersEvent.RegisterLayerDefinitions event triggered");
        }
        event.registerLayerDefinition(PhantomDiverModel.LAYER, PhantomDiverModel::createBodyLayer);
        event.registerLayerDefinition(WLSkeletonModel.LAYER, WLSkeletonModel::createBodyLayer);
        event.registerLayerDefinition(DirgeGaleModel.LAYER, DirgeGaleModel::createBodyLayer);
        event.registerLayerDefinition(HollowStalkerModel.LAYER, HollowStalkerModel::createBodyLayer);
        event.registerLayerDefinition(LostSoulModel.LAYER, LostSoulModel::createBodyLayer);
        event.registerLayerDefinition(SkullCrawlerModel.LAYER, SkullCrawlerModel::createBodyLayer);
        event.registerLayerDefinition(MimicModel.LAYER, MimicModel::createBodyLayer);
        event.registerLayerDefinition(JellyfishWhiteModel.LAYER, JellyfishWhiteModel::createBodyLayer);
        event.registerLayerDefinition(JellyfishBlueModel.LAYER, JellyfishBlueModel::createBodyLayer);
        event.registerLayerDefinition(JellyfishGreenModel.LAYER, JellyfishGreenModel::createBodyLayer);
        event.registerLayerDefinition(JellyfishYellowModel.LAYER, JellyfishYellowModel::createBodyLayer);
        event.registerLayerDefinition(JellyfishRedModel.LAYER, JellyfishRedModel::createBodyLayer);
        event.registerLayerDefinition(JellyfishPinkModel.LAYER, JellyfishPinkModel::createBodyLayer);
        event.registerLayerDefinition(JellyfishPurpleModel.LAYER, JellyfishPurpleModel::createBodyLayer);
    }

}
