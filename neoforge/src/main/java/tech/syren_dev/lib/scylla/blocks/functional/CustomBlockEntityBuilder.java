package tech.syren_dev.lib.scylla.blocks.functional;

import tech.syren_dev.lib.scylla.registry.definitions.BlockDefinition;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;

import java.util.function.Consumer;
import java.util.function.Function;

/**
 * Builder for creating custom BlockEntity-based blocks with complex logic.
 * 
 * This builder provides a fluent API for configuring:
 * - Tick logic (server-side processing)
 * - NBT data persistence
 * - Block interaction handling
 * - Redstone input behavior
 * - Neighbor update handling
 * 
 * Example usage:
 * <pre>{@code
 * register.customBlocks().create("processor")
 *     .withTicking(ctx -> processor.tick(ctx))
 *     .withInteraction((player, state) -> handleClick())
 *     .register();
 * </pre>
 * 
 * @param <BE> The BlockEntity type this builder creates
 */
public class CustomBlockEntityBuilder<BE extends BlockEntity> {
    private final BlockEntityRegistry<BE> registry;
    private final String name;
    private final Function<BlockBehaviour.Properties, Block> blockFactory;
    
    private Consumer<BlockEntityLifecycleContext> tickLogic;
    private Runnable onLoad;
    private Runnable onUnload;
    private boolean ticksOnServer = true;
    private boolean ticksOnClient = false;
    private NBTSerializer<BE> nbtSerializer;
    private InteractionHandler interactionHandler;
    private NeighborUpdateHandler neighborUpdateHandler;

    public CustomBlockEntityBuilder(BlockEntityRegistry<BE> registry, String name, 
                                   Function<BlockBehaviour.Properties, Block> blockFactory) {
        this.registry = registry;
        this.name = name;
        this.blockFactory = blockFactory;
    }

    /**
     * Set the tick logic to run on the server each game tick.
     * 
     * @param tickLogic Consumer that receives the lifecycle context
     * @return This builder for chaining
     */
    public CustomBlockEntityBuilder<BE> withServerTicking(Consumer<BlockEntityLifecycleContext> tickLogic) {
        this.tickLogic = tickLogic;
        this.ticksOnServer = true;
        return this;
    }

    /**
     * Set the tick logic to run on the client each game tick.
     * Use sparingly - most logic should be server-side.
     * 
     * @param tickLogic Consumer that receives the lifecycle context
     * @return This builder for chaining
     */
    public CustomBlockEntityBuilder<BE> withClientTicking(Consumer<BlockEntityLifecycleContext> tickLogic) {
        this.tickLogic = tickLogic;
        this.ticksOnClient = true;
        return this;
    }

    /**
     * Set logic to run when the block entity loads.
     * 
     * @param onLoad Runnable for load logic
     * @return This builder for chaining
     */
    public CustomBlockEntityBuilder<BE> onLoad(Runnable onLoad) {
        this.onLoad = onLoad;
        return this;
    }

    /**
     * Set logic to run when the block entity unloads.
     * 
     * @param onUnload Runnable for unload logic
     * @return This builder for chaining
     */
    public CustomBlockEntityBuilder<BE> onUnload(Runnable onUnload) {
        this.onUnload = onUnload;
        return this;
    }

    /**
     * Set the NBT serializer for this block entity.
     * 
     * @param nbtSerializer The serializer
     * @return This builder for chaining
     */
    public CustomBlockEntityBuilder<BE> withNBT(NBTSerializer<BE> nbtSerializer) {
        this.nbtSerializer = nbtSerializer;
        return this;
    }

    /**
     * Set the interaction handler for this block.
     * 
     * @param interactionHandler The handler
     * @return This builder for chaining
     */
    public CustomBlockEntityBuilder<BE> withInteraction(InteractionHandler interactionHandler) {
        this.interactionHandler = interactionHandler;
        return this;
    }

    /**
     * Set the neighbor update handler for this block.
     * 
     * @param neighborUpdateHandler The handler
     * @return This builder for chaining
     */
    public CustomBlockEntityBuilder<BE> withNeighborUpdate(NeighborUpdateHandler neighborUpdateHandler) {
        this.neighborUpdateHandler = neighborUpdateHandler;
        return this;
    }

    /**
     * Register this block entity builder.
     * 
     * @return The definition for this block entity
     */
    public BlockEntityDefinition<BE> register() {
        BlockEntityDefinition<BE> definition = new BlockEntityDefinition<>(
            name,
            blockFactory,
            tickLogic,
            onLoad,
            onUnload,
            ticksOnServer,
            ticksOnClient,
            nbtSerializer,
            interactionHandler,
            neighborUpdateHandler
        );
        return registry.register(name, definition);
    }
}
