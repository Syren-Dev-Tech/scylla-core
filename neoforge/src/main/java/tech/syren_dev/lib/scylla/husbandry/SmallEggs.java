package tech.syren_dev.lib.scylla.husbandry;

import tech.syren_dev.lib.scylla.husbandry.types.SmallEgg;
import tech.syren_dev.lib.scylla.husbandry.types.SmallEggData;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class SmallEggs {

    public static final <T extends Mob> BlockDefinition<SmallEgg<T>> create(ModRegister register, String name, SmallEggData<T> eggData) {
        return create(register, name, Properties.ofFullCopy(Blocks.TURTLE_EGG), eggData);
    }

    public static final <T extends Mob> BlockDefinition<SmallEgg<T>> create(ModRegister register, String name, SmallEggData<T> eggData, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.TURTLE_EGG), eggData, creativeTab);
    }

    public static final <T extends Mob> BlockDefinition<SmallEgg<T>> create(ModRegister register, String name, Properties properties, SmallEggData<T> eggData) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> SmallEgg.create(properties, eggData)));
    }

    public static final <T extends Mob> BlockDefinition<SmallEgg<T>> create(ModRegister register, String name, Properties properties, SmallEggData<T> eggData, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> SmallEgg.create(properties, eggData)), creativeTab);
    }

    private SmallEggs() {
        // Prevent instantiation
    }
}
