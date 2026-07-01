package ivory.kontsthetics.common.block.custom;

import ivory.kontsthetics.common.item.ModItems;
import ivory.kontsthetics.common.item.custom.CommandScrapItem;
import ivory.kontsthetics.common.item.custom.EngineersPickaxeItem;
import ivory.kontsthetics.common.sound.ModSounds;
import net.minecraft.block.Block;
import net.minecraft.block.BlockRenderType;
import net.minecraft.block.BlockState;
import net.minecraft.block.BlockWithEntity;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class BrokenCommandBlock extends BlockWithEntity {

    public static final BooleanProperty USABLE = BooleanProperty.of("usable");

    public BrokenCommandBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(USABLE, true));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(USABLE);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hitResult) {
        ItemStack stack = player.getStackInHand(hand);

        if (!world.isClient) {
            if (state.get(USABLE)) {

                player.getInventory().insertStack(new ItemStack(ModItems.COMMAND_CORE));
                world.playSound(null, pos, SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.BLOCKS, 1.0F, 1.0F);
                world.setBlockState(pos, state.with(USABLE, false));
                return ActionResult.SUCCESS;
            }
            if(!state.get(USABLE)){
                BlockEntity be = world.getBlockEntity(pos);
                if (!(be instanceof BrokenCommandBlockBE blockEntity)) return ActionResult.PASS;
                if(!(stack.getItem() instanceof EngineersPickaxeItem)) return ActionResult.PASS;

                if (blockEntity.totalFragments > 0) {
                    blockEntity.totalFragments--;

                    dropFragment(world, pos, blockEntity);

                    blockEntity.markDirty();
                    return ActionResult.SUCCESS;
                }
            }

        }

        return ActionResult.PASS;
    }

    private static void dropFragment(World world, BlockPos pos, BrokenCommandBlockBE blockEntity){
        ItemStack drop = new ItemStack(ModItems.COMMAND_SCRAP);
        CommandScrapItem.VARIANT.putIfAbsent(drop, Math.max(0, 3 - blockEntity.totalFragments));

        world.playSound(null, pos, ModSounds.COMMAND_BLOCK_SCRAPE, SoundCategory.BLOCKS, 1.0F, 1.0F);

        dropStack(world, pos, drop);
    }

    @Override
    public void onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        if (!world.isClient) {
            world.playSound(null, pos, ModSounds.COMMAND_BLOCK_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);
        }
        super.onBreak(world, pos, state, player);
    }

    @Override
    public @Nullable BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new BrokenCommandBlockBE(pos, state);
    }

    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }
}


