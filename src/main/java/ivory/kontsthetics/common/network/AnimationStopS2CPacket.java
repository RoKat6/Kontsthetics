package ivory.kontsthetics.common.network;

import ivory.kontsthetics.Kontsthetics;
import ivory.kontsthetics.KontstheticsServerAnimation;
import ivory.kontsthetics.client.KontstheticsClientAnimation;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

import java.util.UUID;

public record AnimationStopS2CPacket(UUID player)
        implements FabricPacket, ClientPlayNetworking.PlayPacketHandler<AnimationStopS2CPacket> {

    public static final Identifier ID =
            Kontsthetics.id("animation_stop");

    public static final PacketType<AnimationStopS2CPacket> TYPE =
            PacketType.create(ID, AnimationStopS2CPacket::fromBuf);

    private static AnimationStopS2CPacket fromBuf(PacketByteBuf buf) {
        return new AnimationStopS2CPacket(buf.readUuid());
    }

    @Override
    public void write(PacketByteBuf buf) {
        buf.writeUuid(player);
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }

    @Override
    public void receive(AnimationStopS2CPacket packet, ClientPlayerEntity player, PacketSender sender) {

        MinecraftClient client = MinecraftClient.getInstance();

        client.execute(() -> {
            if (client.world == null) return;

            var target = client.world.getPlayerByUuid(packet.player());
            if (!(target instanceof AbstractClientPlayerEntity p)) return;

            KontstheticsClientAnimation.stop(p);
        });
    }
}