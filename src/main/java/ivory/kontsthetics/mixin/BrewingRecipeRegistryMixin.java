package ivory.kontsthetics.mixin;

import ivory.kontsthetics.common.item.ModItems;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.recipe.BrewingRecipeRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BrewingRecipeRegistry.class)
public abstract class BrewingRecipeRegistryMixin {
    @Inject(method = "hasRecipe(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Z", at = @At("HEAD"), cancellable = true)
    private static void kontsthetics$milkRecipe(ItemStack input, ItemStack ingredient, CallbackInfoReturnable<Boolean> cir) {
        if (input.isOf(Items.MILK_BUCKET) && ingredient.isOf(Items.GUNPOWDER)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "craft(Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemStack;)Lnet/minecraft/item/ItemStack;", at = @At("HEAD"), cancellable = true)
    private static void kontsthetics$craftMilk(ItemStack ingredient, ItemStack input, CallbackInfoReturnable<ItemStack> cir) {
        if (input.isOf(Items.MILK_BUCKET) && ingredient.isOf(Items.GUNPOWDER)) {
            cir.setReturnValue(new ItemStack(ModItems.SPLASH_MILK));
        }
    }
}
// Doesnt even work :(