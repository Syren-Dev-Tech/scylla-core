package com.github.syren_dev_tech.scylla.mobs.creatures;

import com.github.syren_dev_tech.scylla.nbt.NbtDataType;
import com.github.syren_dev_tech.scylla.mobs.NbtMaskTintLayer;
import com.github.syren_dev_tech.scylla.mobs.client.TextureDefinition;
import com.github.syren_dev_tech.scylla.mobs.ai.AIGoal;
import com.github.syren_dev_tech.scylla.mobs.AnimationHandler;
import com.github.syren_dev_tech.scylla.mobs.MaskLayer;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/**
 * Represents the immutable configuration of a custom creature.
 * This configuration is used by the creature instance to access its properties and behaviors.
 */
public record CreatureConfiguration<T extends CustomCreature>(
    String name,
    List<Function<T, AIGoal>> goals,
    List<MaskLayer<T>> maskLayers,
    List<NbtMaskTintLayer> nbtMaskTintLayers,
    Map<String, AnimationHandler<T>> animators,
    Map<String, TextureDefinition> textures,
    Map<String, NbtDataType> nbtSchema,
    Set<String> syncedNbtFields,
    boolean rideable,
    float shadowSize
) {
}
