package ivory.kontsthetics.client;

import com.google.common.base.Suppliers;
import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;
import ivory.kontsthetics.block.ModBlocks;
import ivory.kontsthetics.client.keybind.ModKeybinds;
import ivory.kontsthetics.client.renderer.ChainRenderer;
import ivory.kontsthetics.client.renderer.KontstheticsModels;
import ivory.kontsthetics.item.ModItems;
import ivory.kontsthetics.item.custom.CommandScrapItem;
import ivory.kontsthetics.item.custom.PrototypeItem;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;

public class KontstheticsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ModKeybinds.init();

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
                        case 1 -> 0.01f;
                        case 2 -> 0.33f;
                        case 3 -> 0.66f;
                        case 4 -> 0.98f;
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
    }
}
