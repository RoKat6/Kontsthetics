package ivory.kontsthetics.client.networking;

import ivory.kontsthetics.client.KontstheticsClientAnimation;
import ivory.kontsthetics.common.network.S2C.AnimationStartS2CPacket;
import ivory.kontsthetics.common.network.S2C.AnimationStopS2CPacket;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;

public class ClientNetworking {
    public static void init(){
        ClientPlayNetworking.registerGlobalReceiver(AnimationStartS2CPacket.TYPE, ((packet, player, sender) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            client.execute(() -> {
                if (client.world == null) return;
                AbstractClientPlayerEntity target = (AbstractClientPlayerEntity) client.world.getPlayerByUuid(packet.player());

                if (target == null) return;

                long elapsed = client.world.getTime() - packet.startTick();

                KontstheticsClientAnimation.play(target, packet.animation(), (int) elapsed);
            });
        }));
        ClientPlayNetworking.registerGlobalReceiver(
                AnimationStopS2CPacket.TYPE,
                (packet, player, sender) -> {
                    MinecraftClient client = MinecraftClient.getInstance();
                    client.execute(() -> {
                        if (client.world == null) return;

                        var target = client.world.getPlayerByUuid(packet.player());
                        if (!(target instanceof AbstractClientPlayerEntity p)) return;

                        KontstheticsClientAnimation.stop(p);
                    });
                }
        );
    }
}
