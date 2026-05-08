package ivory.kontsthetics.client.renderer;

import ivory.kontsthetics.client.ChainedState;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

public class ChainRenderer {

    public static void init() {
        WorldRenderEvents.AFTER_ENTITIES.register(context -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.world == null) return;

            MatrixStack matrices = context.matrixStack();
            VertexConsumerProvider consumers = context.consumers();

            Vec3d camPos = context.camera().getPos();

            matrices.push();
            matrices.translate(-camPos.x, -camPos.y, -camPos.z);

            for (var player : client.world.getPlayers()) {
                if (!ChainedState.isChained(player.getUuid())) continue;

                renderChains(player, matrices, consumers, client);
            }

            matrices.pop();
        });
    }

    private static void renderChains(net.minecraft.entity.player.PlayerEntity player,
                                     MatrixStack matrices,
                                     VertexConsumerProvider consumers,
                                     MinecraftClient client) {

        Vec3d base = player.getLerpedPos(client.getTickDelta());
        float yaw = player.getYaw() * ((float)Math.PI / 180f);

        Vec3d leftArm = base.add(rotateY(new Vec3d(-0.4, 1.2, 0), yaw));
        Vec3d rightArm = base.add(rotateY(new Vec3d(0.4, 1.2, 0), yaw));

        Vec3d leftFoot = base.add(rotateY(new Vec3d(-0.25, 0.1, 0), yaw));
        Vec3d rightFoot = base.add(rotateY(new Vec3d(0.25, 0.1, 0), yaw));

        Vec3d skyLeft = leftArm.add(0.8, 5, 0.8);
        Vec3d skyRight = rightArm.add(-0.8, 5, -0.8);

        Vec3d skyLeftFoot = leftFoot.add(0.4, 5, 0.4);
        Vec3d skyRightFoot = rightFoot.add(-0.4, 5, -0.4);

        renderKnotChain(matrices, consumers, leftArm, skyLeft, 18, yaw);
        renderKnotChain(matrices, consumers, rightArm, skyRight, 18, yaw);

        renderChain(matrices, consumers, leftFoot, skyLeftFoot, 14);
        renderChain(matrices, consumers, rightFoot, skyRightFoot, 14);
    }

    private static void renderKnotChain(MatrixStack matrices,
                                        VertexConsumerProvider consumers,
                                        Vec3d start,
                                        Vec3d end,
                                        int segments,
                                        float yaw) {

        Vec3d dir = end.subtract(start).normalize();

        Vec3d up = new Vec3d(0, 1, 0);

        Vec3d side = dir.crossProduct(up);
        if (side.lengthSquared() < 0.001) {
            side = new Vec3d(1, 0, 0);
        }
        side = side.normalize();

        Vec3d forward = dir.crossProduct(side).normalize();

        VertexConsumer vc = consumers.getBuffer(RenderLayer.getDebugQuads());

        Vec3d prev = start;

        for (int i = 1; i <= segments; i++) {

            double t = i / (double) segments;

            Vec3d point;

            if (t < 0.2) {

                double knotT = t / 0.2;

                double angle = knotT * Math.PI * 6;

                double radius = 0.18 * (1.0 - knotT);

                Vec3d circle =
                        side.multiply(Math.cos(angle) * radius)
                                .add(forward.multiply(Math.sin(angle) * radius));

                point = start.add(circle).add(dir.multiply(0.25 * knotT));

            } else {
                double nt = (t - 0.2) / 0.8;

                Vec3d base = start.lerp(end, nt);

                double sag = Math.sin(nt * Math.PI) * 0.6;
                base = base.add(0, -sag, 0);

                point = base;
            }

            float size = 0.03f;

            Vec3d a = point.add(side.multiply(size));
            Vec3d b = point.add(side.multiply(-size));

            Vec3d pa = prev.add(side.multiply(size));
            Vec3d pb = prev.add(side.multiply(-size));

            renderQuad(vc, matrices, pa, pb, b, a);

            prev = point;
        }
    }

    private static void renderChain(MatrixStack matrices,
                                    VertexConsumerProvider consumers,
                                    Vec3d start,
                                    Vec3d end,
                                    int segments) {

        VertexConsumer vc = consumers.getBuffer(RenderLayer.getDebugQuads());

        Vec3d prev = start;

        for (int i = 1; i <= segments; i++) {

            double t = i / (double) segments;

            Vec3d center = start.lerp(end, t);

            double sag = Math.sin(t * Math.PI) * 0.6;
            center = center.add(0, -sag, 0);

            Vec3d dir = end.subtract(start).normalize();
            Vec3d up = new Vec3d(0, 1, 0);

            Vec3d side = dir.crossProduct(up);
            if (side.lengthSquared() < 0.001) {
                side = new Vec3d(1, 0, 0);
            }
            side = side.normalize();

            float size = 0.03f;

            Vec3d a = center.add(side.multiply(size));
            Vec3d b = center.add(side.multiply(-size));

            Vec3d prevA = prev.add(side.multiply(size));
            Vec3d prevB = prev.add(side.multiply(-size));

            renderQuad(vc, matrices, prevA, prevB, b, a);

            prev = center;
        }
    }

    private static void renderQuad(VertexConsumer vc,
                                   MatrixStack matrices,
                                   Vec3d a,
                                   Vec3d b,
                                   Vec3d c,
                                   Vec3d d) {

        MatrixStack.Entry entry = matrices.peek();

        vc.vertex(entry.getPositionMatrix(), (float)a.x, (float)a.y, (float)a.z)
                .color(200, 200, 200, 255)
                .next();

        vc.vertex(entry.getPositionMatrix(), (float)b.x, (float)b.y, (float)b.z)
                .color(200, 200, 200, 255)
                .next();

        vc.vertex(entry.getPositionMatrix(), (float)c.x, (float)c.y, (float)c.z)
                .color(200, 200, 200, 255)
                .next();

        vc.vertex(entry.getPositionMatrix(), (float)d.x, (float)d.y, (float)d.z)
                .color(200, 200, 200, 255)
                .next();
    }

    private static Vec3d rotateY(Vec3d vec, float yaw) {
        double cos = Math.cos(yaw);
        double sin = Math.sin(yaw);

        return new Vec3d(
                vec.x * cos - vec.z * sin,
                vec.y,
                vec.x * sin + vec.z * cos
        );
    }
}