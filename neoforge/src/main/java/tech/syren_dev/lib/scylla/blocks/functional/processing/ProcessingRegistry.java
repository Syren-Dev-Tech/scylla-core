package tech.syren_dev.lib.scylla.blocks.functional.processing;

import tech.syren_dev.lib.scylla.registry.ModRegister;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Registry for processing machines.
 * 
 * Manages processing machine definitions and provides factory methods
 * for creating custom machine configurations.
 */
public class ProcessingRegistry {
    private final ModRegister register;
    private final Map<String, ProcessingDefinition> machines = new HashMap<>();

    public ProcessingRegistry(ModRegister register) {
        this.register = Objects.requireNonNull(register, "ModRegister cannot be null");
    }

    /**
     * Create a builder for a new processing machine.
     * 
     * @param name The registry name
     * @param processingSpeed The base processing speed
     * @param inputSlots Number of input slots
     * @param outputSlots Number of output slots
     * @return A new builder
     */
    public ProcessingMachineBuilder create(String name, int processingSpeed, int inputSlots, int outputSlots) {
        Objects.requireNonNull(name, "Name cannot be null");
        return new ProcessingMachineBuilder(this, name, processingSpeed, inputSlots, outputSlots);
    }

    /**
     * Register a processing machine definition.
     * 
     * @param name The registry name
     * @param definition The processing definition
     * @return The definition for reference
     */
    public ProcessingDefinition register(String name, ProcessingDefinition definition) {
        Objects.requireNonNull(name, "Name cannot be null");
        Objects.requireNonNull(definition, "Definition cannot be null");
        
        if (!definition.isValid()) {
            throw new IllegalArgumentException("Processing definition is not valid: " + name);
        }
        
        machines.put(name, definition);
        return definition;
    }

    /**
     * Get a registered processing machine definition by name.
     * 
     * @param name The registry name
     * @return The definition, or null if not found
     */
    public ProcessingDefinition get(String name) {
        return machines.get(name);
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
