package ivory.kontsthetics.common.item;

import ivory.kontsthetics.common.block.ModBlocks;
import ivory.kontsthetics.common.Kontsthetics;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {
    public static void registerItemGroups() {
        Kontsthetics.LOGGER.info("Registering item Groups for " + Kontsthetics.MOD_ID);
    }

    public static final ItemGroup KONTSTHETICS_GROUP = Registry.register(Registries.ITEM_GROUP, new Identifier(Kontsthetics.MOD_ID, "kontsthetics"), FabricItemGroup.builder().displayName(Text.translatable("itemgroup.kontsthetics")).icon(() -> new ItemStack(Blocks.COMMAND_BLOCK)).entries((displayContext, entries) -> {
        entries.add(ModItems.APPARATUS);
        entries.add(ModItems.COMMAND_CORE);
        entries.add(ModItems.COMMAND_SCRAP);
        entries.add(ModItems.ENGINEER_ALLOY);
        entries.add(ModItems.FERROZITE);
        entries.add(ModItems.SPLASH_MILK);
        entries.add(ModItems.BOTTLED_BORDER_REMNANT);
        entries.add(ModItems.LIQUID_EXPERIENCE_BUCKET);
        entries.add(ModItems.ENGINEER_PICKAXE);
        entries.add(ModItems.PROTOTYPE);
        entries.add(ModItems.BROKEN_PROTOTYPE);
        entries.add(ModItems.ENGINEERS_MUSIC_DISC);
        entries.add(ModBlocks.BROKEN_COMMAND_BLOCK);
        entries.add(ModItems.GAUNTLET_STAND);
        entries.add(ModItems.DISPLACER);
        entries.add(ModItems.SOULTOMB);
        entries.add(ModItems.CLOAKER);
        entries.add(ModBlocks.EXHAUSTER);
    }).build());
}