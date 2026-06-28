package ivory.kontsthetics.client;

import ivory.kontsthetics.common.network.ModNetworking;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

public class ChainedNetworkingClient {

    public static void init() {
        ClientPlayNetworking.registerGlobalReceiver(ModNetworking.CHAINED_SYNC,
                (client, handler, buf, responseSender) -> {

                    var uuid = buf.readUuid();
                    var value = buf.readBoolean();

                    client.execute(() -> {
                        ChainedState.setChained(uuid, value);
                    });
                });
    }
}