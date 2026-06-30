package ivory.kontsthetics.common.util;

import ivory.kontsthetics.common.network.S2C.CameraShakeS2CPacket;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.network.ServerPlayerEntity;

public class CameraShakeManager {
    public static void sendShakePacket(ServerPlayerEntity player, float strength, int duration){
        ServerPlayNetworking.send(player, new CameraShakeS2CPacket(strength, duration * 20));
    }
}
