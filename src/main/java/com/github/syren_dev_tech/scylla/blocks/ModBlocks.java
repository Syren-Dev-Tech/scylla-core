package com.github.syren_dev_tech.scylla.blocks;

import com.github.syren_dev_tech.scylla.registry.BlockRegistry;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import java.util.function.Function;

public class ModBlocks {

    private ModBlocks() {
        // Prevent instantiation
    }

    /**
     * Creates a builder for a new block.
     */
    public static <T extends Block> BlockBuilder<T> builder(BlockRegistry blockRegistry, String name) {
        return new BlockBuilder<>(blockRegistry, name);
    }

    /**
     * The master implementation for creating a block definition.
     */
    public static <T extends Block> BlockDefinition<T> create(BlockRegistry blockRegistry, String name, Properties properties, Function<Properties, T> constructor, ResourceKey<CreativeModeTab> creativeTab) {
        BlockBuilder<T> builder = new BlockBuilder<T>(blockRegistry, name)
                .properties(properties)
                .constructor(constructor)
                .creativeTab(creativeTab);
        BlockDefinition<T> def = builder.build();
        if (creativeTab != null) {
            return blockRegistry.registerBlockWithItem(name, def, creativeTab);
        } else {
            return blockRegistry.registerBlock(name, def);
        }
    }

    /**
     * Creates a block with specified properties and constructor, without a creative tab.
     */
    public static <T extends Block> BlockDefinition<T> create(BlockRegistry blockRegistry, String name, Properties properties, Function<Properties, T> constructor) {
        return create(blockRegistry, name, properties, constructor, null);
    }

    /**
     * Creates a block with specified properties and a creative tab, using the default Block constructor.
     */
    public static BlockDefinition<Block> create(BlockRegistry blockRegistry, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return create(blockRegistry, name, properties, Block::new, creativeTab);
    }

    /**
     * Creates a block using a source block for properties, and a creative tab.
     */
    public static BlockDefinition<Block> create(BlockRegistry blockRegistry, String name, Block sourceBlock, ResourceKey<CreativeModeTab> creativeTab) {
        return create(blockRegistry, name, Properties.ofFullCopy(sourceBlock), Block::new, creativeTab);
    }

    /**
     * Creates a default block (DIRT) with no creative tab.
     */
    public static BlockDefinition<Block> create(BlockRegistry blockRegistry, String name) {
        return create(blockRegistry, name, Properties.ofFullCopy(Blocks.DIRT), Block::new, null);
    }

    /**
     * Creates a block with specified properties, using the default Block constructor.
     */
    public static BlockDefinition<Block> create(BlockRegistry blockRegistry, String name, Properties properties) {
        return create(blockRegistry, name, properties, Block::new, null);
    }
}
