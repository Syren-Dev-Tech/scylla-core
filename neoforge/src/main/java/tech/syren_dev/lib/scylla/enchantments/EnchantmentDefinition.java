package tech.syren_dev.lib.scylla.enchantments;

import net.minecraft.resources.ResourceLocation;

/**
 * Definition for a custom enchantment.
 * 
 * Captures all configuration needed for an enchantment including
 * effect definition, level scaling, and loot table integration.
 */
public record EnchantmentDefinition(
    String name,
    String descriptionKey,
    int maxLevel,
    float minLevelScaling,
    float maxLevelScaling,
    boolean isRarityHigh,
    List<String> effectIds,
    List<String> incompatibleIds
) {
    public EnchantmentDefinition(String name, String descriptionKey, int maxLevel) {
        this(name, descriptionKey, maxLevel, 1.0f, 1.0f, false, List.of(), List.of());
    }

    /**
     * Check if this enchantment is valid.
     */
    public boolean isValid() {
        return maxLevel > 0 && minLevelScaling > 0 && maxLevelScaling > 0;
    }

    /**
     * Get the resource location for the enchantment.
     */
    public ResourceLocation getResourceLocation() {
        return ResourceLocation.fromNamespaceAndPath("scylla", name);
    }
}
