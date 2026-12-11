package com.github.syren_dev_tech.scylla.items.combat;

import com.github.syren_dev_tech.scylla.items.combat.types.ArmourModelConfig;
import com.github.syren_dev_tech.scylla.items.combat.types.ArmourPiece;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import java.util.Objects;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ArmorMaterials;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.ArmorItem.Type;

public class Wearables {

    private static final Type[] SUPPORTED_ARMOUR_TYPES = new Type[] {Type.HELMET, Type.CHESTPLATE, Type.LEGGINGS, Type.BOOTS};

    private Wearables() {}

    public static ArmorSetBuilder.Builder set(ModRegister register, String baseName) {
        return new ArmorSetBuilder.Builder(register, baseName);
    }

    public static final ItemDefinition<? extends ArmorItem> create(ModRegister register, String name, Properties properties, Type armorType, Holder<ArmorMaterial> armorMaterial, ArmourModelConfig modelConfig, ResourceKey<CreativeModeTab> creativeTab) {
        return registerPiece(register, name, properties, armorType, armorMaterial, modelConfig, creativeTab);
    }

    public static final ItemDefinition<? extends ArmorItem> create(ModRegister register, String name, Properties properties, Type armorType, Holder<ArmorMaterial> armorMaterial, ArmourModelConfig modelConfig) {
        return create(register, name, properties, armorType, armorMaterial, modelConfig, null);
    }

    public static final ItemDefinition<? extends ArmorItem> create(ModRegister register, String name, Properties properties, Type armorType, Holder<ArmorMaterial> armorMaterial, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, properties, armorType, armorMaterial, ArmourModelConfig.none(), creativeTab);
    }

    public static final ItemDefinition<? extends ArmorItem> create(ModRegister register, String name, Properties properties, Type armorType, Holder<ArmorMaterial> armorMaterial) {
        return create(register, name, properties, armorType, armorMaterial, ArmourModelConfig.none(), null);
    }

    public static final ItemDefinition<? extends ArmorItem> create(ModRegister register, String name, Type armorType, Holder<ArmorMaterial> armorMaterial, ArmourModelConfig modelConfig, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, new Properties(), armorType, armorMaterial, modelConfig, creativeTab);
    }

    public static final ItemDefinition<? extends ArmorItem> create(ModRegister register, String name, Type armorType, Holder<ArmorMaterial> armorMaterial, ArmourModelConfig modelConfig) {
        return create(register, name, new Properties(), armorType, armorMaterial, modelConfig, null);
    }

    public static final ItemDefinition<? extends ArmorItem> create(ModRegister register, String name, Type armorType, Holder<ArmorMaterial> armorMaterial, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, new Properties(), armorType, armorMaterial, ArmourModelConfig.none(), creativeTab);
    }

    public static final ItemDefinition<? extends ArmorItem> create(ModRegister register, String name, Type armorType, Holder<ArmorMaterial> armorMaterial) {
        return create(register, name, new Properties(), armorType, armorMaterial, ArmourModelConfig.none(), null);
    }

    static ItemDefinition<? extends ArmorItem> registerPiece(ModRegister register, String name, Properties properties, Type armorType, Holder<ArmorMaterial> armorMaterial, ArmourModelConfig modelConfig, ResourceKey<CreativeModeTab> creativeTab) {
        var resolvedModelConfig = modelConfig == null ? ArmourModelConfig.none() : modelConfig;
        
        java.util.function.Supplier<? extends ArmorItem> constructor = () -> resolvedModelConfig.enabled() 
                ? new ArmourPiece(armorMaterial, armorType, properties, resolvedModelConfig)
                : new ArmorItem(armorMaterial, armorType, properties);

        ItemDefinition<? extends ArmorItem> item = (creativeTab == null)
                ? register.itemRegistry.register(name, constructor)
                : register.itemRegistry.register(name, constructor, creativeTab);

        register.itemRegistry.wearable.put(name, item);
        return item;
    }

    static String requireName(String value, String fieldName) {
        var resolved = Objects.requireNonNull(value, fieldName + " cannot be null").trim();
        if (resolved.isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank");
        }

        return resolved;
    }
}
