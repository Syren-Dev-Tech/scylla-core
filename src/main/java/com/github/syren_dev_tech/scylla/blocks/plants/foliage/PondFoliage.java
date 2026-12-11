package com.github.syren_dev_tech.scylla.blocks.plants.foliage;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SmallDripleafBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class PondFoliage {

    public static BlockDefinition<SmallDripleafBlock> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.SMALL_DRIPLEAF));
    }

    public static BlockDefinition<SmallDripleafBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.SMALL_DRIPLEAF), creativeTab);
    }

    public static BlockDefinition<SmallDripleafBlock> create(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new SmallDripleafBlock(properties)));
    }

    public static BlockDefinition<SmallDripleafBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new SmallDripleafBlock(properties)), creativeTab);
    }

    private PondFoliage() {
        // Prevent instantiation
    }
}
