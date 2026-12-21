package tech.syren_dev.lib.scylla.blocks.functional;

import tech.syren_dev.lib.scylla.registry.ModRegister;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiFunction;

/**
 * Registry for custom container menus.
 * 
 * @param <T> The Menu type
 * @param <BE> The BlockEntity type
 */
public class ContainerMenuRegistry<T extends AbstractContainerMenu<T>, BE extends BlockEntity> {
    private final ModRegister register;
    private final Map<String, ContainerMenuDefinition<T, BE>> menus = new HashMap<>();

    public ContainerMenuRegistry(ModRegister register) {
        this.register = Objects.requireNonNull(register, "ModRegister cannot be null");
    }

    /**
     * Create a builder for a new container menu.
     * 
     * @param name The registry name
     * @return A new builder
     */
    public ContainerMenuBuilder<T, BE> create(String name) {
        Objects.requireNonNull(name, "Name cannot be null");
        return new ContainerMenuBuilder<>(this, name);
    }

    /**
     * Register a container menu definition.
     * 
     * @param name The registry name
     * @param definition The container menu definition
     * @return The definition, for reference
     */
    public ContainerMenuDefinition<T, BE> register(String name, ContainerMenuDefinition<T, BE> definition) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(definition, "Definition cannot be null");
        
        menus.put(name, definition);
        return definition;
    }

    /**
     * Get a registered container menu definition by name.
     * 
     * @param name The registry name
     * @return The container menu definition, or null if not found
     */
    public ContainerMenuDefinition<T, BE> get(String name) {
        return menus.get(name);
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
