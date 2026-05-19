package ivory.kontsthetics;

import ivory.kontsthetics.block.ModBlockEntities;
import ivory.kontsthetics.block.ModBlocks;
import ivory.kontsthetics.command.ChainedCommand;
import ivory.kontsthetics.enchantment.KontstheticsEnchantments;
import ivory.kontsthetics.item.ModItemGroups;
import ivory.kontsthetics.item.ModItems;
import ivory.kontsthetics.sound.ModSounds;
import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.sound.SoundCategory;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Kontsthetics implements ModInitializer {
	public static final String MOD_ID = "kontsthetics";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();

		ModSounds.registerSounds();

		ModBlockEntities.init();


		ModItemGroups.registerItemGroups();
		KontstheticsEnchantments.init();


		AttackBlockCallback.EVENT.register((player, world, hand, pos, direction) -> {

			BlockState state = world.getBlockState(pos);
			ItemStack stack = player.getStackInHand(hand);

			if (state.isOf(Blocks.COMMAND_BLOCK)) {

				if (stack.isOf(ModItems.ENGINEER_PICKAXE)) {

					world.setBlockState(pos, ModBlocks.BROKEN_COMMAND_BLOCK.getDefaultState(), 3);
					world.playSound(null, pos, ModSounds.COMMAND_BLOCK_BREAK, SoundCategory.BLOCKS, 1.0F, 1.0F);

					return ActionResult.SUCCESS;
				}

				return ActionResult.FAIL;
			}

			return ActionResult.PASS;

		});

		CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
			ChainedCommand.register(dispatcher);
		});


		LOGGER.info("who up kating they sthetics");

	}

	public static Identifier id(String name) {
		return Identifier.of(MOD_ID, name);
	}
}