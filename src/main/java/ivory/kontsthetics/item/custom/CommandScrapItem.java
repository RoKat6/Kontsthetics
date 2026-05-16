package ivory.kontsthetics.item.custom;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import nico.kittylib.api.nbt.record.NbtRecord;

public class CommandScrapItem extends Item {
    public static final NbtRecord<Integer> VARIANT = NbtRecord.of("variant", Integer.class);


    public CommandScrapItem(Settings settings) {
        super(settings);
    }
}
