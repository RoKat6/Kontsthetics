package ivory.kontsthetics.common.fluid;

import ivory.kontsthetics.common.block.ModBlocks;
import ivory.kontsthetics.common.item.ModItems;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.FluidBlock;
import net.minecraft.fluid.FlowableFluid;
import net.minecraft.fluid.Fluid;
import net.minecraft.fluid.FluidState;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.WorldAccess;
import net.minecraft.world.WorldView;
import net.minecraft.state.StateManager;

public abstract class LiquidExperienceFluid extends FlowableFluid {
    @Override
    public Fluid getFlowing() {
        return ModFluids.LIQUID_EXPERIENCE_FLOWING;
    }

    @Override
    public Fluid getStill() {
        return ModFluids.LIQUID_EXPERIENCE_STILL;
    }

    @Override
    public Item getBucketItem() {
        return ModItems.LIQUID_EXPERIENCE_BUCKET;
    }

    @Override
    protected boolean canBeReplacedWith(FluidState state, BlockView world, BlockPos pos, Fluid fluid, Direction direction) {
        return false;
    }

    @Override
    protected float getBlastResistance() {
        return 100.0F;
    }

    @Override
    protected int getFlowSpeed(WorldView world) {
        return 4;
    }

    @Override
    protected int getLevelDecreasePerBlock(WorldView world) {
        return 1;
    }

    @Override
    protected boolean isInfinite(World world) {
        return false;
    }

    @Override
    protected void beforeBreakingBlock(WorldAccess world, BlockPos pos, BlockState state) {
        Block.dropStacks(state, world, pos, world.getBlockEntity(pos));
    }

    @Override
    public int getTickRate(WorldView world) {
        return 10;
    }

    @Override
    protected BlockState toBlockState(FluidState state) {
        return ModBlocks.LIQUID_EXPERIENCE_BLOCK.getDefaultState().with(FluidBlock.LEVEL, getBlockStateLevel(state));
    }

    public static class Still extends LiquidExperienceFluid {
        @Override
        public int getLevel(FluidState state) {
            return 8;
        }

        @Override
        public boolean isStill(FluidState state) {
            return true;
        }

        @Override
        protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) {
            builder.add(FALLING);
        }
    }

    public static class Flowing extends LiquidExperienceFluid {
        @Override
        protected void appendProperties(StateManager.Builder<Fluid, FluidState> builder) {
            builder.add(LEVEL, FALLING);
        }

        @Override
        public int getLevel(FluidState state) {
            return state.get(LEVEL);
        }

        @Override
        public boolean isStill(FluidState state) {
            return false;
        }
    }
}