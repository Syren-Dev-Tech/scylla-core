package tech.syren_dev.lib.scylla.blocks.functional.processing;

/**
 * Definition for a custom processing machine block.
 * 
 * Captures all configuration needed for a processing machine including
 * processing speed, power consumption, input/output counts, and efficiency.
 */
public record ProcessingDefinition(
    String name,
    int processingSpeed,
    int powerPerTick,
    int inputSlots,
    int outputSlots,
    float efficiency
) {
    public ProcessingDefinition(String name, int processingSpeed, int inputSlots, int outputSlots) {
        this(name, processingSpeed, 10, inputSlots, outputSlots, 1.0f);
    }

    /**
     * Check if this processing machine is valid.
     */
    public boolean isValid() {
        return processingSpeed > 0 && powerPerTick > 0 && 
               inputSlots > 0 && outputSlots > 0 && efficiency > 0;
    }

    /**
     * Get the actual processing time considering efficiency.
     */
    public int getProcessingTime() {
        return (int)(processingSpeed / efficiency);
    }

    /**
     * Get the actual power consumption considering efficiency.
     */
    public int getActualPowerPerTick() {
        return (int)(powerPerTick * efficiency);
    }

    /**
     * Check if this machine is high-efficiency (>1.0).
     */
    public boolean isHighEfficiency() {
        return efficiency > 1.0f;
    }
}
