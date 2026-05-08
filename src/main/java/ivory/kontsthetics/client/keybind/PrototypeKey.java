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
    private static boolean chargingAnimPlaying = false;

    private static int charge = 0;
    private static final int MAX_CHARGE = 100;

    private static int punchTimer = 0;
    private static boolean playingPunch = false;
    private static boolean chargingStarted = false;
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

            if (holding) {
                charge = Math.min(MAX_CHARGE, charge + 2);

                if (!chargingStarted) {
                    ModAnimations.playCharge();
                    chargingStarted = true;
                }

                client.player.sendMessage(Text.literal("Charging " + charge + "%"), true);
            }

            if (wasHolding && !holding) {
                chargingStarted = false;
                ModAnimations.stopAll();

                if (charge >= MAX_CHARGE) {
                    ModAnimations.playPunch();
                    playingPunch = true;

                    punchTimer = 10;
                }

                reset();
            }

            if (playingPunch) {
                punchTimer--;

                if (punchTimer <= 0) {
                    ModAnimations.playUnPunch();
                    playingPunch = false;
                }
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

        return cap != null && cap.isEquipped(stack ->
                stack.isOf(ModItems.PROTOTYPE)
                        && Boolean.TRUE.equals(PrototypeItem.CORE_LOADED.get(stack))
        );
    }
}