package ivory.kontsthetics.common;

import ivory.kontsthetics.Kontsthetics;
import ivory.kontsthetics.common.network.S2C.AnimationStartS2CPacket;
import ivory.kontsthetics.common.network.S2C.AnimationStopS2CPacket;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;

public class KontstheticsServerAnimation {
    public static void play(ServerPlayerEntity player, String animation) {

        long tick = player.getWorld().getTime();

        AnimationStartS2CPacket packet = new AnimationStartS2CPacket(player.getUuid(), animation, tick);

        for (PlayerEntity p : player.getWorld().getPlayers()) {
            ServerPlayNetworking.send((ServerPlayerEntity) p, packet);
        }
    }


    public static void stop(ServerPlayerEntity player) {

        AnimationStopS2CPacket packet = new AnimationStopS2CPacket(player.getUuid());

        for (PlayerEntity p : player.getWorld().getPlayers()) {
            ServerPlayNetworking.send((ServerPlayerEntity) p, packet);
        }

        Kontsthetics.LOGGER.info("Stop Packed Received");
    }
}
