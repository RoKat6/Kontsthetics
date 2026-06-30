package ivory.kontsthetics.common.particle;

import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.particle.particles.WindWooshParticle;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.particle.DefaultParticleType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public class KontstheticsParticles {
    public static final DefaultParticleType WIND_WOOSH = FabricParticleTypes.simple();

    public static void init() {
        Registry.register(Registries.PARTICLE_TYPE, Kontsthetics.id("wind_woosh_particle"), WIND_WOOSH);

    }

    @Environment(EnvType.CLIENT)
    public static void initClient(ParticleFactoryRegistry registry) {
        registry.register(KontstheticsParticles.WIND_WOOSH, WindWooshParticle.Factory::new);
    }



}
