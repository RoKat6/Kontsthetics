package ivory.kontsthetics.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.network.ClientPlayerEntity.class)
public class ClientPlayerEntityMixin {

    @Inject(method = "tickMovement", at = @At("HEAD"), cancellable = true)
    private void kontsthetics$lockMovement(CallbackInfo ci) {
        var player = (net.minecraft.client.network.ClientPlayerEntity)(Object)this;

        if (ivory.kontsthetics.client.ChainedState.isChained(player.getUuid())) {
            ci.cancel();
        }
    }
}