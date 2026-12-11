package com.github.syren_dev_tech.scylla.blocks.base;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.BiFunction;

public abstract class BaseTickingEntityBlock<T extends BlockEntity> extends BaseEntityBlock<T> {

    protected BaseTickingEntityBlock(Properties properties, BiFunction<BlockPos, BlockState, T> blockEntityFactory) {
        super(properties, blockEntityFactory);
    }

    @Override
    public abstract void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random);
}
