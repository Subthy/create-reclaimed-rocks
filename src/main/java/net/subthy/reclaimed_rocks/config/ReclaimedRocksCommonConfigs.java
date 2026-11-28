package net.subthy.reclaimed_rocks.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public class ReclaimedRocksCommonConfigs {
    public static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    public static final ModConfigSpec SPEC;

    public static final int DEFAULT_VEIN_SIZE = 40;
    // Vanilla ore veins are limited to 64; larger veins can reach past the area a feature
    // is allowed to write to during world generation.
    public static final int MAX_VEIN_SIZE = 64;

    public static final ModConfigSpec.ConfigValue<Integer> DOLOMITE_SIZE;
    public static final ModConfigSpec.ConfigValue<Integer> WEATHERED_LIMESTONE_SIZE;
    public static final ModConfigSpec.ConfigValue<Integer> GABBRO_SIZE;

    static {
        BUILDER.push("Configs for Reclaimed Rocks Mod");

        DOLOMITE_SIZE = BUILDER.comment("Size of Dolomite vein (0 disables it)")
                .defineInRange("Dolomite Vein Size", DEFAULT_VEIN_SIZE, 0, MAX_VEIN_SIZE);

        WEATHERED_LIMESTONE_SIZE = BUILDER.comment("Size of Weathered Limestone vein (0 disables it)")
                .defineInRange("Weathered Limestone Vein Size", DEFAULT_VEIN_SIZE, 0, MAX_VEIN_SIZE);

        // Key keeps its original spelling so existing config files still load.
        GABBRO_SIZE = BUILDER.comment("Size of Gabbro vein (0 disables it)")
                .defineInRange("Gobbro Vein Size", DEFAULT_VEIN_SIZE, 0, MAX_VEIN_SIZE);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}
