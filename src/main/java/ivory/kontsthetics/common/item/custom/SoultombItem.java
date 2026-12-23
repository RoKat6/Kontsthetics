package ivory.kontsthetics.common.item.custom;

import ivory.kontsthetics.common.effect.ModStatusEffects;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class SoultombItem extends Item {
    private static final String TARGET_KEY = "SoultombTarget";

    public SoultombItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity target, Hand hand) {
        if (user.getWorld().isClient) return ActionResult.SUCCESS;
        if (stack.getOrCreateNbt().contains(TARGET_KEY) || target == user || target.hasStatusEffect(ModStatusEffects.CLOAKER)) {
            user.sendMessage(Text.literal("That target cannot be bound."), true);
            return ActionResult.FAIL;
        }
        NbtCompound nbt = stack.getOrCreateNbt();
        nbt.putUuid(TARGET_KEY, target.getUuid());
        nbt.putString("TargetDimension", target.getWorld().getRegistryKey().getValue().toString());
        nbt.putDouble("TargetX", target.getX());
        nbt.putDouble("TargetY", target.getY());
        nbt.putDouble("TargetZ", target.getZ());
        user.sendMessage(Text.literal("Soultomb bound to " + target.getName().getString() + "."), true);
        return ActionResult.SUCCESS;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (world.isClient) return TypedActionResult.success(stack, true);
        NbtCompound nbt = stack.getNbt();
        if (nbt == null || !nbt.containsUuid(TARGET_KEY)) {
            user.sendMessage(Text.literal("The Soultomb has no assigned target."), true);
            return TypedActionResult.fail(stack);
        }
        if (!nbt.getString("TargetDimension").equals(world.getRegistryKey().getValue().toString())) {
            user.sendMessage(Text.literal("The assigned target is in another dimension."), true);
            return TypedActionResult.fail(stack);
        }

        Entity target = world instanceof ServerWorld serverWorld ? serverWorld.getEntity(nbt.getUuid(TARGET_KEY)) : null;
        if (target instanceof LivingEntity living && living.hasStatusEffect(ModStatusEffects.CLOAKER)) {
            user.sendMessage(Text.literal("The target is cloaked."), true);
            return TypedActionResult.fail(stack);
        }
        double x = target == null ? nbt.getDouble("TargetX") : target.getX();
        double y = target == null ? nbt.getDouble("TargetY") : target.getY();
        double z = target == null ? nbt.getDouble("TargetZ") : target.getZ();
        user.requestTeleport(x, y + 0.2, z);
        if (!user.getAbilities().creativeMode) stack.decrement(1);
        user.sendMessage(Text.literal("The Soultomb displaces you to its target."), true);
        return TypedActionResult.success(stack, false);
    }
}