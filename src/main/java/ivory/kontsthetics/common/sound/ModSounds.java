package ivory.kontsthetics.common.sound;

import ivory.kontsthetics.common.Kontsthetics;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {

    public static final SoundEvent ENGINEERS_DISC = registerSoundEvent("engineers_disc");

    public static final SoundEvent COMMAND_BLOCK_BREAK = registerSoundEvent("command_block_break");

    public static final SoundEvent REMOVE_COMMAND_CORE = registerSoundEvent("remove_command_core");
    public static final SoundEvent INSERT_COMMAND_CORE = registerSoundEvent("insert_command_core");

    public static final SoundEvent INSERT_COMMAND_CORE_BROKEN = registerSoundEvent("insert_command_core_broken");

    public static final SoundEvent CHARGE_PROTOTYPE = registerSoundEvent("charge_prototype");
    public static final SoundEvent EXPLOSION_PROTOTYPE = registerSoundEvent("explosion_prototype");
    public static final SoundEvent WINDDOWN_PROTOTYPE = registerSoundEvent("winddown_prototype");

    public static final SoundEvent CHAIN_PROTOTYPE = registerSoundEvent("chain_prototype");

    public static final SoundEvent COMMAND_BLOCK_SCRAPE = registerSoundEvent("command_block_scrape");

    public static final SoundEvent BORDER_BOTTLE_FILL = registerSoundEvent("border_bottle_fill");



    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = new Identifier(Kontsthetics.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSounds() {
        Kontsthetics.LOGGER.info("Registering Sounds for " + Kontsthetics.MOD_ID);
    }
}

