package net.subthy.reclaimed_rocks.worldgen;

import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

import java.util.function.IntSupplier;

/**
 * Ore feature whose vein size is read from the mod config at placement time, so changes to
 * the config file apply without regenerating the datapack JSON. The "size" stored in the
 * configured feature JSON is ignored.
 */
public class ConfigurableOreFeature extends OreFeature {
    private final IntSupplier size;

    public ConfigurableOreFeature(IntSupplier size) {
        super(OreConfiguration.CODEC);
        this.size = size;
    }

    @Override
    public boolean place(FeaturePlaceContext<OreConfiguration> context) {
        OreConfiguration config = context.config();
        OreConfiguration sized = new OreConfiguration(config.targetStates, size.getAsInt(), config.discardChanceOnAirExposure);
        return super.place(new FeaturePlaceContext<>(context.topFeature(), context.level(), context.chunkGenerator(),
                context.random(), context.origin(), sized));
    }
}
