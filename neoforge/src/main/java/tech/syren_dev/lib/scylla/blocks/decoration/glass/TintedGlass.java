package tech.syren_dev.lib.scylla.blocks.decoration.glass;

import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.TintedGlassBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class TintedGlass {

    public static BlockDefinition<TintedGlassBlock> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.TINTED_GLASS));
    }

    public static BlockDefinition<TintedGlassBlock> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.TINTED_GLASS), creativeTab);
    }

    public static BlockDefinition<TintedGlassBlock> create(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new TintedGlassBlock(properties)));
    }

    public static BlockDefinition<TintedGlassBlock> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new TintedGlassBlock(properties)), creativeTab);
    }

    private TintedGlass() {
        // Prevent instantiation
    }
}
