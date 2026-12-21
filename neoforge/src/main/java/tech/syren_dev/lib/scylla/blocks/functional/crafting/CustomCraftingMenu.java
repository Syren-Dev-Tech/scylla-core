package tech.syren_dev.lib.scylla.blocks.functional.crafting;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.ContainerData;

/**
 * Custom crafting station container menu.
 * 
 * Manages:
 * - Crafting grid slots
 * - Output slots
 * - Player inventory
 */
public class CustomCraftingMenu extends AbstractContainerMenu {
    private final CustomCraftingBlockEntity blockEntity;

    public CustomCraftingMenu(int containerId, Inventory playerInventory, CustomCraftingBlockEntity blockEntity) {
        super(null, containerId);
        this.blockEntity = blockEntity;
        
        int gridWidth = blockEntity.getDefinition().gridWidth();
        int gridHeight = blockEntity.getDefinition().gridHeight();
        int outputSlots = blockEntity.getDefinition().outputSlots();
        int gridSize = blockEntity.getDefinition().getGridSize();

        // Add grid slots
        for (int i = 0; i < gridSize; i++) {
            int x = 8 + (i % gridWidth) * 18;
            int y = 17 + (i / gridWidth) * 18;
            this.addSlot(new Slot(blockEntity, i, x, y));
        }

        // Add output slots
        for (int i = 0; i < outputSlots; i++) {
            int x = 8 + (i % 9) * 18;
            int y = 17 + ((gridSize + i) / 9) * 18;
            // Offset output slots if they overflow grid
            if (y < 17 + (gridHeight) * 18) {
                 // Keep them in the same area or below
            }
            this.addSlot(new Slot(blockEntity, gridSize + i, x, y));
        }

        // Add player inventory
        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);

        // Add data slots for sync
        addDataSlots(blockEntity.getData());
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack itemstack = ItemStack.EMPTY;
        Slot slot = this.getSlot(index);
        if (slot != null && slot.hasItem()) {
            ItemStack itemstack1 = slot.getItem();
            itemstack = itemstack1.copy();
            if (index < this.getContainerSize()) {
                if (this.moveItemStackTo(itemstack1, 0, this.getContainerSize(), true)) {
                    slot.setChanged();
                }
            } else if (!this.moveItemStackTo(itemstack1, this.getContainerSize(), index, true)) {
                itemstack = ItemStack.EMPTY;
            }
            if (itemstack1.getCount() == itemstack.getCount() && itemstack1.getCount() < itemstack1.getMaxStackSize()) {
                itemstack1.grow(itemstack.getCount());
                itemstack1.shrink(itemstack.getCount());
            }
            if (itemstack1.isEmpty()) {
                slot.setChanged();
            }
            if (itemstack1.getCount() > 0) {
                slot.setChanged();
            }
        }
        return itemstack;
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return true;
    }

    public int getCraftingProgress() {
        return blockEntity.getCraftingProgress();
    }
}
