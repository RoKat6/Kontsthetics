package ivory.kontsthetics.mixin;

import ivory.kontsthetics.common.effect.ModStatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ProjectileEntity.class)
public abstract class ProjectileEntityMixin {
    @Inject(method = "canHit(Lnet/minecraft/entity/Entity;)Z", at = @At("HEAD"), cancellable = true)
    private void kontsthetics$ignoreCloakedTargets(Entity target, CallbackInfoReturnable<Boolean> cir) {
        if (target instanceof LivingEntity living && living.hasStatusEffect(ModStatusEffects.CLOAKER))
            cir.setReturnValue(false);
    }
}