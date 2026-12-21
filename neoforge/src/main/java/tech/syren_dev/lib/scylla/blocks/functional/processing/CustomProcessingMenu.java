package tech.syren_dev.lib.scylla.blocks.functional.processing;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.inventory.ContainerData;

/**
 * Custom processing machine container menu.
 * 
 * Manages:
 * - Input slots
 * - Output slots
 * - Player inventory
 */
public class CustomProcessingMenu extends AbstractContainerMenu {
    private final CustomProcessingBlockEntity blockEntity;

    public CustomProcessingMenu(int containerId, Inventory playerInventory, CustomProcessingBlockEntity blockEntity) {
        super(null, containerId);
        this.blockEntity = blockEntity;
        
        int inputSlots = blockEntity.getDefinition().inputSlots();
        int outputSlots = blockEntity.getDefinition().outputSlots();

        // Add input slots
        for (int i = 0; i < inputSlots; i++) {
            int x = 8 + (i % 9) * 18;
            int y = 8 + (i / 9) * 18;
            this.addSlot(new Slot(blockEntity, i, x, y));
        }

        // Add output slots
        for (int i = 0; i < outputSlots; i++) {
            int x = 8 + (inputSlots + i % 9) * 18;
            int y = 8 + ((inputSlots + i) / 9) * 18;
            this.addSlot(new Slot(blockEntity, inputSlots + i, x, y));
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
    public boolean stillValid(Player player) {
        return true;
    }

    public int getEnergy() {
        return blockEntity.getEnergy();
    }

    public int getMaxEnergy() {
        return blockEntity.getMaxEnergy();
    }

    public int getProcessingProgress() {
        return blockEntity.getProcessingProgress();
    }
}
