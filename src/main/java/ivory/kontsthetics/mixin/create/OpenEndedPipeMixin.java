package ivory.kontsthetics.mixin.create;

import com.simibubi.create.content.fluids.OpenEndedPipe;
import ivory.kontsthetics.common.fluid.ModFluids;
import net.minecraft.fluid.Fluid;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = OpenEndedPipe.class, remap = false)
public abstract class OpenEndedPipeMixin {
    @Inject(method = "isPlaceable", at = @At("HEAD"), cancellable = true, remap = false)
    private static void kontsthetics$preventFluidPlacement(Fluid fluid, CallbackInfoReturnable<Boolean> cir) {
        if (fluid == ModFluids.LIQUID_EXPERIENCE_STILL || fluid == ModFluids.LIQUID_EXPERIENCE_FLOWING) {
            cir.setReturnValue(false);
        }
    }
}