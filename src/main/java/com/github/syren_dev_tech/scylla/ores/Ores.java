package com.github.syren_dev_tech.scylla.ores;

import java.util.Objects;
import com.github.syren_dev_tech.scylla.ores.builders.DustBuilder;
import com.github.syren_dev_tech.scylla.ores.builders.GemBuilder;
import com.github.syren_dev_tech.scylla.ores.builders.MetalBuilder;
import com.github.syren_dev_tech.scylla.ores.types.Ore;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.definitions.BlockDefinition;
import com.github.syren_dev_tech.scylla.registry.definitions.ItemDefinition;
import com.github.syren_dev_tech.scylla.registry.features.OreFeature;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

/**
 * Factory for creating ore-based material sets including gems, dusts, and metals.
 *
 * Usage:
 * <pre>
 * // Create a gem ore set with tools and armor
 * var diamondDef = Ores.gem("diamond")
 *     .withToolTier(Tiers.DIAMOND)
 *     .register(register);
 *
 * // Create a dust ore set
 * var sulfurDef = Ores.dust("sulfur")
 *     .register(register);
 *
 * // Create a metal ore set
 * var copperDef = Ores.metal("copper")
 *     .withToolTier(Tiers.IRON)
 *     .register(register);
 * </pre>
 */
public class Ores {

    private Ores() {}

    /**
     * Creates a new gem builder for the specified material name.
     */
    public static GemBuilder gem(String name) {
        return new GemBuilder(name);
    }

    /**
     * Creates a new dust builder for the specified material name.
     */
    public static DustBuilder dust(String name) {
        return new DustBuilder(name);
    }

    /**
     * Creates a new metal builder for the specified material name.
     */
    public static MetalBuilder metal(String name) {
        return new MetalBuilder(name);
    }

    /**
     * Definition of a complete tool set (sword, pickaxe, axe, shovel, hoe).
     */
    public record ToolSet(ItemDefinition<?> sword, ItemDefinition<?> pickaxe, ItemDefinition<?> axe, ItemDefinition<?> shovel, ItemDefinition<?> hoe) {
    }

    /**
     * Definition of a complete armor set (helmet, chestplate, leggings, boots).
     */
    public record ArmorSet(ItemDefinition<? extends ArmorItem> helmet, ItemDefinition<? extends ArmorItem> chestplate, ItemDefinition<? extends ArmorItem> leggings, ItemDefinition<? extends ArmorItem> boots) {
    }

    /**
     * Complete definition of a gem ore set including optional tools and armor.
     */
    public record GemDefinition(String materialName, BlockDefinition<Ore> ore, ItemDefinition<Item> gem, BlockDefinition<Block> gemBlock, ToolSet toolSet, ArmorSet armorSet) {
    }

    /**
     * Complete definition of a dust ore set.
     */
    public record DustDefinition(String materialName, BlockDefinition<Ore> ore, ItemDefinition<Item> dust, BlockDefinition<Block> dustBlock) {
    }

    /**
     * Complete definition of a metal ore set including optional tools and armor.
     */
    public record MetalDefinition(String materialName, BlockDefinition<Ore> ore, ItemDefinition<Item> rawMetal, ItemDefinition<Item> ingot, ItemDefinition<Item> nugget, BlockDefinition<Block> rawBlock, BlockDefinition<Block> metalBlock, ToolSet toolSet, ArmorSet armorSet) {
    }

    /**
     * Creates an ore block with the specified XP range.
     */
    public static BlockDefinition<Ore> create(ModRegister register, String name, IntProvider xpRange) {
        return create(register, name, xpRange, Properties.ofFullCopy(Blocks.IRON_ORE));
    }

    /**
     * Creates an ore block with the specified XP range and creative tab.
     */
    public static BlockDefinition<Ore> create(ModRegister register, String name, IntProvider xpRange, ResourceKey<CreativeModeTab> creativeTab) {
        return create(register, name, xpRange, Properties.ofFullCopy(Blocks.IRON_ORE), creativeTab);
    }

    /**
     * Creates an ore block with the specified XP range and properties.
     */
    public static BlockDefinition<Ore> create(ModRegister register, String name, IntProvider xpRange, Properties properties) {
        var ore = register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new Ore(xpRange, properties.requiresCorrectToolForDrops())));
        OreFeature.register(name, ore.registry().get());

        return ore;
    }

    /**
     * Creates an ore block with the specified XP range, properties, and creative tab.
     */
    public static BlockDefinition<Ore> create(ModRegister register, String name, IntProvider xpRange, Properties properties, ResourceKey<CreativeModeTab> creativeTab) {
        if (creativeTab == null) {
            return create(register, name, xpRange, properties);
        }

        var ore = register.blockRegistry.registerBlockWithItem(name, BlockDefinition.of(() -> new Ore(xpRange, properties.requiresCorrectToolForDrops())), creativeTab);
        OreFeature.register(name, ore.registry().get());

        return ore;
    }
}
