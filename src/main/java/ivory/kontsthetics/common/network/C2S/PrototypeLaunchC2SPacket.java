package ivory.kontsthetics.common.network.C2S;

import io.wispforest.accessories.api.AccessoriesCapability;
import io.wispforest.accessories.api.slot.SlotEntryReference;
import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.components.KontstheticsComponents;
import ivory.kontsthetics.common.components.components.ChainedComponent;
import ivory.kontsthetics.common.item.ModItems;
import ivory.kontsthetics.common.item.custom.BrokenPrototypeItem;
import ivory.kontsthetics.common.item.custom.PrototypeItem;
import ivory.kontsthetics.common.particle.KontstheticsParticles;
import ivory.kontsthetics.common.sound.ModSounds;
import ivory.kontsthetics.common.util.CameraManager;
import ivory.kontsthetics.common.util.PositionalRegionUtil;
import ivory.kontsthetics.common.util.TickScheduler;
import net.fabricmc.fabric.api.networking.v1.FabricPacket;
import net.fabricmc.fabric.api.networking.v1.PacketSender;
import net.fabricmc.fabric.api.networking.v1.PacketType;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.Inventory;
import net.minecraft.item.ItemStack;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;
import net.minecraft.util.ItemScatterer;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;

import java.util.List;

public record PrototypeLaunchC2SPacket(int entityId) implements FabricPacket, ServerPlayNetworking.PlayPacketHandler<PrototypeLaunchC2SPacket> {

    public static final Identifier ID = Kontsthetics.id("kill_entity");
    public static final PacketType<PrototypeLaunchC2SPacket> TYPE = PacketType.create(ID, PrototypeLaunchC2SPacket::fromBuf);

    private static PrototypeLaunchC2SPacket fromBuf(PacketByteBuf buf) {
        return new PrototypeLaunchC2SPacket(buf.readInt());
    }

    @Override
    public void write(PacketByteBuf buf) {
        buf.writeInt(entityId);
    }

    @Override
    public PacketType<?> getType() {
        return TYPE;
    }

    @Override
    public void receive(PrototypeLaunchC2SPacket packet, ServerPlayerEntity player, PacketSender sender) {

        World world = player.getWorld();
        Entity entity = world.getEntityById(packet.entityId());

        if (!(entity instanceof LivingEntity living)) return;

        List<PlayerEntity> players = PositionalRegionUtil.getEntitiesInRange(player.getWorld(), player.getPos(), 32, PlayerEntity.class);

        for (PlayerEntity p : players) {
            CameraManager.sendShakePacket((ServerPlayerEntity) p, 1F, 3);
            CameraManager.sendCameraFlashPacket((ServerPlayerEntity) p, 2);
        }

        createExplosion(player, living, world);

        dropInventory(living, world);

        throwEntity(player, living);

        decrementCharges(player, world);

    }

    private static void createExplosion(PlayerEntity player, LivingEntity living, World world) {
        world.playSound(null, living.getBlockPos(), ModSounds.EXPLOSION_PROTOTYPE, SoundCategory.BLOCKS, 100f, 1f);
        living.setInvulnerable(true);
        player.setInvulnerable(true);

        Vec3d dir = living.getRotationVec(1.0f);

        dir = new Vec3d(dir.x, 0, dir.z);

        dir = dir.negate();

        if (dir.lengthSquared() < 0.001) {
            dir = new Vec3d(0, 0, 1);
        }

        dir = dir.normalize();

        double step = 10;

        for (int i = 0; i < 10; i++) {
            double x = living.getX() + dir.x * step * i;
            double y = living.getY();
            double z = living.getZ() + dir.z * step * i;

            world.createExplosion(
                    null,
                    x, y, z,
                    7.5f,
                    World.ExplosionSourceType.BLOCK
            );
        }
    }

    private static void throwEntity(ServerPlayerEntity player, LivingEntity living) {
        ChainedComponent component = KontstheticsComponents.CHAINED.get(living);
        component.release();
        component.sync(living);




        World world = player.getWorld();

        Vec3d entityPos = living.getPos();
        Vec3d normal = entityPos.subtract(player.getPos()).normalize();

        ((ServerWorld) world).spawnParticles(
                KontstheticsParticles.WIND_WOOSH,
                entityPos.x,
                entityPos.y + living.getHeight() * 0.5,
                entityPos.z,
                1,
                normal.x,
                normal.y,
                normal.z,
                0.0
        );

        double strength = 25;

        living.setVelocity(normal.x * strength, 2.0, normal.z * strength);
        living.setOnGround(false);
        living.velocityModified = true;
        living.fallDistance = 0.0f;

        living.setInvulnerable(false);
        player.setInvulnerable(false);

        GameRules gameRules = world.getGameRules();

        gameRules.get(GameRules.SHOW_DEATH_MESSAGES).set(false, world.getServer());
        TickScheduler.InternalScheduler.schedule(15, living::kill);
        gameRules.get(GameRules.SHOW_DEATH_MESSAGES).set(true, world.getServer());
    }

    private static void dropInventory(LivingEntity living, World world) {
        if (living instanceof ServerPlayerEntity serverPlayer) {
            ItemScatterer.spawn(world, living.getBlockPos(), serverPlayer.getInventory());
            serverPlayer.getInventory().clear();
        }

        else if (living instanceof Inventory inventory) {
            ItemScatterer.spawn(world, living.getBlockPos(), inventory);
            inventory.clear();
        }
    }

    private static void decrementCharges(ServerPlayerEntity player, World world){

        AccessoriesCapability cap = AccessoriesCapability.get(player);
        if (cap == null) return;
        SlotEntryReference ref = cap.getFirstEquipped(stack -> stack.getItem() instanceof PrototypeItem);

        if (ref == null) return;

        ItemStack stack = ref.stack();

        if(!PrototypeItem.CORE_LOADED.get(stack)) return;
        int chargesObj = PrototypeItem.CHARGES.get(stack);
        int charges = chargesObj -1;

        PrototypeItem.CHARGES.put(stack, charges);

        charges = PrototypeItem.CHARGES.get(stack);
        if(charges <= 0){
            ItemStack broken = ModItems.BROKEN_PROTOTYPE.getDefaultStack();
            ref.reference().setStack(broken);
            BrokenPrototypeItem.CORE_LOADED.put(broken, true);
            world.playSound(null, player.getBlockPos(), SoundEvents.ENTITY_ITEM_BREAK, SoundCategory.PLAYERS, 1f, 1f);
        }
    }


}