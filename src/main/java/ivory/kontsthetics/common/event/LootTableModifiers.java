package ivory.kontsthetics.common.event;

import ivory.kontsthetics.common.enchantment.KontstheticsEnchantments;
import net.minecraft.loot.LootTables;
import nightlib.loot.NightLibLoot;

public class LootTableModifiers {
    public static void register() {
        NightLibLoot.modifyChest(LootTables.ANCIENT_CITY_CHEST)
                .addEnchantedBook(KontstheticsEnchantments.CONTAINING, 1)
                .chance(0.075f);
    }
}
