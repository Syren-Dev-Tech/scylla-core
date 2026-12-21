package tech.syren_dev.lib.scylla.recipes;

import net.minecraft.world.item.ItemStack;
import java.util.Objects;

/**
 * Builder for smelting recipes.
 */
public class SmeltingRecipeBuilder {
    private final RecipeRegistry registry;
    private final String name;
    private ItemStack input;
    private ItemStack output;
    private float experience = 0.7f;
    private int cookingTime = 200;

    public SmeltingRecipeBuilder(RecipeRegistry registry, String name) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
    }

    /**
     * Set the input item.
     * 
     * @param input The input item
     * @return This builder for chaining
     */
    public SmeltingRecipeBuilder input(ItemStack input) {
        this.input = input;
        return this;
    }

    /**
     * Set the output item.
     * 
     * @param output The output item
     * @return This builder for chaining
     */
    public SmeltingRecipeBuilder output(ItemStack output) {
        this.output = output;
        return this;
    }

    /**
     * Set the experience yield.
     * 
     * @param experience The experience
     * @return This builder for chaining
     */
    public SmeltingRecipeBuilder experience(float experience) {
        this.experience = experience;
        return this;
    }

    /**
     * Set the cooking time in ticks.
     * 
     * @param cookingTime The cooking time
     * @return This builder for chaining
     */
    public SmeltingRecipeBuilder cookingTime(int cookingTime) {
        this.cookingTime = cookingTime;
        return this;
    }

    /**
     * Register this smelting recipe.
     * 
     * @return The smelting recipe definition
     */
    public SmeltingRecipeDefinition register() {
        SmeltingRecipeDefinition definition = new SmeltingRecipeDefinition(
            name,
            input,
            output,
            experience,
            cookingTime
        );
        return registry.register(name, definition);
    }
}
