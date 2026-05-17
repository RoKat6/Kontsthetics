package ivory.kontsthetics.mixin.client;

import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyBinding.class)
public class KeyBindingMixin {

    @Inject(method = "setKeyPressed", at = @At("HEAD"), cancellable = true)
    private static void kontsthetics$blockInput(InputUtil.Key key, boolean pressed, CallbackInfo ci) {
        var player = net.minecraft.client.MinecraftClient.getInstance().player;
        if (player == null) return;

        if (ivory.kontsthetics.client.ChainedState.isChained(player.getUuid())) {
            ci.cancel();
        }
    }
}