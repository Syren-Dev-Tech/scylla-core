package com.github.syren_dev_tech.scylla.blocks.plants.coral;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CoralFanBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class FanCorals {

    public static BlockDefinition<CoralFanBlock> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.FIRE_CORAL_FAN), BlockDefinition.of(() -> Blocks.DEAD_FIRE_CORAL_FAN));
    }

    public static BlockDefinition<CoralFanBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.FIRE_CORAL_FAN), BlockDefinition.of(() -> Blocks.DEAD_FIRE_CORAL_FAN), creativeTab);
    }

    public static BlockDefinition<CoralFanBlock> create(ModRegister register, String name, Properties properties) {
        return create(register, name, properties, BlockDefinition.of(() -> Blocks.DEAD_FIRE_CORAL_FAN));
    }

    public static BlockDefinition<CoralFanBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, properties, BlockDefinition.of(() -> Blocks.DEAD_FIRE_CORAL_FAN), creativeTab);
    }

    public static BlockDefinition<CoralFanBlock> create(ModRegister register, String name, BlockDefinition<Block> deadBlock) {
        return create(register, name, Properties.ofFullCopy(Blocks.FIRE_CORAL_FAN), deadBlock);
    }

    public static BlockDefinition<CoralFanBlock> create(ModRegister register, String name, BlockDefinition<Block> deadBlock, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.FIRE_CORAL_FAN), deadBlock, creativeTab);
    }

    public static BlockDefinition<CoralFanBlock> create(ModRegister register, String name, Properties properties, BlockDefinition<Block> deadBlock) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new CoralFanBlock(deadBlock.registry().get(), properties)));
    }

    public static BlockDefinition<CoralFanBlock> create(ModRegister register, String name, Properties properties, BlockDefinition<Block> deadBlock, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new CoralFanBlock(deadBlock.registry().get(), properties)), creativeTab);
    }

    private FanCorals() {
        // Prevent instantiation
    }
}
