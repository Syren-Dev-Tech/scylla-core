package tech.syren_dev.lib.scylla.loot_tables;

import net.minecraft.resources.ResourceLocation;

/**
 * Definition for a loot table.
 * 
 * In this library, a loot table definition primarily represents 
 * the resource location where the loot table JSON is located.
 */
public record LootTableDefinition(
    String name
) {
    public ResourceLocation getResourceLocation() {
        return ResourceLocation.fromNamespaceAndPath("scylla", name);
    }

    public boolean isValid() {
        return name != null && !name.isEmpty();
    }
}
