package tech.syren_dev.lib.scylla.blocks.functional;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;

import java.util.function.BiFunction;

/**
 * Definition for a custom container menu.
 * 
 * @param <T> The Menu type
 * @param <BE> The BlockEntity type the menu is synced with
 */
public record ContainerMenuDefinition<T extends AbstractContainerMenu<T>, BE extends BlockEntity>(
    String name,
    BiFunction<BlockEntity, ContainerData, T> menuFactory,
    int inputSlots,
    int outputSlots,
    int processingSlots,
    int dataSlots
) {
}
