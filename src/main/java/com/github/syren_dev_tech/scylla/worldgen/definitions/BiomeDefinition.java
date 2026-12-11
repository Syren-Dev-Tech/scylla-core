package com.github.syren_dev_tech.scylla.worldgen.definitions;

import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.structure.Structure;
import java.util.List;

public record BiomeDefinition(
    String name,
    float temperature,
    float humidity,
    float excess,
    float downfall,
    int spawnLight,
    int spawnLimiter,
    int waterColor,
    int fogColor,
    int grassColor,
    int skyColor,
    List<PlacedFeature> placedFeatures,
    List<Structure> structures
) {
}
