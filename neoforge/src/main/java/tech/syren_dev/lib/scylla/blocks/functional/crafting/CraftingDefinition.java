package tech.syren_dev.lib.scylla.blocks.functional.crafting;

/**
 * Definition for a custom crafting station block.
 * 
 * Captures all configuration needed for a crafting station including
 * grid size, recipe validation, automation support, and speed modifiers.
 */
public record CraftingDefinition(
    String name,
    int gridWidth,
    int gridHeight,
    int outputSlots,
    boolean automatable,
    float speedModifier
) {
    public CraftingDefinition(String name, int gridWidth, int gridHeight, int outputSlots) {
        this(name, gridWidth, gridHeight, outputSlots, false, 1.0f);
    }

    /**
     * Check if this crafting station is valid.
     */
    public boolean isValid() {
        return gridWidth > 0 && gridHeight > 0 && outputSlots > 0 && speedModifier > 0;
    }

    /**
     * Get total grid size.
     */
    public int getGridSize() {
        return gridWidth * gridHeight;
    }

    /**
     * Check if this is a 3x3 crafting grid (like crafting table).
     */
    public boolean is3x3Grid() {
        return gridWidth == 3 && gridHeight == 3;
    }

    /**
     * Check if this supports automation (hoppers, etc).
     */
    public boolean supportsAutomation() {
        return automatable;
    }

    /**
     * Get the crafting speed multiplier.
     */
    public float getCraftingSpeed() {
        return speedModifier;
    }
}
