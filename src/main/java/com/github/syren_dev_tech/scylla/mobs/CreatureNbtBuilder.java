package com.github.syren_dev_tech.scylla.mobs;

import com.github.syren_dev_tech.scylla.files.ResourcePath;
import com.github.syren_dev_tech.scylla.mobs.creatures.CustomCreature;
import com.github.syren_dev_tech.scylla.nbt.NbtDataType;
import com.github.syren_dev_tech.scylla.mobs.NbtMaskTintLayer;
import com.github.syren_dev_tech.scylla.utils.StringUtils;
import java.util.Collection;
import java.util.Map;

public class CreatureNbtBuilder<T extends CustomCreature> {
    private final CreatureBuilder<T> parent;

    public CreatureNbtBuilder(CreatureBuilder<T> parent) {
        this.parent = parent;
    }

    public CreatureNbtBuilder<T> withField(String key, NbtDataType expectedType) {
        return this.withField(key, expectedType, false);
    }

    public CreatureNbtBuilder<T> withField(String key, String expectedType) {
        if (!StringUtils.isValid(expectedType)) {
            return this;
        }
        return this.withField(key, NbtDataType.fromName(expectedType));
    }

    public CreatureNbtBuilder<T> withField(String key, NbtDataType expectedType, boolean syncToClient) {
        this.withField(key, expectedType);

        if (syncToClient) {
            parent.withSyncedNbtField(key);
        }

        return this;
    }

    public CreatureNbtBuilder<T> withField(String key, String expectedType, boolean syncToClient) {
        return this.withField(key, NbtDataType.fromName(expectedType), syncToClient);
    }

    public CreatureNbtBuilder<T> withFields(Map<String, NbtDataType> fields) {
        if (fields == null || fields.isEmpty()) {
            return this;
        }
        fields.forEach(this::withField);
        return this;
    }

    public CreatureNbtBuilder<T> withFieldsFromStrings(Map<String, String> fields) {
        if (fields == null || fields.isEmpty()) {
            return this;
        }
        fields.forEach(this::withField);
        return this;
    }

    public CreatureNbtBuilder<T> withGroup(String group, Map<String, NbtDataType> fields) {
        return this.withGroup(group, fields, false);
    }

    public CreatureNbtBuilder<T> withGroup(String group, Map<String, NbtDataType> fields, boolean syncToClient) {
        if (!StringUtils.isValid(group) || fields == null || fields.isEmpty()) {
            return this;
        }

        String normalizedGroup = this.normalizeNbtGroup(group);
        fields.forEach((fieldName, type) -> this.withField(normalizedGroup + fieldName, type, syncToClient));
        return this;
    }

    public CreatureNbtBuilder<T> withGroupFromStrings(String group, Map<String, String> fields) {
        return this.withGroupFromStrings(group, fields, false);
    }

    public CreatureNbtBuilder<T> withGroupFromStrings(String group, Map<String, String> fields, boolean syncToClient) {
        if (!StringUtils.isValid(group) || fields == null || fields.isEmpty()) {
            return this;
        }

        String normalizedGroup = this.normalizeNbtGroup(group);
        fields.forEach((fieldName, type) -> this.withField(normalizedGroup + fieldName, type, syncToClient));
        return this;
    }

    public CreatureNbtBuilder<T> withSyncedField(String key) {
        if (!StringUtils.isValid(key)) {
            return this;
        }
        parent.withSyncedNbtField(key);
        return this;
    }

    public CreatureNbtBuilder<T> withSyncedFields(Collection<String> keys) {
        if (keys == null || keys.isEmpty()) {
            return this;
        }
        keys.forEach(this::withSyncedField);
        return this;
    }

    public CreatureNbtBuilder<T> addRangeTintLayer(ResourcePath mask, String fieldPath, int minValue, int maxValue, int minColor, int maxColor) {
        if (mask == null || !StringUtils.isValid(fieldPath)) {
            return this;
        }

        parent.ensureTintFieldConfigured(fieldPath, NbtDataType.INTEGER);
        parent.getNbtMaskTintLayers().add(NbtMaskTintLayer.forRange(mask, fieldPath, minValue, maxValue, minColor, maxColor));
        return this;
    }

    public CreatureNbtBuilder<T> addBooleanTintLayer(ResourcePath mask, String fieldPath, int falseColor, int trueColor) {
        if (mask == null || !StringUtils.isValid(fieldPath)) {
            return this;
        }

        parent.ensureTintFieldConfigured(fieldPath, NbtDataType.BOOLEAN);
        parent.getNbtMaskTintLayers().add(NbtMaskTintLayer.forBoolean(mask, fieldPath, falseColor, trueColor));
        return this;
    }

    private String normalizeNbtGroup(String group) {
        String normalizedGroup = group.trim();
        if (!normalizedGroup.endsWith(".")) {
            normalizedGroup += ".";
        }

        return normalizedGroup;
    }

    public CreatureBuilder<T> end() {
        return parent;
    }
}
