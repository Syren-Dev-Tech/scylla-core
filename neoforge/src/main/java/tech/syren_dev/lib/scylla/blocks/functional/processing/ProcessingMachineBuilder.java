package tech.syren_dev.lib.scylla.blocks.functional.processing;

import java.util.Objects;

/**
 * Builder for creating custom processing machines.
 * 
 * Provides a fluent API for configuring machine behavior:
 * - Processing speed (how fast items are processed)
 * - Power consumption (energy per tick)
 * - Input/output slot counts
 * - Efficiency modifier
 * 
 * Example usage:
 * <pre>{@code
 * register.machines().create("crystal_processor", 100, 1, 1)
 *     .powerPerTick(20)
 *     .efficiency(1.5f)
 *     .register();
 * }</pre>
 */
public class ProcessingMachineBuilder {
    private final ProcessingRegistry registry;
    private final String name;
    private final int processingSpeed;
    private final int inputSlots;
    private final int outputSlots;
    
    private int powerPerTick = 10;
    private float efficiency = 1.0f;

    public ProcessingMachineBuilder(ProcessingRegistry registry, String name, 
                                   int processingSpeed, int inputSlots, int outputSlots) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
        
        if (processingSpeed <= 0) {
            throw new IllegalArgumentException("Processing speed must be positive");
        }
        if (inputSlots <= 0 || outputSlots <= 0) {
            throw new IllegalArgumentException("Slot counts must be positive");
        }
        
        this.processingSpeed = processingSpeed;
        this.inputSlots = inputSlots;
        this.outputSlots = outputSlots;
    }

    /**
     * Set the power consumption per tick.
     * 
     * Default: 10
     * 
     * @param power The power per tick
     * @return This builder for chaining
     */
    public ProcessingMachineBuilder powerPerTick(int power) {
        if (power <= 0) {
            throw new IllegalArgumentException("Power per tick must be positive");
        }
        this.powerPerTick = power;
        return this;
    }

    /**
     * Set the efficiency modifier.
     * 
     * Values > 1.0 speed up processing and reduce power consumption.
     * Values < 1.0 slow down processing and increase power consumption.
     * 
     * Default: 1.0
     * 
     * @param eff The efficiency modifier
     * @return This builder for chaining
     */
    public ProcessingMachineBuilder efficiency(float eff) {
        if (eff <= 0) {
            throw new IllegalArgumentException("Efficiency must be positive");
        }
        this.efficiency = eff;
        return this;
    }

    /**
     * Register this processing machine configuration.
     * 
     * @return The processing definition
     */
    public ProcessingDefinition register() {
        ProcessingDefinition definition = new ProcessingDefinition(
            name,
            processingSpeed,
            powerPerTick,
            inputSlots,
            outputSlots,
            efficiency
        );
        return registry.register(name, definition);
    }
}
