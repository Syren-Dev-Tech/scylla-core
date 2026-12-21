package tech.syren_dev.lib.scylla.registry.definitions;

import tech.syren_dev.lib.scylla.blocks.plants.sponges.types.Sponge;
import net.minecraft.world.level.block.WetSpongeBlock;

public class SpongeDefinition {

    public final String name;
    public final BlockDefinition<Sponge> drySponge;
    public final BlockDefinition<WetSpongeBlock> wetSponge;

    public SpongeDefinition(String name, BlockDefinition<Sponge> drySponge, BlockDefinition<WetSpongeBlock> wetSponge) {
        this.name = name;
        this.drySponge = drySponge;
        this.wetSponge = wetSponge;
    }
}
