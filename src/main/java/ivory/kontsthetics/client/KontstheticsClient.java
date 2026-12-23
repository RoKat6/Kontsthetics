package ivory.kontsthetics.client;

import com.google.common.base.Suppliers;
import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;
import ivory.kontsthetics.client.networking.ClientNetworking;
import ivory.kontsthetics.client.renderer.CameraShakeHandler;
import ivory.kontsthetics.client.renderer.KontstheticsModels;
import ivory.kontsthetics.client.renderer.ScreenFlashHandler;
import ivory.kontsthetics.common.block.ModBlocks;
import ivory.kontsthetics.client.keybind.ModKeybinds;
import ivory.kontsthetics.common.entity.ModEntities;
import ivory.kontsthetics.common.item.ModItems;
import ivory.kontsthetics.common.item.custom.BrokenPrototypeItem;
import ivory.kontsthetics.common.item.custom.PrototypeItem;
import ivory.kontsthetics.common.fluid.ModFluids;
import ivory.kontsthetics.common.network.C2S.ScreenFlashS2CPacket;
import ivory.kontsthetics.common.network.S2C.CameraShakeS2CPacket;
import ivory.kontsthetics.common.particle.KontstheticsParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderHandlerRegistry;
import net.fabricmc.fabric.api.client.render.fluid.v1.SimpleFluidRenderHandler;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.util.Identifier;

public class KontstheticsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModKeybinds.init();
        KontstheticsParticles.initClient(ParticleFactoryRegistry.getInstance());
        ClientNetworking.init();
        KontstheticsModels.init();

        EntityRendererRegistry.register(ModEntities.SPLASH_MILK, FlyingItemEntityRenderer::new);

        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BROKEN_COMMAND_BLOCK, RenderLayer.getCutout());

        AccessoriesRendererRegistry.registerRenderer(ModItems.PROTOTYPE, Suppliers.memoize(() -> PrototypeItem.getRenderer().get()));
        AccessoriesRendererRegistry.registerRenderer(ModItems.BROKEN_PROTOTYPE, Suppliers.memoize(() -> BrokenPrototypeItem.getRenderer().get()));

        ClientTickEvents.END_CLIENT_TICK.register(client -> CameraShakeHandler.tick());

        HudRenderCallback.EVENT.register((matrices, tickDelta) -> {
            ScreenFlashHandler.tick();
            ScreenFlashHandler.render(matrices.getMatrices());
        });

        ClientPlayNetworking.registerGlobalReceiver(ScreenFlashS2CPacket.TYPE, (packet, player, sender) -> {
            ScreenFlashHandler.trigger(packet.duration());
        });

        ClientPlayNetworking.registerGlobalReceiver(CameraShakeS2CPacket.TYPE, (packet, player, sender) -> {
            CameraShakeHandler.shake(packet.strength(), packet.duration());
        });

        FluidRenderHandlerRegistry.INSTANCE.register(ModFluids.LIQUID_EXPERIENCE_STILL, ModFluids.LIQUID_EXPERIENCE_FLOWING, new SimpleFluidRenderHandler(new Identifier("kontsthetics", "block/liquid_experience_still"), new Identifier("kontsthetics", "block/liquid_experience_flowing"), 0xFFFFFFFF));

        BlockRenderLayerMap.INSTANCE.putFluids(RenderLayer.getTranslucent(), ModFluids.LIQUID_EXPERIENCE_STILL, ModFluids.LIQUID_EXPERIENCE_FLOWING);
    }
}