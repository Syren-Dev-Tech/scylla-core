package tech.syren_dev.lib.scylla.registry.definitions;

import java.util.function.Supplier;
import tech.syren_dev.lib.scylla.files.ResourcePath;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public record BlockDefinition<T extends Block>(String name, Supplier<T> registry, ResourceKey<Block> resourceKey) {

    public BlockDefinition(String modId, String name, Supplier<T> registry) {
        this(
            name,
            registry,
            ResourceKey.create(Registries.BLOCK, new ResourcePath(modId, name).get())
        );
    }

    public Properties properties() {
        return Properties.ofFullCopy(registry.get());
    }

    public static <T extends Block> BlockDefinition<T> of(Supplier<T> block) {
        return new BlockDefinition<>(null, "", block);
    }
}
