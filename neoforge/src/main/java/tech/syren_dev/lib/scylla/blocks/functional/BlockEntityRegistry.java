package tech.syren_dev.lib.scylla.blocks.functional;

import tech.syren_dev.lib.scylla.registry.ModRegister;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Registry for custom block entity builders.
 * 
 * Provides central management and entry points for creating custom
 * block entities with complex logic.
 * 
 * Example usage:
 * <pre>{@code
 * register.customBlockEntities().create("processor", MyProcessor::new)
 *     .withServerTicking(ctx -> processor.tick())
 *     .register();
 * }</pre>
 * 
 * @param <BE> The BlockEntity type this registry manages
 */
public class BlockEntityRegistry<BE extends BlockEntity> {
    private final ModRegister register;
    private final Map<String, BlockEntityDefinition<BE>> blockEntities = new HashMap<>();

    public BlockEntityRegistry(ModRegister register) {
        this.register = register;
    }

    /**
     * Create a builder for a new custom block entity.
     * 
     * @param name The registry name
     * @param blockFactory Factory function to create block instances
     * @return A new builder
     */
    public <T extends BlockEntity> CustomBlockEntityBuilder<T> create(
            String name,
            java.util.function.Function<net.minecraft.world.level.block.state.BlockBehaviour.Properties, net.minecraft.world.level.block.Block> blockFactory) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(blockFactory, "Block factory cannot be null");
        
        return new CustomBlockEntityBuilder<>(
            (BlockEntityRegistry<T>) this,
            name,
            blockFactory
        );
    }

    /**
     * Register a block entity definition.
     * 
     * @param name The registry name
     * @param definition The block entity definition
     * @return The definition for reference
     */
    public <T extends BlockEntity> BlockEntityDefinition<T> register(String name, BlockEntityDefinition<T> definition) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(definition, "Definition cannot be null");
        
        blockEntities.put(name, (BlockEntityDefinition<BE>) definition);
        return definition;
    }

    /**
     * Get a registered block entity definition by name.
     * 
     * @param name The registry name
     * @return The definition, or null if not found
     */
    public BlockEntityDefinition<BE> get(String name) {
        return blockEntities.get(name);
    }

    /**
     * Get the mod register context.
     * 
     * @return The ModRegister
     */
    public ModRegister getRegister() {
        return register;
    }
}
