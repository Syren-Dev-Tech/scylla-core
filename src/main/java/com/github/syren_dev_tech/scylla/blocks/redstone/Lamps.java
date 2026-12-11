package com.github.syren_dev_tech.scylla.blocks.redstone;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RedstoneLampBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Lamps {

    public static BlockDefinition<RedstoneLampBlock> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.REDSTONE_LAMP));
    }

    public static BlockDefinition<RedstoneLampBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.REDSTONE_LAMP), creativeTab);
    }

    public static BlockDefinition<RedstoneLampBlock> create(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new RedstoneLampBlock(properties)));
    }

    public static BlockDefinition<RedstoneLampBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new RedstoneLampBlock(properties)), creativeTab);
    }

    private Lamps() {
        // Prevent instantiation
    }
}
