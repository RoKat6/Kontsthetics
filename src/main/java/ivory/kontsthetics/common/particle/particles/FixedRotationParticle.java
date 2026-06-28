package ivory.kontsthetics.common.particle.particles;

import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;

public class FixedRotationParticle extends SpriteBillboardParticle {

    protected FixedRotationParticle(ClientWorld world, double x, double y, double z,
                                    double velocityX, double velocityY, double velocityZ,
                                    SpriteProvider sprites) {
        super(world, x, y, z, velocityX, velocityY, velocityZ);

        this.setSprite(sprites);
        this.maxAge = 40;
        this.gravityStrength = 0.0f;

        this.velocityX = 0;
        this.velocityY = 0;
        this.velocityZ = 0;
    }

    @Override
    public void buildGeometry(VertexConsumer vc, Camera camera, float tickDelta) {

        float minU = this.getMinU();
        float maxU = this.getMaxU();
        float minV = this.getMinV();
        float maxV = this.getMaxV();

        float size = this.getSize(tickDelta);
        float x = (float)(this.x - camera.getPos().x);
        float y = (float)(this.y - camera.getPos().y);
        float z = (float)(this.z - camera.getPos().z);

        float half = size * 0.5f;

        float y1 = y - half;
        float y2 = y + half;
        float x1 = x - half;
        float x2 = x + half;

        int light = this.getBrightness(tickDelta);

        vc.vertex(x1, y1, z).texture(minU, maxV).color(red, green, blue, alpha).light(light).next();
        vc.vertex(x1, y2, z).texture(minU, minV).color(red, green, blue, alpha).light(light).next();
        vc.vertex(x2, y2, z).texture(maxU, minV).color(red, green, blue, alpha).light(light).next();
        vc.vertex(x2, y1, z).texture(maxU, maxV).color(red, green, blue, alpha).light(light).next();

        vc.vertex(x2, y1, z).texture(minU, maxV).color(red, green, blue, alpha).light(light).next();
        vc.vertex(x2, y2, z).texture(minU, minV).color(red, green, blue, alpha).light(light).next();
        vc.vertex(x1, y2, z).texture(maxU, minV).color(red, green, blue, alpha).light(light).next();
        vc.vertex(x1, y1, z).texture(maxU, maxV).color(red, green, blue, alpha).light(light).next();
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }
}