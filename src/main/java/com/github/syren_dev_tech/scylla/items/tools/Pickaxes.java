package com.github.syren_dev_tech.scylla.items.tools;

import com.github.syren_dev_tech.scylla.items.factory.TieredItemFactory;
import com.github.syren_dev_tech.scylla.items.factory.TieredItemFactory.RegistryCategory;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;

public class Pickaxes {

    private Pickaxes() {}

    public static ItemDefinition<PickaxeItem> create(ModRegister register, String name, Properties properties, Tier tier) {
        return register.itemRegistry.create(name, (p) -> new PickaxeItem(tier, p))
                .properties(properties)
                .tier(tier)
                .tieredConstructor((t, p) -> new PickaxeItem(t, p))
                .category(RegistryCategory.TOOLS)
                .build();
    }

    public static ItemDefinition<PickaxeItem> create(ModRegister register, String name, Properties properties, Tier tier, ResourceKey<CreativeModeTab> creativeTab) {
        return register.itemRegistry.create(name, (p) -> new PickaxeItem(tier, p))
                .properties(properties)
                .tier(tier)
                .tieredConstructor((t, p) -> new PickaxeItem(t, p))
                .creativeTab(creativeTab)
                .category(RegistryCategory.TOOLS)
                .build();
    }
}
