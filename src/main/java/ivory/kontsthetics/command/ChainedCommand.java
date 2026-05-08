package ivory.kontsthetics.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;

import static net.minecraft.server.command.CommandManager.literal;
import static net.minecraft.server.command.CommandManager.argument;

public class ChainedCommand {

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(
                literal("chained")
                        .requires(src -> src.hasPermissionLevel(2))
                        .then(argument("target", net.minecraft.command.argument.EntityArgumentType.player())
                                .then(argument("value", BoolArgumentType.bool())
                                        .executes(ctx -> {
                                            ServerPlayerEntity target =
                                                    net.minecraft.command.argument.EntityArgumentType.getPlayer(ctx, "target");
                                            boolean value = BoolArgumentType.getBool(ctx, "value");

                                            sendChained(target, value);

                                            return 1;
                                        })
                                ))
        );
    }

    private static void sendChained(ServerPlayerEntity player, boolean value) {
        var buf = net.fabricmc.fabric.api.networking.v1.PacketByteBufs.create();

        buf.writeUuid(player.getUuid());
        buf.writeBoolean(value);

        for (ServerPlayerEntity viewer : net.fabricmc.fabric.api.networking.v1.PlayerLookup.tracking(player)) {
            net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking.send(viewer,
                    ivory.kontsthetics.network.ModNetworking.CHAINED_SYNC,
                    buf);
        }

        net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking.send(player,
                ivory.kontsthetics.network.ModNetworking.CHAINED_SYNC,
                buf);
    }
}