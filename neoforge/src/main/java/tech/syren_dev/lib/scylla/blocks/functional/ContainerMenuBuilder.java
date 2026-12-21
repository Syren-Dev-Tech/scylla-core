package tech.syren_dev.lib.scylla.blocks.functional;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.Objects;
import java.util.function.BiFunction;

/**
 * Builder for creating custom AbstractContainerMenu implementations.
 * 
 * @param <T> The Menu type
 * @param <BE> The BlockEntity type
 */
public class ContainerMenuBuilder<T extends AbstractContainerMenu<T>, BE extends BlockEntity> {
    private final ContainerMenuRegistry<T, BE> registry;
    private final String name;
    private BiFunction<BE, net.minecraft.world.inventory.ContainerData, T> menuFactory;
    private int inputSlots = 0;
    private int outputSlots = 0;
    private int processingSlots = 0;
    private int dataSlots = 0;

    public ContainerMenuBuilder(ContainerMenuRegistry<T, BE> registry, String name) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
    }

    /**
     * Set the number of input slots.
     * 
     * @param count The number of input slots
     * @return This builder for chaining
     */
    public ContainerMenuBuilder<T, BE> withInputSlots(int count) {
        this.inputSlots = count;
        return this;
    }

    /**
     * Set the number of output slots.
     * 
     * @param count The number of output slots
     * @return This builder for chaining
     */
    public ContainerMenuBuilder<T, BE> withOutputSlots(int count) {
        this.outputSlots = count;
        return this;
    }

    /**
     * Set the number of processing slots.
     * 
     * @param count The number of processing slots
     * @return This builder for chaining
     */
    public ContainerMenuBuilder<T, BE> withProcessingSlots(int count) {
        this.processingSlots = count;
        return this;
    }

    /**
     * Set the number of data slots (for ContainerData).
     * 
     * @param count The number of data slots
     * @return This builder for chaining
     */
    public ContainerMenuBuilder<T, BE> withDataSlots(int count) {
        this.dataSlots = count;
        return this;
    }

    /**
     * Set the factory that creates the menu instance.
     * 
     * @param factory The factory function
     * @return This builder for chaining
     */
    public ContainerMenuBuilder<T, BE> withMenuFactory(BiFunction<BE, net.minecraft.world.inventory.ContainerData, T> factory) {
        this.menuFactory = factory;
        return this;
    }

    /**
     * Register the container menu.
     * 
     * @return The container menu definition
     */
    public ContainerMenuDefinition<T, BE> register() {
        if (menuFactory == null) {
            throw new IllegalStateException("Menu factory must be provided");
        }
        ContainerMenuDefinition<T, BE> definition = new ContainerMenuDefinition<>(
            name,
            menuFactory,
            inputSlots,
            outputSlots,
            processingSlots,
            dataSlots
        );
        return registry.register(name, definition);
    }
}
