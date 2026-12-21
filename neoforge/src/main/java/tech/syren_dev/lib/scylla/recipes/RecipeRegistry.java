package tech.syren_dev.lib.scylla.recipes;

import tech.syren_dev.lib.scylla.registry.ModRegister;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Registry for recipes.
 * 
 * Manages recipe definitions and provides factory methods
 * for creating custom recipe configurations.
 */
public class RecipeRegistry {
    private final ModRegister register;
    private final Map<String, RecipeDefinition> recipes = new HashMap<>();

    public RecipeRegistry(ModRegister register) {
        this.register = Objects.requireNonNull(register, "ModRegister cannot be null");
    }

    /**
     * Create a builder for a new recipe.
     * 
     * @param name The registry name
     * @return A new builder
     */
    public RecipeBuilder create(String name) {
        Objects.requireNonNull(name, "Name cannot be null");
        return new RecipeBuilder(this, name);
    }

    /**
     * Register a recipe definition.
     * 
     * @param name The registry name
     * @param definition The recipe definition
     * @return The definition, for reference
     */
    public RecipeDefinition register(String name, RecipeDefinition definition) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(definition, "Definition cannot be null");
        
        if (!definition.isValid()) {
            throw new IllegalArgumentException("Recipe definition is not valid: " + name);
        }
        
        recipes.put(name, definition);
        return definition;
    }

    /**
     * Get a registered recipe definition by name.
     * 
     * @param name The registry name
     * @return The recipe definition, or null if not found
     */
    public RecipeDefinition get(String name) {
        return recipes.get(name);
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
