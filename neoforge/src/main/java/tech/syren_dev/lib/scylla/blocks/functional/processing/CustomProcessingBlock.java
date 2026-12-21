package tech.syren_dev.lib.scylla.blocks.functional.processing;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.core.BlockPos;

/**
 * Custom processing machine block implementation.
 * 
 * This demonstrates a machine that processes items using energy.
 * Extends the Phase 2 frameworks with machine-specific logic.
 */
public class CustomProcessingBlock extends Block {
    private final ProcessingDefinition definition;

    public CustomProcessingBlock(Properties properties, ProcessingDefinition definition) {
        super(properties);
        this.definition = definition;
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide) {
            player.displayClientMessage(
                net.minecraft.network.chat.Component.literal(
                    "Machine: " + definition.name() + " (Speed: " + definition.processingSpeed() + ")"
                ),
                true
            );
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    public ProcessingDefinition getDefinition() {
        return definition;
    }
}
