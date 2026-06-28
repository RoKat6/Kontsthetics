package ivory.kontsthetics.common.util;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.util.math.BlockPos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

public class TickScheduler {

    public static class BlockPositionedScheduler {
        private static final Map<BlockPos, Map<Integer, List<Consumer<BlockPos>>>> tasks = new HashMap<>();
        private static int tick = 0;
        private static boolean initialized = false;

        public static void ensureInit() {
            if (initialized) return;

            ServerTickEvents.END_SERVER_TICK.register(server -> {
                tick++;
                tasks.forEach((blockPos, integerList) -> {
                    List<Consumer<BlockPos>> list = integerList.remove(tick);
                    if (list != null) {
                        for (Consumer<BlockPos> r : list) r.accept(blockPos);
                    }
                });
            });

            initialized = true;
        }

        public static void schedule(BlockPos origin, int delayTicks, Consumer<BlockPos> task) {
            int runAt = tick + delayTicks;

            tasks
                    .computeIfAbsent(origin, pos -> new HashMap<>())
                    .computeIfAbsent(runAt, time -> new ArrayList<>())
                    .add(task);
        }

        public static void remove(BlockPos origin) {
            tasks.remove(origin);
        }
    }

    public static class InternalScheduler {
        private static final Map<Integer, List<Runnable>> tasks = new HashMap<>();
        private static int tick = 0;
        private static boolean initialized = false;

        public static void ensureInit() {
            if (!initialized) {
                ServerTickEvents.END_SERVER_TICK.register(server -> {
                    tick++;
                    List<Runnable> list = tasks.remove(tick);
                    if (list != null) {
                        for (Runnable r : list) {
                            try {
                                r.run();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    }
                });
                initialized = true;
            }
        }

        public static void schedule(int delayTicks, Runnable task) {
            int runAt = tick + delayTicks;
            tasks.computeIfAbsent(runAt, k -> new ArrayList<>()).add(task);
        }
    }
}
