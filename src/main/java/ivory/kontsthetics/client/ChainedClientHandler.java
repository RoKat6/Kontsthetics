package ivory.kontsthetics.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class ChainedClientHandler {

    private static boolean wasChained = false;

    public static void init() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null) return;

            boolean chained = ChainedState.isChained(client.player.getUuid());

            if (chained && !wasChained) {
                ModAnimations.playChained();
            }

            if (!chained && wasChained) {
                ModAnimations.stopAll();
            }

            wasChained = chained;
        });
    }
}