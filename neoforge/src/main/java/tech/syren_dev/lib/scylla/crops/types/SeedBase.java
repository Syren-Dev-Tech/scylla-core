package tech.syren_dev.lib.scylla.crops.types;

import net.minecraft.world.level.block.Block;
import tech.syren_dev.lib.scylla.registry.definitions.BlockDefinition;
import net.minecraft.world.item.ItemNameBlockItem;

public class SeedBase extends ItemNameBlockItem {
    public SeedBase(BlockDefinition<? extends Block> cropBlock, Properties properties) {
        super(cropBlock.registry().get(), properties);
    }
}
