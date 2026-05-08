package ivory.kontsthetics.client;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class ChainedState {

    private static final Set<UUID> CHAINED = new HashSet<>();

    public static void setChained(UUID uuid, boolean value) {
        if (value) CHAINED.add(uuid);
        else CHAINED.remove(uuid);
    }

    public static boolean isChained(UUID uuid) {
        return CHAINED.contains(uuid);
    }
}