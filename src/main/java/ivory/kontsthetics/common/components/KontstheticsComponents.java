package ivory.kontsthetics.common.components;

import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentRegistry;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentInitializer;
import ivory.kontsthetics.common.Kontsthetics;
import ivory.kontsthetics.common.components.components.ChainedComponent;
import net.minecraft.entity.LivingEntity;

public class KontstheticsComponents implements EntityComponentInitializer {

    public static final ComponentKey<ChainedComponent> CHAINED = ComponentRegistry.getOrCreate(Kontsthetics.id("chained"), ChainedComponent.class);



    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerFor(LivingEntity.class, CHAINED, ChainedComponent::new);
    }
}
