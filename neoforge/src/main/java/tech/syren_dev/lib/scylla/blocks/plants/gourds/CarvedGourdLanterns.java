package tech.syren_dev.lib.scylla.blocks.plants.gourds;

import tech.syren_dev.lib.scylla.blocks.plants.gourds.types.CarvedGourd;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

// Basically identical to CarvedGourds, but this one applies lighting.

public class CarvedGourdLanterns {

    public static BlockDefinition<CarvedGourd> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.JACK_O_LANTERN), 15);
    }

    public static BlockDefinition<CarvedGourd> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.JACK_O_LANTERN), 15, creativeTab);
    }

    public static BlockDefinition<CarvedGourd> create(ModRegister register, String name, Properties properties) {
        return create(register, name, properties, 15);
    }

    public static BlockDefinition<CarvedGourd> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, properties, 15, creativeTab);
    }

    public static BlockDefinition<CarvedGourd> create(ModRegister register, String name, Properties properties, int lightLevel) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new CarvedGourd(properties.lightLevel(blockState -> lightLevel))));
    }

    public static BlockDefinition<CarvedGourd> create(ModRegister register, String name, Properties properties, int lightLevel, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new CarvedGourd(properties.lightLevel(blockState -> lightLevel))), creativeTab);
    }

    private CarvedGourdLanterns() {
        // Prevent instantiation
    }
}
