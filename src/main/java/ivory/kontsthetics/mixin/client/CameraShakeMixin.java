package ivory.kontsthetics.mixin.client;

import ivory.kontsthetics.client.renderer.CameraShakeHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Camera.class)
public class CameraShakeMixin {

    @Shadow private Vec3d pos;
    @Shadow private float yaw;
    @Shadow private float pitch;
    @Unique private static final Random random = Random.create();

    @Inject(method = "update", at = @At("TAIL"))
    private void home_smp$applyShake(BlockView area, Entity focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {


        if (!CameraShakeHandler.isShaking()) return;


        MinecraftClient client = MinecraftClient.getInstance();

        float strength = CameraShakeHandler.getStrength();
        strength *= client.options.getDistortionEffectScale().getValue();

        if (strength <= 0.0f) {
            return;
        }



        float dx = (random.nextFloat() - 0.5f) * strength * 0.25f;
        float dy = (random.nextFloat() - 0.5f) * strength * 0.25f;
        float dz = (random.nextFloat() - 0.5f) * strength * 0.25f;

        this.pos = this.pos.add(dx, dy, dz);

        float time = (focusedEntity.age + tickDelta) * 0.5f;

        this.yaw += MathHelper.sin(time * 7.0f) * strength;
        this.pitch += MathHelper.cos(time * 5.0f) * strength * 0.75f;
    }
}