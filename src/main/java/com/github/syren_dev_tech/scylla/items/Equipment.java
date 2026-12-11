package com.github.syren_dev_tech.scylla.items;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import com.github.syren_dev_tech.scylla.items.combat.Swords;
import com.github.syren_dev_tech.scylla.items.tools.Axes;
import com.github.syren_dev_tech.scylla.items.tools.Hoes;
import com.github.syren_dev_tech.scylla.items.tools.Pickaxes;
import com.github.syren_dev_tech.scylla.items.tools.Shovels;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;

public class Equipment {

    public record SetDefinition(String baseName, ItemDefinition<SwordItem> sword, ItemDefinition<PickaxeItem> pickaxe, ItemDefinition<AxeItem> axe, ItemDefinition<ShovelItem> shovel, ItemDefinition<HoeItem> hoe) {
    }

    public enum EquipmentType {
        SWORD("sword"),
        PICKAXE("pickaxe"),
        AXE("axe"),
        SHOVEL("shovel"),
        HOE("hoe");

        private final String suffix;

        EquipmentType(String suffix) {
            this.suffix = suffix;
        }

        public String getSuffix() {
            return suffix;
        }
    }

    private static final class ToolConfig {
        final String name;
        final Item.Properties properties;
        final Tier tier;

        private ToolConfig(String name, Item.Properties properties, Tier tier) {
            this.name = name;
            this.properties = properties;
            this.tier = tier;
        }
    }

    public static final class Builder {

        private final ModRegister register;
        private final String baseName;
        private final Map<EquipmentType, ToolConfig> toolConfigs = new EnumMap<>(EquipmentType.class);

        private ResourceKey<CreativeModeTab> creativeTab;

        private Builder(ModRegister register, String baseName) {
            this.register = Objects.requireNonNull(register, "Register cannot be null");
            this.baseName = requireName(baseName, "Equipment base name");

            // Initialize all tool configs with defaults
            for (var type : EquipmentType.values()) {
                this.toolConfigs.put(type, new ToolConfig(
                    this.baseName + "_" + type.getSuffix(),
                    new Item.Properties(),
                    Tiers.IRON
                ));
            }
        }

        public Builder withCreativeTab(ResourceKey<CreativeModeTab> creativeTab) {
            this.creativeTab = creativeTab;
            return this;
        }

        /**
         * Sets the tier for all tools.
         */
        public Builder withTier(Tier tier) {
            var resolvedTier = Objects.requireNonNull(tier, "Tier cannot be null");
            for (var type : EquipmentType.values()) {
                updateToolConfig(type, config -> new ToolConfig(config.name, config.properties, resolvedTier));
            }
            return this;
        }

        /**
         * Sets the tier for a specific tool type.
         */
        public Builder withTier(EquipmentType type, Tier tier) {
            Objects.requireNonNull(type, "Equipment type cannot be null");
            Objects.requireNonNull(tier, "Tier cannot be null");
            updateToolConfig(type, config -> new ToolConfig(config.name, config.properties, tier));
            return this;
        }

        /**
         * Sets the properties for all tools.
         */
        public Builder withProperties(Item.Properties properties) {
            var resolved = Objects.requireNonNull(properties, "Properties cannot be null");
            for (var type : EquipmentType.values()) {
                updateToolConfig(type, config -> new ToolConfig(config.name, resolved, config.tier));
            }
            return this;
        }

        /**
         * Sets the properties for a specific tool type.
         */
        public Builder withProperties(EquipmentType type, Item.Properties properties) {
            Objects.requireNonNull(type, "Equipment type cannot be null");
            Objects.requireNonNull(properties, "Properties cannot be null");
            updateToolConfig(type, config -> new ToolConfig(config.name, properties, config.tier));
            return this;
        }

        /**
         * Sets the name for a specific tool type.
         */
        public Builder withName(EquipmentType type, String name) {
            Objects.requireNonNull(type, "Equipment type cannot be null");
            updateToolConfig(type, config -> new ToolConfig(requireName(name, type.name() + " name"), config.properties, config.tier));
            return this;
        }

        // Convenience methods for common operations
        public Builder withSwordTier(Tier tier) {
            return withTier(EquipmentType.SWORD, tier);
        }

        public Builder withPickaxeTier(Tier tier) {
            return withTier(EquipmentType.PICKAXE, tier);
        }

