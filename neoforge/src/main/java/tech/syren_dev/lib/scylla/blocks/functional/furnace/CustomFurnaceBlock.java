package tech.syren_dev.lib.scylla.blocks.functional.furnace;

import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.core.BlockPos;

/**
 * Custom furnace block implementation.
 * 
 * This is a demonstration of using the furnace builder framework from Phase 2.
 * In a full implementation, this would integrate with BlockEntity, Menu, and Screen.
 * 
 * Example usage pattern:
 * <pre>{@code
 * register.furnaces().create("custom_furnace")
 *     .burnTime(1600)
 *     .cookTime(200)
 *     .recipeType(RecipeType.SMELTING)
 *     .withParticles("flame")
 *     .register();
 * }</pre>
 */
public class CustomFurnaceBlock extends Block {
    private final FurnaceDefinition definition;

    public CustomFurnaceBlock(Properties properties, FurnaceDefinition definition) {
        super(properties);
        this.definition = definition;
    }

    @Override
    public InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        if (!level.isClientSide) {
            // In a full implementation, this would open a custom menu
            player.displayClientMessage(
                net.minecraft.network.chat.Component.literal("Furnace: " + definition.name()),
                true
            );
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    public FurnaceDefinition getDefinition() {
        return definition;
    }
}
