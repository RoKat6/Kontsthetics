package ivory.kontsthetics.client;

import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.network.C2S.AnimationStartC2SPacket;
import ivory.kontsthetics.common.network.C2S.AnimationStopC2SPacket;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PacketByteBufs;
import net.minecraft.network.PacketByteBuf;

public class ClientAnimation {

    public static void play(String animation){
        PacketByteBuf buf = PacketByteBufs.create();
        buf.writeString(animation);

        ClientPlayNetworking.send(AnimationStartC2SPacket.ID, buf);
    }

    public static void stop(){
        PacketByteBuf buf = PacketByteBufs.create();


        ClientPlayNetworking.send(AnimationStopC2SPacket.ID, buf);
        Kontsthetics.LOGGER.info("Stop Packet Called");
    }
}
