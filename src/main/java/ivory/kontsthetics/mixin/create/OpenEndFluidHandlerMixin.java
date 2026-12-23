package ivory.kontsthetics.mixin.create;

import ivory.kontsthetics.common.fluid.ModFluids;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(targets = "com.simibubi.create.content.fluids.OpenEndedPipe$OpenEndFluidHandler", remap = false)
public abstract class OpenEndFluidHandlerMixin {
    private static final long MAX_TRANSFER = 40500L;

    @ModifyConstant(method = "insert", constant = @Constant(longValue = 81L, ordinal = 1), require = 1, remap = false)
    private long kontsthetics$increaseTransferLimit(long original, FluidVariant resource, long maxAmount, TransactionContext transaction) {
        if (!isLiquidExperience(resource)) return original;
        return Math.min(Math.max(0L, maxAmount), MAX_TRANSFER);
    }

    @ModifyConstant(method = "insert", constant = @Constant(longValue = 81L, ordinal = 2), require = 1, remap = false)
    private long kontsthetics$increaseEffectAmount(long original, FluidVariant resource, long maxAmount, TransactionContext transaction) {
        if (!isLiquidExperience(resource)) return original;
        return Math.min(Math.max(0L, maxAmount), MAX_TRANSFER);
    }

    private static boolean isLiquidExperience(FluidVariant resource) {
        return resource.getFluid() == ModFluids.LIQUID_EXPERIENCE_STILL || resource.getFluid() == ModFluids.LIQUID_EXPERIENCE_FLOWING;
    }
}