package tech.syren_dev.lib.scylla.registry.definitions;

import tech.syren_dev.lib.scylla.blocks.plants.melons.types.Melon;
import tech.syren_dev.lib.scylla.files.ResourcePath;
import tech.syren_dev.lib.scylla.registry.ModRegister;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;

public class MelonDefinition {
    public final String name;
    public final BlockDefinition<Melon> melon;
    public final ResourceKey<Block> resourceKey;

    public MelonDefinition(ModRegister register, String name, BlockDefinition<Melon> melon) {
        this.name = name;
        this.melon = melon;
        this.resourceKey = ResourceKey.create(Registries.BLOCK, new ResourcePath(register.modId, name).get());
    }
}
