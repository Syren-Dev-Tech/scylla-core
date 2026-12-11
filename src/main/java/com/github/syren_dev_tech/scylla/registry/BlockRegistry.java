package com.github.syren_dev_tech.scylla.registry;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import com.github.syren_dev_tech.scylla.blocks.BlockBuilder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class BlockRegistry {

    private final ModRegister registry;
    private final IRegistrar<Block> registrar;

    public final Map<String, BlockDefinition<? extends Block>> blocks = new HashMap<>();
    public final Map<String, BlockDefinition<? extends Block>> transparentBlocks = new HashMap<>();

    public <T extends Block> BlockBuilder<T> create(String name, Function<Properties, T> constructor) {
        return new BlockBuilder<T>(this, name).constructor(constructor);
    }

    public final <T extends Block> BlockDefinition<T> registerBlock(String name, BlockDefinition<T> block) {
        @SuppressWarnings("unchecked")
        T newBlock = (T) this.registrar.register(registry.modId, name, block.registry());
        BlockDefinition<T> def = new BlockDefinition<>(registry.modId, name, () -> newBlock);
        this.blocks.put(name, def);

        return def;
    }

    public final <T extends Block> BlockDefinition<T> registerBlockWithItem(String name, BlockDefinition<T> block, ResourceKey<CreativeModeTab> creativeTab) {
        @SuppressWarnings("unchecked")
        T newBlock = (T) this.registrar.register(registry.modId, name, block.registry());
        BlockDefinition<T> def = new BlockDefinition<>(registry.modId, name, () -> newBlock);
        this.blocks.put(name, def);

        this.registry.itemRegistry.register(name, () -> new BlockItem(newBlock, new Item.Properties()), creativeTab);

        return def;
    }

    public <X> void finish(X bus) {
        this.registrar.finish(bus);
    }

    public BlockRegistry(ModRegister registry, IRegistrar<Block> registrar) {
        this.registry = registry;
        this.registrar = registrar;
    }

    public String getModId() {
        return this.registry.modId;
    }
}
