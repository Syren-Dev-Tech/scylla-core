package com.github.syren_dev_tech.scylla.items;

import com.github.syren_dev_tech.scylla.registry.ItemRegistry;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;

public class ModItem {

    private ModItem() {}

    public static final ItemDefinition<Item> create(ItemRegistry itemRegistry, String name) {
        return create(itemRegistry, name, new Item.Properties(), null);
    }

    public static final ItemDefinition<Item> create(ItemRegistry itemRegistry, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(itemRegistry, name, new Item.Properties(), creativeTab);
    }

    public static final ItemDefinition<Item> create(ItemRegistry itemRegistry, String name, Item.Properties properties) {
        return create(itemRegistry, name, properties, null);
    }

    public static final ItemDefinition<Item> create(ItemRegistry itemRegistry, String name, Item.Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return itemRegistry.register(name, () -> new Item(properties), creativeTab);
    }
}
