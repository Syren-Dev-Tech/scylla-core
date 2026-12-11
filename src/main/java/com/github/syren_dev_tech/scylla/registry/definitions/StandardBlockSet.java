package com.github.syren_dev_tech.scylla.registry.definitions;

import com.github.syren_dev_tech.scylla.blocks.redstone.types.ButtonBase;
import net.minecraft.world.level.block.*;

public record StandardBlockSet(BlockDefinition<Block> block, BlockDefinition<StairBlock> stairs, BlockDefinition<SlabBlock> slab, BlockDefinition<WallBlock> wall, BlockDefinition<PressurePlateBlock> pressurePlate, BlockDefinition<ButtonBase> button) {
}
