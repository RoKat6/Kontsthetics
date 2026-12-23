package ivory.kontsthetics.common.block;

import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.block.custom.BrokenCommandBlock;
import ivory.kontsthetics.common.block.custom.ExhausterBlock;
import ivory.kontsthetics.common.block.custom.LiquidExperienceBlock;
import ivory.kontsthetics.common.fluid.ModFluids;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.util.Rarity;

public class ModBlocks {
    public static final Block BROKEN_COMMAND_BLOCK = registerBlock("broken_command_block", new BrokenCommandBlock(FabricBlockSettings.copyOf(Blocks.NETHERITE_BLOCK).nonOpaque()), new FabricItemSettings().rarity(Rarity.EPIC));

    public static final Block EXHAUSTER = registerBlock("exhauster", new ExhausterBlock(FabricBlockSettings.copyOf(Blocks.IRON_BLOCK).strength(3.5F).requiresTool()), new FabricItemSettings().rarity(Rarity.RARE));
    public static final Block LIQUID_EXPERIENCE_BLOCK = Registry.register(Registries.BLOCK, Kontsthetics.id("liquid_experience"), new LiquidExperienceBlock(ModFluids.LIQUID_EXPERIENCE_STILL, FabricBlockSettings.copyOf(Blocks.WATER).noCollision().strength(100.0F).dropsNothing()));

    private static Block registerBlock(String name, Block block) {
        return registerBlock(name, block, new FabricItemSettings());
    }

    private static Block registerBlock(String name, Block block, FabricItemSettings itemSettings) {
        Identifier id = Kontsthetics.id(name);
        Registry.register(Registries.BLOCK, id, block);
        Registry.register(Registries.ITEM, id, new BlockItem(block, itemSettings));
        return block;
    }

    public static void registerModBlocks() {
        Kontsthetics.LOGGER.info("Registering ModBlocks for " + Kontsthetics.MOD_ID);
    }
}