package ivory.kontsthetics.common.item.custom;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.Comparator;
import java.util.Optional;

public class DisplacerItem extends Item {
    private static final String STORED_PROJECTILE = "StoredProjectile";

    public DisplacerItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (world.isClient) return TypedActionResult.success(stack, true);
        NbtCompound itemNbt = stack.getOrCreateNbt();

        if (itemNbt.contains(STORED_PROJECTILE, NbtElement.COMPOUND_TYPE)) {
            NbtCompound projectileNbt = itemNbt.getCompound(STORED_PROJECTILE).copy();
            projectileNbt.remove("UUID");
            projectileNbt.remove("UUIDMost");
            projectileNbt.remove("UUIDLeast");
            projectileNbt.putBoolean("inGround", false);
            Optional<Entity> loaded;
            try {
                loaded = EntityType.getEntityFromNbt(projectileNbt, world);
            } catch (RuntimeException exception) {
                loaded = Optional.empty();
            }
            if (loaded.isEmpty() || !(loaded.get() instanceof ProjectileEntity projectile)) {
                itemNbt.remove(STORED_PROJECTILE);
                user.sendMessage(Text.literal("The stored projectile could not be restored."), true);
                return TypedActionResult.fail(stack);
            }
            Vec3d look = user.getRotationVec(1.0F);
            Vec3d spawnPos = user.getEyePos().add(look.multiply(0.8));
            projectile.refreshPositionAndAngles(spawnPos.x, spawnPos.y, spawnPos.z, user.getYaw(), user.getPitch());
            projectile.setOwner(user);
            projectile.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 1.5F, 0.0F);
            if (!world.spawnEntity(projectile)) return TypedActionResult.fail(stack);
            itemNbt.remove(STORED_PROJECTILE);
            user.sendMessage(Text.literal("Projectile released."), true);
            return TypedActionResult.success(stack, false);
        }

        ProjectileEntity target = findProjectile(world, user);
        if (target == null) {
            user.sendMessage(Text.literal("No projectile in range."), true);
            return TypedActionResult.fail(stack);
        }
        NbtCompound projectileNbt = new NbtCompound();
        if (!target.saveNbt(projectileNbt)) return TypedActionResult.fail(stack);
        itemNbt.put(STORED_PROJECTILE, projectileNbt);
        target.discard();
        user.sendMessage(Text.literal("Projectile captured."), true);
        return TypedActionResult.success(stack, false);
    }

    private ProjectileEntity findProjectile(World world, PlayerEntity player) {
        Vec3d origin = player.getEyePos();
        Vec3d direction = player.getRotationVec(1.0F);
        Box searchBox = player.getBoundingBox().stretch(direction.multiply(8.0)).expand(1.0);
        return world.getEntitiesByClass(ProjectileEntity.class, searchBox, Entity::isAlive).stream().filter(projectile -> {
            Vec3d delta = projectile.getPos().subtract(origin);
            double along = delta.dotProduct(direction);
            if (along < 0.0 || along > 8.0) return false;
            Vec3d nearest = origin.add(direction.multiply(along));
            return nearest.squaredDistanceTo(projectile.getPos()) <= 1.0;
        }).min(Comparator.comparingDouble(projectile -> projectile.squaredDistanceTo(player))).orElse(null);
    }
}