package nightkosh.withered_lands.core;

import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import nightkosh.withered_lands.item.MossLayerBlockItem;
import nightkosh.withered_lands.item.MudLayerBlockItem;
import nightkosh.withered_lands.item.SandLayerBlockItem;
import nightkosh.withered_lands.item.SlimeCrown;

import static net.minecraft.resources.Identifier.fromNamespaceAndPath;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
public class WLItems {

    public static final DeferredRegister<Item> ITEMS_REGISTER =
            DeferredRegister.create(Registries.ITEM, ModInfo.ID);

    // slimes
    public static final DeferredHolder<Item, Item> SLIME_VERDANT_EGG =
            registerEgg(WLEntities.SLIME_VERDANT, "slime_verdant_spawn_egg");

    public static final DeferredHolder<Item, Item> SLIME_SANDY_EGG =
            registerEgg(WLEntities.SLIME_SANDY, "slime_sandy_spawn_egg");

    public static final DeferredHolder<Item, Item> SLIME_FROZEN_EGG =
            registerEgg(WLEntities.SLIME_FROZEN, "slime_frozen_spawn_egg");

    public static final DeferredHolder<Item, Item> SLIME_MUD_EGG =
            registerEgg(WLEntities.SLIME_MUD, "slime_mud_spawn_egg");

    public static final DeferredHolder<Item, Item> SLIME_JUNGLE_EGG =
            registerEgg(WLEntities.SLIME_JUNGLE, "slime_jungle_spawn_egg");

    public static final DeferredHolder<Item, Item> SLIME_CAVE_EGG =
            registerEgg(WLEntities.SLIME_CAVE, "slime_cave_spawn_egg");

    public static final DeferredHolder<Item, Item> SLIME_ABYSSAL_EGG =
            registerEgg(WLEntities.SLIME_ABYSSAL, "slime_abyssal_spawn_egg");

    public static final DeferredHolder<Item, Item> SLIME_TOXIC_SLUDGE_EGG =
            registerEgg(WLEntities.SLIME_TOXIC_SLUDGE, "slime_toxic_sludge_spawn_egg");

    public static final DeferredHolder<Item, Item> SLIME_MOLTEN_EGG =
            registerEgg(WLEntities.SLIME_MOLTEN, "slime_molten_spawn_egg");

    // bats
    public static final DeferredHolder<Item, Item> BAT_CAVE_EGG =
            registerEgg(WLEntities.BAT_CAVE, "bat_cave_spawn_egg");

    public static final DeferredHolder<Item, Item> BAT_VAMPIRE_EGG =
            registerEgg(WLEntities.BAT_VAMPIRE, "bat_vampire_spawn_egg");

    public static final DeferredHolder<Item, Item> BAT_ICE_EGG =
            registerEgg(WLEntities.BAT_ICE, "bat_ice_spawn_egg");

    public static final DeferredHolder<Item, Item> BAT_FLYING_FOX_EGG =
            registerEgg(WLEntities.BAT_FLYING_FOX, "bat_flying_fox_spawn_egg");

    public static final DeferredHolder<Item, Item> BAT_BLAZING_EGG =
            registerEgg(WLEntities.BAT_BLAZING, "bat_blazing_spawn_egg");

    public static final DeferredHolder<Item, Item> BAT_WITHERED_EGG =
            registerEgg(WLEntities.BAT_WITHERED, "bat_withered_spawn_egg");

    public static final DeferredHolder<Item, Item> BAT_VOLATILE_EGG =
            registerEgg(WLEntities.BAT_VOLATILE, "bat_volatile_spawn_egg");

    public static final DeferredHolder<Item, Item> BAT_CHORUS_EGG =
            registerEgg(WLEntities.BAT_CHORUS, "bat_chorus_spawn_egg");

    // crawlers
    public static final DeferredHolder<Item, Item> SKULL_CRAWLER_SKELETON_EGG =
            registerEgg(WLEntities.SKULL_CRAWLER_SKELETON, "skull_crawler_skeleton_spawn_egg");

