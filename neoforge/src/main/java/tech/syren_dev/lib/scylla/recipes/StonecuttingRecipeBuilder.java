package tech.syren_dev.lib.scylla.recipes;

import net.minecraft.world.item.ItemStack;
import java.util.Objects;

/**
 * Builder for stonecutting recipes.
 */
public class StonecuttingRecipeBuilder {
    private final RecipeRegistry registry;
    private final String name;
    private ItemStack input;
    private ItemStack result;

    public StonecuttingRecipeBuilder(RecipeRegistry registry, String name) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
    }

    /**
     * Set the input item.
     * 
     * @param input The input item
     * @return This builder for chaining
     */
    public StonecuttingRecipeBuilder input(ItemStack input) {
        this.input = input;
        return this;
    }

    /**
     * Set the result item.
     * 
     * @param result The result item
     * @return This builder for chaining
     */
    public StonecuttingRecipeBuilder result(ItemStack result) {
        this.result = result;
        return this;
    }

    /**
     * Register this stonecutting recipe.
     * 
     * @return The stonecutting recipe definition
     */
    public StonecuttingRecipeDefinition register() {
        StonecuttingRecipeDefinition definition = new StonecuttingRecipeDefinition(
            name,
            input,
            result
        );
        return registry.register(name, definition);
    }
}
