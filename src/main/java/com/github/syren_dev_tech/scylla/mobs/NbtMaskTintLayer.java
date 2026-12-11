package com.github.syren_dev_tech.scylla.mobs;

import com.github.syren_dev_tech.scylla.files.ResourcePath;

/**
 * Represents a tint layer that applies color based on NBT field values.
 * Supports both range-based tinting (interpolating between colors based on min/max values)
 * and boolean-based tinting (two colors based on true/false).
 */
public class NbtMaskTintLayer {
    private final ResourcePath mask;
    private final String fieldPath;
    private final TintMode mode;
    private final int minValue;
    private final int maxValue;
    private final int minColor;
    private final int maxColor;

    private NbtMaskTintLayer(ResourcePath mask, String fieldPath, TintMode mode, int minValue, int maxValue, int minColor, int maxColor) {
        this.mask = mask;
        this.fieldPath = fieldPath;
        this.mode = mode;
        this.minValue = minValue;
        this.maxValue = maxValue;
        this.minColor = minColor;
        this.maxColor = maxColor;
    }

    /**
     * Creates a range-based tint layer that interpolates color between minColor and maxColor
     * based on where the NBT field value falls between minValue and maxValue.
     *
     * @param mask The mask texture resource to tint
     * @param fieldPath The NBT field path to read from
     * @param minValue The minimum field value
     * @param maxValue The maximum field value
     * @param minColor The color to use at minValue (ARGB format)
     * @param maxColor The color to use at maxValue (ARGB format)
     * @return A new range-based tint layer
     */
    public static NbtMaskTintLayer forRange(ResourcePath mask, String fieldPath, int minValue, int maxValue, int minColor, int maxColor) {
        return new NbtMaskTintLayer(mask, fieldPath, TintMode.RANGE, minValue, maxValue, minColor, maxColor);
    }

    /**
     * Creates a boolean-based tint layer that uses falseColor when the NBT field is false
     * and trueColor when it is true.
     *
     * @param mask The mask texture resource to tint
     * @param fieldPath The NBT field path to read from
     * @param falseColor The color to use when field is false (ARGB format)
     * @param trueColor The color to use when field is true (ARGB format)
     * @return A new boolean-based tint layer
     */
    public static NbtMaskTintLayer forBoolean(ResourcePath mask, String fieldPath, int falseColor, int trueColor) {
        return new NbtMaskTintLayer(mask, fieldPath, TintMode.BOOLEAN, 0, 1, falseColor, trueColor);
    }

    /**
     * Gets the mask texture resource for this tint layer.
     */
    public ResourcePath getMask() {
        return this.mask;
    }

    /**
     * Gets the NBT field path that this tint layer reads from.
     */
    public String getFieldPath() {
        return this.fieldPath;
    }

    /**
     * Gets the tinting mode (RANGE or BOOLEAN).
     */
    public TintMode getMode() {
        return this.mode;
    }

    /**
     * Gets the minimum value (for RANGE mode) or 0 (for BOOLEAN mode).
     */
    public int getMinValue() {
        return this.minValue;
    }

    /**
     * Gets the maximum value (for RANGE mode) or 1 (for BOOLEAN mode).
     */
    public int getMaxValue() {
        return this.maxValue;
    }

    /**
     * Gets the minimum color (for RANGE mode at minValue, or false color for BOOLEAN mode).
     */
    public int getMinColor() {
        return this.minColor;
    }

    /**
     * Gets the maximum color (for RANGE mode at maxValue, or true color for BOOLEAN mode).
     */
    public int getMaxColor() {
        return this.maxColor;
    }

    /**
     * Enumeration of tinting modes for NBT mask layers.
     */
    public enum TintMode {
        /**
         * Interpolates color based on a numeric range.
         */
        RANGE,
        /**
         * Switches between two colors based on a boolean value.
         */
        BOOLEAN
    }
}
