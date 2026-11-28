package net.subthy.reclaimed_rocks.config;

import net.fabricmc.loader.api.FabricLoader;
import net.subthy.reclaimed_rocks.ReclaimedRocksMod;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * Vein size settings, stored in config/reclaimed_rocks.properties.
 * Missing or invalid values fall back to the default, and the file is rewritten
 * so it always lists every option.
 */
public class ReclaimedRocksCommonConfigs {
    public static final String FILE_NAME = "reclaimed_rocks.properties";

    public static final int DEFAULT_VEIN_SIZE = 40;
    // Vanilla ore veins are limited to 64; larger veins can reach past the area a feature
    // is allowed to write to during world generation.
    public static final int MAX_VEIN_SIZE = 64;

    public static final IntOption DOLOMITE_SIZE = new IntOption("dolomite_vein_size", "Size of Dolomite vein (0 disables it)");
    public static final IntOption WEATHERED_LIMESTONE_SIZE = new IntOption("weathered_limestone_vein_size", "Size of Weathered Limestone vein (0 disables it)");
    public static final IntOption GABBRO_SIZE = new IntOption("gabbro_vein_size", "Size of Gabbro vein (0 disables it)");

    private static final IntOption[] OPTIONS = {DOLOMITE_SIZE, WEATHERED_LIMESTONE_SIZE, GABBRO_SIZE};

    public static void load() {
        Path path = FabricLoader.getInstance().getConfigDir().resolve(FILE_NAME);
        Properties properties = new Properties();
        if (Files.exists(path)) {
            try (Reader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                properties.load(reader);
            } catch (IOException | IllegalArgumentException e) {
                ReclaimedRocksMod.LOGGER.error("Could not read {}, using default vein sizes", path, e);
            }
        }

        for (IntOption option : OPTIONS) {
            option.read(properties.getProperty(option.key));
        }
        save(path);
    }

    private static void save(Path path) {
        StringBuilder text = new StringBuilder("# Reclaimed Rocks config\n");
        for (IntOption option : OPTIONS) {
            text.append('\n')
                    .append("# ").append(option.comment).append('\n')
                    .append("# Range: 0 ~ ").append(MAX_VEIN_SIZE).append(", default: ").append(DEFAULT_VEIN_SIZE).append('\n')
                    .append(option.key).append('=').append(option.value).append('\n');
        }
        try {
            Files.createDirectories(path.getParent());
            try (Writer writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
                writer.write(text.toString());
            }
        } catch (IOException e) {
            ReclaimedRocksMod.LOGGER.error("Could not write {}", path, e);
        }
    }

    public static final class IntOption {
        private final String key;
        private final String comment;
        private volatile int value = DEFAULT_VEIN_SIZE;

        private IntOption(String key, String comment) {
            this.key = key;
            this.comment = comment;
        }

        public int get() {
            return value;
        }

        private void read(String raw) {
            if (raw == null) {
                value = DEFAULT_VEIN_SIZE;
                return;
            }
            try {
                int parsed = Integer.parseInt(raw.trim());
                if (parsed < 0 || parsed > MAX_VEIN_SIZE) {
                    ReclaimedRocksMod.LOGGER.warn("{}={} is outside 0-{}, using {}", key, parsed, MAX_VEIN_SIZE, DEFAULT_VEIN_SIZE);
                    value = DEFAULT_VEIN_SIZE;
                } else {
                    value = parsed;
                }
            } catch (NumberFormatException e) {
                ReclaimedRocksMod.LOGGER.warn("{}={} is not a number, using {}", key, raw, DEFAULT_VEIN_SIZE);
                value = DEFAULT_VEIN_SIZE;
            }
        }
    }
}
