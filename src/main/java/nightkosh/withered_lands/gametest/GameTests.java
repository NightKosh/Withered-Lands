package nightkosh.withered_lands.gametest;

import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.*;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterGameTestsEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import nightkosh.withered_lands.core.ModInfo;

import net.neoforged.fml.jarcontents.JarContents;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
@EventBusSubscriber(modid = ModInfo.ID)
public final class GameTests {

    private static final Map<String, Consumer<GameTestHelper>> TESTS = Map.of(
            "recipes", RecipeTests::run,
            "localization", LocalizationTests::run,
            "advancements", AdvancementTests::run,
            "resources", ResourceTests::run,
            "loot_tables", LootTableTests::run,
            "spawns", SpawnTests::run,
            "structures", StructureTests::run,
            "sounds", SoundTests::run,
            "enchantments", EnchantmentTests::run,
            "fuel", FuelTests::run);

    static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(ModInfo.ID, path);
    }

    static JarContents resources() {
        return ModList.get().getModFileById(ModInfo.ID).getFile().getContents();
    }

    @SubscribeEvent
    public static void registerFunctions(RegisterEvent event) {
        event.register(Registries.TEST_FUNCTION, registry ->
                TESTS.forEach((name, test) -> registry.register(id(name), test)));
    }

    @SubscribeEvent
    public static void registerTests(RegisterGameTestsEvent event) {
        var environment = event.registerEnvironment(id("default"));
        var data = new TestData<>(environment, Identifier.withDefaultNamespace("empty"), 100, 0, true);
        for (String name : TESTS.keySet()) {
            event.registerTest(id(name), new FunctionGameTestInstance(
                    ResourceKey.create(Registries.TEST_FUNCTION, id(name)), data));
        }
    }

}
