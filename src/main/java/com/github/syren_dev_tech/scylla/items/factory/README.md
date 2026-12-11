# Item Factory Classes

This directory contains generic factory classes for creating items with minimal boilerplate.

## Overview

The item factories eliminate code duplication by centralizing common item registration logic. Rather than each tool/weapon class implementing its own registration, they now delegate to these factories.

## TieredItemFactory

For items that require a `Tier` parameter: tools (Pickaxe, Axe, Shovel, Hoe, Trident) and tiered weapons (Sword, Mace, etc.).

### Key Features
- Centralized tier-based item registration
- Support for custom properties and creative tabs
- Enum-based categorization (TOOLS, WEAPONS)
- Type-safe functional interfaces for item construction

### Usage Example

```java
// Create a custom pickaxe wrapper class
public class CustomPickaxes {
    private CustomPickaxes() {}
    
    public static ItemDefinition<PickaxeItem> create(ModRegister register, String name) {
        return create(register, name, new Properties(), Tiers.IRON);
    }
    
    public static ItemDefinition<PickaxeItem> create(ModRegister register, String name, 
        Properties properties, Tier tier) {
        return TieredItemFactory.create(register, name, properties, tier, 
            PickaxeItem::new, RegistryCategory.TOOLS);
    }
}
```

## SimpleItemFactory

For items that do NOT require a `Tier` parameter: weapons without tiers (Bow, Crossbow, Shield, Arrow) and other simple items.

### Key Features
- Centralized non-tiered item registration
- Support for custom properties and creative tabs
- Enum-based categorization (WEAPONS, TOOLS)
- Type-safe functional interfaces for item construction

### Usage Example

```java
// Create a custom bow wrapper class
public class CustomBows {
    private CustomBows() {}
    
    public static ItemDefinition<BowItem> create(ModRegister register, String name) {
        return SimpleItemFactory.create(register, name, BowItem::new, RegistryCategory.WEAPONS);
    }
    
    public static ItemDefinition<BowItem> create(ModRegister register, String name, 
        Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        return SimpleItemFactory.create(register, name, properties, creativeTab, 
            BowItem::new, RegistryCategory.WEAPONS);
    }
}
```

## Migration Guide

### For Custom Tool Classes

**Before (duplicated logic):**
```java
public class MyPickaxes {
    private MyPickaxes() {}
    
    public static ItemDefinition<PickaxeItem> create(ModRegister register, String name) {
        return create(register, name, new Properties(), Tiers.IRON);
    }
    
    public static ItemDefinition<PickaxeItem> create(ModRegister register, String name, Properties properties) {
        return create(register, name, properties, Tiers.IRON);
    }
    
    public static ItemDefinition<PickaxeItem> create(ModRegister register, String name, 
        Properties properties, Tier tier) {
        var pickaxe = register.itemRegistry.register(name, () -> new PickaxeItem(tier, properties));
        register.itemRegistry.tools.put(name, pickaxe);
        return pickaxe;
    }
}
```

**After (factory-based):**
```java
public class MyPickaxes {
    private MyPickaxes() {}
    
    public static ItemDefinition<PickaxeItem> create(ModRegister register, String name) {
        return create(register, name, new Properties(), Tiers.IRON);
    }
    
    public static ItemDefinition<PickaxeItem> create(ModRegister register, String name, Properties properties) {
        return create(register, name, properties, Tiers.IRON);
    }
    
    public static ItemDefinition<PickaxeItem> create(ModRegister register, String name, 
        Properties properties, Tier tier) {
        return TieredItemFactory.create(register, name, properties, tier, 
            PickaxeItem::new, RegistryCategory.TOOLS);
    }
}
```

## Benefits

1. **Single Point of Change**: Registration logic updates only need to modify the factory classes
2. **Reduced Duplication**: No more copy-paste registration code
3. **Better Documentation**: Factory methods include comprehensive JavaDoc
4. **Type Safety**: Functional interfaces ensure correct constructor signatures
5. **Maintainability**: Easier to track and fix bugs in registration logic
6. **Consistency**: All items registered consistently across the framework

## Future Expansion

The factory pattern makes it trivial to add new item types:

- **New tiered tool**: Just create a thin wrapper class (~20 LOC) that delegates to `TieredItemFactory`
- **New simple item**: Just create a thin wrapper class (~15 LOC) that delegates to `SimpleItemFactory`
- **Register with framework**: Add your class to the registry and you're done

No implementation duplication, no copy-paste bugs, guaranteed consistency.
