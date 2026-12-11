package com.github.syren_dev_tech.scylla.blocks;

import com.github.syren_dev_tech.scylla.nbt.NbtDataType;
import java.util.Map;

public class BlockNbtBuilder<T extends net.minecraft.world.level.block.Block> {
    private final BlockBuilder<T> parent;

    public BlockNbtBuilder(BlockBuilder<T> parent) {
        this.parent = parent;
    }

    public BlockNbtBuilder<T> withField(String key, NbtDataType expectedType) {
        return this.withField(key, expectedType, false);
    }

    public BlockNbtBuilder<T> withField(String key, String expectedType) {
        if (!com.github.syren_dev_tech.scylla.utils.StringUtils.isValid(expectedType)) {
            return this;
        }
        return this.withField(key, NbtDataType.fromName(expectedType));
    }

    public BlockNbtBuilder<T> withField(String key, NbtDataType expectedType, boolean syncToClient) {
        parent.addNbtField(key, expectedType, syncToClient);
        return this;
    }

    public BlockNbtBuilder<T> withField(String key, String expectedType, boolean syncToClient) {
        return this.withField(key, NbtDataType.fromName(expectedType), syncToClient);
    }

    public BlockNbtBuilder<T> withFields(Map<String, NbtDataType> fields) {
        if (fields == null || fields.isEmpty()) {
            return this;
        }
        fields.forEach(this::withField);
        return this;
    }

    public BlockNbtBuilder<T> withGroup(String group, Map<String, NbtDataType> fields) {
        return this.withGroup(group, fields, false);
    }

    public BlockNbtBuilder<T> withGroup(String group, Map<String, NbtDataType> fields, boolean syncToClient) {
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

    public BlockBuilder<T> end() {
        return parent;
    }
}
