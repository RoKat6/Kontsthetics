package ivory.kontsthetics.common.event;

import io.wispforest.accessories.api.slot.SlotEntryReference;
import ivory.kontsthetics.common.components.KontstheticsComponents;
import ivory.kontsthetics.common.components.components.ChainedComponent;
import ivory.kontsthetics.common.item.custom.PrototypeItem;
import io.wispforest.accessories.api.AccessoriesCapability;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public class PrototypeKillChecker {


    public static void init() {
        ServerLivingEntityEvents.ALLOW_DEATH.register((livingEntity, damageSource, damageAmount) -> {

            if (!(damageSource.getAttacker() instanceof PlayerEntity player)) {
                return true;
            }

            if (!hasLoadedPrototype(player)) {
                return true;
            }

            livingEntity.setHealth(1.0f);

            ChainedComponent comp = KontstheticsComponents.CHAINED.get(livingEntity);
            comp.setChained();
            comp.sync(livingEntity);




            return false;
        });
    }

    private static boolean hasLoadedPrototype(PlayerEntity player) {
        AccessoriesCapability cap = AccessoriesCapability.get(player);
        if (cap == null) return false;

        return cap.isEquipped(stack -> {
            if (!(stack.getItem() instanceof PrototypeItem)) return false;

            Boolean loaded = PrototypeItem.CORE_LOADED.get(stack);
            if (loaded == null || !loaded) return false;

            Integer charges = PrototypeItem.CHARGES.get(stack);
            return charges != null && charges > 0;
        });
    }

    private static void decrementCharges(SlotEntryReference ref, ItemStack stack) {
        if (!PrototypeItem.CORE_LOADED.get(stack)) return;

        int charges = PrototypeItem.CHARGES.get(stack) - 1;
        PrototypeItem.CHARGES.put(stack, charges);
    }
}