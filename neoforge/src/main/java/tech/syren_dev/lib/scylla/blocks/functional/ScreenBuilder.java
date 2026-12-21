package tech.syren_dev.lib.scylla.blocks.functional;

import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.AbstractContainerMenu;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Builder for creating custom AbstractContainerScreen implementations.
 * 
 * @param <T> The Menu type
 */
public class ScreenBuilder<T extends AbstractContainerMenu<?>> {
    private final String name;
    private ResourceLocation texture;
    private int width;
    private int height;
    private final List<ProgressBarConfig> progressBars = new ArrayList<>();

    public ScreenBuilder(String name) {
        this.name = name;
    }

    public ScreenBuilder<T> withTexture(ResourceLocation texture, int width, int height) {
        this.texture = texture;
        this.width = width;
        this.height = height;
        return this;
    }

    public ScreenBuilder<T> withProgressBar(int x, int y, Direction direction) {
        this.progressBars.add(new ProgressBarConfig(x, y, direction));
        return this;
    }

    public ScreenDefinition<T> register() {
        if (texture == null) {
            throw new IllegalStateException("Texture must be provided");
        }
        return new ScreenDefinition<>(name, texture, width, height);
    }

    public record ProgressBarConfig(int x, int y, Direction direction) {}
}
