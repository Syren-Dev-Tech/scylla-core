package com.github.syren_dev_tech.scylla.mobs;

import java.util.function.Function;
import com.github.syren_dev_tech.scylla.files.ResourcePath;
import com.github.syren_dev_tech.scylla.mobs.creatures.CreatureState;
import com.github.syren_dev_tech.scylla.mobs.creatures.CustomCreature;

/**
 * Represents a dynamic mask layer that can apply different textures and colors
 * based on the creature's current state.
 *
 * @param <T> The type of custom creature
 */
public class MaskLayer<T extends CustomCreature> {
    private final Function<CreatureState<T>, ResourcePath> mask;
    private final Function<CreatureState<T>, Integer> color;
    private final boolean legacyDefault;

    private MaskLayer(Function<CreatureState<T>, ResourcePath> mask, Function<CreatureState<T>, Integer> color, boolean legacyDefault) {
        this.mask = mask;
        this.color = color;
        this.legacyDefault = legacyDefault;
    }

    /**
     * Creates a mask layer with custom mask and color functions.
     *
     * @param mask Function to determine the mask texture based on creature state
     * @param color Function to determine the color (ARGB) based on creature state
     * @param <T> The creature type
     * @return A new mask layer
     */
    public static <T extends CustomCreature> MaskLayer<T> of(Function<CreatureState<T>, ResourcePath> mask, Function<CreatureState<T>, Integer> color) {
        return new MaskLayer<>(mask, color, false);
    }

    /**
     * Creates a legacy default mask layer with green tint (0, 255, 0, 255).
     * Used for backward compatibility with older rendering systems.
     *
     * @param mask Function to determine the mask texture based on creature state
     * @param <T> The creature type
     * @return A new legacy default mask layer
     */
    public static <T extends CustomCreature> MaskLayer<T> legacyDefault(Function<CreatureState<T>, ResourcePath> mask) {
        return new MaskLayer<>(mask, state -> CreatureBuilder.rgba(0, 255, 0, 255), true);
    }

    /**
     * Gets the mask texture function for this layer.
     */
    public Function<CreatureState<T>, ResourcePath> getMask() {
        return mask;
    }

    /**
     * Gets the color function for this layer.
     */
    public Function<CreatureState<T>, Integer> getColor() {
        return color;
    }

    /**
     * Returns whether this is a legacy default mask layer.
     */
    public boolean isLegacyDefault() {
        return this.legacyDefault;
    }
}
