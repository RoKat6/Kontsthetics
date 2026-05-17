package ivory.kontsthetics.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(net.minecraft.client.Mouse.class)
public class MouseMixin {

    @Inject(method = "updateMouse", at = @At("HEAD"), cancellable = true)
    private void kontsthetics$lockMouse(CallbackInfo ci) {
        var player = net.minecraft.client.MinecraftClient.getInstance().player;
        if (player == null) return;

        if (ivory.kontsthetics.client.ChainedState.isChained(player.getUuid())) {
            ci.cancel();
        }
    }
}