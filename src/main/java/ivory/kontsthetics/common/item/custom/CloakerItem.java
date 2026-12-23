package ivory.kontsthetics.common.item.custom;

import ivory.kontsthetics.common.effect.ModStatusEffects;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

public class CloakerItem extends Item {
    public CloakerItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!world.isClient) {
            user.addStatusEffect(new StatusEffectInstance(ModStatusEffects.CLOAKER, 1200, 0, false, false, false));
            if (!user.getAbilities().creativeMode) stack.decrement(1);
            user.sendMessage(Text.literal("Cloaker active for 60 seconds."), true);
        }
        return TypedActionResult.success(stack, world.isClient);
    }
}
