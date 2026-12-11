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
 * Builder for creating dust-based ore sets (without tools or armor).
 *
 * Usage:
 * <pre>
 * var dustDef = Ores.dust("sulfur")
 *     .register(register);
 * </pre>
 */
public class DustBuilder extends BaseBuilder<DustBuilder> {

    private String dustName;
    private Item.Properties dustProperties = new Item.Properties();
    private String dustBlockName;
    private Properties dustBlockProperties = Properties.ofFullCopy(Blocks.REDSTONE_BLOCK);

    public DustBuilder(String name) {
        super(name);
        this.dustName = name + "_dust";
        this.dustBlockName = name + "_block";
    }

    @Override
    protected DustBuilder self() {
        return this;
    }

    /**
     * Sets the name for the dust item.
     */
    public DustBuilder withDustName(String dustName) {
        this.dustName = BaseBuilder.requireName(dustName, "Dust item name");
        return this;
    }

    /**
     * Sets the properties for the dust item.
     */
    public DustBuilder withDustProperties(Item.Properties properties) {
        this.dustProperties = Objects.requireNonNull(properties, "Dust item properties cannot be null");
        return this;
    }

    /**
     * Sets the name for the dust storage block.
     */
    public DustBuilder withDustBlockName(String dustBlockName) {
        this.dustBlockName = BaseBuilder.requireName(dustBlockName, "Dust block name");
        return this;
    }

    /**
     * Sets the properties for the dust storage block.
     */
    public DustBuilder withDustBlockProperties(Properties properties) {
        this.dustBlockProperties = Objects.requireNonNull(properties, "Dust block properties cannot be null");
        return this;
    }

    /**
     * Registers the dust definition with all configured components.
     */
    public Ores.DustDefinition register(ModRegister register) {
        Objects.requireNonNull(register, "Register cannot be null");

        var ore = registerOre(register);
        var dust = registerItem(register, this.dustName, this.dustProperties);
        var dustBlock = registerStorageBlock(register, this.dustBlockName, this.dustBlockProperties);

        return new Ores.DustDefinition(this.name, ore, dust, dustBlock);
    }
}
