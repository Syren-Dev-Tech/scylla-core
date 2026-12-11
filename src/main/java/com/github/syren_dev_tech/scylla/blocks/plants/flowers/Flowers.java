package com.github.syren_dev_tech.scylla.blocks.plants.flowers;

import com.github.syren_dev_tech.scylla.blocks.plants.flowers.types.CustomFlower;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Flowers {

    public static BlockDefinition<CustomFlower> create(ModRegister register, String name) {
        return create(register, name, Properties.ofFullCopy(Blocks.POPPY), MobEffects.HEAL, 0);
    }

    public static BlockDefinition<CustomFlower> create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.POPPY), MobEffects.HEAL, 0, creativeTab);
    }

    public static BlockDefinition<CustomFlower> create(ModRegister register, String name, Properties properties) {
        return create(register, name, properties, MobEffects.HEAL, 0);
    }

    public static BlockDefinition<CustomFlower> create(ModRegister register, String name, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, properties, MobEffects.HEAL, 0, creativeTab);
    }

    public static BlockDefinition<CustomFlower> create(ModRegister register, String name, Holder<MobEffect> effect, Integer duration) {
        return create(register, name, Properties.ofFullCopy(Blocks.POPPY), effect, duration);
    }

    public static BlockDefinition<CustomFlower> create(ModRegister register, String name, Holder<MobEffect> effect, Integer duration, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, Properties.ofFullCopy(Blocks.POPPY), effect, duration, creativeTab);
    }

    public static BlockDefinition<CustomFlower> create(ModRegister register, String name, Properties properties, Holder<MobEffect> effect, Integer duration) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new CustomFlower(effect, duration, properties)));
    }

    public static BlockDefinition<CustomFlower> create(ModRegister register, String name, Properties properties, Holder<MobEffect> effect, Integer duration, ResourceKey<CreativeModeTab> creativeTab) {
        return register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new CustomFlower(effect, duration, properties)), creativeTab);
    }

    private Flowers() {
        // Prevent instantiation
    }
}
