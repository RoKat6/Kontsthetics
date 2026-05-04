package ivory.kontsthetics.sound;

import ivory.kontsthetics.Kontsthetics;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {

    public static final SoundEvent ENGINEERS_DISC = registerSoundEvent("engineers_disc");

    public static final SoundEvent COMMAND_BLOCK_BREAK = registerSoundEvent("command_block_break");



    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = new Identifier(Kontsthetics.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSounds() {
        Kontsthetics.LOGGER.info("Registering Sounds for " + Kontsthetics.MOD_ID);
    }
}

