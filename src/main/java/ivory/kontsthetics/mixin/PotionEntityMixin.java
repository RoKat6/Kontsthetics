package ivory.kontsthetics.mixin;

import ivory.kontsthetics.common.effect.ModStatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.PotionEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(PotionEntity.class)
public abstract class PotionEntityMixin {
    @Inject(method = "applySplashPotion(Ljava/util/List;Lnet/minecraft/entity/Entity;)V", at = @At("HEAD"), cancellable = true)
    private void kontsthetics$blockSplashEffects(List<StatusEffectInstance> effects, Entity target, CallbackInfo ci) {
        if (target instanceof LivingEntity living && living.hasStatusEffect(ModStatusEffects.CLOAKER)) ci.cancel();
    }
}