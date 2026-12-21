package tech.syren_dev.lib.scylla.blocks.decoration.signs;

import tech.syren_dev.lib.scylla.blocks.decoration.signs.HangingSigns.CeilingHangingSigns;
import tech.syren_dev.lib.scylla.blocks.decoration.signs.HangingSigns.WallHangingSigns;
import tech.syren_dev.lib.scylla.blocks.decoration.signs.Signs.StandingSigns;
import tech.syren_dev.lib.scylla.blocks.decoration.signs.Signs.WallSigns;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class SignSets {

    public static BlockDefinition<?>[] create(ModRegister register, String name) {
        return new BlockDefinition<?>[] {StandingSigns.create(register, name), WallSigns.create(register, "wall_" + name), CeilingHangingSigns.create(register, "hanging_" + name), WallHangingSigns.create(register, "wall_hanging_" + name)};
    }

    public static BlockDefinition<?>[] create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return new BlockDefinition<?>[] {StandingSigns.create(register, name, creativeTab), WallSigns.create(register, "wall_" + name), CeilingHangingSigns.create(register, "hanging_" + name, creativeTab), WallHangingSigns.create(register, "wall_hanging_" + name)};
    }

    public static BlockDefinition<?>[] create(ModRegister register, String name, Properties properties) {
        return new BlockDefinition<?>[] {StandingSigns.create(register, name, properties), WallSigns.create(register, "wall_" + name, properties), CeilingHangingSigns.create(register, "hanging_" + name, properties), WallHangingSigns.create(register, "wall_hanging_" + name, properties)};
    }

    public static BlockDefinition<?>[] create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return new BlockDefinition<?>[] {StandingSigns.create(register, name, properties, creativeTab), WallSigns.create(register, "wall_" + name, properties), CeilingHangingSigns.create(register, "hanging_" + name, properties, creativeTab), WallHangingSigns.create(register, "wall_hanging_" + name, properties)};
    }

    private SignSets() {
        // Prevent instantiation
    }
}
