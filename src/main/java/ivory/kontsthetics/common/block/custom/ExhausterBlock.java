package ivory.kontsthetics.common.block.custom;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.World;

public class ExhausterBlock extends Block {
    public static final BooleanProperty ACTIVE = BooleanProperty.of("active");

    public ExhausterBlock(Settings settings) {
        super(settings);
        setDefaultState(getStateManager().getDefaultState().with(ACTIVE, false));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(ACTIVE);
    }

    @Override
    public void onBlockAdded(BlockState state, World world, BlockPos pos, BlockState oldState, boolean notify) {
        if (!world.isClient) world.scheduleBlockTick(pos, this, 1);
    }

    @Override
    public void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, BlockPos sourcePos, boolean notify) {
        if (!world.isClient) world.scheduleBlockTick(pos, this, 1);
    }

    @Override
    public void scheduledTick(BlockState state, ServerWorld world, BlockPos pos, Random random) {
        boolean powered = isSurroundedByRedstone(world, pos);

        if (state.get(ACTIVE) != powered) {
            world.setBlockState(pos, state.with(ACTIVE, powered), Block.NOTIFY_ALL);
        }

        if (!powered) return;

        for (PlayerEntity player : world.getPlayers()) {
            if (player.squaredDistanceTo(pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5) <= 256.0) {
                player.addStatusEffect(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 40, 0, true, false, true));
            }
        }

        world.scheduleBlockTick(pos, this, 20);
    }

    private boolean isSurroundedByRedstone(World world, BlockPos pos) {
        for (Direction direction : Direction.values()) {
            if (!world.getBlockState(pos.offset(direction)).isOf(Blocks.REDSTONE_BLOCK)) {
                return false;
            }
        }
        return true;
    }
}