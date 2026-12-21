package tech.syren_dev.lib.scylla.blocks.functional.furnace;

import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SmeltingRecipe;

import java.util.Objects;

/**
 * Builder for creating custom furnace-like blocks.
 * 
 * Provides a fluent API for configuring furnace behavior:
 * - Burn time (how long fuel lasts)
 * - Cook time (how long smelting takes)
 * - Recipe type (what recipes to use)
 * - Particle effects (optional visual feedback)
 * 
 * Example usage:
 * <pre>{@code
 * register.furnaces().create("obsidian_furnace")
 *     .burnTime(1600)
 *     .cookTime(200)
 *     .recipeType(RecipeType.SMELTING)
 *     .withParticles("flame")
 *     .register();
 * }</pre>
 */
public class FurnaceLikeBuilder {
    private final FurnaceRegistry registry;
    private final String name;
    
    private int burnTime = 1600;
    private int cookTime = 200;
    private RecipeType<?> recipeType = RecipeType.SMELTING;
    private boolean hasParticles = false;
    private String particleType = "";

    public FurnaceLikeBuilder(FurnaceRegistry registry, String name) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
    }

    /**
     * Set the burn time in ticks.
     * This determines how long one fuel item lasts.
     * 
     * Default: 1600 ticks
     * 
     * @param ticks The burn time in game ticks
     * @return This builder for chaining
     */
    public FurnaceLikeBuilder burnTime(int ticks) {
        if (ticks <= 0) {
            throw new IllegalArgumentException("Burn time must be positive");
        }
        this.burnTime = ticks;
        return this;
    }

    /**
     * Set the cook time in ticks.
     * This determines how long smelting takes.
     * 
     * Default: 200 ticks
     * 
     * @param ticks The cook time in game ticks
     * @return This builder for chaining
     */
    public FurnaceLikeBuilder cookTime(int ticks) {
        if (ticks <= 0) {
            throw new IllegalArgumentException("Cook time must be positive");
        }
        this.cookTime = ticks;
        return this;
    }

    /**
     * Set the recipe type to use.
     * 
     * Default: RecipeType.SMELTING
     * 
     * @param type The recipe type
     * @return This builder for chaining
     */
    public FurnaceLikeBuilder recipeType(RecipeType<?> type) {
        this.recipeType = Objects.requireNonNull(type, "Recipe type cannot be null");
        return this;
    }

    /**
     * Enable particle effects for this furnace.
     * 
     * @param particleId The particle ID (e.g., "flame", "smoke")
     * @return This builder for chaining
     */
    public FurnaceLikeBuilder withParticles(String particleId) {
        Objects.requireNonNull(particleId, "Particle ID cannot be null");
        if (particleId.isEmpty()) {
            this.hasParticles = false;
            this.particleType = "";
        } else {
            this.hasParticles = true;
            this.particleType = particleId;
        }
        return this;
    }

    /**
     * Register this furnace configuration.
     * 
     * @return The furnace definition
     */
    public FurnaceDefinition register() {
        FurnaceDefinition definition = new FurnaceDefinition(
            name,
            burnTime,
            cookTime,
            recipeType,
            hasParticles,
            particleType
        );
        return registry.register(name, definition);
    }
}
