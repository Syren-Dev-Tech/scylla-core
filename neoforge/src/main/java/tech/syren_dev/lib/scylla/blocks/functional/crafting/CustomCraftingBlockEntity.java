package tech.syren_dev.lib.scylla.blocks.functional.crafting;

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
 * Custom crafting station block entity.
 * 
 * Manages:
 * - Crafting grid inventory
 * - Output slots
 * - Recipe validation
 * - NBT persistence
 */
public class CustomCraftingBlockEntity extends BlockEntity implements Container {
    private final ItemStack[] inventory;
    private final ContainerData data = new SimpleContainerData(2);
    private final CraftingDefinition definition;
    
    private int craftingProgress = 0;

    public CustomCraftingBlockEntity(BlockPos pos, BlockState state, CraftingDefinition definition) {
        super(null, pos, state);
        this.definition = definition;
        this.inventory = new ItemStack[definition.getGridSize() + definition.outputSlots()];
        
        // Initialize empty stacks
        for (int i = 0; i < inventory.length; i++) {
            inventory[i] = ItemStack.EMPTY;
        }
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        
        // Save crafting state
        tag.putInt("CraftingProgress", craftingProgress);
        
        // Save metadata
        tag.putString("StationType", definition.name());
        tag.putInt("GridSize", definition.getGridSize());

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
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        
        // Load crafting state
        craftingProgress = tag.getInt("CraftingProgress");

        // Load inventory (placeholder)
        if (tag.contains("Items", Tag.TAG_LIST)) {
            for (int i = 0; i < inventory.length; i++) {
                inventory[i] = ItemStack.EMPTY;
            }
        }
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if (level == null || level.isClientSide) return;

        // Update data slots
        data.set(0, craftingProgress);
        data.set(1, definition.getGridSize());

        // Crafting logic placeholder
        if (canCraft()) {
            craftingProgress++;
            
            if (craftingProgress >= 100) {
                craft();
                craftingProgress = 0;
            }
        } else {
            craftingProgress = 0;
        }

        setChanged();
    }

    private boolean canCraft() {
        // Check if any grid items exist
        for (int i = 0; i < definition.getGridSize(); i++) {
            if (!inventory[i].isEmpty()) {
                int outputIdx = definition.getGridSize();
                return outputIdx < inventory.length && (inventory[outputIdx].isEmpty() || inventory[outputIdx].getCount() < inventory[outputIdx].getMaxStackSize());
            }
        }
        return false;
    }

    private void craft() {
        // Simplified crafting - combine first two items
        ItemStack item1 = inventory[0];
        ItemStack item2 = inventory[1];
        
        if (!item1.isEmpty() && !item2.isEmpty()) {
            item1.shrink(1);
            item2.shrink(1);
            
            ItemStack result = new ItemStack(item1.getItem(), 1);
            int outputIdx = definition.getGridSize();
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

    public int getCraftingProgress() {
        return craftingProgress;
    }

    public CraftingDefinition getDefinition() {
        return definition;
    }

    public ContainerData getData() {
        return data;
    }
}