    public static final DeferredHolder<Item, Item> SKULL_CRAWLER_STRAY_EGG =
            registerEgg(WLEntities.SKULL_CRAWLER_STRAY, "skull_crawler_stray_spawn_egg");

    public static final DeferredHolder<Item, Item> SKULL_CRAWLER_BOGGED_EGG =
            registerEgg(WLEntities.SKULL_CRAWLER_BOGGED, "skull_crawler_bogged_spawn_egg");

    public static final DeferredHolder<Item, Item> SKULL_CRAWLER_PARCHED_EGG =
            registerEgg(WLEntities.SKULL_CRAWLER_PARCHED, "skull_crawler_parched_spawn_egg");

    public static final DeferredHolder<Item, Item> SKULL_CRAWLER_WITHER_EGG =
            registerEgg(WLEntities.SKULL_CRAWLER_WITHER, "skull_crawler_wither_spawn_egg");

    public static final DeferredHolder<Item, Item> SKULL_CRAWLER_ZOMBIE_EGG =
            registerEgg(WLEntities.SKULL_CRAWLER_ZOMBIE, "skull_crawler_zombie_spawn_egg");

    public static final DeferredHolder<Item, Item> SKULL_CRAWLER_HUSK_EGG =
            registerEgg(WLEntities.SKULL_CRAWLER_HUSK, "skull_crawler_husk_spawn_egg");

    public static final DeferredHolder<Item, Item> SKULL_CRAWLER_FROSTBITE_EGG =
            registerEgg(WLEntities.SKULL_CRAWLER_FROSTBITE, "skull_crawler_frostbite_spawn_egg");

    public static final DeferredHolder<Item, Item> SKULL_CRAWLER_DROWNED_EGG =
            registerEgg(WLEntities.SKULL_CRAWLER_DROWNED, "skull_crawler_drowned_spawn_egg");

    public static final DeferredHolder<Item, Item> SKULL_CRAWLER_PIGLIN_EGG =
            registerEgg(WLEntities.SKULL_CRAWLER_PIGLIN, "skull_crawler_piglin_spawn_egg");

    // breeze
    public static final DeferredHolder<Item, Item> BREEZE_THUNDERSTORM_EGG =
            registerEgg(WLEntities.BREEZE_THUNDERSTORM, "breeze_thunderstorm_spawn_egg");

    public static final DeferredHolder<Item, Item> BREEZE_BLIZZARD_EGG =
            registerEgg(WLEntities.BREEZE_BLIZZARD, "breeze_blizzard_spawn_egg");

    public static final DeferredHolder<Item, Item> BREEZE_SAND_DEVIL_EGG =
            registerEgg(WLEntities.BREEZE_SAND_DEVIL, "breeze_sand_devil_spawn_egg");

    public static final DeferredHolder<Item, Item> BREEZE_DIRGE_GALE_EGG =
            registerEgg(WLEntities.BREEZE_DIRGE_GALE, "breeze_dirge_gale_spawn_egg");

    // ghosts
    public static final DeferredHolder<Item, Item> GHOST_HOLLOW_STALKER_EGG =
            registerEgg(WLEntities.GHOST_HOLLOW_STALKER, "ghost_hollow_stalker_spawn_egg");

    public static final DeferredHolder<Item, Item> GHOST_LOST_SOUL_EGG =
            registerEgg(WLEntities.GHOST_LOST_SOUL, "ghost_lost_soul_spawn_egg");

    // creepers
    public static final DeferredHolder<Item, Item> CREEPER_DESERT_EGG =
            registerEgg(WLEntities.CREEPER_DESERT, "creeper_desert_spawn_egg");

    public static final DeferredHolder<Item, Item> CREEPER_SNOWY_EGG =
            registerEgg(WLEntities.CREEPER_SNOWY, "creeper_snowy_spawn_egg");

    public static final DeferredHolder<Item, Item> CREEPER_CAVE_EGG =
            registerEgg(WLEntities.CREEPER_CAVE, "creeper_cave_spawn_egg");

