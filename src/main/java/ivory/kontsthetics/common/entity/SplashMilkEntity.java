package ivory.kontsthetics.common.entity;

import ivory.kontsthetics.common.effect.ModStatusEffects;
import ivory.kontsthetics.common.item.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class SplashMilkEntity extends ThrownItemEntity {
    public SplashMilkEntity(EntityType<? extends SplashMilkEntity> type, World world) {
        super(type, world);
    }

    public SplashMilkEntity(World world, LivingEntity owner) {
        super(ModEntities.SPLASH_MILK, owner, world);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.SPLASH_MILK;
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (getWorld().isClient) return;
        for (Entity entity : getWorld().getOtherEntities(this, getBoundingBox().expand(4.0, 2.0, 4.0), target -> target instanceof LivingEntity)) {
            if (entity instanceof LivingEntity living && entity.squaredDistanceTo(this) <= 16.0 && !living.hasStatusEffect(ModStatusEffects.CLOAKER)) {
                living.clearStatusEffects();
            }
        }
        getWorld().sendEntityStatus(this, (byte) 3);
        discard();
    }

    @Override
    public void handleStatus(byte status) {
        if (status == 3) {
            for (int i = 0; i < 16; i++) {
                double x = getX() + (random.nextDouble() - 0.5) * 2.0;
                double y = getY() + random.nextDouble() * 1.2;
                double z = getZ() + (random.nextDouble() - 0.5) * 2.0;
                getWorld().addParticle(ParticleTypes.SPLASH, x, y, z, 0.0, 0.05, 0.0);
            }
        } else {
            super.handleStatus(status);
        }
    }
}