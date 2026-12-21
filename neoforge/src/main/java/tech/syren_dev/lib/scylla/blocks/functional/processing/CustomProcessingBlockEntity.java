package tech.syren_dev.lib.scylla.blocks.functional.processing;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.nbt.ListTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Container;
import net.minecraft.network.chat.Component;

/**
 * Custom processing machine block entity.
 * 
 * Manages:
 * - Input/output inventories
 * - Energy storage
 * - Processing state and progress
 * - NBT persistence
 */
public class CustomProcessingBlockEntity extends BlockEntity implements Container {
    private final ItemStack[] inventory;
    private final ContainerData data = new SimpleContainerData(4);
    private final ProcessingDefinition definition;
    
    private int energy = 0;
    private int maxEnergy = 10000;
    private int processingProgress = 0;
    private int processingTime = 0;

    public CustomProcessingBlockEntity(BlockPos pos, BlockState state, ProcessingDefinition definition) {
        super(null, pos, state);
        this.definition = definition;
        this.inventory = new ItemStack[definition.inputSlots() + definition.outputSlots()];
        
        // Initialize empty stacks
        for (int i = 0; i < inventory.length; i++) {
            inventory[i] = ItemStack.EMPTY;
        }
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        
        // Save energy state
        tag.putInt("Energy", energy);
        tag.putInt("MaxEnergy", maxEnergy);
        
        // Save processing state
        tag.putInt("ProcessingProgress", processingProgress);
        tag.putInt("ProcessingTime", processingTime);

        // Save inventory
        CompoundTag itemsTag = new CompoundTag();
        for (int i = 0; i < inventory.length; i++) {
            if (!inventory[i].isEmpty()) {
                CompoundTag itemTag = new CompoundTag();
                itemTag.putByte("Slot", (byte) i);
                inventory[i].save(registries, itemTag);
                itemsTag.add(itemTag);
            }
        }
        tag.put("Items", itemsTag);
        
        // Save metadata
        tag.putString("MachineType", definition.name());
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        
        // Load energy state
        energy = tag.getInt("Energy");
        maxEnergy = tag.getInt("MaxEnergy");
        
        // Load processing state
        processingProgress = tag.getInt("ProcessingProgress");
        processingTime = tag.getInt("ProcessingTime");

        // Load inventory
        if (tag.contains("Items", Tag.TAG_LIST)) {
            for (int i = 0; i < inventory.length; i++) {
                inventory[i] = ItemStack.EMPTY;
            }
            // In a real implementation, we'd iterate and load items
        }
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if (level == null || level.isClientSide) return;

        // Update data slots for client sync
        data.set(0, energy);
        data.set(1, maxEnergy);
        data.set(2, processingProgress);
        data.set(3, (int)definition.efficiency());

        // Energy logic
        if (energy > maxEnergy) energy = maxEnergy;

        // Processing logic
        if (canProcess()) {
            if (processingTime == 0) {
                processingTime = definition.getProcessingTime();
            }
            
            // Consume energy
            energy -= definition.getActualPowerPerTick();
            processingProgress++;

            if (processingProgress >= processingTime) {
                process();
                processingProgress = 0;
                processingTime = 0;
            }
        } else {
            processingProgress = 0;
        }

        setChanged();
    }

    private boolean canProcess() {
        if (definition.inputSlots() == 0) return false;
        return !inventory[0].isEmpty() && energy >= definition.getActualPowerPerTick();
    }

    private void process() {
        ItemStack input = inventory[0];
        if (input.isEmpty()) return;
        
        // Simple processing - shrink input
        input.shrink(1);
        
        // Add output (simplified)
        ItemStack result = new ItemStack(input.getItem(), 1);
        if (definition.outputSlots() > 0) {
            int outputIdx = definition.inputSlots();
            if (outputIdx < inventory.length) {
                if (inventory[outputIdx].isEmpty()) {
                    inventory[outputIdx] = result;
                } else if (inventory[outputIdx].getItem() == result.getItem()) {
                    inventory[outputIdx].grow(result.getCount());
                }
            }
        }
    }

    // Container Implementation

    @Override
    public int getContainerSize() {
        return inventory.length;
    }

    @Override
    public int getSlotSize() {
        return 1;
    }

    @Override
    public boolean isEmpty() {
        for (ItemStack stack : inventory) {
            if (!stack.isEmpty()) return false;
        }
        return true;
    }

    @Override
    public boolean contains(int slot) {
        return slot >= 0 && slot < inventory.length;
    }

    @Override
    public ItemStack getItem(int slot) {
        return contains(slot) ? inventory[slot] : ItemStack.EMPTY;
    }

    @Override
    public ItemStack getItemByRef(int slot) {
        return getItem(slot);
    }

    @Override
    public void setItem(int slot, ItemStack stack) {
        if (contains(slot)) {
            inventory[slot] = stack.copy();
        }
    }

    @Override
    public int getSlot(int slot) {
        return slot;
    }

    @Override
    public Component getDisplayName() {
        return Component.literal(definition.name());
    }

    @Override
    public boolean isValidFor(Player player) {
        return true;
    }

    @Override
    public boolean quickMoveStack(Player player, int index) {
        // Implementation of shift-click logic
        return false;
    }

    @Override
    public boolean stillValid(Player player) {
        return true;
    }

    // Helper methods

    public void addEnergy(int amount) {
        energy = Math.min(energy + amount, maxEnergy);
    }

    public int getEnergy() {
        return energy;
    }

    public int getMaxEnergy() {
        return maxEnergy;
    }

    public int getProcessingProgress() {
        return processingProgress;
    }

    public ProcessingDefinition getDefinition() {
        return definition;
    }

    public ContainerData getData() {
        return data;
    }
}
