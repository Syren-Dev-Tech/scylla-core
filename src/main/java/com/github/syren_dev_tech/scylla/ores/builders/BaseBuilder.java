package com.github.syren_dev_tech.scylla.ores.builders;

import java.util.Objects;
import com.github.syren_dev_tech.scylla.blocks.ModBlocks;
import com.github.syren_dev_tech.scylla.items.ModItem;
import com.github.syren_dev_tech.scylla.ores.Ores;
import com.github.syren_dev_tech.scylla.ores.types.Ore;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

/**
 * Abstract base builder for ore-related items and blocks.
 * Provides common functionality for all ore builder types.
 *
 * @param <T> The concrete builder type for fluent API
 */
public abstract class BaseBuilder<T extends BaseBuilder<T>> {

    protected final String name;
    protected String oreName;
    protected IntProvider xpRange = ConstantInt.of(0);
    protected Properties oreProperties = Properties.ofFullCopy(Blocks.IRON_ORE);
    protected ResourceKey<CreativeModeTab> itemCreativeTab;
    protected ResourceKey<CreativeModeTab> blockCreativeTab;

    protected BaseBuilder(String name) {
        this.name = requireName(name, "Material name");
        this.oreName = this.name + "_ore";
    }

    protected abstract T self();

    /**
     * Sets the name for the ore block.
     */
    public T withOreName(String oreName) {
        this.oreName = requireName(oreName, "Ore block name");
        return self();
    }

    /**
     * Sets the XP range dropped by this ore when mined.
     */
    public T withXpRange(IntProvider xpRange) {
        this.xpRange = Objects.requireNonNull(xpRange, "XP range cannot be null");
        return self();
    }

    /**
     * Sets the block properties for the ore.
     */
    public T withOreProperties(Properties properties) {
        this.oreProperties = Objects.requireNonNull(properties, "Ore properties cannot be null");
        return self();
    }

    /**
     * Sets the creative tab for items.
     */
    public T withItemCreativeTab(ResourceKey<CreativeModeTab> creativeTab) {
        this.itemCreativeTab = creativeTab;
        return self();
    }

    /**
     * Sets the creative tab for blocks.
     */
    public T withBlockCreativeTab(ResourceKey<CreativeModeTab> creativeTab) {
        this.blockCreativeTab = creativeTab;
        return self();
    }

    /**
     * Registers the ore block with the registry.
     */
    protected BlockDefinition<Ore> registerOre(ModRegister register) {
        return Ores.create(register, this.oreName, this.xpRange, this.oreProperties, this.blockCreativeTab);
    }

    /**
     * Registers a standard item with the registry.
     */
    protected ItemDefinition<Item> registerItem(ModRegister register, String itemName, Item.Properties properties) {
        if (this.itemCreativeTab == null) {
            return ModItem.create(register.itemRegistry, itemName, properties);
        }

        return ModItem.create(register.itemRegistry, itemName, properties, this.itemCreativeTab);
    }

    /**
     * Registers a storage block with the registry.
     */
    protected BlockDefinition<Block> registerStorageBlock(ModRegister register, String blockName, Properties properties) {
        if (this.blockCreativeTab == null) {
            return ModBlocks.create(register.blockRegistry, blockName, properties);
        }

        return ModBlocks.create(register.blockRegistry, blockName, properties, this.blockCreativeTab);
    }

    protected static String requireName(String value, String label) {
        Objects.requireNonNull(value, label + " cannot be null");

        if (value.isBlank()) {
            throw new IllegalArgumentException(label + " cannot be blank");
        }

        return value;
    }
}
