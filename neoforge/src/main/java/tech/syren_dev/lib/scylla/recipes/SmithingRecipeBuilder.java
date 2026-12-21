package tech.syren_dev.lib.scylla.recipes;

import net.minecraft.world.item.ItemStack;
import java.util.Objects;

/**
 * Builder for smithing recipes.
 */
public class SmithingRecipeBuilder {
    private final RecipeRegistry registry;
    private final String name;
    private ItemStack template;
    private ItemStack base;
    private ItemStack addition;
    private ItemStack result;

    public SmithingRecipeBuilder(RecipeRegistry registry, String name) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
    }

    /**
     * Set the template item.
     * 
     * @param template The template item
     * @return This builder for chaining
     */
    public SmithingRecipeBuilder template(ItemStack template) {
        this.template = template;
        return this;
    }

    /**
     * Set the base item.
     * 
     * @param base The base item
     * @return This builder for chaining
     */
    public SmithingRecipeBuilder base(ItemStack base) {
        this.base = base;
        return this;
    }

    /**
     * Set the addition item.
     * 
     * @param addition The addition item
     * @return This builder for chaining
     */
    public SmithingRecipeBuilder addition(ItemStack addition) {
        this.addition = addition;
        return this;
    }

    /**
     * Set the result item.
     * 
     * @param result The result item
     * @return This builder for chaining
     */
    public SmithingRecipeBuilder result(ItemStack result) {
        this.result = result;
        return this;
    }

    /**
     * Register this smithing recipe.
     * 
     * @return The smithing recipe definition
     */
    public SmithingRecipeDefinition register() {
        SmithingRecipeDefinition definition = new SmithingRecipeDefinition(
            name,
            template,
            base,
            addition,
            result
        );
        return registry.register(name, definition);
    }
}
