package tech.syren_dev.lib.scylla.blocks.functional.storage;

/**
 * Definition for a custom storage block.
 * 
 * Captures all configuration needed for a storage block including
 * inventory size, slot count, accessibility, and cosmetics.
 */
public record StorageDefinition(
    String name,
    int slotCount,
    int maxStackSize,
    boolean doubleBlock,
    String accessLevel
) {
    public StorageDefinition(String name, int slotCount) {
        this(name, slotCount, 64, false, "public");
    }

    /**
     * Check if this storage is valid.
     */
    public boolean isValid() {
        return slotCount > 0 && slotCount <= 108 && maxStackSize > 0;
    }

    /**
     * Get total storage capacity.
     */
    public int getTotalCapacity() {
        return slotCount * maxStackSize;
    }

    /**
     * Check if this is a double-block storage (like double chest).
     */
    public boolean isDoubleBlock() {
        return doubleBlock;
    }

    /**
     * Check if this storage is accessible to all players.
     */
    public boolean isPublic() {
        return "public".equals(accessLevel);
    }
}
