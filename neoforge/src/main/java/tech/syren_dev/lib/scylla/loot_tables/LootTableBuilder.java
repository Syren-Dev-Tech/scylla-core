package tech.syren_dev.lib.scylla.loot_tables;

import tech.syren_dev.lib.scylla.files.JsonBuilder;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Builder for generating loot table JSON files.
 */
public class LootTableBuilder {
    private final LootTableRegistry registry;
    private final String name;
    private final List<Map<String, Object>> pools = new ArrayList<>();

    public LootTableBuilder(LootTableRegistry registry, String name) {
        this.registry = Objects.requireNonNull(registry, "Registry cannot be null");
        this.name = Objects.requireNonNull(name, "Name cannot be null");
    }

    /**
     * Adds a pool to the loot table.
     * 
     * @param poolBuilder A consumer that configures the pool.
     * @return This builder for chaining.
     */
    public LootTableBuilder addPool(Consumer<LootPoolBuilder> poolBuilder) {
        LootPoolBuilder poolBuilder = new LootPoolBuilder();
        poolBuilder.accept(poolBuilder);
        pools.add(poolBuilder.build());
        return this;
    }

    /**
     * Registers the loot table and returns the definition.
     * 
     * @return The loot table definition.
     */
    public LootTableDefinition register() {
        return registry.register(name, new LootTableDefinition(name));
    }

    /**
     * Builds the JSON content.
     * 
     * @return The JSON string.
     */
    public String build() {
        JsonBuilder json = new JsonBuilder();
        json.put("pools", pools);
        return json.build();
    }

    /**
     * Writes the built JSON to a file.
     * 
     * @param filePath The path to the file.
     * @throws IOException If an error occurs.
     */
    public void writeToFile(String filePath) throws IOException {
        JsonBuilder json = new JsonBuilder();
        json.put("pools", pools);
        json.writeToFile(filePath);
    }
}
