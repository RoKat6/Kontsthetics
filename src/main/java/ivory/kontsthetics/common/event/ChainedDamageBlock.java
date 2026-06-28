package ivory.kontsthetics.common.event;

import ivory.kontsthetics.common.accessory.AccessoryUtil;
import ivory.kontsthetics.common.components.KontstheticsComponents;
import ivory.kontsthetics.common.components.components.ChainedComponent;
import ivory.kontsthetics.common.item.ModItems;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.ActionResult;

public class ChainedDamageBlock {

    public static void init() {
        AttackEntityCallback.EVENT.register((player, world, hand, entity, hitResult) -> {
            if(!(entity instanceof LivingEntity target)) return ActionResult.PASS;
            if(world.isClient) return ActionResult.PASS;

            ChainedComponent chained = KontstheticsComponents.CHAINED.get(target);
            boolean prototypeEquipped = AccessoryUtil.accessoryEquipped(player, ModItems.PROTOTYPE.getDefaultStack());


            if (chained.isChained()) {
                if(prototypeEquipped && player.isSneaking()){
                    chained.release();
                    return ActionResult.FAIL;
                }
                return ActionResult.FAIL;
            }

            return ActionResult.PASS;
        });
    }


}
