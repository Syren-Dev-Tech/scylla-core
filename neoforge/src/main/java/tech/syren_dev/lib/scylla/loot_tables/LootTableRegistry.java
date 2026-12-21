package tech.syren_dev.lib.scylla.loot_tables;

import tech.syren_dev.lib.scylla.registry.ModRegister;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Registry for loot tables.
 */
public class LootTableRegistry {
    private final ModRegister register;
    private final Map<String, LootTableDefinition> lootTables = new HashMap<>();

    public LootTableRegistry(ModRegister register) {
        this.register = Objects.requireNonNull(register, "ModRegister cannot be null");
    }

    /**
     * Create a builder for a new loot table.
     * 
     * @param name The registry name
     * @return A new builder
     */
    public LootTableBuilder create(String name) {
        Objects.requireNonNull(name, "Name cannot be null");
        return new LootTableBuilder(this, name);
    }

    /**
     * Register a loot table definition.
     * 
     * @param name The registry name
     * @param definition The loot table definition
     * @return The definition, for reference
     */
    public LootTableDefinition register(String name, LootTableDefinition definition) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(definition, "Definition cannot be null");
        
        if (!definition.isValid()) {
            throw new IllegalArgumentException("Loot table definition is not valid: " + name);
        }
        
        lootTables.put(name, definition);
        return definition;
    }

    /**
     * Get a registered loot table definition by name.
     * 
     * @param name The registry name
     * @return The loot table definition, or null if not found
     */
    public LootTableDefinition get(String name) {
        return lootTables.get(name);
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
