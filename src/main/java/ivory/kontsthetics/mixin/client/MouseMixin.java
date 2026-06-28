package ivory.kontsthetics.mixin.client;

import ivory.kontsthetics.common.components.KontstheticsComponents;
import ivory.kontsthetics.common.components.components.ChainedComponent;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Mouse.class)
public class MouseMixin {

    @Inject(method = "updateMouse", at = @At("HEAD"), cancellable = true)
    private void kontsthetics$lockMouse(CallbackInfo ci) {
        var player = MinecraftClient.getInstance().player;
        if (player == null) return;

        KontstheticsComponents.CHAINED.maybeGet(player).ifPresent(comp -> {
            if (comp.isChained()) ci.cancel();
        });
    }
}