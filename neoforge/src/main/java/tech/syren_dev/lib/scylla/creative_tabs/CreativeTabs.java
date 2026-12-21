package tech.syren_dev.lib.scylla.creative_tabs;

import tech.syren_dev.lib.scylla.registry.definitions.CreativeTabDefinition;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.ItemDefinition;
import net.minecraft.world.item.Item;

public class CreativeTabs {

    public static final CreativeTabDefinition create(ModRegister register, String name, ItemDefinition<? extends Item> item) {
        return register.creativeTabRegistry.register(name, item);
    }

    private CreativeTabs() {
        // Prevent instantiation
    }
}
