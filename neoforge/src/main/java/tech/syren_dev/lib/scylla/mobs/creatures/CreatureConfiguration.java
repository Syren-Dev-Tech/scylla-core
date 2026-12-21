package tech.syren_dev.lib.scylla.mobs.creatures;

import tech.syren_dev.lib.scylla.nbt.NbtDataType;
import tech.syren_dev.lib.scylla.mobs.NbtMaskTintLayer;
import tech.syren_dev.lib.scylla.mobs.client.TextureDefinition;
import tech.syren_dev.lib.scylla.mobs.ai.AIGoal;
import tech.syren_dev.lib.scylla.mobs.AnimationHandler;
import tech.syren_dev.lib.scylla.mobs.MaskLayer;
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
