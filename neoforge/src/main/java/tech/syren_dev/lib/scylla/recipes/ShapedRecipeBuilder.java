package tech.syren_dev.lib.scylla.recipes;

import net.minecraft.world.item.ItemStack;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Builder for shaped recipes.
 */
public class ShapedRecipeBuilder {
    private final RecipeRegistry registry;
    private final String name;
    private final List<String> shape = new ArrayList<>();
    private final List<ItemStack> ingredients = new ArrayList<>();
    private ItemStack result;

    public ShapedRecipeBuilder(RecipeRegistry registry, String name) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
    }

    /**
     * Set the shape of the recipe.
     * 
     * @param rows The rows of the shape
     * @return This builder for chaining
     */
    public ShapedRecipeBuilder shape(String... rows) {
        for (String row : rows) {
            this.shape.add(row);
        }
        return this;
    }

    /**
     * Set the ingredients for the shape.
     * 
     * @param ingredients The list of items
     * @return This builder for chaining
     */
    public ShapedRecipeBuilder ingredients(ItemStack... ingredients) {
        for (ItemStack item : ingredients) {
            this.ingredients.add(item);
        }
        return this;
    }

    /**
     * Set the result of the recipe.
     * 
     * @param result The result item
     * @return This builder for chaining
     */
    public ShapedRecipeBuilder result(ItemStack result) {
        this.result = result;
        return this;
    }

    /**
     * Register this shaped recipe.
     * 
     * @return The shaped recipe definition
     */
    public ShapedRecipeDefinition register() {
        ShapedRecipeDefinition definition = new ShapedRecipeDefinition(
            name,
            shape,
            ingredients,
            result
        );
        return registry.register(name, definition);
    }
}
