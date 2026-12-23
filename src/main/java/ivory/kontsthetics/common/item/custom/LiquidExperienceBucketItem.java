package ivory.kontsthetics.common.item.custom;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.BucketItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;

public class LiquidExperienceBucketItem extends BucketItem {
    public LiquidExperienceBucketItem(net.minecraft.fluid.Fluid fluid, Settings settings) {
        super(fluid, settings);
    }

    @Override
    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity target, Hand hand) {
        if (!(target instanceof PlayerEntity player)) return ActionResult.PASS;
        if (user.getWorld().isClient) return ActionResult.SUCCESS;
        player.addExperience(100);
        user.getWorld().playSound(null, target.getX(), target.getY(), target.getZ(), SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, SoundCategory.PLAYERS, 0.8F, 1.0F);
        if (!user.getAbilities().creativeMode) {
            stack.decrement(1);
            user.giveItemStack(new ItemStack(Items.BUCKET));
        }
        return ActionResult.SUCCESS;
    }
}