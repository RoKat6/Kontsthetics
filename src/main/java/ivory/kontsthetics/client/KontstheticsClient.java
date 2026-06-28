package ivory.kontsthetics.client;

import com.google.common.base.Suppliers;
import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;
import ivory.kontsthetics.common.block.ModBlocks;
import ivory.kontsthetics.client.keybind.ModKeybinds;
import ivory.kontsthetics.client.renderer.ChainRenderer;
import ivory.kontsthetics.client.renderer.KontstheticsModels;
import ivory.kontsthetics.common.item.ModItems;
import ivory.kontsthetics.common.item.custom.PrototypeItem;
import ivory.kontsthetics.common.network.AnimationStartS2CPacket;
import ivory.kontsthetics.common.network.AnimationStopS2CPacket;
import ivory.kontsthetics.common.particle.KontstheticsParticles;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

public class KontstheticsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModKeybinds.init();
        KontstheticsParticles.initClient(ParticleFactoryRegistry.getInstance());

        BlockRenderLayerMap.INSTANCE.putBlock(ModBlocks.BROKEN_COMMAND_BLOCK, RenderLayer.getCutout());

        AccessoriesRendererRegistry.registerRenderer(ModItems.PROTOTYPE, Suppliers.memoize(() -> PrototypeItem.getRenderer().get()));

        ModelPredicateProviderRegistry.register(ModItems.PROTOTYPE, new Identifier("loaded"), (stack, world, entity, seed) -> {
            if (PrototypeItem.CORE_LOADED.isEmpty(stack)) return 0.0F;
            return PrototypeItem.CORE_LOADED.get(stack) ? 1.0F : 0.0F;
        });

        ModelPredicateProviderRegistry.register(
                ModItems.COMMAND_SCRAP,
                new Identifier("variant"),
                (stack, world, entity, seed) -> {
                    if (!stack.hasNbt()) return 0f;

                    return switch (stack.getNbt().getInt("variant")) {
                        case 1 -> 0.1f;
                        case 2 -> 0.2f;
                        case 3 -> 0.3f;
                        default -> 0f;
                    };
                }
        );

        KontstheticsModels.registerDefault3DItem(
                ModItems.PROTOTYPE
        );

        ChainedClientHandler.init();
        ChainRenderer.init();
        ChainedNetworkingClient.init();

        ClientPlayNetworking.registerGlobalReceiver(AnimationStartS2CPacket.TYPE, ((packet, player, sender) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            client.execute(() -> {
                if (client.world == null) return;
                AbstractClientPlayerEntity target = (AbstractClientPlayerEntity) client.world.getPlayerByUuid(packet.player());

                if (target == null) return;

                long elapsed = client.world.getTime() - packet.startTick();

                KontstheticsClientAnimation.play(target, packet.animation(), (int) elapsed);
            });
        }));
        ClientPlayNetworking.registerGlobalReceiver(
                AnimationStopS2CPacket.TYPE,
                (packet, player, sender) -> {
                    MinecraftClient client = MinecraftClient.getInstance();
                    client.execute(() -> {
                        if (client.world == null) return;

                        var target = client.world.getPlayerByUuid(packet.player());
                        if (!(target instanceof AbstractClientPlayerEntity p)) return;

                        KontstheticsClientAnimation.stop(p);
                    });
                }
        );
    }
}
