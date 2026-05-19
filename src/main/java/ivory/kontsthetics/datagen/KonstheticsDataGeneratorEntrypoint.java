package ivory.kontsthetics.datagen;

import ivory.kontsthetics.datagen.provider.KontstheticsLoottableProvider;
import ivory.kontsthetics.datagen.provider.KontstheticsModelProvider;
import ivory.kontsthetics.datagen.provider.KontstheticsRecipeProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.registry.RegistryBuilder;

public class KonstheticsDataGeneratorEntrypoint implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

        pack.addProvider(KontstheticsModelProvider::new);
        pack.addProvider(KontstheticsRecipeProvider::new);
        pack.addProvider(KontstheticsLoottableProvider::new);
    }

    @Override
    public void buildRegistry(RegistryBuilder registryBuilder) {
        DataGeneratorEntrypoint.super.buildRegistry(registryBuilder);
    }
}
