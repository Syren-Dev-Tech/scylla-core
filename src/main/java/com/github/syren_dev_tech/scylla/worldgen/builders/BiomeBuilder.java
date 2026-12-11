package com.github.syren_dev_tech.scylla.worldgen.builders;

import com.github.syren_dev_tech.scylla.worldgen.definitions.BiomeDefinition;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.Structure;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class BiomeBuilder {

    private final String name;
    private float temperature = 0.7f;
    private float humidity = 0.4f;
    private float excess = 0.0f;
    private float downfall = 0.5f;
    private int spawnLight = 7;
    private int spawnLimiter = 10;
    private int waterColor = 0x3f76e4;
    private int fogColor = 0xc0c0c0;
    private int grassColor = 0x7db14d;
    private int skyColor = 0x78a7ff;
    private final List<PlacedFeature> placedFeatures = new ArrayList<>();
    private final List<Structure> structures = new ArrayList<>();

    public BiomeBuilder(String name) {
        this.name = Objects.requireNonNull(name, "Biome name cannot be null");
    }

    public BiomeBuilder withTemperature(float temperature) {
        this.temperature = temperature;
        return this;
    }

    public BiomeBuilder withHumidity(float humidity) {
        this.humidity = humidity;
        return this;
    }

    public BiomeBuilder withExcess(float excess) {
        this.excess = excess;
        return this;
    }

    public BiomeBuilder withDownfall(float downfall) {
        this.downfall = downfall;
        return this;
    }

    public BiomeBuilder withSpawnLight(int spawnLight) {
        this.spawnLight = spawnLight;
        return this;
    }

    public BiomeBuilder withSpawnLimiter(int spawnLimiter) {
        this.spawnLimiter = spawnLimiter;
        return this;
    }

    public BiomeBuilder withWaterColor(int waterColor) {
        this.waterColor = waterColor;
        return this;
    }

    public BiomeBuilder withFogColor(int fogColor) {
        this.fogColor = fogColor;
        return this;
    }

    public BiomeBuilder withGrassColor(int grassColor) {
        this.grassColor = grassColor;
        return this;
    }

    public BiomeBuilder withSkyColor(int skyColor) {
        this.skyColor = skyColor;
        return this;
    }

    public BiomeBuilder addPlacedFeature(PlacedFeature placedFeature) {
        this.placedFeatures.add(Objects.requireNonNull(placedFeature, "Placed feature cannot be null"));
        return this;
    }

    public BiomeBuilder addStructure(Structure structure) {
        this.structures.add(Objects.requireNonNull(structure, "Structure cannot be null"));
        return this;
    }

    public BiomeDefinition build() {
        return new BiomeDefinition(
            name,
            temperature,
            humidity,
            excess,
            downfall,
            spawnLight,
            spawnLimiter,
            waterColor,
            fogColor,
            grassColor,
            skyColor,
            List.copyOf(placedFeatures),
            List.copyOf(structures)
        );
    }
}
