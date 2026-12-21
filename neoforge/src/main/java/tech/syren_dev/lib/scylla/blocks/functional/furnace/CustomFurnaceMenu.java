package tech.syren_dev.lib.scylla.blocks.functional.furnace;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

/**
 * Custom furnace container menu.
 * 
 * This is a simplified demonstration of menu functionality.
 * In a full implementation, this would manage:
 * - Container slots (input, output, fuel)
 * - Player inventory slots
 * - Item movement (shift-click support)
 */
public class CustomFurnaceMenu extends AbstractContainerMenu {
    private static final int HOTBAR_SLOT_COUNT = 9;
    private static final int PLAYER_INVENTORY_ROW_COUNT = 3;
    private static final int PLAYER_INVENTORY_COLUMN_COUNT = 9;
    private static final int PLAYER_INVENTORY_SLOT_COUNT = PLAYER_INVENTORY_ROW_COUNT * PLAYER_INVENTORY_COLUMN_COUNT;
    private static final int VANILLA_SLOT_COUNT = HOTBAR_SLOT_COUNT + PLAYER_INVENTORY_SLOT_COUNT;

    private static final int CONTAINER_SLOT_START = 0;
    private static final int CONTAINER_SLOT_END = 3;
    private static final int VANILLA_SLOT_START = CONTAINER_SLOT_END;
    private static final int VANILLA_SLOT_END = VANILLA_SLOT_START + VANILLA_SLOT_COUNT;

    private final CustomFurnaceBlockEntity blockEntity;

    public CustomFurnaceMenu(int containerId, Inventory playerInventory, CustomFurnaceBlockEntity blockEntity) {
        super(null, containerId);
        this.blockEntity = blockEntity;

        // Add player inventory
        addPlayerInventory(playerInventory);
        addPlayerHotbar(playerInventory);

        // Add data slots for sync
        addDataSlots(blockEntity.getData());
    }

    @Override
    public ItemStack quickMoveStack(Player player, int pIndex) {
        return ItemStack.EMPTY;
    }

    @Override
    public ItemStack getCarried() {
        return super.getCarried();
    }

    @Override
    public boolean stillValid(Player pPlayer) {
        return true;
    }

    public int getBurnTime() {
        return blockEntity.getBurnTime();
    }

    public int getCookTime() {
        return blockEntity.getCookTime();
    }

    private void addPlayerInventory(Inventory playerInventory) {
        int leftAligned = 8;
        int topAligned = 140;

        for (int i = 0; i < 3; ++i) {
            for (int l = 0; l < 9; ++l) {
                this.addSlot(new Slot(playerInventory, l + i * 9 + 9, leftAligned + l * 18, topAligned + i * 18));
            }
        }
    }

    private void addPlayerHotbar(Inventory playerInventory) {
        int leftAligned = 8;
        int topAligned = 198;

        for (int i = 0; i < 9; ++i) {
            this.addSlot(new Slot(playerInventory, i, leftAligned + i * 18, topAligned));
        }
    }
}
