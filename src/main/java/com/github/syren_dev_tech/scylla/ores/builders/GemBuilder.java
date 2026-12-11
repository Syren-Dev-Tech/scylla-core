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
 * Builder for creating gem-based ore sets with an optional tool and armor set.
 *
 * Usage:
 * <pre>
 * var gemDef = Ores.gem("ruby")
 *     .withToolTier(Tiers.DIAMOND)
 *     .withArmorMaterial(ArmorMaterials.DIAMOND)
 *     .register(register);
 * </pre>
 */
public class GemBuilder extends GearCapableBuilder<GemBuilder> {

    private String gemName;
    private Item.Properties gemProperties = new Item.Properties();
    private String gemBlockName;
    private Properties gemBlockProperties = Properties.ofFullCopy(Blocks.DIAMOND_BLOCK);

    public GemBuilder(String name) {
        super(name);
        this.gemName = name;
        this.gemBlockName = name + "_block";
    }

    @Override
    protected GemBuilder self() {
        return this;
    }

    /**
     * Sets the name for the gem item.
     */
    public GemBuilder withGemName(String gemName) {
        this.gemName = BaseBuilder.requireName(gemName, "Gem item name");
        return this;
    }

    /**
     * Sets the properties for the gem item.
     */
    public GemBuilder withGemProperties(Item.Properties properties) {
        this.gemProperties = Objects.requireNonNull(properties, "Gem item properties cannot be null");
        return this;
    }

    /**
     * Sets the name for the gem storage block.
     */
    public GemBuilder withGemBlockName(String gemBlockName) {
        this.gemBlockName = BaseBuilder.requireName(gemBlockName, "Gem block name");
        return this;
    }

    /**
     * Sets the properties for the gem storage block.
     */
    public GemBuilder withGemBlockProperties(Properties properties) {
        this.gemBlockProperties = Objects.requireNonNull(properties, "Gem block properties cannot be null");
        return this;
    }

    /**
     * Registers the gem definition with all configured components.
     */
    public Ores.GemDefinition register(ModRegister register) {
        Objects.requireNonNull(register, "Register cannot be null");

        var ore = registerOre(register);
        var gem = registerItem(register, this.gemName, this.gemProperties);
        var gemBlock = registerStorageBlock(register, this.gemBlockName, this.gemBlockProperties);

        return new Ores.GemDefinition(this.name, ore, gem, gemBlock, registerTools(register), registerArmor(register));
    }
}
