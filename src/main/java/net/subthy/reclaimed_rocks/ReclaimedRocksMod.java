package net.subthy.reclaimed_rocks;

import com.mojang.logging.LogUtils;
import net.fabricmc.api.ModInitializer;
import net.subthy.reclaimed_rocks.block.ModBlocks;
import net.subthy.reclaimed_rocks.config.ReclaimedRocksCommonConfigs;
import net.subthy.reclaimed_rocks.item.ModCreativeModeTabs;
import net.subthy.reclaimed_rocks.worldgen.ModBiomeModifiers;
import net.subthy.reclaimed_rocks.worldgen.ModFeatures;
import org.slf4j.Logger;

public class ReclaimedRocksMod implements ModInitializer {
    // Must match the "id" in fabric.mod.json
    public static final String MOD_ID = "reclaimed_rocks";
    public static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitialize() {
        // Loaded first so the vein sizes are known before any world generation runs.
        ReclaimedRocksCommonConfigs.load();

        ModBlocks.register();
        ModCreativeModeTabs.register();
        ModFeatures.register();
        ModBiomeModifiers.register();
    }
}
