import tech.syren_dev.lib.scylla.blocks.functional.InteractionHandler;
import tech.syren_dev.lib.scylla.blocks.functional.NBTSerializer;
import tech.syren_dev.lib.scylla.blocks.functional.NeighborUpdateHandler;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Immutable definition of a custom block entity configuration.
 * 
 * This record captures all the configuration needed to create and
 * manage a custom block entity, including tick logic and lifecycle hooks.
 * 
 * @param <BE> The BlockEntity type
 */
public record BlockEntityDefinition<BE extends BlockEntity>(
    String name,
    Function<BlockBehaviour.Properties, Block> blockFactory,
    Consumer<BlockEntityLifecycleContext> tickLogic,
    Runnable onLoad,
    Runnable onUnload,
    boolean ticksOnServer,
    boolean ticksOnClient,
    NBTSerializer<BE> nbtSerializer,
    InteractionHandler interactionHandler,
    NeighborUpdateHandler neighborUpdateHandler
) {
    /**
     * Check if this definition has tick logic configured.
     */
    public boolean hasTicking() {
        return tickLogic != null;
    }

    /**
     * Check if this definition has load logic.
     * 
     * @return true if load logic is present.
     */
    public boolean hasLoadLogic() {
        return onLoad != null;
    }

    /**
     * Check if this definition has unload logic.
     * 
     * @return true if unload logic is present.
     */
    public boolean hasUnloadLogic() {
        return onUnload != null;
    }

    /**
     * Check if this definition has NBT serialization.
     * 
     * @return true if NBT serializer is present.
     */
    public boolean hasNBTSerialization() {
        return nbtSerializer != null;
    }

    /**
     * Check if this definition has interaction handling.
     * 
     * @return true if interaction handler is present.
     */
    public boolean hasInteractionHandling() {
        return interactionHandler != null;
    }

    /**
     * Check if this definition has neighbor update handling.
     * 
     * @return true if neighbor update handler is present.
     */
    public boolean hasNeighborUpdateHandling() {
        return neighborUpdateHandler != null;
    }
}
