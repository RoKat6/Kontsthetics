package ivory.kontsthetics.common.fluid;

import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.block.ModBlocks;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidConstants;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModFluids {
    public static final int XP_PER_BUCKET = 100;
    public static final int XP_PER_ORB = 10;
    public static final long FLUID_UNITS_PER_XP = FluidConstants.BUCKET / XP_PER_BUCKET;
    public static final long FLUID_UNITS_PER_ORB = FLUID_UNITS_PER_XP * XP_PER_ORB;

    public static final FlowableFluid LIQUID_EXPERIENCE_STILL = Registry.register(Registries.FLUID, Kontsthetics.id("liquid_experience"), new LiquidExperienceFluid.Still());
    public static final FlowableFluid LIQUID_EXPERIENCE_FLOWING = Registry.register(Registries.FLUID, Kontsthetics.id("flowing_liquid_experience"), new LiquidExperienceFluid.Flowing());

    private ModFluids() {
    }

    public static void register() {
    }

    public static void registerWorldStorage() {
        FluidStorage.SIDED.registerForBlocks((world, pos, state, blockEntity, direction) -> {
            if (state.isOf(ModBlocks.LIQUID_EXPERIENCE_BLOCK) && state.getFluidState().isStill()) {
                return new ExperienceBlockStorage(world, pos);
            }
            return null;
        }, ModBlocks.LIQUID_EXPERIENCE_BLOCK);
    }
}