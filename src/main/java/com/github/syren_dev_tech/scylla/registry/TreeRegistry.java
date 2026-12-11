package com.github.syren_dev_tech.scylla.registry;

import com.github.syren_dev_tech.scylla.crops.TreeFeatures;
import com.github.syren_dev_tech.scylla.registry.definitions.TreeBlockSetDefinition;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class TreeRegistry {

    private final ModRegister register;
    private final Map<String, TreeBlockSetDefinition> trees = new HashMap<>();

    public TreeRegistry(ModRegister register) {
        this.register = register;
    }

    public void register(TreeBlockSetDefinition definition) {
        Objects.requireNonNull(definition, "Tree definition cannot be null");
        Objects.requireNonNull(definition.name, "Tree name cannot be null");

        trees.put(definition.name, definition);
        TreeFeatures.register(register, definition.name, definition.treeFeatureBuilder);
    }

    public TreeBlockSetDefinition get(String name) {
        return trees.get(name);
    }

    public Map<String, TreeBlockSetDefinition> getAll() {
        return Collections.unmodifiableMap(trees);
    }
}
