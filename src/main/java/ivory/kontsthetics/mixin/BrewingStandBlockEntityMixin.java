package ivory.kontsthetics.mixin;

import net.minecraft.block.entity.BrewingStandBlockEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.collection.DefaultedList;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BrewingStandBlockEntity.class)
public abstract class BrewingStandBlockEntityMixin {
    @Inject(method = "isValid(ILnet/minecraft/item/ItemStack;)Z", at = @At("HEAD"), cancellable = true)
    private void kontsthetics$allowMilkBuckets(int slot, ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (slot >= 0 && slot <= 2 && stack.isOf(Items.MILK_BUCKET)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "craft(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/util/collection/DefaultedList;)V", at = @At("HEAD"))
    private static void kontsthetics$returnBuckets(World world, BlockPos pos, DefaultedList<ItemStack> slots, CallbackInfo ci) {
        if (world.isClient || !slots.get(3).isOf(Items.GUNPOWDER)) return;

        int bucketCount = 0;

        for (int slot = 0; slot < 3; slot++) {
            if (slots.get(slot).isOf(Items.MILK_BUCKET)) {
                bucketCount += slots.get(slot).getCount();
            }
        }

        if (bucketCount > 0) {
            world.spawnEntity(new ItemEntity(world, pos.getX() + 0.5, pos.getY() + 1.0, pos.getZ() + 0.5, new ItemStack(Items.BUCKET, bucketCount)));
        }
    }
}
// Doesnt even work :(