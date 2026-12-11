package com.github.syren_dev_tech.scylla.registry.definitions;

import com.github.syren_dev_tech.scylla.blocks.ModBlocks;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

import java.util.function.Function;

public class FunctionalBlockDefinition<T extends Block> implements BlockSetDefinition<FunctionalBlockDefinition.FunctionalBlockSet<T>> {

    public record FunctionalBlockSet<T extends Block>(BlockDefinition<T> block) {}

    private final Function<Properties, T> constructor;
    private final Block baseBlock;

    public FunctionalBlockDefinition(Block baseBlock, Function<Properties, T> constructor) {
        this.baseBlock = baseBlock;
        this.constructor = constructor;
    }

    @Override
    public FunctionalBlockSet<T> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(baseBlock), creativeTab);
    }

    @Override
    public FunctionalBlockSet<T> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return new FunctionalBlockSet<>(ModBlocks.create(register.blockRegistry, name, properties, constructor, creativeTab));
    }

    public static <T extends Block> FunctionalBlockDefinition<T> create(Block baseBlock, Function<Properties, T> constructor) {
        return new FunctionalBlockDefinition<>(baseBlock, constructor);
    }
}
