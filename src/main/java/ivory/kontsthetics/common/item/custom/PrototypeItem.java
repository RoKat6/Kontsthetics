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
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.StackReference;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ClickType;

import net.minecraft.world.World;
import nico.kittylib.api.nbt.record.NbtRecord;

import java.util.function.Supplier;

public class PrototypeItem extends AccessoryItem {

    public static final NbtRecord<Boolean> CORE_LOADED = NbtRecord.of("loaded", Boolean.class);
    public static final NbtRecord<Integer> CHARGES = NbtRecord.of("charges", Integer.class);
    private static final int CHARGES_COUNT = 1;



    public PrototypeItem(Settings settings) {
        super(settings);
    }

    @Override
    public boolean onClicked(ItemStack stack, ItemStack otherStack, Slot slot, ClickType clickType, PlayerEntity player, StackReference cursorStackReference) {
        if (CHARGES.isEmpty(stack) || CORE_LOADED.isEmpty(stack)) ensureNBT(stack);

        if (clickType == ClickType.LEFT) {
            return super.onClicked(stack, otherStack, slot, clickType, player, cursorStackReference);
        }

        ItemStack commandCore = ModItems.COMMAND_CORE.getDefaultStack();

        boolean loaded = CORE_LOADED.get(stack);
        ItemStack cursor = cursorStackReference.get();

        if (!loaded && otherStack.isOf(commandCore.getItem())) {
            return insertCommandCore(stack, otherStack, player);
        }
        if (loaded && cursor.isEmpty()) {
            return removeCommandCore(stack, player, cursorStackReference, commandCore);
        }

        return super.onClicked(stack, otherStack, slot, clickType, player, cursorStackReference);
    }

    private static boolean removeCommandCore(ItemStack stack, PlayerEntity player, StackReference cursorStackReference, ItemStack commandCore) {
        CORE_LOADED.put(stack, false);
        cursorStackReference.set(commandCore);
        player.playSound(ModSounds.REMOVE_COMMAND_CORE, 1f,1f);
        return true;
    }

    private static boolean insertCommandCore(ItemStack stack, ItemStack otherStack, PlayerEntity player) {
        CORE_LOADED.put(stack, true);
        otherStack.decrement(1);
        player.playSound(ModSounds.INSERT_COMMAND_CORE, 1f,1f);
        return true;
    }

    private void ensureNBT(ItemStack stack) {
        CORE_LOADED.putIfAbsent(stack, false);
        CHARGES.putIfAbsent(stack, CHARGES_COUNT);
    }

    @Override
    public DropRule getDropRule(ItemStack stack, SlotReference reference, DamageSource source) {
        return DropRule.KEEP;
    }

    @Override
    public boolean canUnequip(ItemStack stack, SlotReference reference) {
        Entity entity = reference.entity();

        if(entity instanceof PlayerEntity player){
            return player.isCreative();
        }
        return false;
    }
    @Environment(EnvType.CLIENT)
    public static Supplier<AccessoryRenderer> getRenderer() {
        return PrototypeAccessoryRenderer::new;
    }
}
