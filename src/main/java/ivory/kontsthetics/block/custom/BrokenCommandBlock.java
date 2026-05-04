package ivory.kontsthetics.block.custom;

import ivory.kontsthetics.item.ModItems;
import ivory.kontsthetics.sound.ModSounds;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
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

public class BrokenCommandBlock extends Block {

    public static final BooleanProperty USABLE = BooleanProperty.of("usable");

    public BrokenCommandBlock(Settings settings) {
        super(settings);
        this.setDefaultState(this.stateManager.getDefaultState().with(USABLE, false));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(USABLE);
    }

    @Override
    public ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, Hand hand, BlockHitResult hitResult) {
        if (!state.get(USABLE)) {
            if (!world.isClient) {
                player.getInventory().insertStack(new ItemStack(ModItems.COMMAND_CORE));

                world.playSound(null, pos, SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.BLOCKS, 1.0F, 1.0F);

                world.setBlockState(pos, state.with(USABLE, true));
            }

            return ActionResult.SUCCESS;
        }

        return ActionResult.PASS;
    }

    @Override
    public void onBreak(World world, BlockPos pos, BlockState state, PlayerEntity player) {
        if (!world.isClient) {
            world.playSound(null, pos, ModSounds.COMMAND_BLOCK_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);
        }
        super.onBreak(world, pos, state, player);
    }
}


