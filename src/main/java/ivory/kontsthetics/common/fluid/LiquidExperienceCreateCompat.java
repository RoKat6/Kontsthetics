package ivory.kontsthetics.common.fluid;

import com.simibubi.create.api.effect.OpenPipeEffectHandler;

public final class LiquidExperienceCreateCompat {
    private LiquidExperienceCreateCompat() {
    }

    public static void register() {
        LiquidExperiencePipeEffectHandler handler = new LiquidExperiencePipeEffectHandler();

        OpenPipeEffectHandler.REGISTRY.register(ModFluids.LIQUID_EXPERIENCE_STILL, handler);
        OpenPipeEffectHandler.REGISTRY.register(ModFluids.LIQUID_EXPERIENCE_FLOWING, handler);
    }
}