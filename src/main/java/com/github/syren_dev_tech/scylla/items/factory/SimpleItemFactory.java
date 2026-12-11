package com.github.syren_dev_tech.scylla.items.factory;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import java.util.Objects;

/**
 * Generic factory for creating simple items (weapons, tools without tiers) with minimal boilerplate.
 * Handles all standard overload combinations for name, properties, and creative tab.
 */
public class SimpleItemFactory {

    private SimpleItemFactory() {
        // Prevent instantiation
    }

    /**
     * Functional interface for constructing a simple item.
     */
    @FunctionalInterface
    public interface SimpleItemConstructor<T extends Item> {
        T create(Properties properties);
    }

    /**
     * Registry category for organizing items in the registry's category maps.
     */
    public enum RegistryCategory {
        WEAPONS("weapons"),
        TOOLS("tools"),
        FOODS("foods");

        private final String categoryName;

        RegistryCategory(String categoryName) {
            this.categoryName = categoryName;
        }

        public String getCategoryName() {
            return categoryName;
        }
    }

    /**
     * Creates a simple item with default properties.
     */
    public static <T extends Item> ItemDefinition<T> create(
        ModRegister register,
        String name,
        SimpleItemConstructor<T> constructor,
        RegistryCategory category
    ) {
        return create(register, name, new Properties(), constructor, category);
    }

    /**
     * Creates a simple item with specified creative tab, using default properties.
     */
    public static <T extends Item> ItemDefinition<T> create(
        ModRegister register,
        String name,
        ResourceKey<CreativeModeTab> creativeTab,
        SimpleItemConstructor<T> constructor,
        RegistryCategory category
    ) {
        return create(register, name, new Properties(), creativeTab, constructor, category);
    }

    /**
     * Creates a simple item with specified properties.
     */
    public static <T extends Item> ItemDefinition<T> create(
        ModRegister register,
        String name,
        Properties properties,
        SimpleItemConstructor<T> constructor,
        RegistryCategory category
    ) {
        Objects.requireNonNull(register, "Register cannot be null");
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(properties, "Properties cannot be null");
        Objects.requireNonNull(constructor, "Constructor cannot be null");

        var item = register.itemRegistry.register(name, () -> constructor.create(properties));
        categorizeItem(register, name, item, category);

        return item;
    }

    /**
     * Creates a simple item with specified properties and creative tab.
     */
    public static <T extends Item> ItemDefinition<T> create(
        ModRegister register,
        String name,
        Properties properties,
        ResourceKey<CreativeModeTab> creativeTab,
        SimpleItemConstructor<T> constructor,
        RegistryCategory category
    ) {
        Objects.requireNonNull(register, "Register cannot be null");
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(properties, "Properties cannot be null");
        Objects.requireNonNull(creativeTab, "Creative tab cannot be null");
        Objects.requireNonNull(constructor, "Constructor cannot be null");

        var item = register.itemRegistry.register(name, () -> constructor.create(properties), creativeTab);
        categorizeItem(register, name, item, category);

        return item;
    }

    private static void categorizeItem(ModRegister register, String name, ItemDefinition<?> item, RegistryCategory category) {
        switch (category) {
            case WEAPONS -> register.itemRegistry.weapons.put(name, item);
            case TOOLS -> register.itemRegistry.tools.put(name, item);
            case FOODS -> register.itemRegistry.foods.put(name, item);
        }
    }
}
