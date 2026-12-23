package ivory.kontsthetics.common.entity;

import ivory.kontsthetics.common.Kontsthetics;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;

public final class ModEntities {
    public static final EntityType<SplashMilkEntity> SPLASH_MILK = Registry.register(Registries.ENTITY_TYPE, Kontsthetics.id("splash_milk"), FabricEntityTypeBuilder.<SplashMilkEntity>create(SpawnGroup.MISC, SplashMilkEntity::new).dimensions(EntityDimensions.fixed(0.25F, 0.25F)).trackRangeBlocks(4).trackedUpdateRate(10).build());

    private ModEntities() {
    }

    public static void register() {
    }
}