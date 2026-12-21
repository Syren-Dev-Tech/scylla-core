package tech.syren_dev.lib.scylla.blocks.functional.furnace;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.nbt.ListTag;

/**
 * Custom furnace block entity.
 * 
 * This is a simplified demonstration of block entity functionality.
 * In a full implementation, this would manage:
 * - Inventory (input, output, fuel)
 * - Burn time tracking
 * - Cook time tracking
 * - Recipe lookup and processing
 * - NBT persistence
 */
public class CustomFurnaceBlockEntity extends BlockEntity {
    private static final int INPUT_SLOT = 0;
    private static final int OUTPUT_SLOT = 1;
    private static final int FUEL_SLOT = 2;
    private static final int SLOT_COUNT = 3;

    private final ItemStack[] inventory = new ItemStack[SLOT_COUNT];
    private final ContainerData data = new SimpleContainerData(3);
    private final FurnaceDefinition definition;
    private int burnTime = 0;
    private int cookTime = 0;

    public CustomFurnaceBlockEntity(BlockPos pos, BlockState state, FurnaceDefinition definition) {
        super(null, pos, state);
        this.definition = definition;
        
        // Initialize empty stacks
        for (int i = 0; i < SLOT_COUNT; i++) {
            inventory[i] = ItemStack.EMPTY;
        }
    }

    @Override
    public void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        
        // Save inventory items
        ListTag itemsTag = new ListTag();
        for (int i = 0; i < SLOT_COUNT; i++) {
            if (!inventory[i].isEmpty()) {
                CompoundTag itemTag = new CompoundTag();
                itemTag.putByte("Slot", (byte)i);
                inventory[i].save(registries, itemTag);
                itemsTag.add(itemTag);
            }
        }
        tag.put("Items", itemsTag);
        
        // Save timing
        tag.putInt("BurnTime", burnTime);
        tag.putInt("CookTime", cookTime);
        tag.putString("FurnaceType", definition.name());
    }

    @Override
    public void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        
        // Load inventory items
        if (tag.contains("Items", Tag.TAG_LIST)) {
            // ItemStack loading will be implemented in full version
            // For now, just load metadata
        }
        
        // Load timing
        burnTime = tag.getInt("BurnTime");
        cookTime = tag.getInt("CookTime");
    }

    public void tick(Level level, BlockPos pos, BlockState state) {
        if (level == null || level.isClientSide) return;

        // Update data slots for client sync
        data.set(0, burnTime);
        data.set(1, cookTime);
        data.set(2, definition.getCookTime());

        // Burn logic
        if (canBurn()) {
            if (burnTime == 0) {
                burnTime = definition.getBurnTime();
            } else {
                burnTime--;
            }
        } else {
            burnTime = 0;
        }

        // Cook logic
        if (burnTime > 0 && canCook()) {
            cookTime++;

            if (cookTime >= definition.getCookTime()) {
                cook();
                cookTime = 0;
            }
        } else {
            cookTime = 0;
        }

        setChanged();
    }

    private boolean canBurn() {
        ItemStack fuel = inventory[FUEL_SLOT];
        return !fuel.isEmpty();
    }

    private boolean canCook() {
        ItemStack input = inventory[INPUT_SLOT];
        ItemStack output = inventory[OUTPUT_SLOT];
        
        if (input.isEmpty()) return false;
        return output.isEmpty() || output.getCount() < output.getMaxStackSize();
    }

    private void cook() {
        ItemStack input = inventory[INPUT_SLOT];
        ItemStack output = inventory[OUTPUT_SLOT];
        
        if (input.isEmpty()) return;
        
        // Simplified cooking - just shrink input
        input.shrink(1);
        
        // Add output (simplified)
        ItemStack result = new ItemStack(input.getItem(), 1);
        if (output.isEmpty()) {
            inventory[OUTPUT_SLOT] = result;
        } else if (output.getItem() == result.getItem()) {
            output.grow(result.getCount());
        }
    }

    public ItemStack[] getInventory() {
        return inventory;
    }

    public ContainerData getData() {
        return data;
    }

    public int getBurnTime() {
        return burnTime;
    }

    public int getCookTime() {
        return cookTime;
    }

    public FurnaceDefinition getDefinition() {
        return definition;
    }
}
