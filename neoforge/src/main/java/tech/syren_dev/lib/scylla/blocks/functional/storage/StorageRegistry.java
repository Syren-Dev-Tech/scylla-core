package tech.syren_dev.lib.scylla.blocks.functional.storage;

import tech.syren_dev.lib.scylla.registry.ModRegister;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Registry for storage blocks.
 * 
 * Manages storage definitions and provides factory methods
 * for creating custom storage configurations.
 */
public class StorageRegistry {
    private final ModRegister register;
    private final Map<String, StorageDefinition> storages = new HashMap<>();

    public StorageRegistry(ModRegister register) {
        this.register = Objects.requireNonNull(register, "ModRegister cannot be null");
    }

    /**
     * Create a builder for a new storage.
     * 
     * @param name The registry name
     * @param slotCount The number of slots
     * @return A new builder
     */
    public StorageBlockBuilder create(String name, int slotCount) {
        Objects.requireNonNull(name, "Name cannot be null");
        return new StorageBlockBuilder(this, name, slotCount);
    }

    /**
     * Register a storage definition.
     * 
     * @param name The registry name
     * @param definition The storage definition
     * @return The definition for reference
     */
    public StorageDefinition register(String name, StorageDefinition definition) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(definition, "Definition cannot be null");
        
        if (!definition.isValid()) {
            throw new IllegalArgumentException("Storage definition is not valid: " + name);
        }
        
        storages.put(name, definition);
        return definition;
    }

    /**
     * Get a registered storage definition by name.
     * 
     * @param name The registry name
     * @return The definition, or null if not found
     */
    public StorageDefinition get(String name) {
        return storages.get(name);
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