        public Builder withAxeTier(Tier tier) {
            return withTier(EquipmentType.AXE, tier);
        }

        public Builder withShovelTier(Tier tier) {
            return withTier(EquipmentType.SHOVEL, tier);
        }

        public Builder withHoeTier(Tier tier) {
            return withTier(EquipmentType.HOE, tier);
        }

        public Builder withSwordProperties(Item.Properties properties) {
            return withProperties(EquipmentType.SWORD, properties);
        }

        public Builder withPickaxeProperties(Item.Properties properties) {
            return withProperties(EquipmentType.PICKAXE, properties);
        }

        public Builder withAxeProperties(Item.Properties properties) {
            return withProperties(EquipmentType.AXE, properties);
        }

        public Builder withShovelProperties(Item.Properties properties) {
            return withProperties(EquipmentType.SHOVEL, properties);
        }

        public Builder withHoeProperties(Item.Properties properties) {
            return withProperties(EquipmentType.HOE, properties);
        }

        public Builder withSwordName(String name) {
            return withName(EquipmentType.SWORD, name);
        }

        public Builder withPickaxeName(String name) {
            return withName(EquipmentType.PICKAXE, name);
        }

        public Builder withAxeName(String name) {
            return withName(EquipmentType.AXE, name);
        }

        public Builder withShovelName(String name) {
            return withName(EquipmentType.SHOVEL, name);
        }

        public Builder withHoeName(String name) {
            return withName(EquipmentType.HOE, name);
        }

        public SetDefinition register() {
            var swordConfig = getToolConfig(EquipmentType.SWORD);
            var pickaxeConfig = getToolConfig(EquipmentType.PICKAXE);
            var axeConfig = getToolConfig(EquipmentType.AXE);
            var shovelConfig = getToolConfig(EquipmentType.SHOVEL);
            var hoeConfig = getToolConfig(EquipmentType.HOE);

            ItemDefinition<SwordItem> sword;
            ItemDefinition<PickaxeItem> pickaxe;
            ItemDefinition<AxeItem> axe;
            ItemDefinition<ShovelItem> shovel;
            ItemDefinition<HoeItem> hoe;

            if (this.creativeTab == null) {
                sword = Swords.create(this.register, swordConfig.name, swordConfig.properties, swordConfig.tier);
                pickaxe = Pickaxes.create(this.register, pickaxeConfig.name, pickaxeConfig.properties, pickaxeConfig.tier);
                axe = Axes.create(this.register, axeConfig.name, axeConfig.properties, axeConfig.tier);
                shovel = Shovels.create(this.register, shovelConfig.name, shovelConfig.properties, shovelConfig.tier);
                hoe = Hoes.create(this.register, hoeConfig.name, hoeConfig.properties, hoeConfig.tier);
            } else {
                sword = Swords.create(this.register, swordConfig.name, swordConfig.properties, swordConfig.tier, this.creativeTab);
                pickaxe = Pickaxes.create(this.register, pickaxeConfig.name, pickaxeConfig.properties, pickaxeConfig.tier, this.creativeTab);
                axe = Axes.create(this.register, axeConfig.name, axeConfig.properties, axeConfig.tier, this.creativeTab);
                shovel = Shovels.create(this.register, shovelConfig.name, shovelConfig.properties, shovelConfig.tier, this.creativeTab);
                hoe = Hoes.create(this.register, hoeConfig.name, hoeConfig.properties, hoeConfig.tier, this.creativeTab);
            }

            return new SetDefinition(this.baseName, sword, pickaxe, axe, shovel, hoe);
        }

        private ToolConfig getToolConfig(EquipmentType type) {
            return this.toolConfigs.get(type);
        }

        private void updateToolConfig(EquipmentType type, java.util.function.Function<ToolConfig, ToolConfig> updater) {
            var current = this.toolConfigs.get(type);
            this.toolConfigs.put(type, updater.apply(current));
        }
    }

    private Equipment() {}

    public static Builder set(ModRegister register, String baseName) {
        return new Builder(register, baseName);
    }

    private static String requireName(String value, String fieldName) {
        var resolved = Objects.requireNonNull(value, fieldName + " cannot be null").trim();
        if (resolved.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }

        return resolved;
    }
}
