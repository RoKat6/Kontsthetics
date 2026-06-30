package ivory.kontsthetics.common.enchantment;

import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.enchantment.custom.ContainingEnchantment;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class KontstheticsEnchantments {
    public static Enchantment CONTAINING = register("containing", new ContainingEnchantment());

    public static void init() {

    }

    private static <T extends Enchantment> T register(String name, T enchantment) {
        return Registry.register(Registries.ENCHANTMENT, Kontsthetics.id(name), enchantment);
    }
}