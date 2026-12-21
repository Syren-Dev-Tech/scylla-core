package tech.syren_dev.lib.scylla.blocks.functional;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

/**
 * Handler for neighbor block updates.
 */
public interface NeighborUpdateHandler {
    /**
     * Handles a neighbor update.
     * 
     * @param state The current block state.
     * @param level The level.
     * @param pos The position.
     * @param oldState The previous block state.
     * @param isNewlyPlaced Whether the block was newly placed.
     */
    void onNeighborUpdate(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean isNewlyPlaced);
}
