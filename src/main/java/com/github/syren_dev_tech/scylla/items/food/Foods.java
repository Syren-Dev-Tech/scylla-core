package com.github.syren_dev_tech.scylla.items.food;

import com.github.syren_dev_tech.scylla.items.factory.SimpleItemFactory;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;

public class Foods {

    private Foods() {}

    public static final FoodProperties properties(Integer hunger, Float saturation) {
        return new FoodProperties.Builder().saturationModifier(saturation).nutrition(hunger).build();
    }

    public static final ItemDefinition<Item> create(ModRegister register, String name) {
        return create(register, name, properties(1, 0.6f));
    }

    public static final ItemDefinition<Item> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, properties(1, 0.6f), creativeTab);
    }

    public static final ItemDefinition<Item> create(ModRegister register, String name, FoodProperties food) {
        return create(register, name, new Properties(), food);
    }

    public static final ItemDefinition<Item> create(ModRegister register, String name, FoodProperties food, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, new Properties(), food, creativeTab);
    }

    public static final ItemDefinition<Item> create(ModRegister register, String name, Properties properties) {
        return create(register, name, properties, properties(1, 0.6f));
    }

    public static final ItemDefinition<Item> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, properties, properties(1, 0.6f), creativeTab);
    }

    public static final ItemDefinition<Item> create(ModRegister register, String name, Properties properties, FoodProperties food) {
        return SimpleItemFactory.create(register, name, properties, (props) -> new Item(props.food(food)), SimpleItemFactory.RegistryCategory.FOODS);
    }

    public static final ItemDefinition<Item> create(ModRegister register, String name, Properties properties, FoodProperties food, ResourceKey<CreativeModeTab> creativeTab) {
        return SimpleItemFactory.create(register, name, properties, creativeTab, (props) -> new Item(props.food(food)), SimpleItemFactory.RegistryCategory.FOODS);
    }
}
