package ivory.kontsthetics.mixin.client;

import ivory.kontsthetics.client.renderer.Kontsthetics3dModels;
import ivory.kontsthetics.mixin.client.accessor.ItemRendererAccessor;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.ModelIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.function.Function;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {
    @ModifyVariable(method = "renderItem", at = @At(value = "HEAD"), argsOnly = true)
    public BakedModel home_smp$renderItem(BakedModel value, ItemStack stack, ModelTransformationMode renderMode, boolean leftHanded, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        Item item = stack.getItem();

        Function<ModelTransformationMode, ModelIdentifier> function = Kontsthetics3dModels.MODEL_TRANSFORM_MAP.getOrDefault(item, mode -> null);
        ModelIdentifier modelIdentifier = function.apply(renderMode);
        if (modelIdentifier != null) {
            return ((ItemRendererAccessor) this).kontsthetics$getModels().getModelManager().getModel(modelIdentifier);
        }

        return value;
    }
}