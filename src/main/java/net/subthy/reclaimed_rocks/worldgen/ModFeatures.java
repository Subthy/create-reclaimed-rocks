package net.subthy.reclaimed_rocks.worldgen;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.subthy.reclaimed_rocks.ReclaimedRocksMod;
import net.subthy.reclaimed_rocks.config.ReclaimedRocksCommonConfigs;

import java.util.function.IntSupplier;

public class ModFeatures {
    public static final Feature<OreConfiguration> DOLOMITE_ORE =
            register("dolomite_ore", ReclaimedRocksCommonConfigs.DOLOMITE_SIZE::get);
    public static final Feature<OreConfiguration> WEATHERED_LIMESTONE_ORE =
            register("weathered_limestone_ore", ReclaimedRocksCommonConfigs.WEATHERED_LIMESTONE_SIZE::get);
    public static final Feature<OreConfiguration> GABBRO_ORE =
            register("gabbro_ore", ReclaimedRocksCommonConfigs.GABBRO_SIZE::get);

    private static Feature<OreConfiguration> register(String name, IntSupplier size) {
        return Registry.register(BuiltInRegistries.FEATURE,
                ResourceLocation.fromNamespaceAndPath(ReclaimedRocksMod.MOD_ID, name), new ConfigurableOreFeature(size));
    }

    /** Called from the mod initializer; loading this class registers the features. */
    public static void register() {
    }
}
