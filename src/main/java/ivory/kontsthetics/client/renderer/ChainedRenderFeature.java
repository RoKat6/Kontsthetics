package ivory.kontsthetics.client.renderer;

import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.components.KontstheticsComponents;
import ivory.kontsthetics.common.components.components.ChainedComponent;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3f;
import org.joml.Matrix4f;

public class ChainedRenderFeature extends FeatureRenderer<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> {

    private static final Identifier CHAIN_TEXTURE = Kontsthetics.id("textures/entity/chain.png");

    public ChainedRenderFeature(FeatureRendererContext<AbstractClientPlayerEntity, PlayerEntityModel<AbstractClientPlayerEntity>> context) {
        super(context);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, AbstractClientPlayerEntity player, float limbAngle, float limbDistance, float tickDelta, float animationProgress, float headYaw, float headPitch) {
        VertexConsumer buffer = vertexConsumers.getBuffer(
                RenderLayer.getEntityCutoutNoCull(CHAIN_TEXTURE)
        );


        float time = player.age + tickDelta;

        ChainedComponent chainedComponent = KontstheticsComponents.CHAINED.get(player);
        if(!(chainedComponent.isChained())) return;

        matrices.push();


        renderChainLinks(matrices, buffer, light, time, 0.3f, 6, -0.6f, 0.05f); // Halo
        renderChainLinks(matrices, buffer, light, time, 0.2f, 6, 0.002f, -0.05f); // Neck
        renderChainLinks(matrices, buffer, light, time, 0.5f, 14, 0.4f, 0.1f); // Waist
        renderChainLinks(matrices, buffer, light, time, 0.3f, 9, 0.9f, -0.02f); // Legs

        matrices.pop();
    }

    private void renderChainLinks(MatrixStack matrices, VertexConsumer buffer, int light, float time, float radius, int segments, float yOffset, float speed) {
        matrices.push();

        matrices.translate(0.0, yOffset, 0.0);

        for (int i = 0; i < segments; i++) {

            float angle = (float) ((2.0 * Math.PI * i / segments) + time * speed);

            float x = (float) Math.cos(angle) * radius;
            float z = (float) Math.sin(angle) * radius;

            matrices.push();

            matrices.translate(x, 0.0, z);

            Vec3d dir = new Vec3d(-x, 0.0, -z).normalize();
            float yaw = (float) Math.atan2(dir.z, dir.x);

            matrices.multiply(RotationAxis.POSITIVE_Y.rotation(-yaw));
            matrices.multiply(RotationAxis.POSITIVE_X.rotationDegrees(90.0F));

            renderQuad(matrices, buffer, light);

            matrices.pop();
        }

        matrices.pop();
    }

    private void renderQuad(MatrixStack matrices,
                            VertexConsumer buffer,
                            int light) {

        MatrixStack.Entry entry = matrices.peek();
        Matrix4f model = entry.getPositionMatrix();
        Matrix3f normal = entry.getNormalMatrix();

        float size = 0.25f;

        buffer.vertex(model, -size, -size, 0)
                .color(255, 255, 255, 255)
                .texture(0.0f, 1.0f)
                .overlay(OverlayTexture.DEFAULT_UV)
                .light(light)
                .normal(normal, 0, 0, 1)
                .next();

        // bottom-right
        buffer.vertex(model, size, -size, 0)
                .color(255, 255, 255, 255)
                .texture(1.0f, 1.0f)
                .overlay(OverlayTexture.DEFAULT_UV)
                .light(light)
                .normal(normal, 0, 0, 1)
                .next();

        // top-right
        buffer.vertex(model, size, size, 0)
                .color(255, 255, 255, 255)
                .texture(1.0f, 0.0f)
                .overlay(OverlayTexture.DEFAULT_UV)
                .light(light)
                .normal(normal, 0, 0, 1)
                .next();

        // top-left
        buffer.vertex(model, -size, size, 0)
                .color(255, 255, 255, 255)
                .texture(0.0f, 0.0f)
                .overlay(OverlayTexture.DEFAULT_UV)
                .light(light)
                .normal(normal, 0, 0, 1)
                .next();
    }
}
