package tech.syren_dev.lib.scylla.mobs;

import tech.syren_dev.lib.scylla.mobs.creatures.CustomCreature;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.Level;

/**
 * Factory interface for creating custom creature instances.
 *
 * @param <T> The type of custom creature to create
 */
@FunctionalInterface
public interface CreatureFactory<T extends CustomCreature> {
    /**
     * Creates a new instance of a custom creature.
     *
     * @param type The entity type of the creature
     * @param world The level/world where the creature will exist
     * @param builder The creature builder containing configuration
     * @return A new creature instance
     */
    T create(EntityType<? extends CustomCreature> type, Level world, CreatureBuilder<T> builder);
}
