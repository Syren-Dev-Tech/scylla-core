package com.github.syren_dev_tech.scylla.blocks.factory;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

import java.util.function.BiFunction;
import java.util.function.Function;

public abstract class EntityBlockFactory<T extends Block & EntityBlock, BE extends BlockEntity> extends BlockFactory<T> {

    protected final BiFunction<BlockPos, BlockState, BE> blockEntityFactory;

    protected EntityBlockFactory(Block baseBlock, Function<Properties, T> blockConstructor, BiFunction<BlockPos, BlockState, BE> blockEntityFactory) {
        super(baseBlock, blockConstructor);
        this.blockEntityFactory = blockEntityFactory;
    }
}
