package com.github.syren_dev_tech.scylla.blocks.landscapes;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoulSandBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class SoulLands {

    public static BlockDefinition<SoulSandBlock> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.SOUL_SAND));
    }

    public static BlockDefinition<SoulSandBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.SOUL_SAND), creativeTab);
    }

    public static BlockDefinition<SoulSandBlock> create(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new SoulSandBlock(properties)));
    }

    public static BlockDefinition<SoulSandBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new SoulSandBlock(properties)), creativeTab);
    }

    private SoulLands() {
        // Prevent instantiation
    }
}