    public static final DeferredHolder<Item, Item> CREEPER_DEEPSLATE_EGG =
            registerEgg(WLEntities.CREEPER_DEEPSLATE, "creeper_deepslate_spawn_egg");

    // wolves
    public static final DeferredHolder<Item, Item> SKELETON_DOG_EGG =
            registerEgg(WLEntities.SKELETON_DOG, "skeleton_dog_spawn_egg");

    public static final DeferredHolder<Item, Item> ZOMBIE_DOG_EGG =
            registerEgg(WLEntities.ZOMBIE_DOG, "zombie_dog_spawn_egg");

    public static final DeferredHolder<Item, Item> BARGHEST_EGG =
            registerEgg(WLEntities.BARGHEST, "barghest_spawn_egg");

    // cats
    public static final DeferredHolder<Item, Item> SKELETON_CAT_EGG =
            registerEgg(WLEntities.SKELETON_CAT, "skeleton_cat_spawn_egg");

    public static final DeferredHolder<Item, Item> ZOMBIE_CAT_EGG =
            registerEgg(WLEntities.ZOMBIE_CAT, "zombie_cat_spawn_egg");

    // horses
    public static final DeferredHolder<Item, Item> HORSE_SKELETON_EGG =
            registerEgg(WLEntities.HORSE_SKELETON, "horse_skeleton_spawn_egg");

    public static final DeferredHolder<Item, Item> HORSE_ZOMBIE_EGG =
            registerEgg(WLEntities.HORSE_ZOMBIE, "horse_zombie_spawn_egg");

    // underwater mobs
    public static final DeferredHolder<Item, Item> DROWNED_SAILOR_EGG =
            registerEgg(WLEntities.DROWNED_SAILOR, "drowned_sailor_spawn_egg");

    public static final DeferredHolder<Item, Item> PHANTOM_DIVER_EGG =
            registerEgg(WLEntities.PHANTOM_DIVER, "phantom_diver_spawn_egg");

    // swamp
    public static final DeferredHolder<Item, Item> SWAMP_THING_EGG =
            registerEgg(WLEntities.SWAMP_THING, "swamp_thing_spawn_egg");

    public static final DeferredHolder<Item, Item> GIANT_FROG_EGG =
            registerEgg(WLEntities.GIANT_FROG, "giant_frog_spawn_egg");

    // fishes
    public static final DeferredHolder<Item, Item> FISH_MINNOW_EGG =
            registerEgg(WLEntities.FISH_MINNOW, "fish_minnow_spawn_egg");

    public static final DeferredHolder<Item, Item> FISH_SNOWY_WALLEYE_EGG =
            registerEgg(WLEntities.FISH_SNOWY_WALLEYE, "fish_snowy_walleye_spawn_egg");

    public static final DeferredHolder<Item, Item> FISH_PIRANHA_EGG =
            registerEgg(WLEntities.FISH_PIRANHA, "fish_piranha_spawn_egg");

    public static final DeferredHolder<Item, Item> FISH_PIKE_EGG =
            registerEgg(WLEntities.FISH_PIKE, "fish_pike_spawn_egg");

    public static final DeferredHolder<Item, Item> JELLYFISH_WHITE_EGG =
            registerEgg(WLEntities.JELLYFISH_WHITE, "jellyfish_white_spawn_egg");

    public static final DeferredHolder<Item, Item> JELLYFISH_BLUE_EGG =
            registerEgg(WLEntities.JELLYFISH_BLUE, "jellyfish_blue_spawn_egg");

    public static final DeferredHolder<Item, Item> JELLYFISH_GREEN_EGG =
            registerEgg(WLEntities.JELLYFISH_GREEN, "jellyfish_green_spawn_egg");

    public static final DeferredHolder<Item, Item> JELLYFISH_YELLOW_EGG =
            registerEgg(WLEntities.JELLYFISH_YELLOW, "jellyfish_yellow_spawn_egg");

