package com.github.syren_dev_tech.scylla.blocks.base;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.function.BiFunction;

public abstract class BaseEntityBlock<T extends BlockEntity> extends Block implements EntityBlock {
    private final BiFunction<BlockPos, BlockState, T> blockEntityFactory;

    protected BaseEntityBlock(Properties properties, BiFunction<BlockPos, BlockState, T> blockEntityFactory) {
        super(properties);
        this.blockEntityFactory = blockEntityFactory;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return blockEntityFactory.apply(pos, state);
    }
}
