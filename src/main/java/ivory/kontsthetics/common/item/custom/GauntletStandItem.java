package ivory.kontsthetics.common.item.custom;

import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class GauntletStandItem extends Item {
    public GauntletStandItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        World world = context.getWorld();
        if (world.isClient) return ActionResult.SUCCESS;
        BlockPos pos = context.getBlockPos().offset(context.getSide());
        if (!world.getBlockState(pos).getCollisionShape(world, pos).isEmpty()) return ActionResult.FAIL;
        ArmorStandEntity stand = new ArmorStandEntity(world, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5);
        stand.setShowArms(true);
        stand.setHideBasePlate(false);
        if (context.getPlayer() != null) {
            stand.setYaw(context.getPlayer().getYaw());
            stand.setHeadYaw(context.getPlayer().getYaw());
        }
        if (!world.spawnEntity(stand)) return ActionResult.FAIL;
        if (context.getPlayer() == null || !context.getPlayer().getAbilities().creativeMode)
            context.getStack().decrement(1);
        return ActionResult.CONSUME;
    }
}