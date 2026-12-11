package com.github.syren_dev_tech.scylla.blocks.decoration;

import com.github.syren_dev_tech.scylla.blocks.factory.SimpleBlockFactory;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BellBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Bells {

    private static final SimpleBlockFactory<BellBlock> FACTORY = new SimpleBlockFactory<>(Blocks.BELL, BellBlock::new);

    public static BlockDefinition<BellBlock> create(ModRegister register, String name) {
        return FACTORY.create(register, name);
    }

    public static BlockDefinition<BellBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return FACTORY.create(register, name, creativeTab);
    }

    public static BlockDefinition<BellBlock> create(ModRegister register, String name, Properties properties) {
        return FACTORY.create(register, name, properties);
    }

    public static BlockDefinition<BellBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return FACTORY.create(register, name, properties, creativeTab);
    }

    private Bells() {
        // Prevent instantiation
    }
}
