package tech.syren_dev.lib.scylla.blocks.functional.crafting;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.core.BlockPos;

/**
 * Custom crafting station block implementation.
 * 
 * This demonstrates a crafting table with customizable grid size.
 * Extends the Phase 2 frameworks with crafting-specific logic.
 */
public class CustomCraftingBlock extends Block {
    private final CraftingDefinition definition;

    public CustomCraftingBlock(Properties properties, CraftingDefinition definition) {
        super(properties);
        this.definition = definition;
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide) {
            player.displayClientMessage(
                net.minecraft.network.chat.Component.literal(
                    "Crafting: " + definition.name() + " (" + definition.getGridSize() + " slots)"
                ),
                true
            );
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    public CraftingDefinition getDefinition() {
        return definition;
    }
}
