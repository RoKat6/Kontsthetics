package ivory.kontsthetics.client.renderer;

import ivory.kontsthetics.common.item.ModItems;
import ivory.kontsthetics.common.item.custom.BrokenPrototypeItem;
import ivory.kontsthetics.common.item.custom.PrototypeItem;
import net.minecraft.client.item.ModelPredicateProviderRegistry;
import net.minecraft.util.Identifier;

public class KontstheticsModels {

    public static void init(){
        ModelPredicateProviderRegistry.register(ModItems.PROTOTYPE, new Identifier("loaded"), (stack, world, entity, seed) -> {
            if (PrototypeItem.CORE_LOADED.isEmpty(stack)) return 0.0F;
            return PrototypeItem.CORE_LOADED.get(stack) ? 1.0F : 0.0F;
        });

        ModelPredicateProviderRegistry.register(ModItems.BROKEN_PROTOTYPE, new Identifier("loaded"), (stack, world, entity, seed) -> {
            if (BrokenPrototypeItem.CORE_LOADED.isEmpty(stack)) return 0.0F;
            return BrokenPrototypeItem.CORE_LOADED.get(stack) ? 1.0F : 0.0F;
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

        Kontsthetics3dModels.registerDefaultInventoryItem(
                ModItems.PROTOTYPE,
                ModItems.BROKEN_PROTOTYPE
        );
    }
}