    public static final DeferredHolder<Item, Item> JELLYFISH_RED_EGG =
            registerEgg(WLEntities.JELLYFISH_RED, "jellyfish_red_spawn_egg");

    public static final DeferredHolder<Item, Item> JELLYFISH_PINK_EGG =
            registerEgg(WLEntities.JELLYFISH_PINK, "jellyfish_pink_spawn_egg");

    public static final DeferredHolder<Item, Item> JELLYFISH_PURPLE_EGG =
            registerEgg(WLEntities.JELLYFISH_PURPLE, "jellyfish_purple_spawn_egg");

    // desert
    public static final DeferredHolder<Item, Item> MUMMY_EGG =
            registerEgg(WLEntities.MUMMY, "mummy_spawn_egg");

    // snow
    public static final DeferredHolder<Item, Item> SNOWMAN_EGG =
            registerEgg(WLEntities.SNOWMAN, "snowman_spawn_egg");

    // giants
    public static final DeferredHolder<Item, Item> HILL_GIANT_EGG =
            registerEgg(WLEntities.HILL_GIANT, "hill_giant_spawn_egg");

    public static final DeferredHolder<Item, Item> FROZEN_GIANT_EGG =
            registerEgg(WLEntities.FROZEN_GIANT, "frozen_giant_spawn_egg");

    // other
    public static final DeferredHolder<Item, Item> POSSESSED_ARMOR_EGG =
            registerEgg(WLEntities.POSSESSED_ARMOR, "possessed_armor_spawn_egg");

    public static final DeferredHolder<Item, Item> MIMIC_EGG =
            registerEgg(WLEntities.MIMIC, "mimic_spawn_egg");

    public static final DeferredHolder<Item, Item> SKELETON_EGG =
            registerEgg(WLEntities.SKELETON, "skeleton_spawn_egg");

    public static final DeferredHolder<Item, Item> ILLUSIONER_EGG =
            registerEgg(WLEntities.ILLUSIONER, "illusioner_spawn_egg");

    public static final DeferredHolder<Item, Item> KILLER_BUNNY_EGG =
            registerEgg(WLEntities.KILLER_BUNNY, "killer_bunny_spawn_egg");

