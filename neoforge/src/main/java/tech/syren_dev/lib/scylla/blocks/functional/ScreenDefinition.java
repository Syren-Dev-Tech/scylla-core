package tech.syren_dev.lib.scylla.blocks.functional;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.AbstractContainerMenu;

/**
 * Definition for a custom container screen.
 * 
 * @param <T> The Menu type
 */
public record ScreenDefinition<T extends AbstractContainerMenu<?>>(
    String name,
    ResourceLocation texture,
    int width,
    int height
) {
}
