package ivory.kontsthetics.block.custom;

import ivory.kontsthetics.block.ModBlockEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.util.math.BlockPos;

public class BrokenCommandBlockBE extends BlockEntity {
    public int totalFragments = 4;

    public BrokenCommandBlockBE(BlockPos pos, BlockState state) {
        super(ModBlockEntities.BROKEN_COMMAND_BLOCK, pos, state);
    }


    @Override
    public void readNbt(NbtCompound nbt) {
        super.readNbt(nbt);
        totalFragments = nbt.getInt("fragments");
    }

    @Override
    protected void writeNbt(NbtCompound nbt) {
        super.writeNbt(nbt);
        nbt.putInt("fragments", totalFragments);
    }

    @Override
    public NbtCompound toInitialChunkDataNbt() {
        return createNbt();
    }
}
