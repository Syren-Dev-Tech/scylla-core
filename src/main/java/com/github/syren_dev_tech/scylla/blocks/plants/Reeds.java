package com.github.syren_dev_tech.scylla.blocks.plants;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SugarCaneBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Reeds {

    public static BlockDefinition<SugarCaneBlock> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.SUGAR_CANE));
    }

    public static BlockDefinition<SugarCaneBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.SUGAR_CANE), creativeTab);
    }

    public static BlockDefinition<SugarCaneBlock> create(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new SugarCaneBlock(properties)));
    }

    public static BlockDefinition<SugarCaneBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new SugarCaneBlock(properties)), creativeTab);
    }

    private Reeds() {
        // Prevent instantiation
    }
}
