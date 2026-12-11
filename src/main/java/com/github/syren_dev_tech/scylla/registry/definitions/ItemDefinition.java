package com.github.syren_dev_tech.scylla.registry.definitions;

import java.util.function.Supplier;
import com.github.syren_dev_tech.scylla.files.ResourcePath;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public record ItemDefinition<T extends Item>(String name, Supplier<T> registry, ResourceKey<Item> resourceKey) {

    public ItemDefinition(String modId, String name, Supplier<T> registry) {
        this(
            name,
            registry,
            ResourceKey.create(Registries.ITEM, new ResourcePath(modId, name).get())
        );
    }

    public static <T extends Item> ItemDefinition<T> of(Supplier<T> item) {
        return new ItemDefinition<>(null, "", item);
    }
}
