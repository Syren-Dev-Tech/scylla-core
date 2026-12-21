package tech.syren_dev.lib.scylla.blocks.decoration.crystals;

import tech.syren_dev.lib.scylla.registry.ModRegister;
import tech.syren_dev.lib.scylla.registry.definitions.CrystalDefinition;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;

public class CrystalSet {

    public static final CrystalDefinition create(ModRegister register, String name) {
        return new CrystalDefinition(register, name);
    }

    public static final CrystalDefinition create(ModRegister register, String name, ResourceKey<CreativeModeTab> creativeTab) {
        return new CrystalDefinition(register, name, creativeTab);
    }

    private CrystalSet() {
        // Prevent instantiation
    }
}
