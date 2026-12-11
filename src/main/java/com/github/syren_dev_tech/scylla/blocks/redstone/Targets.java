package com.github.syren_dev_tech.scylla.blocks.redstone;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TargetBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Targets {

    public static BlockDefinition<TargetBlock> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.TARGET));
    }

    public static BlockDefinition<TargetBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.TARGET), creativeTab);
    }

    public static BlockDefinition<TargetBlock> create(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new TargetBlock(properties)));
    }

    public static BlockDefinition<TargetBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new TargetBlock(properties)), creativeTab);
    }

    private Targets() {
        // Prevent instantiation
    }
}
