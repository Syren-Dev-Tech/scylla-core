package tech.syren_dev.lib.scylla.recipes;

import net.minecraft.resources.ResourceLocation;

/**
 * Base interface for all recipe definitions.
 */
public interface RecipeDefinition {
    String name();
    boolean isValid();
    ResourceLocation getResourceLocation();
}
