package com.github.syren_dev_tech.scylla.blocks.plants;

import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.MangroveRootsBlock;
import net.minecraft.world.level.block.RootedDirtBlock;
import net.minecraft.world.level.block.RootsBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Roots {

    public static class HangingRoots {

        public static BlockDefinition<RootsBlock> create(ModRegister register, String name) {
            return create(register, name, Properties.ofFullCopy(Blocks.HANGING_ROOTS));
        }

        public static BlockDefinition<RootsBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
            return create(register, name, Properties.ofFullCopy(Blocks.HANGING_ROOTS), creativeTab);
        }

        public static BlockDefinition<RootsBlock> create(ModRegister register, String name, Properties properties) {
            return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new RootsBlock(properties)));
        }

        public static BlockDefinition<RootsBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
            return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new RootsBlock(properties)), creativeTab);
        }

        private HangingRoots() {
            // Prevent instantiation
        }
    }

    public static class SolidRoots {

        public static BlockDefinition<MangroveRootsBlock> create(ModRegister register, String name) {
            return create(register, name, Properties.ofFullCopy(Blocks.MANGROVE_ROOTS));
        }

        public static BlockDefinition<MangroveRootsBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
            return create(register, name, Properties.ofFullCopy(Blocks.MANGROVE_ROOTS), creativeTab);
        }

        public static BlockDefinition<MangroveRootsBlock> create(ModRegister register, String name, Properties properties) {
            return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new MangroveRootsBlock(properties)));
        }

        public static BlockDefinition<MangroveRootsBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
            return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new MangroveRootsBlock(properties)), creativeTab);
        }

        private SolidRoots() {
            // Prevent instantiation
        }
    }

    public static class SoilRoots {
        public static BlockDefinition<RootedDirtBlock> create(ModRegister register, String name) {
            return create(register, name, Properties.ofFullCopy(Blocks.ROOTED_DIRT));
        }

        public static BlockDefinition<RootedDirtBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
            return create(register, name, Properties.ofFullCopy(Blocks.ROOTED_DIRT), creativeTab);
        }

        public static BlockDefinition<RootedDirtBlock> create(ModRegister register, String name, Properties properties) {
            return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new RootedDirtBlock(properties)));
        }

        public static BlockDefinition<RootedDirtBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
            return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new RootedDirtBlock(properties)), creativeTab);
        }

        private SoilRoots() {
            // Prevent instantiation
        }
    }

    private Roots() {
        // Prevent instantiation
    }
}
