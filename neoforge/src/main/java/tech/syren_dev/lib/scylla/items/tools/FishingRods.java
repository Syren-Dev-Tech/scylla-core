package tech.syren_dev.lib.scylla.items.tools;

import tech.syren_dev.lib.scylla.items.factory.SimpleItemFactory;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item.Properties;

public class FishingRods {

    private FishingRods() {}

    public static final ItemDefinition<FishingRodItem> create(ModRegister register, String name) {
        return create(register, name, new Properties());
    }

    public static final ItemDefinition<FishingRodItem> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, new Properties(), creativeTab);
    }

    public static final ItemDefinition<FishingRodItem> create(ModRegister register, String name, Properties properties) {
        return SimpleItemFactory.create(register, name, properties, FishingRodItem::new, SimpleItemFactory.RegistryCategory.TOOLS);
    }

    public static final ItemDefinition<FishingRodItem> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return SimpleItemFactory.create(register, name, properties, creativeTab, FishingRodItem::new, SimpleItemFactory.RegistryCategory.TOOLS);
    }
}
