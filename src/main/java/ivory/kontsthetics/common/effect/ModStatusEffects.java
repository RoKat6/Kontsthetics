package ivory.kontsthetics.common.effect;

import ivory.kontsthetics.common.Kontsthetics;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModStatusEffects {
    public static final StatusEffect CLOAKER = Registry.register(Registries.STATUS_EFFECT, Kontsthetics.id("cloaker"), new StatusEffect(StatusEffectCategory.BENEFICIAL, 0x8B6B42) {
    });

    private ModStatusEffects() {
    }

    public static void register() {
    }
}