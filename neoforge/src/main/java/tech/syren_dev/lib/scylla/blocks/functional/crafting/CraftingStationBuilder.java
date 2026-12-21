package tech.syren_dev.lib.scylla.blocks.functional.crafting;

import java.util.Objects;

/**
 * Builder for creating custom crafting stations.
 * 
 * Provides a fluent API for configuring crafting behavior:
 * - Grid size (input slots)
 * - Output slot count
 * - Automation support (hopper integration)
 * - Speed modifiers
 * 
 * Example usage:
 * <pre>{@code
 * register.crafting().create("royal_workbench", 3, 3, 1)
 *     .automatable(true)
 *     .speedModifier(1.5f)
 *     .register();
 * }</pre>
 */
public class CraftingStationBuilder {
    private final CraftingRegistry registry;
    private final String name;
    private final int gridWidth;
    private final int gridHeight;
    private final int outputSlots;
    
    private boolean automatable = false;
    private float speedModifier = 1.0f;

    public CraftingStationBuilder(CraftingRegistry registry, String name, 
                                 int gridWidth, int gridHeight, int outputSlots) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        
        if (gridWidth <= 0 || gridHeight <= 0 || outputSlots <= 0) {
            throw new IllegalArgumentException("Grid and output counts must be positive");
        }
        
        this.gridWidth = gridWidth;
        this.gridHeight = gridHeight;
        this.outputSlots = outputSlots;
    }

    /**
     * Enable/disable hopper automation for this crafting station.
     * 
     * Default: false
     * 
     * @param enabled Whether automation is supported
     * @return This builder for chaining
     */
    public CraftingStationBuilder automatable(boolean enabled) {
        this.automatable = enabled;
        return this;
    }

    /**
     * Set the crafting speed modifier.
     * 
     * Values > 1.0 speed up crafting.
     * Values < 1.0 slow down crafting.
     * 
     * Default: 1.0
     * 
     * @param speed The speed modifier
     * @return This builder for chaining
     */
    public CraftingStationBuilder speedModifier(float speed) {
        if (speed <= 0) {
            throw new IllegalArgumentException("Speed modifier must be positive");
        }
        this.speedModifier = speed;
        return this;
    }

    /**
     * Register this crafting station configuration.
     * 
     * @return The crafting definition
     */
    public CraftingDefinition register() {
        CraftingDefinition definition = new CraftingDefinition(
            name,
            gridWidth,
            gridHeight,
            outputSlots,
            automatable,
            speedModifier
        );
        return registry.register(name, definition);
    }
}
