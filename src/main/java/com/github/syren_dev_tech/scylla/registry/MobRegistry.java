package com.github.syren_dev_tech.scylla.registry;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;
import com.github.syren_dev_tech.scylla.ScyllaCommon;
import com.github.syren_dev_tech.scylla.mobs.CreatureBuilder;
import com.github.syren_dev_tech.scylla.mobs.CreatureRegistrar;
import com.github.syren_dev_tech.scylla.mobs.creatures.CustomCreature;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class MobRegistry {

    private final ModRegister registry;
    private final IMobRegistrar<EntityType<? extends LivingEntity>> registrar;

    public final Map<String, CreatureRegistrar<?>> entities = new HashMap<>();

    public AttributeSupplier.Builder createAttributes() {
        ScyllaCommon.LOGGER.info("Creating entity attributes");

        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    public <T extends CustomCreature> CreatureBuilder<T> create(String name, com.github.syren_dev_tech.scylla.mobs.CreatureFactory<T> factory) {
        return new com.github.syren_dev_tech.scylla.mobs.CreatureBuilder<>(name, this, factory);
    }

    public final <T extends CustomCreature> Supplier<EntityType<T>> register(CreatureBuilder<T> builder) {
        if (ScyllaCommon.LOGGER.isInfoEnabled())
            ScyllaCommon.LOGGER.info("Registering entity: {}", builder.getName());

        // Convert CreatureFactory to EntityFactory
        var creatureFactory = builder.getFactory();
        var entityFactory = (EntityType.EntityFactory<T>) (entityType, level) -> creatureFactory.create(entityType, level, builder);

        return this.registrar.register(registry.modId, builder.getName(), () -> EntityType.Builder.of(entityFactory, MobCategory.CREATURE).sized(0.6F, 1.8F).build(builder.getName()));
    }

    public void registerEntityAttributes(Object event) {
        registrar.setAttributeCreationEvent(event);

        if (ScyllaCommon.LOGGER.isInfoEnabled())
            ScyllaCommon.LOGGER.info("Registering entity attributes");

        entities.forEach((name, creatureRegistrar) -> {
            ScyllaCommon.LOGGER.info("Registering attributes for: {}", name);

            creatureRegistrar.registerAttributes(registrar);
        });
    }

    public <X> void finish(X bus) {
        this.registrar.finish(bus);
    }

    public MobRegistry(ModRegister registry, IMobRegistrar<EntityType<? extends LivingEntity>> registrar) {
        this.registry = registry;
        this.registrar = registrar;
    }

    public String getModId() {
        return this.registry.modId;
    }
}
