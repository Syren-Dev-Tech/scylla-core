package com.github.syren_dev_tech.scylla.ores.builders;

import java.util.Objects;
import com.github.syren_dev_tech.scylla.items.combat.Swords;
import com.github.syren_dev_tech.scylla.items.combat.Wearables;
import com.github.syren_dev_tech.scylla.items.tools.Axes;
import com.github.syren_dev_tech.scylla.items.tools.Hoes;
import com.github.syren_dev_tech.scylla.items.tools.Pickaxes;
import com.github.syren_dev_tech.scylla.items.tools.Shovels;
import com.github.syren_dev_tech.scylla.ores.Ores;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;

/**
 * Abstract builder for ore types that support tool and armor sets.
 * Extends BaseBuilder with functionality for creating tiered tools and armor.
 *
 * @param <T> The concrete builder type for fluent API
 */
public abstract class GearCapableBuilder<T extends GearCapableBuilder<T>> extends BaseBuilder<T> {

    protected Tier toolTier;
    protected Holder<ArmorMaterial> armorMaterial;
    protected boolean registerToolSet;
    protected boolean registerArmorSet;
    protected Item.Properties toolProperties = new Item.Properties();
    protected Item.Properties armorProperties = new Item.Properties();
    protected ResourceKey<CreativeModeTab> gearCreativeTab;

    protected GearCapableBuilder(String name) {
        super(name);
    }

    /**
     * Sets the tier for tools created by this builder.
     */
    public T withToolTier(Tier toolTier) {
        this.toolTier = Objects.requireNonNull(toolTier, "Tool tier cannot be null");
        this.registerToolSet = true;
        return self();
    }

    /**
     * Sets the properties for tools.
     */
    public T withToolProperties(Item.Properties toolProperties) {
        this.toolProperties = Objects.requireNonNull(toolProperties, "Tool properties cannot be null");
        return self();
    }

    /**
     * Enables or disables tool set registration.
     */
    public T enableToolSet(boolean enabled) {
        this.registerToolSet = enabled;
        return self();
    }

    /**
     * Sets the armor material for armor pieces created by this builder.
     */
    public T withArmorMaterial(Holder<ArmorMaterial> armorMaterial) {
        this.armorMaterial = Objects.requireNonNull(armorMaterial, "Armor material cannot be null");
        this.registerArmorSet = true;
        return self();
    }

    /**
     * Sets the properties for armor pieces.
     */
    public T withArmorProperties(Item.Properties armorProperties) {
        this.armorProperties = Objects.requireNonNull(armorProperties, "Armor properties cannot be null");
        return self();
    }

    /**
     * Enables or disables armor set registration.
     */
    public T enableArmorSet(boolean enabled) {
        this.registerArmorSet = enabled;
        return self();
    }

    /**
     * Sets the creative tab specifically for gear items (tools and armor).
     */
    public T withGearCreativeTab(ResourceKey<CreativeModeTab> creativeTab) {
        this.gearCreativeTab = creativeTab;
        return self();
    }

    /**
     * Registers a complete tool set (sword, pickaxe, axe, shovel, hoe) for this material.
     * Returns null if tool registration is disabled or tier is not set.
     */
    protected Ores.ToolSet registerTools(ModRegister register) {
        if (!this.registerToolSet || this.toolTier == null) {
            return null;
        }

        var tab = this.gearCreativeTab != null ? this.gearCreativeTab : this.itemCreativeTab;
        if (tab == null) {
            return new Ores.ToolSet(
                Swords.create(register, this.name + "_sword", this.toolProperties, this.toolTier),
                Pickaxes.create(register, this.name + "_pickaxe", this.toolProperties, this.toolTier),
                Axes.create(register, this.name + "_axe", this.toolProperties, this.toolTier),
                Shovels.create(register, this.name + "_shovel", this.toolProperties, this.toolTier),
                Hoes.create(register, this.name + "_hoe", this.toolProperties, this.toolTier)
            );
        }

        return new Ores.ToolSet(
            Swords.create(register, this.name + "_sword", this.toolProperties, this.toolTier, tab),
            Pickaxes.create(register, this.name + "_pickaxe", this.toolProperties, this.toolTier, tab),
            Axes.create(register, this.name + "_axe", this.toolProperties, this.toolTier, tab),
            Shovels.create(register, this.name + "_shovel", this.toolProperties, this.toolTier, tab),
            Hoes.create(register, this.name + "_hoe", this.toolProperties, this.toolTier, tab)
        );
    }

    /**
     * Registers a complete armor set (helmet, chestplate, leggings, boots) for this material.
     * Returns null if armor registration is disabled or material is not set.
     */
    protected Ores.ArmorSet registerArmor(ModRegister register) {
        if (!this.registerArmorSet || this.armorMaterial == null) {
            return null;
        }

        var tab = this.gearCreativeTab != null ? this.gearCreativeTab : this.itemCreativeTab;
        if (tab == null) {
            return new Ores.ArmorSet(
                Wearables.create(register, this.name + "_helmet", this.armorProperties, ArmorItem.Type.HELMET, this.armorMaterial),
                Wearables.create(register, this.name + "_chestplate", this.armorProperties, ArmorItem.Type.CHESTPLATE, this.armorMaterial),
                Wearables.create(register, this.name + "_leggings", this.armorProperties, ArmorItem.Type.LEGGINGS, this.armorMaterial),
                Wearables.create(register, this.name + "_boots", this.armorProperties, ArmorItem.Type.BOOTS, this.armorMaterial)
            );
        }

        return new Ores.ArmorSet(
            Wearables.create(register, this.name + "_helmet", this.armorProperties, ArmorItem.Type.HELMET, this.armorMaterial, tab),
            Wearables.create(register, this.name + "_chestplate", this.armorProperties, ArmorItem.Type.CHESTPLATE, this.armorMaterial, tab),
            Wearables.create(register, this.name + "_leggings", this.armorProperties, ArmorItem.Type.LEGGINGS, this.armorMaterial, tab),
            Wearables.create(register, this.name + "_boots", this.armorProperties, ArmorItem.Type.BOOTS, this.armorMaterial, tab)
        );
    }
}
