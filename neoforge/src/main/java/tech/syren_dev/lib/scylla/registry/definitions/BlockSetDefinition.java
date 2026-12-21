package tech.syren_dev.lib.scylla.registry.definitions;

import tech.syren_dev.lib.scylla.registry.ModRegister;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public interface BlockSetDefinition<T> {
    T create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab);
    T create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab);
}
