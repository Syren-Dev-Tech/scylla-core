package com.github.syren_dev_tech.scylla.ores.builders;

import java.util.Objects;
import com.github.syren_dev_tech.scylla.ores.Ores;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

/**
 * Builder for creating metal-based ore sets with raw metal, ingot, nugget items,
 * and optional tool and armor sets.
 *
 * Usage:
 * <pre>
 * var metalDef = Ores.metal("copper")
 *     .withToolTier(Tiers.IRON)
 *     .withArmorMaterial(ArmorMaterials.IRON)
 *     .register(register);
 * </pre>
 */
public class MetalBuilder extends GearCapableBuilder<MetalBuilder> {

    private String rawMetalName;
    private String ingotName;
    private String nuggetName;
    private Item.Properties rawMetalProperties = new Item.Properties();
    private Item.Properties ingotProperties = new Item.Properties();
    private Item.Properties nuggetProperties = new Item.Properties();
    private String rawBlockName;
    private String metalBlockName;
    private Properties rawBlockProperties = Properties.ofFullCopy(Blocks.RAW_IRON_BLOCK);
    private Properties metalBlockProperties = Properties.ofFullCopy(Blocks.IRON_BLOCK);

    public MetalBuilder(String name) {
        super(name);
        this.rawMetalName = "raw_" + name;
        this.ingotName = name + "_ingot";
        this.nuggetName = name + "_nugget";
        this.rawBlockName = "raw_" + name + "_block";
        this.metalBlockName = name + "_block";
    }

    @Override
    protected MetalBuilder self() {
        return this;
    }

    /**
     * Sets the name for the raw metal item.
     */
    public MetalBuilder withRawMetalName(String rawMetalName) {
        this.rawMetalName = BaseBuilder.requireName(rawMetalName, "Raw metal item name");
        return this;
    }

    /**
     * Sets the name for the ingot item.
     */
    public MetalBuilder withIngotName(String ingotName) {
        this.ingotName = BaseBuilder.requireName(ingotName, "Ingot item name");
        return this;
    }

    /**
     * Sets the name for the nugget item.
     */
    public MetalBuilder withNuggetName(String nuggetName) {
        this.nuggetName = BaseBuilder.requireName(nuggetName, "Nugget item name");
        return this;
    }

    /**
     * Sets the properties for the raw metal item.
     */
    public MetalBuilder withRawMetalProperties(Item.Properties properties) {
        this.rawMetalProperties = Objects.requireNonNull(properties, "Raw metal properties cannot be null");
        return this;
    }

    /**
     * Sets the properties for the ingot item.
     */
    public MetalBuilder withIngotProperties(Item.Properties properties) {
        this.ingotProperties = Objects.requireNonNull(properties, "Ingot properties cannot be null");
        return this;
    }

    /**
     * Sets the properties for the nugget item.
     */
    public MetalBuilder withNuggetProperties(Item.Properties properties) {
        this.nuggetProperties = Objects.requireNonNull(properties, "Nugget properties cannot be null");
        return this;
    }

    /**
     * Sets the name for the raw metal storage block.
     */
    public MetalBuilder withRawBlockName(String rawBlockName) {
        this.rawBlockName = BaseBuilder.requireName(rawBlockName, "Raw block name");
        return this;
    }

    /**
     * Sets the name for the processed metal storage block.
     */
    public MetalBuilder withMetalBlockName(String metalBlockName) {
        this.metalBlockName = BaseBuilder.requireName(metalBlockName, "Metal block name");
        return this;
    }

    /**
     * Sets the properties for the raw metal storage block.
     */
    public MetalBuilder withRawBlockProperties(Properties properties) {
        this.rawBlockProperties = Objects.requireNonNull(properties, "Raw block properties cannot be null");
        return this;
    }

    /**
     * Sets the properties for the processed metal storage block.
     */
    public MetalBuilder withMetalBlockProperties(Properties properties) {
        this.metalBlockProperties = Objects.requireNonNull(properties, "Metal block properties cannot be null");
        return this;
    }

    /**
     * Registers the metal definition with all configured components.
     */
    public Ores.MetalDefinition register(ModRegister register) {
        Objects.requireNonNull(register, "Register cannot be null");

        var ore = registerOre(register);
        var rawMetal = registerItem(register, this.rawMetalName, this.rawMetalProperties);
        var ingot = registerItem(register, this.ingotName, this.ingotProperties);
        var nugget = registerItem(register, this.nuggetName, this.nuggetProperties);
        var rawBlock = registerStorageBlock(register, this.rawBlockName, this.rawBlockProperties);
        var metalBlock = registerStorageBlock(register, this.metalBlockName, this.metalBlockProperties);

        return new Ores.MetalDefinition(this.name, ore, rawMetal, ingot, nugget, rawBlock, metalBlock, registerTools(register), registerArmor(register));
    }
}
