package ivory.kontsthetics.common.item.custom;

import ivory.kontsthetics.common.util.MagneticFrequencies;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;
import java.util.function.Predicate;

public class FerroziteItem extends Item {
    private static final String FREQUENCY_KEY = "MagneticFrequency";

    public FerroziteItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, net.minecraft.util.Hand hand) {
        ItemStack stack = user.getStackInHand(hand);
        if (!user.isSneaking()) return TypedActionResult.pass(stack);
        if (!world.isClient) {
            List<Identifier> frequencies = MagneticFrequencies.getIds();
            Identifier current = Identifier.tryParse(stack.getOrCreateNbt().getString(FREQUENCY_KEY));
            int currentIndex = current == null ? -1 : frequencies.indexOf(current);
            if (currentIndex + 1 >= frequencies.size()) {
                stack.getOrCreateNbt().remove(FREQUENCY_KEY);
                user.sendMessage(Text.literal("Ferrozite frequency: none"), true);
            } else {
                Identifier next = frequencies.get(currentIndex + 1);
                stack.getOrCreateNbt().putString(FREQUENCY_KEY, next.toString());
                user.sendMessage(Text.literal("Ferrozite frequency: " + next.getPath()), true);
            }
        }
        return TypedActionResult.success(stack, world.isClient);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (world.isClient || !selected || !(entity instanceof PlayerEntity player)) return;
        Identifier id = Identifier.tryParse(stack.getOrCreateNbt().getString(FREQUENCY_KEY));
        Predicate<Entity> frequency = id == null ? null : MagneticFrequencies.get(id);
        if (frequency == null) return;

        for (Entity target : world.getOtherEntities(player, player.getBoundingBox().expand(5.0), frequency::test)) {
            if (target.squaredDistanceTo(player) > 25.0) continue;
            double dx = player.getX() - target.getX();
            double dy = player.getBodyY(0.5) - target.getY();
            double dz = player.getZ() - target.getZ();
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            if (distance > 0.1) target.addVelocity(dx / distance * 0.045, dy / distance * 0.045, dz / distance * 0.045);
        }
    }
}