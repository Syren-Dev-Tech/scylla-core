package tech.syren_dev.lib.scylla.recipes;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import java.util.List;

/**
 * Definition for a shapeless recipe.
 */
public record ShapelessRecipeDefinition(
    String name,
    List<ItemStack> ingredients,
    ItemStack result
) implements RecipeDefinition {

    @Override
    public boolean isValid() {
        return !ingredients.isEmpty() && !result.isEmpty();
    }

    @Override
    public ResourceLocation getResourceLocation() {
        return ResourceLocation.fromNamespaceAndPath("scylla", name);
    }
}
