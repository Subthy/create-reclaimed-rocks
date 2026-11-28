package net.subthy.reclaimed_rocks.worldgen;

import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

import java.util.function.IntSupplier;

/**
 * Vanilla ore feature whose vein size is read from the mod config at placement time,
 * instead of the "size" value baked into the configured_feature JSON.
 */
public class ConfigurableOreFeature extends OreFeature {
    private final IntSupplier size;

    public ConfigurableOreFeature(IntSupplier size) {
        super(OreConfiguration.CODEC);
        this.size = size;
    }

    @Override
    public boolean place(FeaturePlaceContext<OreConfiguration> context) {
        OreConfiguration baked = context.config();
        OreConfiguration configured = new OreConfiguration(baked.targetStates, size.getAsInt(), baked.discardChanceOnAirExposure);
        return super.place(new FeaturePlaceContext<>(context.topFeature(), context.level(), context.chunkGenerator(),
                context.random(), context.origin(), configured));
    }
}
