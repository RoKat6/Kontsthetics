package ivory.kontsthetics.common.fluid;

import com.simibubi.create.api.effect.OpenPipeEffectHandler;
import io.github.fabricators_of_create.porting_lib.fluids.FluidStack;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

public final class LiquidExperiencePipeEffectHandler implements OpenPipeEffectHandler {
    private static final long FLUID_UNITS_PER_ORB = ModFluids.FLUID_UNITS_PER_ORB;
    private static final int XP_PER_ORB = ModFluids.XP_PER_ORB;
    private static final Map<World, Map<BlockPos, Long>> REMAINDERS = new WeakHashMap<>();

    @Override
    public void apply(World world, Box area, FluidStack fluid) {
        if (world.isClient || fluid.isEmpty() || fluid.getAmount() <= 0) return;

        Vec3d center = area.getCenter();
        BlockPos outletPos = BlockPos.ofFloored(center.x, center.y, center.z);
        long orbCount;

        synchronized (REMAINDERS) {
            Map<BlockPos, Long> outlets = REMAINDERS.computeIfAbsent(world, key -> new HashMap<>());
            long total = outlets.getOrDefault(outletPos, 0L) + fluid.getAmount();

            orbCount = total / FLUID_UNITS_PER_ORB;
            long remainder = total % FLUID_UNITS_PER_ORB;

            if (remainder == 0) outlets.remove(outletPos);
            else outlets.put(outletPos, remainder);

            if (outlets.isEmpty()) REMAINDERS.remove(world);
        }

        Random random = world.getRandom();

        for (long i = 0; i < orbCount; i++) {
            double x = center.x + (random.nextDouble() - 0.5) * 0.8;
            double y = center.y + (random.nextDouble() - 0.5) * 0.4;
            double z = center.z + (random.nextDouble() - 0.5) * 0.8;

            ExperienceOrbEntity orb = new ExperienceOrbEntity(world, x, y, z, XP_PER_ORB);

            orb.setVelocity((random.nextDouble() - 0.5) * 0.08, 0.03 + random.nextDouble() * 0.06, (random.nextDouble() - 0.5) * 0.08);

            world.spawnEntity(orb);
        }
    }
}