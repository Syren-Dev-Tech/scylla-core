package tech.syren_dev.lib.scylla.blocks.functional.furnace;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.crafting.RecipeType;

/**
 * Definition for a custom furnace-like block.
 * 
 * Captures all configuration needed for a furnace including
 * burn time, cook time, recipe type, and particles.
 */
public record FurnaceDefinition(
    String name,
    int burnTime,
    int cookTime,
    RecipeType<?> recipeType,
    boolean hasParticles,
    String particleType
) {
    public FurnaceDefinition(String name, int burnTime, int cookTime, RecipeType<?> recipeType) {
        this(name, burnTime, cookTime, recipeType, false, "");
    }

    /**
     * Check if this furnace has valid timings.
     */
    public boolean isValid() {
        return burnTime > 0 && cookTime > 0 && recipeType != null;
    }

    /**
     * Get burn time in ticks.
     */
    public int getBurnTime() {
        return burnTime;
    }

    /**
     * Get cook time in ticks.
     */
    public int getCookTime() {
        return cookTime;
    }

    /**
     * Check if this furnace produces particles.
     */
    public boolean producesParticles() {
        return hasParticles && !particleType.isEmpty();
    }
}
