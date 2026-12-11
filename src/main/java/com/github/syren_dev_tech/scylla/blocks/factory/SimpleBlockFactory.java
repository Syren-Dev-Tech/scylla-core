package com.github.syren_dev_tech.scylla.blocks.factory;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

import java.util.function.Function;

public class SimpleBlockFactory<T extends Block> extends BlockFactory<T> {

    public SimpleBlockFactory(Block baseBlock, Function<Properties, T> constructor) {
        super(baseBlock, constructor);
    }

    @Override
    protected BlockDefinition<T> register(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> constructor.apply(properties)));
    }

    @Override
    protected BlockDefinition<T> register(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> constructor.apply(properties)), creativeTab);
    }
}
