package harder.progression.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public class ModVersionCommand {

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        // short command prefix
        dispatcher.register(CommandManager.literal("hp")
                .then(CommandManager.literal("version")
                        .executes(ModVersionCommand::executeVersion)));

        // longer command prefix
        dispatcher.register(CommandManager.literal("harder_progression")
                .then(CommandManager.literal("version")
                        .executes(ModVersionCommand::executeVersion)));
    }

    private static int executeVersion(CommandContext<ServerCommandSource> context) {
        String version = FabricLoader.getInstance()
                .getModContainer("harder_progression")
                .map(container -> container.getMetadata().getVersion().getFriendlyString())
                .orElse("Unknown");

        context.getSource().sendFeedback(
                () -> Text.empty()
                        .append(Text.literal("Harder Progression: ").formatted(Formatting.AQUA, Formatting.BOLD))
                        .append(Text.literal("v" + version).formatted(Formatting.RESET, Formatting.WHITE)),
                false);

        return 1;
    }
}