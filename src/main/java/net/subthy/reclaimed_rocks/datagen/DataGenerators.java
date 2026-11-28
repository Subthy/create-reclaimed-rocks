package net.subthy.reclaimed_rocks.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.subthy.reclaimed_rocks.ReclaimedRocksMod;
import net.subthy.reclaimed_rocks.datagen.loot.ModBlockLootTables;
import net.subthy.reclaimed_rocks.worldgen.ModConfiguredFeatures;
import net.subthy.reclaimed_rocks.worldgen.ModPlacedFeatures;

/** Run with `gradlew runDatagen`; output goes to src/main/generated. */
public class DataGenerators implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator generator) {
        FabricDataGenerator.Pack pack = generator.createPack();

        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModBlockLootTables::new);
        pack.addProvider(ModBlockTagGenerator::new);
        pack.addProvider(ModWorldGenProvider::new);
        pack.addProvider(ModModelProvider::new);
    }

    @Override
    public void buildRegistry(RegistrySetBuilder registryBuilder) {
        registryBuilder.add(Registries.CONFIGURED_FEATURE, ModConfiguredFeatures::bootstrap);
        registryBuilder.add(Registries.PLACED_FEATURE, ModPlacedFeatures::bootstrap);
    }

    @Override
    public String getEffectiveModId() {
        return ReclaimedRocksMod.MOD_ID;
    }
}