    // items
    public static final DeferredHolder<Item, Item> SLIME_GEL = ITEMS_REGISTER.register(
            "slime_gel",
            () -> new Item(new Item.Properties()
                    .cookingFuel(ContextIntProviders.COOKING_TIME_DRY_PLANTS)
                    .stacksTo(64)
                    .food(new FoodProperties.Builder()
                            .nutrition(1)
                            .saturationModifier(0.2F)
                            .build())
                    .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, "slime_gel")))));

    public static final DeferredHolder<Item, Item> SLIME_GEL_CHUNK = ITEMS_REGISTER.register(
            "slime_gel_chunk",
            () -> new BlockItem(WLBlocks.SLIME_GEL_CHUNK.get(), new Item.Properties()
                    .cookingFuel(ContextIntProviders.COOKING_TIME_COAL)
                    .stacksTo(64)
                    .setId(blockIdToItemId(WLBlocks.SLIME_GEL_CHUNK_RK))));

    public static final DeferredHolder<Item, Item> SLIME_SOUP = ITEMS_REGISTER.register(
            "slime_soup",
            () -> new Item(new Item.Properties()
                    .stacksTo(1)
                    .food(new FoodProperties.Builder()
                            .nutrition(6)
                            .saturationModifier(0.4F)
                            .build())
                    .usingConvertsTo(Items.BOWL)
                    .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, "slime_soup")))));

    public static final DeferredHolder<Item, Item> SLIME_CROWN = ITEMS_REGISTER.register(
            "slime_crown",
            () -> new SlimeCrown(new Item.Properties()
                    .stacksTo(64)
                    .rarity(Rarity.RARE)
                    .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, "slime_crown")))));

    public static final DeferredHolder<Item, Item> BAT_WING = ITEMS_REGISTER.register(
            "bat_wing",
            () -> new Item(new Item.Properties()
                    .stacksTo(64)
                    .food(new FoodProperties.Builder()
                            .nutrition(1)
                            .saturationModifier(0.2F)
                            .build())
                    .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, "bat_wing")))));

    public static final DeferredHolder<Item, Item> ETHEREAL_DUST = ITEMS_REGISTER.register(
            "ethereal_dust",
            () -> new Item(new Item.Properties()
                    .stacksTo(64)
                    .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, "ethereal_dust")))));

    public static final DeferredHolder<Item, Item> ETHEREAL_ICE_CREAM = ITEMS_REGISTER.register(
            "ethereal_ice_cream",
            () -> new Item(new Item.Properties()
                    .stacksTo(64)
                    .food(new FoodProperties.Builder()
                            .nutrition(7)
                            .saturationModifier(0.4F)
                            .build())
                    .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, "ethereal_ice_cream")))));

    // skulls
    public static final DeferredHolder<Item, Item> SKULL_HUSK = ITEMS_REGISTER.register(
            "skull_husk",
            () -> new BlockItem(
                    WLBlocks.SKULL_HUSK.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .equippable(EquipmentSlot.HEAD)
                            .setId(blockIdToItemId(WLBlocks.SKULL_HUSK_RK))));

    public static final DeferredHolder<Item, Item> SKULL_FROSTBITE = ITEMS_REGISTER.register(
            "skull_frostbite",
            () -> new BlockItem(
                    WLBlocks.SKULL_FROSTBITE.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .equippable(EquipmentSlot.HEAD)
                            .setId(blockIdToItemId(WLBlocks.SKULL_FROSTBITE_RK))));

    public static final DeferredHolder<Item, Item> SKULL_DROWNED = ITEMS_REGISTER.register(
            "skull_drowned",
            () -> new BlockItem(
                    WLBlocks.SKULL_DROWNED.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .equippable(EquipmentSlot.HEAD)
                            .setId(blockIdToItemId(WLBlocks.SKULL_DROWNED_RK))));

    public static final DeferredHolder<Item, Item> SKULL_STRAY = ITEMS_REGISTER.register(
            "skull_stray",
            () -> new BlockItem(
                    WLBlocks.SKULL_STRAY.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .equippable(EquipmentSlot.HEAD)
                            .setId(blockIdToItemId(WLBlocks.SKULL_STRAY_RK))));

    public static final DeferredHolder<Item, Item> SKULL_BOGGED = ITEMS_REGISTER.register(
            "skull_bogged",
            () -> new BlockItem(
                    WLBlocks.SKULL_BOGGED.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .equippable(EquipmentSlot.HEAD)
                            .setId(blockIdToItemId(WLBlocks.SKULL_BOGGED_RK))));

    public static final DeferredHolder<Item, Item> SKULL_PARCHED = ITEMS_REGISTER.register(
            "skull_parched",
            () -> new BlockItem(
                    WLBlocks.SKULL_PARCHED.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .equippable(EquipmentSlot.HEAD)
                            .setId(blockIdToItemId(WLBlocks.SKULL_PARCHED_RK))));

    public static final DeferredHolder<Item, Item> SKULL_PIGLIN = ITEMS_REGISTER.register(
            "skull_piglin",
            () -> new BlockItem(
                    WLBlocks.SKULL_PIGLIN.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .equippable(EquipmentSlot.HEAD)
                            .setId(blockIdToItemId(WLBlocks.SKULL_PIGLIN_RK))));

    // torch
    public static final DeferredHolder<Item, Item> EXTINGUISHED_TORCH = ITEMS_REGISTER.register(
            "extinguished_torch",
            () -> new StandingAndWallBlockItem(
                    WLBlocks.EXTINGUISHED_TORCH.get(), WLBlocks.EXTINGUISHED_WALL_TORCH.get(), Direction.DOWN,
                    new Item.Properties()
                            .stacksTo(64)
                            .setId(blockIdToItemId(WLBlocks.EXTINGUISHED_TORCH_RK))));

    public static final DeferredHolder<Item, Item> EXTINGUISHED_COPPER_TORCH = ITEMS_REGISTER.register(
            "extinguished_copper_torch",
            () -> new StandingAndWallBlockItem(
                    WLBlocks.EXTINGUISHED_COPPER_TORCH.get(), WLBlocks.EXTINGUISHED_COPPER_WALL_TORCH.get(), Direction.DOWN,
                    new Item.Properties()
                            .stacksTo(64)
                            .setId(blockIdToItemId(WLBlocks.EXTINGUISHED_COPPER_TORCH_RK))));

    public static final DeferredHolder<Item, Item> EXTINGUISHED_SOUL_TORCH = ITEMS_REGISTER.register(
            "extinguished_soul_torch",
            () -> new StandingAndWallBlockItem(
                    WLBlocks.EXTINGUISHED_SOUL_TORCH.get(), WLBlocks.EXTINGUISHED_SOUL_WALL_TORCH.get(), Direction.DOWN,
                    new Item.Properties()
                            .stacksTo(64)
                            .setId(blockIdToItemId(WLBlocks.EXTINGUISHED_SOUL_TORCH_RK))));

    public static final DeferredHolder<Item, Item> LAYER_SAND = ITEMS_REGISTER.register(
            "layer_sand",
            () -> new SandLayerBlockItem(
                    WLBlocks.LAYER_SAND.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .setId(blockIdToItemId(WLBlocks.LAYER_SAND_RK))));

    public static final DeferredHolder<Item, Item> LAYER_MUD = ITEMS_REGISTER.register(
            "layer_mud",
            () -> new MudLayerBlockItem(
                    WLBlocks.LAYER_MUD.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .setId(blockIdToItemId(WLBlocks.LAYER_MUD_RK))));

    public static final DeferredHolder<Item, Item> LAYER_MOSS = ITEMS_REGISTER.register(
            "layer_moss",
            () -> new MossLayerBlockItem(
                    WLBlocks.LAYER_MOSS.get(),
                    new Item.Properties()
                            .stacksTo(64)
                            .setId(blockIdToItemId(WLBlocks.LAYER_MOSS_RK))));

    // technical items for advancements

    public static final DeferredHolder<Item, Item> ADVANCEMENT_RUSTED_AWAY = ITEMS_REGISTER.register(
            "advancement_rusted_away",
            () -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, "advancement_rusted_away")))));

    public static final DeferredHolder<Item, Item> ADVANCEMENT_EYES_IN_THE_DARK = ITEMS_REGISTER.register(
            "advancement_eyes_in_the_dark",
            () -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, "advancement_eyes_in_the_dark")))));

    public static final DeferredHolder<Item, Item> ADVANCEMENT_GET_OUT_OF_MY_SWAMP = ITEMS_REGISTER.register(
            "advancement_get_out_of_my_swamp",
            () -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, "advancement_get_out_of_my_swamp")))));

    public static final DeferredHolder<Item, Item> ADVANCEMENT_CALL_OF_THE_ABYSS = ITEMS_REGISTER.register(
            "advancement_call_of_the_abyss",
            () -> new Item(new Item.Properties()
                    .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, "advancement_call_of_the_abyss")))));

    private static DeferredHolder<Item, Item> registerEgg(
            DeferredHolder<EntityType<?>, ? extends EntityType<? extends LivingEntity>> entityHolder,
            String id) {
        return ITEMS_REGISTER.register(
                id, () -> new SpawnEggItem(new Item.Properties()
                        .setId(ResourceKey.create(Registries.ITEM, fromNamespaceAndPath(ModInfo.ID, id)))
                        .spawns(entityHolder.get())));
    }

    public static void register(IEventBus eventBus) {
        ITEMS_REGISTER.register(eventBus);
    }

    private static ResourceKey<Item> blockIdToItemId(ResourceKey<Block> blockName) {
        return ResourceKey.create(Registries.ITEM, blockName.identifier());
    }

}
