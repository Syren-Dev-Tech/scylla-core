package tech.syren_dev.lib.scylla.registry;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import tech.syren_dev.lib.scylla.files.TomlBuilder;
import tech.syren_dev.lib.scylla.files.TomlConfigManager;
import tech.syren_dev.lib.scylla.blocks.functional.BlockEntityRegistry;
import tech.syren_dev.lib.scylla.blocks.functional.furnace.FurnaceRegistry;
import tech.syren_dev.lib.scylla.blocks.functional.storage.StorageRegistry;
import tech.syren_dev.lib.scylla.blocks.functional.processing.ProcessingRegistry;
import tech.syren_dev.lib.scylla.blocks.functional.crafting.CraftingRegistry;
import tech.syren_dev.lib.scylla.enchantments.EnchantmentRegistry;
import tech.syren_dev.lib.scylla.loot_tables.LootTableRegistry;
import tech.syren_dev.lib.scylla.recipes.RecipeRegistry;

/**
 * Main registration class for the Scylla mod.
 * This class holds all the registries and configurations.
 */
public class ModRegister {

    public final String modId;
    public final ModRegistrars registrars;

    public final Map<String, Object> events = new HashMap<>();
    public final BlockRegistry blockRegistry;
    public final ItemRegistry itemRegistry;
    public final CreativeTabRegistry creativeTabRegistry;
    public final MobRegistry mobRegistry;
    public final TreeRegistry treeRegistry;
    public final BlockEntityRegistry<?> blockEntityRegistry;
    public final FurnaceRegistry furnaceRegistry;
    public final StorageRegistry storageRegistry;
    public final ProcessingRegistry processingRegistry;
    public final CraftingRegistry craftingRegistry;
    public final EnchantmentRegistry enchantmentRegistry;
    public final EnchantmentEffectRegistry enchantmentEffectRegistry;
    public final LootTableRegistry lootTableRegistry;
    public final RecipeRegistry recipeRegistry;
    public final Map<String, TomlConfigManager> configs = new HashMap<>();

    /**
     * Constructs a new ModRegister.
     *
     * @param modId      The mod ID.
     * @param registrars The registrars to use.
     */
    public ModRegister(String modId, ModRegistrars registrars) {
        this.modId = modId;
        this.registrars = registrars;

        this.blockRegistry = new BlockRegistry(this, registrars.blockRegistrar);
        this.itemRegistry = new ItemRegistry(this, registrars.itemRegistrar);
        this.creativeTabRegistry = new CreativeTabRegistry(this, registrars.creativeTabRegistrar);
        this.mobRegistry = new MobRegistry(this, registrars.entityRegistrar);
        this.treeRegistry = new TreeRegistry(this);
        this.blockEntityRegistry = new BlockEntityRegistry<>(this);
        this.furnaceRegistry = new FurnaceRegistry(this);
        this.storageRegistry = new StorageRegistry(this);
        this.processingRegistry = new ProcessingRegistry(this);
        this.craftingRegistry = new CraftingRegistry(this);
        this.enchantmentRegistry = new EnchantmentRegistry(this);
        this.enchantmentEffectRegistry = new EnchantmentEffectRegistry(this);
        this.lootTableRegistry = new LootTableRegistry(this);
        this.recipeRegistry = new RecipeRegistry(this);
    }

    /**
     * Loads a configuration file.
     *
     * @param filePath    The path to the configuration file.
     * @param tomlBuilder The builder to use for parsing the TOML file.
     * @throws IOException If an error occurs while reading the file.
     */
    public void loadConfig(String filePath, TomlBuilder tomlBuilder) throws IOException {
        configs.put(filePath, TomlConfigManager.load(filePath, tomlBuilder));
    }

    /**
     * Gets a configuration for a given file path.
     *
     * @param filePath The path to the configuration file.
     * @return The configuration manager for the given file path, or null if not found.
     */
    public TomlBuilder getConfig(String filePath) {
        var config = configs.get(filePath);
        if (config == null) {
            return null;
        }

        return config.getConfig();
    }
}
