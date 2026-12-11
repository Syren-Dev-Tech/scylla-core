package com.github.syren_dev_tech.scylla.blocks.factory;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

import java.util.function.BiFunction;
import java.util.function.Function;

public abstract class TickingEntityBlockFactory<T extends Block & EntityBlock, BE extends BlockEntity> extends EntityBlockFactory<T, BE> {

    public TickingEntityBlockFactory(Block baseBlock, Function<Properties, T> blockConstructor, BiFunction<BlockPos, BlockState, BE> blockEntityFactory) {
        super(baseBlock, blockConstructor, blockEntityFactory);
    }
}
