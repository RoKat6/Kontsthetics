package ivory.kontsthetics.common;

import ivory.kontsthetics.common.block.ModBlockEntities;
import ivory.kontsthetics.common.block.ModBlocks;
import ivory.kontsthetics.common.effect.ModStatusEffects;
import ivory.kontsthetics.common.enchantment.KontstheticsEnchantments;
import ivory.kontsthetics.common.entity.ModEntities;
import ivory.kontsthetics.common.event.ChainedDamageBlock;
import ivory.kontsthetics.common.event.LootTableModifiers;
import ivory.kontsthetics.common.event.PrototypeKillChecker;
import ivory.kontsthetics.common.fluid.LiquidExperienceCreateCompat;
import ivory.kontsthetics.common.fluid.ModFluids;
import ivory.kontsthetics.common.fluid.PlayerExperienceDrain;
import ivory.kontsthetics.common.item.ModItemGroups;
import ivory.kontsthetics.common.item.ModItems;
import ivory.kontsthetics.common.network.C2S.AnimationStartC2SPacket;
import ivory.kontsthetics.common.network.C2S.AnimationStopC2SPacket;
import ivory.kontsthetics.common.network.C2S.PrototypeLaunchC2SPacket;
import ivory.kontsthetics.common.network.C2S.PrototypeSoundStartC2S;
import ivory.kontsthetics.common.particle.KontstheticsParticles;
import ivory.kontsthetics.common.sound.ModSounds;
import ivory.kontsthetics.common.util.TickScheduler;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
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
        ModFluids.register();
        LiquidExperienceCreateCompat.register();
        PlayerExperienceDrain.register();
        ModStatusEffects.register();
        ModEntities.register();
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModFluids.registerWorldStorage();

        ModSounds.registerSounds();
        KontstheticsParticles.init();

        ModBlockEntities.init();
        TickScheduler.InternalScheduler.ensureInit();


        ModItemGroups.registerItemGroups();
        KontstheticsEnchantments.init();

        PrototypeKillChecker.init();
        ChainedDamageBlock.init();

        LootTableModifiers.register();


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

        ServerPlayNetworking.registerGlobalReceiver(AnimationStartC2SPacket.TYPE, new AnimationStartC2SPacket(null));
        ServerPlayNetworking.registerGlobalReceiver(AnimationStopC2SPacket.TYPE, (packet, player, sender) -> KontstheticsServerAnimation.stop(player));
        ServerPlayNetworking.registerGlobalReceiver(PrototypeLaunchC2SPacket.TYPE, new PrototypeLaunchC2SPacket(0));
        ServerPlayNetworking.registerGlobalReceiver(PrototypeSoundStartC2S.TYPE, new PrototypeSoundStartC2S(null, 0, 0));

        LOGGER.info("who up konting they thetics");
        LOGGER.info("hi nightmare its me rokat six :3");
    }

    public static Identifier id(String name) {
        return Identifier.of(MOD_ID, name);
    }
}