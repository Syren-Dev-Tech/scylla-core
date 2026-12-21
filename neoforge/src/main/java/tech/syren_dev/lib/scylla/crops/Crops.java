package tech.syren_dev.lib.scylla.crops;

import tech.syren_dev.lib.scylla.crops.types.Crop;
import tech.syren_dev.lib.scylla.crops.types.CropProperties;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.BlockDefinition;
import tech.syren_dev.lib.scylla.registry.definitions.ItemDefinition;
import net.minecraft.world.item.Item;

public class Crops {

    private Crops() {}

    public static BlockDefinition<Crop<?>> create(ModRegister register, String name, CropProperties properties, ItemDefinition<? extends Item> seed) {
        return register.blockRegistry.registerBlock(name, BlockDefinition.of(() -> new Crop<>(properties, seed)));
    }
}
