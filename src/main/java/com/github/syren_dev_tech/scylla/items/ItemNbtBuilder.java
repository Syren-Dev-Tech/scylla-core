package com.github.syren_dev_tech.scylla.items;

import com.github.syren_dev_tech.scylla.nbt.NbtDataType;
import java.util.Map;
import net.minecraft.world.item.Item;

public class ItemNbtBuilder<T extends Item> {
    private final ItemBuilder<T> parent;

    public ItemNbtBuilder(ItemBuilder<T> parent) {
        this.parent = parent;
    }

    public ItemNbtBuilder<T> withField(String key, NbtDataType expectedType) {
        return this.withField(key, expectedType, false);
    }

    public ItemNbtBuilder<T> withField(String key, String expectedType) {
        if (!com.github.syren_dev_tech.scylla.utils.StringUtils.isValid(expectedType)) {
            return this;
        }
        return this.withField(key, NbtDataType.fromName(expectedType));
    }

    public ItemNbtBuilder<T> withField(String key, NbtDataType expectedType, boolean syncToClient) {
        parent.addNbtField(key, expectedType, syncToClient);
        return this;
    }

    public ItemNbtBuilder<T> withField(String key, String expectedType, boolean syncToClient) {
        return this.withField(key, NbtDataType.fromName(expectedType), syncToClient);
    }

    public ItemNbtBuilder<T> withFields(Map<String, NbtDataType> fields) {
        if (fields == null || fields.isEmpty()) {
            return this;
        }
        fields.forEach(this::withField);
        return this;
    }

    public ItemNbtBuilder<T> withGroup(String group, Map<String, NbtDataType> fields) {
        return this.withGroup(group, fields, false);
    }

    public ItemNbtBuilder<T> withGroup(String group, Map<String, NbtDataType> fields, boolean syncToClient) {
        if (!com.github.syren_dev_tech.scylla.utils.StringUtils.isValid(group) || fields == null || fields.isEmpty()) {
            return this;
        }

        String normalizedGroup = this.normalizeNbtGroup(group);
        fields.forEach((fieldName, type) -> this.withField(normalizedGroup + fieldName, type, syncToClient));
        return this;
    }

    private String normalizeNbtGroup(String group) {
        String normalizedGroup = group.trim();
        if (!normalizedGroup.endsWith(".")) {
            normalizedGroup += ".";
        }

        return normalizedGroup;
    }

    public ItemBuilder<T> end() {
        return parent;
    }
}
