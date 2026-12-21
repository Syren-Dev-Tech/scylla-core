package tech.syren_dev.lib.scylla.blocks.functional.storage;

import java.util.Objects;

/**
 * Builder for creating custom storage blocks.
 * 
 * Provides a fluent API for configuring storage behavior:
 * - Slot count (how many items can be stored)
 * - Max stack size (capacity per slot)
 * - Double block support (like double chests)
 * - Access level (public/private/team)
 * 
 * Example usage:
 * <pre>{@code
 * register.storages().create("crystal_chest", 27)
 *     .maxStackSize(64)
 *     .doubleBlock(true)
 *     .accessLevel("public")
 *     .register();
 * }</pre>
 */
public class StorageBlockBuilder {
    private final StorageRegistry registry;
    private final String name;
    private final int slotCount;
    
    private int maxStackSize = 64;
    private boolean doubleBlock = false;
    private String accessLevel = "public";

    public StorageBlockBuilder(StorageRegistry registry, String name, int slotCount) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        
        if (slotCount <= 0 || slotCount > 108) {
            throw new IllegalArgumentException("Slot count must be between 1 and 108");
        }
        this.slotCount = slotCount;
    }

    /**
     * Set the max stack size for items in this storage.
     * 
     * Default: 64
     * 
     * @param size The max stack size
     * @return This builder for chaining
     */
    public StorageBlockBuilder maxStackSize(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("Max stack size must be positive");
        }
        this.maxStackSize = size;
        return this;
    }

    /**
     * Enable/disable double block mode (like double chests).
     * 
     * Default: false
     * 
     * @param enabled Whether this is a double block
     * @return This builder for chaining
     */
    public StorageBlockBuilder doubleBlock(boolean enabled) {
        this.doubleBlock = enabled;
        return this;
    }

    /**
     * Set the access level for this storage.
     * 
     * Valid values: "public", "private", "team"
     * Default: "public"
     * 
     * @param level The access level
     * @return This builder for chaining
     */
    public StorageBlockBuilder accessLevel(String level) {
        Objects.requireNonNull(level, "Access level cannot be null");
        if (!level.equals("public") && !level.equals("private") && !level.equals("team")) {
            throw new IllegalArgumentException("Invalid access level: " + level);
        }
        this.accessLevel = level;
        return this;
    }

    /**
     * Register this storage configuration.
     * 
     * @return The storage definition
     */
    public StorageDefinition register() {
        StorageDefinition definition = new StorageDefinition(
            name,
            slotCount,
            maxStackSize,
            doubleBlock,
            accessLevel
        );
        return registry.register(name, definition);
    }
}
