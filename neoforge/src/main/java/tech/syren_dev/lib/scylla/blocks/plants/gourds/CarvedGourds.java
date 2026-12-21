package tech.syren_dev.lib.scylla.blocks.plants.gourds;

import tech.syren_dev.lib.scylla.blocks.plants.gourds.types.CarvedGourd;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class CarvedGourds {

    public static BlockDefinition<CarvedGourd> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.CARVED_PUMPKIN));
    }

    public static BlockDefinition<CarvedGourd> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.CARVED_PUMPKIN), creativeTab);
    }

    public static BlockDefinition<CarvedGourd> create(ModRegister register, String name, Properties properties) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new CarvedGourd(properties)));
    }

    public static BlockDefinition<CarvedGourd> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new CarvedGourd(properties)), creativeTab);
    }

    private CarvedGourds() {
        // Prevent instantiation
    }
}
