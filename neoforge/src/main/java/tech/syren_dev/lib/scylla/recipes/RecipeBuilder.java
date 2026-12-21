package tech.syren_dev.lib.scylla.recipes;

import java.util.Objects;

/**
 * Main builder for recipes.
 */
public class RecipeBuilder {
    protected final RecipeRegistry registry;
    protected final String name;

    public RecipeBuilder(RecipeRegistry registry, String name) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
    }

    public ShapedRecipeBuilder shaped() {
        return new ShapedRecipeBuilder(registry, name);
    }

    public ShapelessRecipeBuilder shapeless() {
        return new ShapelessRecipeBuilder(registry, name);
    }

    public SmeltingRecipeBuilder smelting() {
        return new SmeltingRecipeBuilder(registry, name);
    }

    public SmithingRecipeBuilder smithing() {
        return new SmithingRecipeBuilder(registry, name);
    }

    public StonecuttingRecipeBuilder stonecutting() {
        return new StonecuttingRecipeBuilder(registry, name);
    }
}
