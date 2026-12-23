package ivory.kontsthetics.common.fluid;

import com.simibubi.create.content.fluids.drain.ItemDrainBlockEntity;
import com.simibubi.create.foundation.blockEntity.behaviour.fluid.SmartFluidTankBehaviour;
import ivory.kontsthetics.mixin.create.ItemDrainBlockEntityAccessor;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.World;

public final class PlayerExperienceDrain {
    private static final long FLUID_PER_XP = ModFluids.FLUID_UNITS_PER_XP;
    private static final int TICK_INTERVAL = 2;

    private PlayerExperienceDrain() {
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                if (!player.isSneaking() || player.getAbilities().creativeMode || player.isSpectator()) continue;

                World world = player.getWorld();

                if (world.getTime() % TICK_INTERVAL != 0) continue;

                ItemDrainBlockEntity drain = findDrain(player);

                if (drain == null) {
                    sendStatus(player, world, "XP Drain: No Item Drain beneath your feet");
                    continue;
                }

                if (getCurrentExperience(player) <= 0) {
                    sendStatus(player, world, "XP Drain: You have no experience");
                    continue;
                }

                if (!(drain instanceof ItemDrainBlockEntityAccessor accessor)) {
                    sendStatus(player, world, "XP Drain: Accessor mixin not applied");
                    continue;
                }

                SmartFluidTankBehaviour tank = accessor.kontsthetics$getInternalTank();

                if (tank == null) {
                    sendStatus(player, world, "XP Drain: Internal tank unavailable");
                    continue;
                }

                long inserted = 0;
                tank.allowInsertion();

                try (Transaction transaction = Transaction.openOuter()) {
                    inserted = tank.getPrimaryHandler().insert(FluidVariant.of(ModFluids.LIQUID_EXPERIENCE_STILL), FLUID_PER_XP, transaction);

                    if (inserted == FLUID_PER_XP) transaction.commit();
                } finally {
                    tank.forbidInsertion();
                }

                if (inserted == FLUID_PER_XP) {
                    player.addExperience(-1);

                    if (world.getTime() % 10 == 0) {
                        player.sendMessage(Text.literal("-1 XP -> +10 mB Liquid Experience"), true);
                    }
                } else {
                    sendStatus(player, world, "XP Drain: Insertion failed (" + inserted + "/" + FLUID_PER_XP + ")");
                }
            }
        });
    }

    private static long getCurrentExperience(ServerPlayerEntity player) {
        int level = player.experienceLevel;
        long levelExperience;

        if (level <= 16) {
            levelExperience = (long) level * level + 6L * level;
        } else if (level <= 31) {
            levelExperience = (long) (2.5 * level * level - 40.5 * level + 360);
        } else {
            levelExperience = (long) (4.5 * level * level - 162.5 * level + 2220);
        }

        return Math.max(0, levelExperience + Math.round(player.experienceProgress * player.getNextLevelExperience()));
    }

    private static ItemDrainBlockEntity findDrain(ServerPlayerEntity player) {
        World world = player.getWorld();
        BlockPos playerPos = player.getBlockPos();
        double feetY = player.getY();

        for (int offset = 0; offset >= -1; offset--) {
            BlockPos pos = playerPos.add(0, offset, 0);

            if (!(world.getBlockEntity(pos) instanceof ItemDrainBlockEntity drain)) continue;

            VoxelShape shape = world.getBlockState(pos).getOutlineShape(world, pos);
            if (shape.isEmpty()) continue;

            double surfaceY = pos.getY() + shape.getMax(Direction.Axis.Y);

            if (Math.abs(feetY - surfaceY) <= 0.25) return drain;
        }

        return null;
    }

    private static void sendStatus(ServerPlayerEntity player, World world, String message) {
        if (world.getTime() % 20 == 0) player.sendMessage(Text.literal(message), true);
    }
}