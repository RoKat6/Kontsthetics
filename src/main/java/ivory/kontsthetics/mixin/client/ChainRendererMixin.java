package ivory.kontsthetics.mixin.client;


import ivory.kontsthetics.client.renderer.ChainedRenderFeature;
import ivory.kontsthetics.mixin.client.accessor.LivingEntityRendererAccessor;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PlayerEntityRenderer.class)
public class ChainRendererMixin {

    @Inject(method = "<init>", at = @At("TAIL"))
    private void addCustomFeature(EntityRendererFactory.Context context, boolean slim, CallbackInfo ci) {

        Object self = this;

        LivingEntityRendererAccessor<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> accessor =
                (LivingEntityRendererAccessor<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>>) self;

        accessor.invokeAddFeature(new ChainedRenderFeature((PlayerEntityRenderer)(Object)this));
    }
}