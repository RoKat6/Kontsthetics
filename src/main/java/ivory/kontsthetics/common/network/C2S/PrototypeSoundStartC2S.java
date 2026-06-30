package ivory.kontsthetics.common.network.C2S;

import ivory.kontsthetics.common.Kontsthetics;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.registry.Registries;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

public record PrototypeSoundStartC2S(SoundEvent soundEvent, float volume, float pitch)
        implements FabricPacket, ServerPlayNetworking.PlayPacketHandler<PrototypeSoundStartC2S> {

    public static final Identifier ID = Kontsthetics.id("play_sound");
    public static final PacketType<PrototypeSoundStartC2S> TYPE =
            PacketType.create(ID, PrototypeSoundStartC2S::fromBuf);

    private static PrototypeSoundStartC2S fromBuf(PacketByteBuf buf) {
        Identifier id = buf.readIdentifier();
        SoundEvent sound = Registries.SOUND_EVENT.get(id);
        return new PrototypeSoundStartC2S(sound, buf.readFloat(), buf.readFloat());
    }

    @Override
    public void write(PacketByteBuf buf) {
        buf.writeIdentifier(Registries.SOUND_EVENT.getId(soundEvent));
        buf.writeFloat(volume);
        buf.writeFloat(pitch);
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }

    @Override
    public void receive(PrototypeSoundStartC2S packet, ServerPlayerEntity player, PacketSender sender) {
        SoundEvent sound = Registries.SOUND_EVENT.get(packet.soundEvent().getId());
        World world = player.getWorld();

        world.playSound(null, player.getBlockPos(), sound, SoundCategory.PLAYERS, packet.volume(), packet.pitch());

    }
}