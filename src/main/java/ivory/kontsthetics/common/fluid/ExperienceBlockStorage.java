package ivory.kontsthetics.common.fluid;

import net.fabricmc.fabric.api.transfer.v1.fluid.FluidConstants;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.fluid.base.SingleFluidStorage;
import net.fabricmc.fabric.api.transfer.v1.transaction.TransactionContext;
import net.minecraft.block.Block;
import ivory.kontsthetics.common.block.ModBlocks;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class ExperienceBlockStorage extends SingleFluidStorage {
    private final World world;
    private final BlockPos pos;

    public ExperienceBlockStorage(World world, BlockPos pos) {
        this.world = world;
        this.pos = pos.toImmutable();
        this.variant = FluidVariant.of(ModFluids.LIQUID_EXPERIENCE_STILL);
        this.amount = FluidConstants.BUCKET;
    }

    @Override
    protected long getCapacity(FluidVariant variant) {
        return FluidConstants.BUCKET;
    }

    @Override
    protected boolean canInsert(FluidVariant variant) {
        return false;
    }

    @Override
    protected boolean canExtract(FluidVariant variant) {
        return variant.isOf(ModFluids.LIQUID_EXPERIENCE_STILL);
    }

    @Override
    public long extract(FluidVariant extractedVariant, long maxAmount, TransactionContext transaction) {
        if (maxAmount < FluidConstants.BUCKET || amount != FluidConstants.BUCKET) return 0;
        return super.extract(extractedVariant, FluidConstants.BUCKET, transaction);
    }

    @Override
    protected void onFinalCommit() {
        if (amount == 0 && !world.isClient && world.getBlockState(pos).isOf(ModBlocks.LIQUID_EXPERIENCE_BLOCK)) {
            world.setBlockState(pos, Blocks.AIR.getDefaultState(), Block.NOTIFY_ALL);
        }
    }
}