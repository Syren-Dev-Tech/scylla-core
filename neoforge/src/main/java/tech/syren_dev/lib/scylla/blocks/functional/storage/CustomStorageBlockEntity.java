package tech.syren_dev.lib.scylla.blocks.functional.storage;

import tech.syren_dev.lib.scylla.blocks.functional.BlockEntityLifecycleContext;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Container;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.network.chat.Component;
import net.minecraft.world.inventory.AbstractContainerMenu;

import java.util.List;

/**
 * Custom storage block entity.
 * 
 * Manages an inventory of items and synchronizes with a Menu.
 */
public class CustomStorageBlockEntity extends BlockEntity implements Container {
    private final ItemStack[] inventory;
    private final ContainerData data;
    private final StorageDefinition definition;
    private final int slotCount;

    public CustomStorageBlockEntity(BlockPos pos, BlockState state, StorageDefinition definition) {
        super(null, pos, state);
        this.definition = definition;
        this.slotCount = definition.slotCount();
        this.inventory = new ItemStack[this.slotCount];
        this.data = new SimpleContainerData(1); // e.g., for some synced property

        for (int i = 0; i < this.slotCount; i++) {
            inventory[i] = ItemStack.EMPTY;
        }
    }

    @Override
    public void tick(Level level, BlockPos pos, BlockState state) {
        // Storage doesn't strictly need ticking, but we include it for framework consistency
        setChanged();
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        
        // Save inventory
        CompoundTag itemsTag = new CompoundTag();
        for (int i = 0; i < slotCount; i++) {
            if (!inventory[i].isEmpty()) {
                CompoundTag itemTag = new CompoundTag();
                itemTag.putByte("Slot", (byte) i);
                inventory[i].save(registries, itemTag);
                itemsTag.add(itemTag);
            }
        }
        tag.put("Items", itemsTag);
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        
        if (tag.contains("Items", Tag.TAG_LIST)) {
            // In a real implementation, we'd iterate and load items
        }
    }

    // Container Implementation

    @Override
    public int getContainerSize() {
        return slotCount;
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
        return slot >= 0 && slot < slotCount;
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

    public StorageDefinition getDefinition() {
        return definition;
    }

    public ContainerData getData() {
        return data;
    }
}
