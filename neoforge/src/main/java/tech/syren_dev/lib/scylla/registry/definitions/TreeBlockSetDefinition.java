package tech.syren_dev.lib.scylla.registry.definitions;

import tech.syren_dev.lib.scylla.blocks.plants.Saplings;
import tech.syren_dev.lib.scylla.blocks.plants.leaves.types.CustomLeaves;
import tech.syren_dev.lib.scylla.crops.TreeFeatureBuilder;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class TreeBlockSetDefinition {

    public final String name;
    public final WoodDefinition wood;
    public final BlockDefinition<CustomLeaves> leaves;
    public final BlockDefinition<SaplingBlock> sapling;
    public final TreeFeatureBuilder treeFeatureBuilder;

    public TreeBlockSetDefinition(String name, WoodDefinition wood, BlockDefinition<CustomLeaves> leaves, BlockDefinition<SaplingBlock> sapling, TreeFeatureBuilder treeFeatureBuilder) {
        this.name = name;
        this.wood = wood;
        this.leaves = leaves;
        this.sapling = sapling;
        this.treeFeatureBuilder = treeFeatureBuilder;
    }
}
