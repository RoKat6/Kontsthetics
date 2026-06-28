package ivory.kontsthetics.common.network;



import ivory.kontsthetics.Kontsthetics;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

public record AnimationStopC2SPacket() implements FabricPacket {

    public static final Identifier ID =
            Kontsthetics.id("animation_stop");

    public static final PacketType<AnimationStopC2SPacket> TYPE =
            PacketType.create(ID, AnimationStopC2SPacket::fromBuf);

    private static AnimationStopC2SPacket fromBuf(PacketByteBuf buf) {
        return new AnimationStopC2SPacket();
    }

    @Override
    public void write(PacketByteBuf buf) {
        // nothing
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }
}