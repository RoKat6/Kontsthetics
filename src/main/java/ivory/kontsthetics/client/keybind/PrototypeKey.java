package ivory.kontsthetics.client.keybind;

import io.wispforest.accessories.api.AccessoriesCapability;
import io.wispforest.accessories.api.slot.SlotEntryReference;
import ivory.kontsthetics.item.ModItems;
import ivory.kontsthetics.item.custom.PrototypeItem;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public class PrototypeKey {

    private static boolean wasHolding = false;
    private static int charge = 0;
    private static final int MAX_CHARGE = 100;

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            boolean holding = ModKeybinds.PROTOTYPE_KEY.isPressed();

            if (!isWearingPrototype(client)) {
                reset();
                wasHolding = holding;
                return;
            }

            if (holding) {
                charge = Math.min(MAX_CHARGE, charge + 2);

                client.player.sendMessage(Text.literal("Charging " + charge + "%"), true);
            }

            if (wasHolding && !holding) {
                if (charge >= MAX_CHARGE) {
                    client.player.sendMessage(Text.literal("Haymaker Special"), false);
                }

                reset();
            }

            wasHolding = holding;
        });
    }

    private static void reset() {
        charge = 0;
    }

    private static boolean isWearingPrototype(MinecraftClient client) {
        if (client.player == null) return false;
        AccessoriesCapability cap = AccessoriesCapability.get(client.player);
        return cap != null && cap.isEquipped(stack -> stack.isOf(ModItems.PROTOTYPE) && Boolean.TRUE.equals(PrototypeItem.CORE_LOADED.get(stack)));
    }
}