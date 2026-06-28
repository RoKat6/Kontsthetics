package ivory.kontsthetics.common.item.custom;

import net.minecraft.item.Item;
import nico.kittylib.api.nbt.record.NbtRecord;

public class CommandScrapItem extends Item {
    public static final NbtRecord<Integer> VARIANT = NbtRecord.of("variant", Integer.class);


    public CommandScrapItem(Settings settings) {
        super(settings);
    }
}
