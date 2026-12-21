package tech.syren_dev.lib.scylla.items.combat;

import tech.syren_dev.lib.scylla.items.factory.SimpleItemFactory;
import tech.syren_dev.lib.scylla.items.factory.SimpleItemFactory.RegistryCategory;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item.Properties;

public class Crossbows {

    private Crossbows() {}

    public static ItemDefinition<CrossbowItem> create(ModRegister register, String name) {
        return SimpleItemFactory.create(register, name, CrossbowItem::new, RegistryCategory.WEAPONS);
    }

    public static ItemDefinition<CrossbowItem> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return SimpleItemFactory.create(register, name, creativeTab, CrossbowItem::new, RegistryCategory.WEAPONS);
    }

    public static ItemDefinition<CrossbowItem> create(ModRegister register, String name, Properties properties) {
        return SimpleItemFactory.create(register, name, properties, CrossbowItem::new, RegistryCategory.WEAPONS);
    }

    public static ItemDefinition<CrossbowItem> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return SimpleItemFactory.create(register, name, properties, creativeTab, CrossbowItem::new, RegistryCategory.WEAPONS);
    }
}
