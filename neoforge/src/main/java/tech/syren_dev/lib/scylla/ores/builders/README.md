# Ores Builders

This package contains the extracted builder classes for creating ore-based material sets.

## Class Hierarchy

```
BaseBuilder<T>
├── GearCapableBuilder<T> extends BaseBuilder<T>
│   ├── GemBuilder extends GearCapableBuilder<GemBuilder>
│   └── MetalBuilder extends GearCapableBuilder<MetalBuilder>
└── DustBuilder extends BaseBuilder<DustBuilder>
```

## Classes

### BaseBuilder
Abstract base class providing core functionality for all ore builders:
- Ore registration with XP ranges
- Item and storage block registration  
- Creative tab management
- Name validation

**Used by**: DustBuilder, GearCapableBuilder

### GearCapableBuilder
Extends BaseBuilder with tool and armor set capabilities:
- Tool tier configuration
- Armor material configuration
- Automatic tool set creation (sword, pickaxe, axe, shovel, hoe)
- Automatic armor set creation (helmet, chestplate, leggings, boots)

**Used by**: GemBuilder, MetalBuilder

### GemBuilder
Creates a gem ore set with:
- Ore block
- Gem item
- Gem storage block
- Optional tool set
- Optional armor set

**Usage:**
```java
var rubyDef = Ores.gem("ruby")
    .withGemName("ruby")
    .withGemBlockName("ruby_block")
    .withToolTier(Tiers.DIAMOND)
    .withArmorMaterial(ArmorMaterials.DIAMOND)
    .register(register);
```

### DustBuilder
Creates a dust ore set with:
- Ore block
- Dust item
- Dust storage block
- No tools or armor

**Usage:**
```java
var sulfurDef = Ores.dust("sulfur")
    .withDustName("sulfur_dust")
    .register(register);
```

### MetalBuilder
Creates a metal ore set with:
- Ore block
- Raw metal item
- Ingot item
- Nugget item
- Raw metal storage block
- Metal storage block
- Optional tool set
- Optional armor set

**Usage:**
```java
var copperDef = Ores.metal("copper")
    .withToolTier(Tiers.IRON)
    .withArmorMaterial(ArmorMaterials.IRON)
    .register(register);
```

## Common Methods

### All Builders
- `withOreName(String)` - Set ore block name
- `withXpRange(IntProvider)` - Set XP dropped
- `withOreProperties(Properties)` - Set ore block properties
- `withItemCreativeTab(ResourceKey)` - Set creative tab for items
- `withBlockCreativeTab(ResourceKey)` - Set creative tab for blocks

### GearCapableBuilder (and subclasses)
- `withToolTier(Tier)` - Set tool tier
- `withToolProperties(Properties)` - Set tool item properties
- `enableToolSet(boolean)` - Enable/disable tool creation
- `withArmorMaterial(Holder)` - Set armor material
- `withArmorProperties(Properties)` - Set armor item properties
- `enableArmorSet(boolean)` - Enable/disable armor creation
- `withGearCreativeTab(ResourceKey)` - Set creative tab for tools/armor

## Benefits of Extraction

1. **Separation of Concerns**: Each builder class has a single responsibility
2. **IDE Navigation**: Easy to find and jump to specific builder implementations
3. **Maintainability**: Changes to one builder don't affect others
4. **Testability**: Each builder can be tested independently
5. **Readability**: Main Ores.java is now concise and focused on factory methods
6. **Extensibility**: Easy to add new ore material types by extending appropriate builder

## Example Workflow

```java
// Step 1: Create a builder for a material
var gemBuilder = Ores.gem("emerald");

// Step 2: Configure the builder with desired options
gemBuilder
    .withGemBlockName("emerald_block")
    .withItemCreativeTab(CreativeTabs.GEMSTONES)
    .withToolTier(Tiers.IRON)
    .enableArmorSet(false);  // Don't create armor for this material

// Step 3: Register and get the definition
var emeraldDef = gemBuilder.register(register);

// Step 4: Use the definition
var emeraldGem = emeraldDef.gem();
var emeraldOre = emeraldDef.ore();
// etc.
```
