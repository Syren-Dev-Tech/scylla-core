package com.github.syren_dev_tech.scylla.blocks.redstone;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropperBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Droppers {

    public static BlockDefinition<DropperBlock> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.DROPPER));
    }

    public static BlockDefinition<DropperBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.DROPPER), creativeTab);
    }

    public static BlockDefinition<DropperBlock> create(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new DropperBlock(properties)));
    }

    public static BlockDefinition<DropperBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new DropperBlock(properties)), creativeTab);
    }

    private Droppers() {
        // Prevent instantiation
    }
}
