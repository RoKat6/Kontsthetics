package ivory.kontsthetics.datagen.provider;

import ivory.kontsthetics.common.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;

public class KontstheticsModelProvider extends FabricModelProvider {
    public KontstheticsModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockGen) {

    }

    @Override
    public void generateItemModels(ItemModelGenerator itemGen) {
        itemGen.register(ModItems.APPARATUS, Models.GENERATED);
        itemGen.register(ModItems.COMMAND_CORE, Models.GENERATED);
        itemGen.register(ModItems.BOTTLED_BORDER_REMNANT, Models.GENERATED);
        itemGen.register(ModItems.ENGINEER_ALLOY, Models.GENERATED);
        itemGen.register(ModItems.ENGINEER_PICKAXE, Models.HANDHELD);
        itemGen.register(ModItems.INCOMPLETE_ENGINEER_PICKAXE_1, Models.HANDHELD);
        itemGen.register(ModItems.INCOMPLETE_ENGINEER_PICKAXE_2, Models.HANDHELD);
        itemGen.register(ModItems.INCOMPLETE_ENGINEER_PICKAXE_3, Models.HANDHELD);
        itemGen.register(ModItems.ENGINEERS_MUSIC_DISC, Models.GENERATED);
        itemGen.register(ModItems.INCOMPLETE_PROTOTYPE, Models.GENERATED);
    }
}
