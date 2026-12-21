package tech.syren_dev.lib.scylla.blocks.functional.storage;

import net.minecraft.core.HolderLookup;
import net.minecraft.network.protocol.game.MenuDataType;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/**
 * Custom storage container menu.
 */
public class CustomStorageMenu extends AbstractContainerMenu {
    private final CustomStorageBlockEntity blockEntity;

    public CustomStorageMenu(int containerId, Inventory playerInventory, CustomStorageBlockEntity blockEntity) {
        super(MenuDataType.EMPTY, containerId);
        this.blockEntity = blockEntity;

        // Add storage slots
        for (int i = 0; i < blockEntity.getContainerSize(); i++) {
            int x = 8 + (i % 9) * 18;
            int y = 8 + (i / 9) * 18;
            this.addSlot(new Slot(blockEntity, i, x, y));
        }

        // Add player inventory
        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);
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

    @Override
    public boolean stillValid(Player player, HolderLookup.Provider registries) {
        return true;
    }
}
