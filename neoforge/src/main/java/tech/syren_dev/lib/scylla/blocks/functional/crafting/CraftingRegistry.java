package tech.syren_dev.lib.scylla.blocks.functional.crafting;

import tech.syren_dev.lib.scylla.registry.ModRegister;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Registry for crafting stations.
 * 
 * Manages crafting station definitions and provides factory methods
 * for creating custom crafting configurations.
 */
public class CraftingRegistry {
    private final ModRegister register;
    private final Map<String, CraftingDefinition> stations = new HashMap<>();

    public CraftingRegistry(ModRegister register) {
        this.register = Objects.requireNonNull(register, "ModRegister cannot be null");
    }

    /**
     * Create a builder for a new crafting station.
     * 
     * @param name The registry name
     * @param gridWidth The grid width
     * @param gridHeight The grid height
     * @param outputSlots The number of output slots
     * @return A new builder
     */
    public CraftingStationBuilder create(String name, int gridWidth, int gridHeight, int outputSlots) {
        Objects.requireNonNull(name, "Name cannot be null");
        return new CraftingStationBuilder(this, name, gridWidth, gridHeight, outputSlots);
    }

    /**
     * Register a crafting station definition.
     * 
     * @param name The registry name
     * @param definition The crafting definition
     * @return The definition for reference
     */
    public CraftingDefinition register(String name, CraftingDefinition definition) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(definition, "Definition cannot be null");
        
        if (!definition.isValid()) {
            throw new IllegalArgumentException("Crafting definition is not valid: " + name);
        }
        
        stations.put(name, definition);
        return definition;
    }

    /**
     * Get a registered crafting station definition by name.
     * 
     * @param name The registry name
     * @return The definition, or null if not found
     */
    public CraftingDefinition get(String name) {
        return stations.get(name);
    }

    /**
     * Get the mod register context.
     * 
     * @return The ModRegister
     */
    public ModRegister getRegister() {
        return register;
    }
}
