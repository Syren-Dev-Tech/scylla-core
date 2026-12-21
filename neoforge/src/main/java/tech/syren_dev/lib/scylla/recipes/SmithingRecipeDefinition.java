package tech.syren_dev.lib.scylla.recipes;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;

/**
 * Definition for a smithing recipe.
 */
public record SmithingRecipeDefinition(
    String name,
    ItemStack template,
    ItemStack base,
    ItemStack addition,
    ItemStack result
) implements RecipeDefinition {

    @Override
    public boolean isValid() {
        return !template.isEmpty() && !base.isEmpty() && !addition.isEmpty() && !result.isEmpty();
    }

    @Override
    public ResourceLocation getResourceLocation() {
        return ResourceLocation.fromNamespaceAndPath("scylla", name);
    }
}
