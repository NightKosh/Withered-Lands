package nightkosh.withered_lands.event;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import nightkosh.withered_lands.core.ModInfo;
import nightkosh.withered_lands.core.WLCommands;
import nightkosh.withered_lands.core.WLConfigs;

import static nightkosh.withered_lands.WitheredLandsMod.LOGGER;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
@EventBusSubscriber(modid = ModInfo.ID)
public class WLEventsOther {

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        if (WLConfigs.DEBUG_MODE.get()) {
            LOGGER.info("RegisterCommandsEvent triggered");
        }

        var dispatcher = event.getDispatcher();
        var node = dispatcher.register(WLCommands.root());
        dispatcher.register(WLCommands.getAlias().redirect(node));
    }

}
