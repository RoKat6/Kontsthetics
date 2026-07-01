package ivory.kontsthetics.common.network.C2S;

import ivory.kontsthetics.common.Kontsthetics;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.util.Identifier;

public record ScreenFlashS2CPacket(int duration) implements FabricPacket {

    public static final Identifier ID = Kontsthetics.id("screen_flash");
    public static final PacketType<ScreenFlashS2CPacket> TYPE =
            PacketType.create(ID, ScreenFlashS2CPacket::fromBuf);

    private static ScreenFlashS2CPacket fromBuf(PacketByteBuf buf) {
        return new ScreenFlashS2CPacket(buf.readInt());
    }


    @Override
    public void write(PacketByteBuf packetByteBuf) {
        packetByteBuf.writeInt(duration);
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }
}
