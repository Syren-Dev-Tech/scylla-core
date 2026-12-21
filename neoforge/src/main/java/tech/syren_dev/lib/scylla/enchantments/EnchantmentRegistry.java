package tech.syren_dev.lib.scylla.enchantments;

import tech.syren_dev.lib.scylla.registry.ModRegister;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Registry for enchantments.
 * 
 * Manages enchantment definitions and provides factory methods
 * for creating custom enchantment configurations.
 */
public class EnchantmentRegistry {
    private final ModRegister register;
    private final Map<String, EnchantmentDefinition> enchantments = new HashMap<>();

    public EnchantmentRegistry(ModRegister register) {
        this.register = Objects.requireNonNull(register, "ModRegister cannot be null");
    }

    /**
     * Create a builder for a new enchantment.
     * 
     * @param name The registry name
     * @return A new builder
     */
    public EnchantmentBuilder create(String name) {
        Objects.requireNonNull(name, "Name cannot be null");
        return new EnchantmentBuilder(this, name);
    }

    /**
     * Register an enchantment definition.
     * 
     * @param name The registry name
     * @param definition The enchantment definition
     * @return The definition, for reference
     */
    public EnchantmentDefinition register(String name, EnchantmentDefinition definition) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(definition, "Definition cannot be null");
        
        if (!definition.isValid()) {
            throw new IllegalArgumentException("Enchantment definition is not valid: " + name);
        }
        
        enchantments.put(name, definition);
        return definition;
    }

    /**
     * Get a registered enchantment definition by name.
     * 
     * @param name The registry name
     * @return The enchantment definition, or null if not found
     */
    public EnchantmentDefinition get(String name) {
        return enchantments.get(name);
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
