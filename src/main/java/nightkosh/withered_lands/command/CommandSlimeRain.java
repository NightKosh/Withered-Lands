package nightkosh.withered_lands.command;

import net.minecraft.commands.arguments.BooleanArgument;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.permissions.PermissionCheck;
import net.minecraft.server.permissions.Permissions;
import nightkosh.withered_lands.world_event.WorldEventManager;

/**
 * Withered Lands
 *
 * @author NightKosh
 * @license Lesser GNU Public License v3 (http://www.gnu.org/licenses/lgpl.html)
 */
public class CommandSlimeRain {

    public static final String NAME = "slime_rain";

    private static int execute(CommandContext<CommandSourceStack> ctx, boolean state) {
        var src = ctx.getSource();
        WorldEventManager.get(src.getLevel()).toggleSlimeRain(src.getLevel(), state, true);
        return 1;
    }

    public static LiteralArgumentBuilder<CommandSourceStack> getCommand() {
        return Commands.literal(NAME)
                .requires(Commands.hasPermission(new PermissionCheck.Require(Permissions.COMMANDS_ADMIN)))
                .executes(ctx -> CommandSlimeRain.execute(ctx, true))
                .then(Commands.argument("state", BooleanArgument.bool())
                        .executes(ctx ->
                                execute(ctx, BooleanArgument.getBool(ctx, "state"))));
    }

}
