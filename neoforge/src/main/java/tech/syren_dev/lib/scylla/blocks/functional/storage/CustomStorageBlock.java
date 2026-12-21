package tech.syren_dev.lib.scylla.blocks.functional.storage;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.core.BlockPos;

/**
 * Custom storage block implementation.
 * 
 * This is a demonstration of using the storage builder framework from Phase 3.
 * In a full implementation, this would integrate with BlockEntity, Menu, and Screen.
 * 
 * Example usage pattern:
 * <pre>{@code
 * register.storages().create("custom_chest")
 *     .maxStackSize(64)
 *     .doubleBlock(true)
 *     .accessLevel("public")
 *     .register();
 * }</pre>
 */
public class CustomStorageBlock extends Block {
    private final StorageDefinition definition;

    public CustomStorageBlock(Properties properties, StorageDefinition definition) {
        super(properties);
        this.definition = definition;
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide) {
            // In a full implementation, this would open a custom menu
            player.displayClientMessage(
                net.minecraft.network.chat.Component.literal("Storage: " + definition.name()),
                true
            );
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    public StorageDefinition getDefinition() {
        return definition;
    }
}
