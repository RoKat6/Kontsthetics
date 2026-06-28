package ivory.kontsthetics.common.particle.particles;

import net.minecraft.client.particle.ParticleTextureSheet;
import net.minecraft.client.particle.SpriteBillboardParticle;
import net.minecraft.client.particle.SpriteProvider;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;

public class FixedRotationParticle extends SpriteBillboardParticle {

    private float nx = 0, ny = 1, nz = 0;

    protected FixedRotationParticle(ClientWorld world,
                                    double x, double y, double z,
                                    double velocityX, double velocityY, double velocityZ,
                                    SpriteProvider sprites) {
        super(world, x, y, z, velocityX, velocityY, velocityZ);

        this.setSprite(sprites);

        this.maxAge = 40;
        this.gravityStrength = 0.0F;

        this.velocityX = 0;
        this.velocityY = 0;
        this.velocityZ = 0;
    }

    public void setNormal(double dx, double dy, double dz) {
        float len = (float)Math.sqrt(dx*dx + dy*dy + dz*dz);
        if (len == 0) return;

        this.nx = (float)(dx / len);
        this.ny = (float)(dy / len);
        this.nz = (float)(dz / len);
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void buildGeometry(VertexConsumer vc, Camera camera, float tickDelta) {

        float minU = this.getMinU();
        float maxU = this.getMaxU();
        float minV = this.getMinV();
        float maxV = this.getMaxV();

        float size = this.getSize(tickDelta);
        float half = size * 0.5F;

        float cx = (float)(this.x - camera.getPos().x);
        float cy = (float)(this.y - camera.getPos().y);
        float cz = (float)(this.z - camera.getPos().z);

        float cos = (float)Math.cos(angle);
        float sin = (float)Math.sin(angle);

        float ux = 0, uy = 1, uz = 0;

        float fx = nx, fy = ny, fz = nz;

        float rx = fy * uz - fz * uy;
        float ry = fz * ux - fx * uz;
        float rz = fx * uy - fy * ux;

        float rLen = (float)Math.sqrt(rx*rx + ry*ry + rz*rz);
        if (rLen < 0.0001f) {
            rx = 1; ry = 0; rz = 0;
        } else {
            rx /= rLen;
            ry /= rLen;
            rz /= rLen;
        }

        ux = ry * fz - rz * fy;
        uy = rz * fx - rx * fz;
        uz = rx * fy - ry * fx;

        float rrx = rx * cos + ux * sin;
        float rry = ry * cos + uy * sin;
        float rrz = rz * cos + uz * sin;

        float urx = ux * cos - rx * sin;
        float ury = uy * cos - ry * sin;
        float urz = uz * cos - rz * sin;

        int light = this.getBrightness(tickDelta);

        addVertex(vc, cx, cy, cz,
                -rrx * half - urx * half,
                -rry * half - ury * half,
                -rrz * half - urz * half,
                minU, maxV, light);

        addVertex(vc, cx, cy, cz,
                -rrx * half + urx * half,
                -rry * half + ury * half,
                -rrz * half + urz * half,
                minU, minV, light);

        addVertex(vc, cx, cy, cz,
                rrx * half + urx * half,
                rry * half + ury * half,
                rrz * half + urz * half,
                maxU, minV, light);

        addVertex(vc, cx, cy, cz,
                rrx * half - urx * half,
                rry * half - ury * half,
                rrz * half - urz * half,
                maxU, maxV, light);
    }

    private void addVertex(VertexConsumer vc,
                           float cx, float cy, float cz,
                           float ox, float oy, float oz,
                           float u, float v,
                           int light) {

        vc.vertex(cx + ox, cy + oy, cz + oz)
                .texture(u, v)
                .color(red, green, blue, alpha)
                .light(light)
                .next();
    }

    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }
}