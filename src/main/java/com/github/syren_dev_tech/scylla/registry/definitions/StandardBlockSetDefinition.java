package com.github.syren_dev_tech.scylla.registry.definitions;

import com.github.syren_dev_tech.scylla.blocks.*;
import com.github.syren_dev_tech.scylla.blocks.redstone.Buttons;
import com.github.syren_dev_tech.scylla.blocks.redstone.PressurePlates;
import com.github.syren_dev_tech.scylla.blocks.redstone.types.ButtonBase;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;

import java.util.function.Function;

public class StandardBlockSetDefinition implements BlockSetDefinition<StandardBlockSet> {

    private final Function<Properties, Block> blockConstructor;

    public StandardBlockSetDefinition(Function<Properties, Block> blockConstructor) {
        this.blockConstructor = blockConstructor;
    }

    @Override
    public StandardBlockSet create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.STONE), creativeTab);
    }

    @Override
    public StandardBlockSet create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        BlockSetType blockSetType = new BlockSetType(name);
        BlockSetType.register(blockSetType);

        BlockDefinition<Block> blockDef = ModBlocks.create(register.blockRegistry, name, properties, blockConstructor, creativeTab);
        BlockDefinition<StairBlock> stairsDef = Stairs.create(register, name + "_stairs", properties, blockDef, creativeTab);
        BlockDefinition<SlabBlock> slabDef = Slabs.create(register, name + "_slab", properties, blockDef, creativeTab);
        BlockDefinition<WallBlock> wallDef = WallBlocks.create(register, name + "_wall", properties, blockDef, creativeTab);
        BlockDefinition<PressurePlateBlock> pressurePlateDef = PressurePlates.create(register, name + "_pressure_plate", properties, blockSetType, creativeTab);
        BlockDefinition<ButtonBase> buttonDef = Buttons.create(register, name + "_button", properties, creativeTab);

        return new StandardBlockSet(blockDef, stairsDef, slabDef, wallDef, pressurePlateDef, buttonDef);
    }

    public static StandardBlockSetDefinition create(Function<Properties, Block> blockConstructor) {
        return new StandardBlockSetDefinition(blockConstructor);
    }
}
