package com.github.syren_dev_tech.scylla.items.tools;

import com.github.syren_dev_tech.scylla.items.factory.TieredItemFactory;
import com.github.syren_dev_tech.scylla.items.factory.TieredItemFactory.RegistryCategory;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;

public class Shovels {

    private Shovels() {}

    public static ItemDefinition<ShovelItem> create(ModRegister register, String name) {
        return create(register, name, new Properties(), Tiers.IRON);
    }

    public static ItemDefinition<ShovelItem> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, new Properties(), Tiers.IRON, creativeTab);
    }

    public static ItemDefinition<ShovelItem> create(ModRegister register, String name, Properties properties) {
        return create(register, name, properties, Tiers.IRON);
    }

    public static ItemDefinition<ShovelItem> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, properties, Tiers.IRON, creativeTab);
    }

    public static ItemDefinition<ShovelItem> create(ModRegister register, String name, Properties properties, Tier tier) {
        return TieredItemFactory.create(register, name, properties, tier, ShovelItem::new, RegistryCategory.TOOLS);
    }

    public static ItemDefinition<ShovelItem> create(ModRegister register, String name, Properties properties, Tier tier, ResourceKey<CreativeModeTab> creativeTab) {
        return TieredItemFactory.create(register, name, properties, tier, creativeTab, ShovelItem::new, RegistryCategory.TOOLS);
    }
}
