package tech.syren_dev.lib.scylla.loot_tables;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Builder for loot pool entries.
 */
public class LootPoolBuilder {
    private final Map<String, Object> poolData = new LinkedHashMap<>();
    private final List<Map<String, Object>> entries = new ArrayList<>();
    private final List<Map<String, Object>> conditions = new ArrayList<>();

    public LootPoolBuilder rolls(int rolls) {
        poolData.put("rolls", rolls);
        return this;
    }

    /**
     * Adds an item entry to the pool.
     * 
     * @param item The item (e.g., "minecraft:diamond")
     * @return This builder for chaining
     */
    public LootPoolBuilder addItemEntry(String item) {
        Map<String, Object> entry = new LinkedHashMap<>();
        entry.put("type", "minecraft:item");
        entry.put("name", item);
        entries.add(entry);
        return this;
    }

    /**
     * Adds an entity entry to the pool.
     * 
     * @param entity The entity (e.g., "minecraft:zombie")
     * @return This builder for chaining
     */
    public LootPoolBuilder addEntityEntry(String entity) {
        Map<String, Object> entry = new LinkedHashMap<>();
        entry.put("type", "minecraft:entity");
        entry.put("name", entity);
        entries.add(entry);
        return this;
    }

    /**
     * Adds a condition to the pool.
     * 
     * @param condition A map representing the condition
     * @return This builder for chaining
     */
    public LootPoolBuilder addCondition(Map<String, Object> condition) {
        conditions.add(condition);
        return this;
    }

    /**
     * Finalizes the pool data.
     * 
     * @return The pool data map
     */
    public Map<String, Object> build() {
        if (!entries.isEmpty()) {
            poolData.put("entries", entries);
        }
        if (!conditions.isEmpty()) {
            poolData.put("conditions", conditions);
        }
        return poolData;
    }
}
