    package ivory.kontsthetics.client.renderer;

    import com.mojang.blaze3d.systems.RenderSystem;
    import net.minecraft.client.MinecraftClient;
    import net.minecraft.client.render.*;
    import net.minecraft.client.util.math.MatrixStack;

    public class ScreenFlashHandler {
        private static int remainingTicks = 0;
        private static float alpha = 0f;


        public static void trigger(int seconds) {
            remainingTicks = seconds * 20;
            alpha = 1.0f;
        }

        public static void tick() {
            if (remainingTicks > 0) {
                remainingTicks--;
                alpha = 1.0f;
                return;
            }

            if (alpha > 0f) {
                alpha -= 0.05f;
                if (alpha < 0f) alpha = 0f;
            }
        }
        public static void render(MatrixStack matrices) {
            if (alpha <= 0f) return;

            MinecraftClient client = MinecraftClient.getInstance();
            if (client.getWindow() == null) return;

            RenderSystem.disableDepthTest();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();

            RenderSystem.setShader(GameRenderer::getPositionColorProgram);

            int w = client.getWindow().getScaledWidth();
            int h = client.getWindow().getScaledHeight();

            Tessellator tess = Tessellator.getInstance();
            BufferBuilder buffer = tess.getBuffer();

            buffer.begin(VertexFormat.DrawMode.QUADS, VertexFormats.POSITION_COLOR);

            buffer.vertex(0, h, 0).color(1f, 1f, 1f, alpha).next();
            buffer.vertex(w, h, 0).color(1f, 1f, 1f, alpha).next();
            buffer.vertex(w, 0, 0).color(1f, 1f, 1f, alpha).next();
            buffer.vertex(0, 0, 0).color(1f, 1f, 1f, alpha).next();

            BufferRenderer.drawWithGlobalProgram(buffer.end());

            RenderSystem.disableBlend();
            RenderSystem.enableDepthTest();
        }
    }
