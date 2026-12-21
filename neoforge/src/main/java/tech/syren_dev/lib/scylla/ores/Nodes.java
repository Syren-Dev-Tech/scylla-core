package tech.syren_dev.lib.scylla.ores;

import tech.syren_dev.lib.scylla.ores.types.NodeBase;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Nodes {

    private Nodes() {}

    public static final NodeBase create(Block parent, NodeBase.Tier tier, Integer damage) {
        return new NodeBase(Properties.ofFullCopy(parent), tier, damage, parent.asItem());
    }
}
