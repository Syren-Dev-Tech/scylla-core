package com.github.syren_dev_tech.scylla.items.factory;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Tier;
import java.util.Objects;

/**
 * Generic factory for creating tiered items (tools, weapons) with minimal boilerplate.
 * Handles all standard overload combinations for name, properties, tier, and creative tab.
 */
public class TieredItemFactory {

    private TieredItemFactory() {
        // Prevent instantiation
    }

    /**
     * Functional interface for constructing a tiered item.
     */
    @FunctionalInterface
    public interface TieredItemConstructor<T extends Item> {
        T create(Tier tier, Properties properties);
    }

    /**
     * Registry category for organizing items in the registry's category maps.
     */
    public enum RegistryCategory {
        TOOLS("tools"),
        WEAPONS("weapons");

        private final String categoryName;

        RegistryCategory(String categoryName) {
            this.categoryName = categoryName;
        }

        public String getCategoryName() {
            return categoryName;
        }
    }

    /**
     * Creates a tiered item with specified properties, tier, and constructor.
     * This is the primary implementation method.
     */
    public static <T extends Item> ItemDefinition<T> create(
        ModRegister register,
        String name,
        Properties properties,
        Tier tier,
        TieredItemConstructor<T> constructor,
        RegistryCategory category
    ) {
        Objects.requireNonNull(register, "Register cannot be null");
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(properties, "Properties cannot be null");
        Objects.requireNonNull(tier, "Tier cannot be null");
        Objects.requireNonNull(constructor, "Constructor cannot be null");

        var item = register.itemRegistry.register(name, () -> constructor.create(tier, properties));
        categorizeItem(register, name, item, category);

        return item;
    }

    /**
     * Creates a tiered item with all specified parameters, including creative tab.
     */
    public static <T extends Item> ItemDefinition<T> create(
        ModRegister register,
        String name,
        Properties properties,
        Tier tier,
        ResourceKey<CreativeModeTab> creativeTab,
        TieredItemConstructor<T> constructor,
        RegistryCategory category
    ) {
        Objects.requireNonNull(register, "Register cannot be null");
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(properties, "Properties cannot be null");
        Objects.requireNonNull(tier, "Tier cannot be null");
        Objects.requireNonNull(creativeTab, "Creative tab cannot be null");
        Objects.requireNonNull(constructor, "Constructor cannot be null");

        var item = register.itemRegistry.register(name, () -> constructor.create(tier, properties), creativeTab);
        categorizeItem(register, name, item, category);

        return item;
    }

    private static void categorizeItem(ModRegister register, String name, ItemDefinition<?> item, RegistryCategory category) {
        switch (category) {
            case TOOLS -> register.itemRegistry.tools.put(name, item);
            case WEAPONS -> register.itemRegistry.weapons.put(name, item);
        }
    }
}
