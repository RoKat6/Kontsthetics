package ivory.kontsthetics.client;

import com.google.common.base.Suppliers;
import io.wispforest.accessories.api.client.AccessoriesRendererRegistry;
import ivory.kontsthetics.block.ModBlocks;
import ivory.kontsthetics.client.keybind.ModKeybinds;
import ivory.kontsthetics.client.renderer.ChainRenderer;
import ivory.kontsthetics.item.ModItems;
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

        ChainedClientHandler.init();
        ChainRenderer.init();
        ChainedNetworkingClient.init();
    }
}
