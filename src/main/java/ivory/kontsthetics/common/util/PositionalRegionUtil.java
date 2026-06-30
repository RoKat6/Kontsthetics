package ivory.kontsthetics.common.util;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class PositionalRegionUtil {


    //Get All Entities in range
    public static List<Entity> getEntitiesInRange(World world, Vec3d pos, double radius) {
        Box searchBox = Box.of(pos, radius * 2, radius * 2, radius * 2);

        return world.getOtherEntities(null, searchBox, entity -> entity.getPos()
                .squaredDistanceTo(pos) <= radius * radius);
    }

    //Get All Entities of a Specific Class in range
    public static <T extends Entity> List<T> getEntitiesInRange(World world, Vec3d pos, double radius, Class<T> entityClass) {
        Box searchBox = Box.of(pos, radius * 2, radius * 2, radius * 2);

        return world.getEntitiesByClass(entityClass, searchBox,
                entity -> entity.getPos().squaredDistanceTo(pos) <= radius * radius);
    }

    public static <T extends Entity> List<T> getEntitiesInRange(ServerWorld world, Vec3d pos, double radius, Class<T> entityClass) {
        Box searchBox = Box.of(pos, radius * 2, radius * 2, radius * 2);

        return world.getEntitiesByClass(entityClass, searchBox,
                entity -> entity.getPos().squaredDistanceTo(pos) <= radius * radius);
    }

    public static List<Entity> getEntitiesInRange(World world, Vec3d pos, double radius, Predicate<Entity> filter) {
        Box searchBox = Box.of(pos, radius * 2, radius * 2, radius * 2);

        return world.getOtherEntities(null, searchBox,
                entity -> entity.getPos().squaredDistanceTo(pos) <= radius * radius && filter.test(entity));
    }


    public static List<BlockPos> getBlocksInRange(World world, Vec3d center, double radius, Predicate<BlockState> filter) {
        List<BlockPos> results = new ArrayList<>();

        int blockRadius = (int) Math.ceil(radius);
        BlockPos centerPos = BlockPos.ofFloored(center);
        double radiusSq = radius * radius;

        for (int x = centerPos.getX() - blockRadius; x <= centerPos.getX() + blockRadius; x++) {
            for (int y = centerPos.getY() - blockRadius; y <= centerPos.getY() + blockRadius; y++) {
                for (int z = centerPos.getZ() - blockRadius; z <= centerPos.getZ() + blockRadius; z++) {

                    BlockPos pos = new BlockPos(x, y, z);

                    if (pos.getSquaredDistance(center) > radiusSq) {
                        continue;
                    }

                    BlockState state = world.getBlockState(pos);

                    if (filter.test(state)) {
                        results.add(pos);
                    }
                }
            }
        }

        return results;
    }


    public static List<BlockPos> getBlocksInRange(World world, Vec3d center, double radius, Block block) {
        return getBlocksInRange(world, center, radius, state -> state.isOf(block));
    }
}
