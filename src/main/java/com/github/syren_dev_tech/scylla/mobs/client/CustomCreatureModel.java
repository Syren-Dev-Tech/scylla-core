package com.github.syren_dev_tech.scylla.mobs.client;

import com.github.syren_dev_tech.hydra.model.HydraModel;
import com.github.syren_dev_tech.scylla.files.ResourcePath;
import com.github.syren_dev_tech.scylla.mobs.creatures.CreatureConfiguration;
import com.github.syren_dev_tech.scylla.mobs.creatures.CreatureState;
import com.github.syren_dev_tech.scylla.mobs.creatures.CustomCreature;
import net.minecraft.resources.ResourceLocation;

public class CustomCreatureModel<T extends CustomCreature> extends HydraModel<T> {

    private final CreatureConfiguration<T> configuration;

    private ResourcePath model;
    private ResourcePath animations;

    public CustomCreatureModel(CreatureConfiguration<T> configuration) {
        super();
        this.configuration = configuration;

        defineResources();
    }

    private void defineResources() {
        // Need to get modId from configuration - for now use a default
        String modId = "scylla";
        this.model = new ResourcePath(modId, "hydra/" + this.configuration.name() + ".hydra.json");
        this.animations = new ResourcePath(modId, "animations/" + this.configuration.name() + ".animation.json");
    }

    @Override
    public ResourceLocation getModelResource(T animatable) {
        return this.model.get();
    }

    @Override
    public ResourceLocation getTextureResource(T animatable) {
        // Use default texture
        return configuration.textures().values().stream().findFirst().orElse(null).getTexture().get();
    }

    @SuppressWarnings("unchecked")
    private CreatureState<T> getTypedState(T animatable) {
        return (CreatureState<T>) animatable.getState();
    }

    @Override
    public ResourceLocation getAnimationResource(T animatable) {
        return this.animations.get();
    }
}
