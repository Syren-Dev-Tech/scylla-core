package tech.syren_dev.lib.scylla.items.combat;

import tech.syren_dev.lib.scylla.items.factory.TieredItemFactory.RegistryCategory;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.ShieldItem;

public class Shields {

    private Shields() {}

    public static ItemDefinition<ShieldItem> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.itemRegistry.create(name, ShieldItem::new)
                .properties(properties)
                .constructor(ShieldItem::new)
                .creativeTab(creativeTab)
                .category(RegistryCategory.WEAPONS)
                .build();
    }
}
