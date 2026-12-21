package tech.syren_dev.lib.scylla.blocks.functional;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.core.HolderLookup;

/**
 * Serializer for BlockEntity NBT data.
 * 
 * @param <BE> The BlockEntity type
 */
public interface NBTSerializer<BE extends BlockEntity> {
    /**
     * Saves the block entity's state to NBT.
     * 
     * @param tag The NBT tag to write to.
     * @param blockEntity The block entity.
     * @param registries The registry provider.
     */
    void save(CompoundTag tag, BE blockEntity, HolderLookup.Provider registries);

    /**
     * Loads the block entity's state from NBT.
     * 
     * @param tag The NBT tag to read from.
     * @param blockEntity The block entity.
     * @param registries The registry provider.
     */
    void load(CompoundTag tag, BE blockEntity, HolderLookup.Provider registries);
}
