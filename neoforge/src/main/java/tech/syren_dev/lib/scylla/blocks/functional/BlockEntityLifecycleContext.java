package tech.syren_dev.lib.scylla.blocks.functional;

import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.core.BlockPos;

/**
 * Context provided to BlockEntity tick logic.
 * Contains the level, position, state, and time delta.
 * 
 * This allows block entities to access necessary data during their
 * tick cycle without exposing unnecessary details.
 */
public class BlockEntityLifecycleContext {
    private final Level level;
    private final BlockPos pos;
    private final BlockState state;
    private final long gameTick;

    public BlockEntityLifecycleContext(Level level, BlockPos pos, BlockState state, long gameTick) {
        this.level = level;
        this.pos = pos;
        this.state = state;
        this.gameTick = gameTick;
    }

    /**
     * @return The level (world) the block entity is in
     */
    public Level getLevel() {
        return level;
    }

    /**
     * @return The position of the block entity
     */
    public BlockPos getPos() {
        return pos;
    }

    /**
     * @return The current blockstate
     */
    public BlockState getState() {
        return state;
    }

    /**
     * @return The current game tick
     */
    public long getGameTick() {
        return gameTick;
    }

    /**
     * @return True if on server side
     */
    public boolean isServerLevel() {
        return !level.isClientSide;
    }

    /**
     * @return True if on client side
     */
    public boolean isClientLevel() {
        return level.isClientSide;
    }
}
