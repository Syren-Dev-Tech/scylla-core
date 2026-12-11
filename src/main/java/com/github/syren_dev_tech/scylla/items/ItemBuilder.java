package com.github.syren_dev_tech.scylla.items;

import com.github.syren_dev_tech.scylla.items.factory.TieredItemFactory;
import com.github.syren_dev_tech.scylla.items.factory.TieredItemFactory.RegistryCategory;
import com.github.syren_dev_tech.scylla.nbt.NbtDataType;
import com.github.syren_dev_tech.scylla.registry.ItemRegistry;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import com.github.syren_dev_tech.scylla.utils.StringUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Tier;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;

public class ItemBuilder<T extends Item> {

    private final ItemRegistry itemRegistry;
    private final String name;
    private Item.Properties properties;
    private Function<Item.Properties, T> constructor;
    private ResourceKey<CreativeModeTab> creativeTab;
    private final Map<String, NbtDataType> nbtSchema = new LinkedHashMap<>();

    private Tier tier;
    private TieredItemFactory.TieredItemConstructor<T> tieredConstructor;
    private RegistryCategory category;

    public ItemBuilder(ItemRegistry itemRegistry, String name) {
        if (!StringUtils.isValid(name)) {
            throw new IllegalArgumentException("Name must be valid");
        }
        this.itemRegistry = itemRegistry;
        this.name = name;
    }

    public ItemBuilder<T> properties(Item.Properties properties) {
        this.properties = properties;
        return this;
    }

    public ItemBuilder<T> constructor(Function<Item.Properties, T> constructor) {
        this.constructor = constructor;
        return this;
    }

    public ItemBuilder<T> creativeTab(ResourceKey<CreativeModeTab> creativeTab) {
        this.creativeTab = creativeTab;
        return this;
    }

    public ItemBuilder<T> tier(Tier tier) {
        this.tier = tier;
        return this;
    }

    public ItemBuilder<T> tieredConstructor(TieredItemFactory.TieredItemConstructor<T> constructor) {
        this.tieredConstructor = constructor;
        return this;
    }

    public ItemBuilder<T> category(RegistryCategory category) {
        this.category = category;
        return this;
    }

    public ItemNbtBuilder<T> nbt() {
        return new ItemNbtBuilder<>(this);
    }

    void addNbtField(String key, NbtDataType type, boolean sync) {
        this.nbtSchema.put(key, type);
    }

    public Map<String, NbtDataType> getNbtSchema() {
        return nbtSchema;
    }

    public ItemDefinition<T> build() {
        if (properties == null) {
            properties = new Item.Properties();
        }

        if (tieredConstructor != null && tier != null) {
            return new ItemDefinition<>(itemRegistry.getModId(), name, () -> tieredConstructor.create(tier, properties));
        }

        if (constructor == null) {
            constructor = (p) -> (T) new Item(p);
        }

        return new ItemDefinition<>(itemRegistry.getModId(), name, () -> constructor.apply(properties));
    }

    public void register() {
        ItemDefinition<T> def = build();
        if (creativeTab != null) {
            itemRegistry.register(name, def.registry(), creativeTab);
        } else {
            itemRegistry.register(name, def.registry());
        }

        if (category != null) {
            switch (category) {
                case TOOLS -> itemRegistry.tools.put(name, def);
                case WEAPONS -> itemRegistry.weapons.put(name, def);
            }
        }
    }
}
