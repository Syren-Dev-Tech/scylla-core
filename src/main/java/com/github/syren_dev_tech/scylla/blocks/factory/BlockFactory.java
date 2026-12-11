package com.github.syren_dev_tech.scylla.blocks.factory;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

import java.util.function.Function;

public abstract class BlockFactory<T extends Block> {
    protected final Block baseBlock;
    protected final Function<Properties, T> constructor;

    protected BlockFactory(Block baseBlock, Function<Properties, T> constructor) {
        this.baseBlock = baseBlock;
        this.constructor = constructor;
    }

    public BlockDefinition<T> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(baseBlock));
    }

    public BlockDefinition<T> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(baseBlock), creativeTab);
    }

    public BlockDefinition<T> create(ModRegister register, String name, Properties properties) {
        return register(register, name, properties);
    }

    public BlockDefinition<T> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register(register, name, properties, creativeTab);
    }

    protected abstract BlockDefinition<T> register(ModRegister register, String name, Properties properties);

    protected abstract BlockDefinition<T> register(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab);
}
