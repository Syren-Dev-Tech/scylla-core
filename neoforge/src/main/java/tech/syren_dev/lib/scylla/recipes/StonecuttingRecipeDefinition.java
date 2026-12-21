package tech.syren_dev.lib.scylla.recipes;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

/**
 * Definition for a stonecutting recipe.
 */
public record StonecuttingRecipeDefinition(
    String name,
    ItemStack input,
    ItemStack result
) implements RecipeDefinition {

    @Override
    public boolean isValid() {
        return !input.isEmpty() && !result.isEmpty();
    }

    @Override
    public ResourceLocation getResourceLocation() {
        return ResourceLocation.fromNamespaceAndPath("scylla", name);
    }
}
