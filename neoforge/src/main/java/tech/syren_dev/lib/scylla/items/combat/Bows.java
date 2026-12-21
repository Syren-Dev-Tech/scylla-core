package tech.syren_dev.lib.scylla.items.combat;

import tech.syren_dev.lib.scylla.items.factory.TieredItemFactory.RegistryCategory;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item.Properties;

public class Bows {

    private Bows() {}

    public static ItemDefinition<BowItem> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.itemRegistry.create(name, BowItem::new)
                .properties(properties)
                .constructor(BowItem::new)
                .creativeTab(creativeTab)
                .category(RegistryCategory.WEAPONS)
                .build();
    }
}
