package net.subthy.reclaimed_rocks.worldgen;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.subthy.reclaimed_rocks.ReclaimedRocksMod;
import net.subthy.reclaimed_rocks.config.ReclaimedRocksCommonConfigs;

public class ModFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES =
            DeferredRegister.create(ForgeRegistries.FEATURES, ReclaimedRocksMod.MOD_ID);

    public static final RegistryObject<Feature<OreConfiguration>> DOLOMITE_ORE = FEATURES.register("dolomite_ore",
            () -> new ConfigurableOreFeature(() -> ReclaimedRocksCommonConfigs.DOLOMITE_SIZE.get()));
    public static final RegistryObject<Feature<OreConfiguration>> WEATHERED_LIMESTONE_ORE = FEATURES.register("weathered_limestone_ore",
            () -> new ConfigurableOreFeature(() -> ReclaimedRocksCommonConfigs.WEATHERED_LIMESTONE_SIZE.get()));
    public static final RegistryObject<Feature<OreConfiguration>> GABBRO_ORE = FEATURES.register("gabbro_ore",
            () -> new ConfigurableOreFeature(() -> ReclaimedRocksCommonConfigs.GABBRO_SIZE.get()));

    public static void register(IEventBus eventBus) {
        FEATURES.register(eventBus);
    }
}
