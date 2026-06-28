package ivory.kontsthetics.client.keybind;

import io.wispforest.accessories.api.AccessoriesCapability;
import ivory.kontsthetics.Kontsthetics;
import ivory.kontsthetics.client.Animation;
import ivory.kontsthetics.client.KontstheticsClientAnimation;
import ivory.kontsthetics.common.item.ModItems;
import ivory.kontsthetics.common.item.custom.PrototypeItem;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

import java.util.UUID;

public class PrototypeKey {

    private static boolean wasHolding = false;
    private static boolean wasWearing = false;

    private static int charge = 0;
    private static final int MAX_CHARGE = 100;

    private static boolean chargingStarted = false;
    private static boolean punchActive = false;

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            boolean holding = ModKeybinds.PROTOTYPE_KEY.isPressed();
            boolean wearing = isWearingPrototype(client);

            // Only stop once when the prototype is removed
            if (!wearing) {
                if (wasWearing) {
                    Animation.stop();
                    reset();
                    punchActive = false;
                }

                wasWearing = false;
                wasHolding = holding;
                return;
            }

            wasWearing = true;

            // Sneak cancels punch
            if (punchActive && client.options.sneakKey.isPressed()) {
                Animation.play("unpunch");
                punchActive = false;
                reset();
            }

            // Charging
            if (holding && !punchActive) {
                charge = Math.min(MAX_CHARGE, charge + 2);

                if (!chargingStarted) {
                    Animation.play("charge");
                    chargingStarted = true;
                }

                client.player.sendMessage(Text.literal("Charging " + charge + "%"), true);
            }

            // Released
            if (wasHolding && !holding && !punchActive) {
                if (charge >= MAX_CHARGE) {
                    Animation.play("punch");
                    punchActive = true;
                } else if (chargingStarted) {
                    Animation.stop();
                }

                reset();
            }

            wasHolding = holding;
        });
    }

    private static void reset() {
        charge = 0;
        chargingStarted = false;
    }

    private static boolean isWearingPrototype(MinecraftClient client) {
        AccessoriesCapability cap = AccessoriesCapability.get(client.player);

        return cap != null && cap.isEquipped(stack ->
                stack.isOf(ModItems.PROTOTYPE)
                        && Boolean.TRUE.equals(PrototypeItem.CORE_LOADED.get(stack))
        );
    }
}