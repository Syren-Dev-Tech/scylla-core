package com.github.syren_dev_tech.scylla.items.tools;

import com.github.syren_dev_tech.scylla.items.factory.SimpleItemFactory;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;

public class Buckets {

    private Buckets() {}

    public static final ItemDefinition<BucketItem> create(ModRegister register, String name) {
        return create(register, name, new Properties());
    }

    public static final ItemDefinition<BucketItem> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, new Properties(), creativeTab);
    }

    public static final ItemDefinition<BucketItem> create(ModRegister register, String name, Properties properties) {
        return create(register, name, properties, Fluids.EMPTY);
    }

    public static final ItemDefinition<BucketItem> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, properties, Fluids.EMPTY, creativeTab);
    }

    public static final ItemDefinition<BucketItem> create(ModRegister register, String name, Properties properties, Fluid fluid) {
        return SimpleItemFactory.create(register, name, properties, (props) -> new BucketItem(fluid, props), SimpleItemFactory.RegistryCategory.TOOLS);
    }

    public static final ItemDefinition<BucketItem> create(ModRegister register, String name, Properties properties, Fluid fluid, ResourceKey<CreativeModeTab> creativeTab) {
        return SimpleItemFactory.create(register, name, properties, creativeTab, (props) -> new BucketItem(fluid, props), SimpleItemFactory.RegistryCategory.TOOLS);
    }
}
