package ivory.kontsthetics.mixin;


import ivory.kontsthetics.common.components.KontstheticsComponents;
import ivory.kontsthetics.common.components.components.ChainedComponent;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    @Inject(method = "applyMovementInput", at = @At("HEAD"), cancellable = true)
    private void home_smp$cancelMovement(Vec3d movementInput, float slipperiness, CallbackInfoReturnable<Vec3d> cir) {
        LivingEntity entity = (LivingEntity)(Object)this;

        KontstheticsComponents.CHAINED.maybeGet(entity).ifPresent(comp -> {
            if (comp.isChained()) cir.setReturnValue(Vec3d.ZERO);
        });
    }
}
