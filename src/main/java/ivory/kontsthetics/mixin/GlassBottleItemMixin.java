package ivory.kontsthetics.mixin;

import ivory.kontsthetics.common.enchantment.KontstheticsEnchantments;
import ivory.kontsthetics.common.item.ModItems;
import ivory.kontsthetics.common.sound.ModSounds;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.GlassBottleItem;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import net.minecraft.world.border.WorldBorder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(GlassBottleItem.class)
public abstract class GlassBottleItemMixin {

    @Inject(method = "use", at = @At("HEAD"), cancellable = true)
    private void onUse(World world, PlayerEntity user, Hand hand, CallbackInfoReturnable<TypedActionResult<ItemStack>> cir) {

        ItemStack stack = user.getStackInHand(hand);

        if (!world.isClient) {

            WorldBorder border = world.getWorldBorder();

            double distance = border.getDistanceInsideBorder(user.getX(), user.getZ());

            if (distance <= 1.5) {
                boolean hasContaining = EnchantmentHelper.getLevel(KontstheticsEnchantments.CONTAINING, stack) > 0;

                if (hasContaining) {

                    ItemStack result = new ItemStack(ModItems.BOTTLED_BORDER_REMNANT, stack.getCount());

                    if (stack.hasNbt()) {
                        result.setNbt(stack.getNbt().copy());
                    }

                    user.setStackInHand(hand, result);

                    world.playSound(null, user.getBlockPos(), ModSounds.BORDER_BOTTLE_FILL, SoundCategory.PLAYERS, 1.0F, 1.0F);

                    cir.setReturnValue(TypedActionResult.success(result));
                }
            }
        }
    }
}