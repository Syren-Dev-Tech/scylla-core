package tech.syren_dev.lib.scylla.blocks.functional.furnace;

import tech.syren_dev.lib.scylla.registry.ModRegister;
import net.minecraft.world.item.crafting.RecipeType;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Registry for furnace-like blocks.
 * 
 * Manages furnace definitions and provides factory methods
 * for creating custom furnace configurations.
 */
public class FurnaceRegistry {
    private final ModRegister register;
    private final Map<String, FurnaceDefinition> furnaces = new HashMap<>();

    public FurnaceRegistry(ModRegister register) {
        this.register = Objects.requireNonNull(register, "ModRegister cannot be null");
    }

    /**
     * Create a builder for a new furnace.
     * 
     * @param name The registry name
     * @return A new builder
     */
    public FurnaceLikeBuilder create(String name) {
        Objects.requireNonNull(name, "Name cannot be null");
        return new FurnaceLikeBuilder(this, name);
    }

    /**
     * Register a furnace definition.
     * 
     * @param name The registry name
     * @param definition The furnace definition
     * @return The definition for reference
     */
    public FurnaceDefinition register(String name, FurnaceDefinition definition) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(definition, "Definition cannot be null");
        
        if (!definition.isValid()) {
            throw new IllegalArgumentException("Furnace definition is not valid: " + name);
        }
        
        furnaces.put(name, definition);
        return definition;
    }

    /**
     * Get a registered furnace definition by name.
     * 
     * @param name The registry name
     * @return The definition, or null if not found
     */
    public FurnaceDefinition get(String name) {
        return furnaces.get(name);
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
