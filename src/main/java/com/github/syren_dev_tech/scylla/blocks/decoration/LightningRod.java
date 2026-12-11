package com.github.syren_dev_tech.scylla.blocks.decoration;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LightningRodBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class LightningRod {

    public static BlockDefinition<LightningRodBlock> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.LIGHTNING_ROD));
    }

    public static BlockDefinition<LightningRodBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.LIGHTNING_ROD), creativeTab);
    }

    public static BlockDefinition<LightningRodBlock> create(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new LightningRodBlock(properties)));
    }

    public static BlockDefinition<LightningRodBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new LightningRodBlock(properties)), creativeTab);
    }

    private LightningRod() {
        // Prevent instantiation
    }
}
