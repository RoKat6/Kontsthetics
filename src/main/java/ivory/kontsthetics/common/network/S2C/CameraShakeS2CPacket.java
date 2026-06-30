package ivory.kontsthetics.common.network.S2C;

import ivory.kontsthetics.common.Kontsthetics;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

public record CameraShakeS2CPacket(float strength, int duration) implements FabricPacket {

    public static final Identifier ID = Kontsthetics.id("camera_shake");

    public static final PacketType<CameraShakeS2CPacket> TYPE =
            PacketType.create(ID, CameraShakeS2CPacket::fromBuf);

    public static CameraShakeS2CPacket fromBuf(PacketByteBuf buf) {
        return new CameraShakeS2CPacket(buf.readFloat(), buf.readInt());
    }

    @Override
    public void write(PacketByteBuf buf) {
        buf.writeFloat(strength);
        buf.writeInt(duration);
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }
}