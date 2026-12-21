package tech.syren_dev.lib.scylla.blocks.functional;

import net.minecraft.world.level.block.entity.BlockEntity;

/**
 * Handler for block interactions.
 */
public interface InteractionHandler {
    /**
     * Handles a block interaction.
     * 
     * @param state The block state.
     * @param level The level.
     * @param pos The position.
     * @param player The player.
     * @param hit The hit result.
     * @param blockEntity The block entity, if any.
     * @return The interaction result.
     */
    InteractionResult interact(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit, BlockEntity blockEntity);
}
