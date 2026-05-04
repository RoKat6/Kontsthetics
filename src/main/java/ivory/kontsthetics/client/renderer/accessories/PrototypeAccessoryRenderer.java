package ivory.kontsthetics.client.renderer.accessories;

import io.wispforest.accessories.api.client.SimpleAccessoryRenderer;
import io.wispforest.accessories.api.slot.SlotReference;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.model.EntityModel;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.math.RotationAxis;

public class PrototypeAccessoryRenderer implements SimpleAccessoryRenderer {
    @Override
    public <M extends LivingEntity> void render(ItemStack stack, SlotReference reference, MatrixStack matrices, EntityModel<M> model, VertexConsumerProvider multiBufferSource, int light, float limbSwing, float limbSwingAmount, float partialTicks, float ageInTicks, float netHeadYaw, float headPitch) {
        matrices.push();
        align(stack, reference, model, matrices);

        MinecraftClient.getInstance().getItemRenderer().renderItem(
                stack,
                ModelTransformationMode.THIRD_PERSON_RIGHT_HAND,
                light,
                OverlayTexture.DEFAULT_UV,
                matrices,
                multiBufferSource,
                MinecraftClient.getInstance().world,
                0
        );

        matrices.pop();
    }

    @Override
    public boolean shouldRenderInFirstPerson(Arm arm, ItemStack stack, SlotReference reference) {
        return true;
    }

    @Override
    public <M extends LivingEntity> void renderOnFirstPerson(Arm arm, ItemStack stack, SlotReference reference, MatrixStack matrices, EntityModel<M> model, VertexConsumerProvider multiBufferSource, int light) {
        SimpleAccessoryRenderer.super.renderOnFirstPerson(arm, stack, reference, matrices, model, multiBufferSource, light);
    }

    @Override
    public <M extends LivingEntity> void align(ItemStack itemStack, SlotReference slotReference, EntityModel<M> entityModel, MatrixStack matrixStack) {

        if (entityModel instanceof PlayerEntityModel<?> playerModel && slotReference.entity() instanceof AbstractClientPlayerEntity player) {
            playerModel.rightArm.rotate(matrixStack);

            boolean slim = "slim".equals(player.getModel());

            float xOffset = slim ? -0.03F : -0.1F;
            float scaleOffset = slim ? 1f : 1.2f;

            matrixStack.translate(xOffset, 0.63f, -0.12F);

            matrixStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(-90.0F));
            matrixStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(180.0F));

            matrixStack.scale(scaleOffset, 1f, scaleOffset - (slim ? 0.0f : 0.1f));
        }
    }
}
