package tech.syren_dev.lib.scylla.recipes;

import net.minecraft.world.item.ItemStack;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Builder for shapeless recipes.
 */
public class ShapelessRecipeBuilder {
    private final RecipeRegistry registry;
    private final String name;
    private final List<ItemStack> ingredients = new ArrayList<>();
    private ItemStack result;

    public ShapelessRecipeBuilder(RecipeRegistry registry, String name) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
    }

    /**
     * Add an ingredient to the recipe.
     * 
     * @param item The item
     * @return This builder for chaining
     */
    public ShapelessRecipeBuilder ingredient(ItemStack item) {
        this.ingredients.add(item);
        return this;
    }

    /**
     * Set the result of the recipe.
     * 
     * @param result The result item
     * @return This builder for chaining
     */
    public ShapelessRecipeBuilder result(ItemStack result) {
        this.result = result;
        return this;
    }

    /**
     * Register this shapeless recipe.
     * 
     * @return The shapeless recipe definition
     */
    public ShapelessRecipeDefinition register() {
        ShapelessRecipeDefinition definition = new ShapelessRecipeDefinition(
            name,
            ingredients,
            result
        );
        return registry.register(name, definition);
    }
}
