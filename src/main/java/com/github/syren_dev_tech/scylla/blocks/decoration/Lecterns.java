package com.github.syren_dev_tech.scylla.blocks.decoration;

import com.github.syren_dev_tech.scylla.blocks.factory.SimpleBlockFactory;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Lecterns {

    private static final SimpleBlockFactory<LecternBlock> FACTORY = new SimpleBlockFactory<>(Blocks.LADDER, LecternBlock::new);

    public static BlockDefinition<LecternBlock> create(ModRegister register, String name) {
        return FACTORY.create(register, name);
    }

    public static BlockDefinition<LecternBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return FACTORY.create(register, name, creativeTab);
    }

    public static BlockDefinition<LecternBlock> create(ModRegister register, String name, Properties properties) {
        return FACTORY.create(register, name, properties);
    }

    public static BlockDefinition<LecternBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return FACTORY.create(register, name, properties, creativeTab);
    }

    private Lecterns() {
        // Prevent instantiation
    }
}
