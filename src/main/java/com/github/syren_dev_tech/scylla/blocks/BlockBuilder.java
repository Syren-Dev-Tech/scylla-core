package com.github.syren_dev_tech.scylla.blocks;

import com.github.syren_dev_tech.scylla.nbt.NbtDataType;
import com.github.syren_dev_tech.scylla.registry.BlockRegistry;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import com.github.syren_dev_tech.scylla.utils.StringUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

public class BlockBuilder<T extends Block> {

    private final BlockRegistry blockRegistry;
    private final String name;
    private Properties properties;
    private Function<Properties, T> constructor;
    private ResourceKey<CreativeModeTab> creativeTab;
    private final Map<String, NbtDataType> nbtSchema = new LinkedHashMap<>();

    public BlockBuilder(BlockRegistry blockRegistry, String name) {
        if (!StringUtils.isValid(name)) {
            throw new IllegalArgumentException("Name must be valid");
        }
        this.blockRegistry = blockRegistry;
        this.name = name;
    }

    public BlockBuilder<T> properties(Properties properties) {
        this.properties = properties;
        return this;
    }

    public BlockBuilder<T> constructor(Function<Properties, T> constructor) {
        this.constructor = constructor;
        return this;
    }

    public BlockBuilder<T> creativeTab(ResourceKey<CreativeModeTab> creativeTab) {
        this.creativeTab = creativeTab;
        return this;
    }

    public BlockNbtBuilder<T> nbt() {
        return new BlockNbtBuilder<>(this);
    }

    void addNbtField(String key, NbtDataType type, boolean sync) {
        this.nbtSchema.put(key, type);
        if (sync) {
            this.withSyncedNbtField(key);
        }
    }

    void withSyncedNbtField(String key) {
        // NBT sync logic handled in schema
    }

    public Map<String, NbtDataType> getNbtSchema() {
        return nbtSchema;
    }

    @SuppressWarnings("unchecked")
    public BlockDefinition<T> build() {
        if (properties == null) {
            properties = Properties.ofFullCopy(net.minecraft.world.level.block.Blocks.DIRT);
        }
        if (constructor == null) {
            constructor = p -> (T) new Block(p);
        }

        return new BlockDefinition<>(blockRegistry.getModId(), name, () -> constructor.apply(properties));
    }

    public void register() {
        BlockDefinition<T> def = build();
        if (creativeTab != null) {
            blockRegistry.registerBlockWithItem(name, def, creativeTab);
        } else {
            blockRegistry.registerBlock(name, def);
        }
    }
}
