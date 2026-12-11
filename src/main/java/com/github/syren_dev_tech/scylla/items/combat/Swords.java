package com.github.syren_dev_tech.scylla.items.combat;

import com.github.syren_dev_tech.scylla.items.factory.TieredItemFactory;
import com.github.syren_dev_tech.scylla.items.factory.TieredItemFactory.RegistryCategory;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;

public class Swords {

    private Swords() {}

    /**
     * Creates an ItemDefinition for a sword with default properties and IRON tier.
     *
     * @param register     The mod register instance.
     * @param name         The name of the sword.
     * @return An ItemDefinition for the created sword.
     */
    public static ItemDefinition<SwordItem> create(ModRegister register, String name) {
        return create(register, name, new Properties(), Tiers.IRON);
    }

    /**
     * Creates an ItemDefinition for a sword with default properties, IRON tier, and a specific creative tab.
     *
     * @param register     The mod register instance.
     * @param name         The name of the sword.
     * @param creativeTab  The creative mode tab to add the sword to.
     * @return An ItemDefinition for the created sword.
     */
    public static ItemDefinition<SwordItem> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, new Properties(), Tiers.IRON, creativeTab);
    }

    /**
     * Creates an ItemDefinition for a sword with provided properties and default IRON tier.
     *
     * @param register   The mod register instance.
     * @param name       The name of the sword.
     * @param properties The item properties to use.
     * @return An ItemDefinition for the created sword.
     */
    public static ItemDefinition<SwordItem> create(ModRegister register, String name, Properties properties) {
        return create(register, name, properties, Tiers.IRON);
    }

    /**
     * Creates an ItemDefinition for a sword with provided properties, default IRON tier, and a specific creative tab.
     *
     * @param register     The mod register instance.
     * @param name         The name of the sword.
     * @param properties   The item properties to use.
     * @param creativeTab  The creative mode tab to add the sword to.
     * @return An ItemDefinition for the created sword.
     */
    public static ItemDefinition<SwordItem> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, properties, Tiers.IRON, creativeTab);
    }

    /**
     * Creates an ItemDefinition for a sword with provided properties and a specific tier.
     *
     * @param register   The mod register instance.
     * @param name       The name of the sword.
     * @param properties The item properties to use.
     * @param tier       The material tier of the sword.
     * @return An ItemDefinition for the created sword.
     */
    public static ItemDefinition<SwordItem> create(ModRegister register, String name, Properties properties, Tier tier) {
        return TieredItemFactory.create(register, name, properties, tier, SwordItem::new, RegistryCategory.WEAPONS);
    }

    /**
     * Creates an ItemDefinition for a sword with provided properties, a specific tier, and a specific creative tab.
     *
     * @param register     The mod register instance.
     * @param name         The name of the sword.
     * @param properties   The item properties to use.
     * @param tier         The material tier of the sword.
     * @param creativeTab  The creative mode tab to add the sword to.
     * @return An ItemDefinition for the created sword.
     */
    public static ItemDefinition<SwordItem> create(ModRegister register, String name, Properties properties, Tier tier, ResourceKey<CreativeModeTab> creativeTab) {
        return TieredItemFactory.create(register, name, properties, tier, creativeTab, SwordItem::new, RegistryCategory.WEAPONS);
    }
}
