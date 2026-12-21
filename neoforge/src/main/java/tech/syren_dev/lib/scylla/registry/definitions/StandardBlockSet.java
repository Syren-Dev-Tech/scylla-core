package tech.syren_dev.lib.scylla.registry.definitions;

import tech.syren_dev.lib.scylla.blocks.redstone.types.ButtonBase;
import net.minecraft.world.level.block.*;

public record StandardBlockSet(BlockDefinition<Block> block, BlockDefinition<StairBlock> stairs, BlockDefinition<SlabBlock> slab, BlockDefinition<WallBlock> wall, BlockDefinition<PressurePlateBlock> pressurePlate, BlockDefinition<ButtonBase> button) {
}
