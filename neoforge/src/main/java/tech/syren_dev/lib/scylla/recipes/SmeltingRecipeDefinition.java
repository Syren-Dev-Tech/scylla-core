package tech.syren_dev.lib.scylla.recipes;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

/**
 * Definition for a smelting recipe.
 */
public record SmeltingRecipeDefinition(
    String name,
    ItemStack input,
    ItemStack output,
    float experience,
    int cookingTime
) implements RecipeDefinition {

    @Override
    public boolean isValid() {
        return !input.isEmpty() && !output.isEmpty() && cookingTime > 0;
    }

    @Override
    public ResourceLocation getResourceLocation() {
        return ResourceLocation.fromNamespaceAndPath("scylla", name);
    }
}
