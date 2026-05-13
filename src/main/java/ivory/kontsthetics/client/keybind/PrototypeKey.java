package ivory.kontsthetics.client.keybind;

import io.wispforest.accessories.api.AccessoriesCapability;
import ivory.kontsthetics.client.ModAnimations;
import ivory.kontsthetics.item.ModItems;
import ivory.kontsthetics.item.custom.PrototypeItem;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public class PrototypeKey {

    private static boolean wasHolding = false;

    private static int charge = 0;
    private static final int MAX_CHARGE = 100;

    private static boolean chargingStarted = false;
    private static boolean punchActive = false;

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            boolean holding = ModKeybinds.PROTOTYPE_KEY.isPressed();

            if (!isWearingPrototype(client)) {
                reset();
                ModAnimations.stopAll();
                wasHolding = holding;
                return;
            }

            // SHIFT ends punch
            if (punchActive && client.options.sneakKey.isPressed()) {
                ModAnimations.playUnPunch();
                punchActive = false;
                reset();
            }

            // Charging phase
            if (holding && !punchActive) {
                charge = Math.min(MAX_CHARGE, charge + 2);

                if (!chargingStarted) {
                    ModAnimations.playCharge();
                    chargingStarted = true;
                }

                client.player.sendMessage(Text.literal("Charging " + charge + "%"), true);
            }

            // Release logic
            if (wasHolding && !holding && !punchActive) {
                chargingStarted = false;

                if (charge >= MAX_CHARGE) {
                    ModAnimations.playPunch();
                    punchActive = true;
                } else {
                    ModAnimations.stopAll();
                    reset();
                }
            }

            wasHolding = holding;
        });
    }

    private static void reset() {
        charge = 0;
        chargingStarted = false;
    }

    private static boolean isWearingPrototype(MinecraftClient client) {
        assert client.player != null;
        AccessoriesCapability cap = AccessoriesCapability.get(client.player);

        return cap != null && cap.isEquipped(stack ->
                stack.isOf(ModItems.PROTOTYPE)
                        && Boolean.TRUE.equals(PrototypeItem.CORE_LOADED.get(stack))
        );
    }
}