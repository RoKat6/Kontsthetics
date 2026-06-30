package ivory.kontsthetics.common.network.C2S;

import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.KontstheticsServerAnimation;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Identifier;

public record AnimationStartC2SPacket(String animation) implements FabricPacket, ServerPlayNetworking.PlayPacketHandler<AnimationStartC2SPacket> {

    public static final Identifier ID = Kontsthetics.id("animation_start");
    public static final PacketType<AnimationStartC2SPacket> TYPE = PacketType.create(ID, AnimationStartC2SPacket::fromBuf);

    private static AnimationStartC2SPacket fromBuf(PacketByteBuf buf) {
        return new AnimationStartC2SPacket(buf.readString());
    }

    @Override
    public void write(PacketByteBuf buf) {
        buf.writeString(animation);
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }

    @Override
    public void receive(AnimationStartC2SPacket packet, ServerPlayerEntity player, PacketSender sender) {
        KontstheticsServerAnimation.play(player, packet.animation());
    }
}