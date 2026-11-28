package net.subthy.reclaimed_rocks.worldgen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.levelgen.GenerationStep;

/**
 * Adds the rock veins to every overworld biome. Replaces the NeoForge biome_modifier JSON files.
 */
public class ModBiomeModifiers {
    public static void register() {
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.Dolomite_Placed_Key);
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.Weathered_Limestone_Placed_Key);
        BiomeModifications.addFeature(BiomeSelectors.tag(BiomeTags.IS_OVERWORLD),
                GenerationStep.Decoration.UNDERGROUND_ORES, ModPlacedFeatures.Gabbro_Placed_Key);
    }
}
