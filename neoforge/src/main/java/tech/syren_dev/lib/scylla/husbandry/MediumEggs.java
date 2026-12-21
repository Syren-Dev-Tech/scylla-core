package tech.syren_dev.lib.scylla.husbandry;

import tech.syren_dev.lib.scylla.husbandry.types.MediumEgg;
import tech.syren_dev.lib.scylla.husbandry.types.MediumEggData;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.BlockDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class MediumEggs {

    public static final <T extends Mob> BlockDefinition<MediumEgg<T>> create(ModRegister register, String name, MediumEggData<T> eggData) {
        return create(register, name, Properties.ofFullCopy(Blocks.SNIFFER_EGG), eggData);
    }

    public static final <T extends Mob> BlockDefinition<MediumEgg<T>> create(ModRegister register, String name, MediumEggData<T> eggData, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.SNIFFER_EGG), eggData, creativeTab);
    }

    public static final <T extends Mob> BlockDefinition<MediumEgg<T>> create(ModRegister register, String name, Properties properties, MediumEggData<T> eggData) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> MediumEgg.create(properties, eggData)));
    }

    public static final <T extends Mob> BlockDefinition<MediumEgg<T>> create(ModRegister register, String name, Properties properties, MediumEggData<T> eggData, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> MediumEgg.create(properties, eggData)), creativeTab);
    }

    private MediumEggs() {
        // Prevent instantiation
    }
}
