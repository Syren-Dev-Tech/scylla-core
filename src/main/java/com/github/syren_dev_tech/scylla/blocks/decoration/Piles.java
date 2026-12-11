package com.github.syren_dev_tech.scylla.blocks.decoration;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SnowLayerBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Piles {

    public static BlockDefinition<SnowLayerBlock> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.SNOW));
    }

    public static BlockDefinition<SnowLayerBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.SNOW), creativeTab);
    }

    public static BlockDefinition<SnowLayerBlock> create(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new SnowLayerBlock(properties)));
    }

    public static BlockDefinition<SnowLayerBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new SnowLayerBlock(properties)), creativeTab);
    }

    private Piles() {
        // Prevent instantiation
    }
}
