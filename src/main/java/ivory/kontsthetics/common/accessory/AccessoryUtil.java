package ivory.kontsthetics.common.accessory;

import io.wispforest.accessories.api.AccessoriesCapability;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

public class AccessoryUtil {

    public static AccessoriesCapability get(PlayerEntity player) {
        return AccessoriesCapability.get(player);
    }


    public static boolean accessoryEquipped(PlayerEntity player, ItemStack accessory) {
        AccessoriesCapability capability = AccessoriesCapability.get(player);
        return capability != null && capability.isEquipped(accessory.getItem());
    }
}
