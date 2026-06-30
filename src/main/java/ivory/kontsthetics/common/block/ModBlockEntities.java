package ivory.kontsthetics.common.block;

import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.block.custom.BrokenCommandBlock;
import ivory.kontsthetics.common.block.custom.BrokenCommandBlockBE;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import net.minecraft.block.Block;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

import java.util.function.Predicate;

public class ModBlockEntities {
    public static final BlockEntityType<BrokenCommandBlockBE> BROKEN_COMMAND_BLOCK = register("broken_command_block_be",
            BrokenCommandBlockBE::new, block -> block instanceof BrokenCommandBlock);

    public static void init() {

    }

    @Environment(EnvType.CLIENT)
    public static void initClient() {}


    private static <T extends BlockEntity> BlockEntityType<T> register(String name, BlockEntityType<T> type) {
        return Registry.register(Registries.BLOCK_ENTITY_TYPE, Kontsthetics.id(name), type);
    }

    private static <T extends BlockEntity> BlockEntityType<T> register(String name, FabricBlockEntityTypeBuilder.Factory<T> factory, Predicate<Block> predicate) {
        return register(name, FabricBlockEntityTypeBuilder.create(factory, Registries.BLOCK.stream().filter(predicate).toArray(Block[]::new)).build());
    }
}
