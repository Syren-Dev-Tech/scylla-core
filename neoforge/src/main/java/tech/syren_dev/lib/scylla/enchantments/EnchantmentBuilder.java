package tech.syren_dev.lib.scylla.enchantments;

import java.util.Objects;

/**
 * Builder for creating custom enchantments.
 * 
 * Provides a fluent API for configuring enchantment behavior:
 * - Description key
 * - Max level
 * - Level scaling
 * - Rarity
 * 
 * Example usage:
 * <pre>{@code
 * register.enchantments().create("super_strength")
 *     .description("enchantments.scylla.super_strength")
 *     .maxLevel(5)
 *     .scaling(1.5f, 2.5f)
 *     .rarity(true)
 *     .register();
 * }</pre>
 */
public class EnchantmentBuilder {
    private final EnchantmentRegistry registry;
    private final String name;
    private String descriptionKey;
    private int maxLevel = 1;
    private float minLevelScaling = 1.0f;
    private float maxLevelScaling = 1.0f;
    private boolean rarityHigh = false;
    private final List<String> effectIds = new ArrayList<>();
    private final List<String> incompatibleIds = new ArrayList<>();

    public EnchantmentBuilder(EnchantmentRegistry registry, String name) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        this.descriptionKey = "enchantments." + name;
    }

    /**
     * Set the description translation key.
     * 
     * @param key The key
     * @return This builder for chaining
     */
    public EnchantmentBuilder description(String key) {
        this.descriptionKey = key;
        return this;
    }

    /**
     * Set the maximum level of the enchantment.
     * 
     * @param level The max level
     * @return This builder for chaining
     */
    public EnchantmentBuilder maxLevel(int level) {
        if (level <= 0) {
            throw new IllegalArgumentException("Max level must be positive");
        }
        this.maxLevel = level;
        return this;
    }

    /**
     * Set the level scaling modifiers.
     * 
     * @param min The minimum scaling
     * @param max The maximum scaling
     * @return This builder for chaining
     */
    public EnchantmentBuilder scaling(float min, float max) {
        if (min <= 0 || max <= 0 || min > max) {
            throw new IllegalArgumentException("Invalid scaling values");
        }
        this.minLevelScaling = min;
        this.maxLevelScaling = max;
        return this;
    }

    /**
     * Set whether this is a high rarity enchantment.
     * 
     * @param high Whether it is high rarity
     * @return This builder for chaining
     */
    public EnchantmentBuilder rarity(boolean high) {
        this.rarityHigh = high;
        return this;
    }

    /**
     * Add an enchantment effect ID.
     * 
     * @param effectId The ID of the effect
     * @return This builder for chaining
     */
    public EnchantmentBuilder addEffect(String effectId) {
        this.effectIds.add(effectId);
        return this;
    }

    /**
     * Add an incompatible enchantment ID.
     * 
     * @param incompatibleId The ID of the incompatible enchantment
     * @return This builder for chaining
     */
    public EnchantmentBuilder addIncompatible(String incompatibleId) {
        this.incompatibleIds.add(incompatibleId);
        return this;
    }

    /**
     * Register this enchantment configuration.
     * 
     * @return The enchantment definition
     */
    public EnchantmentDefinition register() {
        EnchantmentDefinition definition = new EnchantmentDefinition(
            name,
            descriptionKey,
            maxLevel,
            minLevelScaling,
            maxLevelScaling,
            rarityHigh,
            effectIds,
            incompatibleIds
        );
        return registry.register(name, definition);
    }
}
