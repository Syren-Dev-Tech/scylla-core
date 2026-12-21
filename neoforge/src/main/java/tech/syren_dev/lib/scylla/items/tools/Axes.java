package tech.syren_dev.lib.scylla.items.tools;

import tech.syren_dev.lib.scylla.items.factory.TieredItemFactory;
import tech.syren_dev.lib.scylla.items.factory.TieredItemFactory.RegistryCategory;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;

public class Axes {

    private Axes() {}

    public static ItemDefinition<AxeItem> create(ModRegister register, String name, Properties properties, Tier tier) {
        return register.itemRegistry.create(name, (p) -> new AxeItem(tier, p))
                .properties(properties)
                .tier(tier)
                .tieredConstructor((t, p) -> new AxeItem(t, p))
                .category(RegistryCategory.TOOLS)
                .build();
    }

    public static ItemDefinition<AxeItem> create(ModRegister register, String name, Properties properties, Tier tier, ResourceKey<CreativeModeTab> creativeTab) {
        return register.itemRegistry.create(name, (p) -> new AxeItem(tier, p))
                .properties(properties)
                .tier(tier)
                .tieredConstructor((t, p) -> new AxeItem(t, p))
                .creativeTab(creativeTab)
                .category(RegistryCategory.TOOLS)
                .build();
    }
}
