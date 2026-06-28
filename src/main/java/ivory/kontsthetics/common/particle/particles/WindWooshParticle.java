package ivory.kontsthetics.common.particle.particles;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleFactory;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DefaultParticleType;

public class WindWooshParticle extends FixedRotationParticle {
    private final float startScale;
    private final float endScale;

    protected WindWooshParticle(ClientWorld world, double x, double y, double z, double velocityX, double velocityY, double velocityZ, SpriteProvider sprites, float startScale, float endScale) {
        super(world, x, y, z, velocityX, velocityY, velocityZ, sprites);

        this.startScale = startScale;
        this.endScale = endScale;
        this.y = y + 0.01;
        this.maxAge = 10;

        this.scale = startScale;
    }

    @Override
    public void tick() {
        super.tick();

        float t = (float) this.age / this.maxAge;
        this.scale = startScale + (endScale - startScale) * t;

        fadeOut();
    }


    private void fadeOut() {
        this.alpha = 1.0f - ((float) this.age / (float) this.maxAge);
    }

    @Environment(EnvType.CLIENT)
    public static class Factory implements ParticleFactory<DefaultParticleType> {
        private final SpriteProvider sprites;

        public Factory(SpriteProvider spriteSet) {
            this.sprites = spriteSet;
        }

        public Particle createParticle(DefaultParticleType particleType, ClientWorld world, double x, double y, double z,
                                       double dx, double dy, double dz) {
            return new WindWooshParticle(world, x, y, z, dx,dy, dz, sprites, 1f, 15f);
        }
    }
}
