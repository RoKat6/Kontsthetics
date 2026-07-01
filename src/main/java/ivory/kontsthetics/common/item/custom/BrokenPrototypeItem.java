package ivory.kontsthetics.common.item.custom;

import io.wispforest.accessories.api.AccessoryItem;
import io.wispforest.accessories.api.DropRule;
import io.wispforest.accessories.api.client.AccessoryRenderer;
import io.wispforest.accessories.api.slot.SlotReference;
import ivory.kontsthetics.common.accessory.client.PrototypeAccessoryRenderer;
import ivory.kontsthetics.common.item.ModItems;
import ivory.kontsthetics.common.sound.ModSounds;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ClickType;
import nico.kittylib.api.nbt.record.NbtRecord;

import java.util.function.Supplier;

public class BrokenPrototypeItem extends AccessoryItem {

    public static final NbtRecord<Boolean> CORE_LOADED = NbtRecord.of("loaded", Boolean.class);

    public BrokenPrototypeItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) {
        if (CORE_LOADED.isEmpty(stack)) ensureNBT(stack);

        if (clickType == ClickType.LEFT) {
            return super.onClicked(stack, otherStack, slot, clickType, player, cursorStackReference);
        }

        ItemStack commandCore = ModItems.COMMAND_CORE.getDefaultStack();

        boolean loaded = CORE_LOADED.get(stack);
        ItemStack cursor = cursorStackReference.get();

        if (!loaded && otherStack.isOf(commandCore.getItem())) {
            CORE_LOADED.put(stack, true);
            otherStack.decrement(1);
            player.playSound(ModSounds.INSERT_COMMAND_CORE_BROKEN, 1, 1f);
            return true;
        }
        if (loaded && cursor.isEmpty()) {
            CORE_LOADED.put(stack, false);
            cursorStackReference.set(commandCore);
            player.playSound(ModSounds.REMOVE_COMMAND_CORE, 1.0f, 1f);
            return true;
        }

        return super.onClicked(stack, otherStack, slot, clickType, player, cursorStackReference);
    }

    private void ensureNBT(ItemStack stack) {
        CORE_LOADED.putIfAbsent(stack, true);
    }

    @Environment(EnvType.CLIENT)
    public static Supplier<AccessoryRenderer> getRenderer() {
        return PrototypeAccessoryRenderer::new;
    }
}
