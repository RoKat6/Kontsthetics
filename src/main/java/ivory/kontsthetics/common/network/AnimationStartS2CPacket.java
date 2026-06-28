package ivory.kontsthetics.common.network;

import ivory.kontsthetics.Kontsthetics;
import ivory.kontsthetics.client.KontstheticsClientAnimation;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

import java.util.UUID;

public record AnimationStartS2CPacket(UUID player, String animation, long startTick) implements FabricPacket {
    public static final Identifier ID = Kontsthetics.id("animation_start_client");
    public static final PacketType<AnimationStartS2CPacket> TYPE = PacketType.create(ID, AnimationStartS2CPacket::fromBuf);


    private static AnimationStartS2CPacket fromBuf(PacketByteBuf buf) {
        return new AnimationStartS2CPacket(buf.readUuid(), buf.readString(), buf.readLong());
    }

    @Override
    public void write(PacketByteBuf buf) {
        buf.writeUuid(this.player);
        buf.writeString(this.animation);
        buf.writeLong(this.startTick);
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }
}
