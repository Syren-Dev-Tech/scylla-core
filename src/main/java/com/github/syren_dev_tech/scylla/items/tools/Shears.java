package com.github.syren_dev_tech.scylla.items.tools;

import com.github.syren_dev_tech.scylla.items.factory.SimpleItemFactory;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.ShearsItem;

public class Shears {

    private Shears() {}

    public static final ItemDefinition<ShearsItem> create(ModRegister register, String name) {
        return create(register, name, new Item.Properties());
    }

    public static final ItemDefinition<ShearsItem> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, new Item.Properties(), creativeTab);
    }

    public static final ItemDefinition<ShearsItem> create(ModRegister register, String name, Properties properties) {
        return SimpleItemFactory.create(register, name, properties, ShearsItem::new, SimpleItemFactory.RegistryCategory.TOOLS);
    }

    public static final ItemDefinition<ShearsItem> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return SimpleItemFactory.create(register, name, properties, creativeTab, ShearsItem::new, SimpleItemFactory.RegistryCategory.TOOLS);
    }
}
