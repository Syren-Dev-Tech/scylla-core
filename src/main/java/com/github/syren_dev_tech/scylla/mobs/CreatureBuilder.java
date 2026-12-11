package com.github.syren_dev_tech.scylla.mobs;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import com.github.syren_dev_tech.scylla.files.ResourcePath;
import com.github.syren_dev_tech.scylla.mobs.ai.AIGoal;
import com.github.syren_dev_tech.scylla.mobs.ai.AIGoalDefinition;
import com.github.syren_dev_tech.scylla.mobs.ai.goals.AnimatedGoal;
import com.github.syren_dev_tech.scylla.mobs.client.TextureDefinition;
import com.github.syren_dev_tech.scylla.mobs.creatures.AnimationDefinition;
import com.github.syren_dev_tech.scylla.mobs.creatures.CustomCreature;
import com.github.syren_dev_tech.scylla.mobs.creatures.CreatureState;
import com.github.syren_dev_tech.scylla.mobs.creatures.CreatureConfiguration;
import com.github.syren_dev_tech.scylla.registry.ModRegister;
import com.github.syren_dev_tech.scylla.registry.MobRegistry;
import com.github.syren_dev_tech.scylla.utils.StringUtils;
import com.github.syren_dev_tech.scylla.nbt.NbtDataType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class CreatureBuilder<T extends CustomCreature> {

    private final CreatureFactory<T> factory;
    private final MobRegistry mobRegistry;
    private final String name;
    private final TextureDefinition defaultTexture;

    private final List<Function<T, AIGoal>> goals = new ArrayList<>();
    private final List<MaskLayer<T>> maskLayers = new ArrayList<>();
    private final List<NbtMaskTintLayer> nbtMaskTintLayers = new ArrayList<>();
    private final Map<String, AnimationHandler<T>> animators = new HashMap<>();
    private final Map<String, TextureDefinition> textures = new HashMap<>();
    private final Map<String, NbtDataType> nbtSchema = new LinkedHashMap<>();
    private final Set<String> syncedNbtFields = new LinkedHashSet<>();

    private boolean rideable = false;
    private float shadowSize = 0.5f;

    private final CreatureTextureBuilder<T> textureBuilder;
    private final CreatureAnimationBuilder<T> animationBuilder;
    private final CreatureAIGoalBuilder<T> aiGoalBuilder;
    private final CreatureNbtBuilder<T> nbtBuilder;

    public CreatureBuilder(String name, MobRegistry mobRegistry, CreatureFactory<T> factory) {
        if (!StringUtils.isValid(name)) {
            throw new IllegalArgumentException("Name must be valid");
        }
        this.name = name;
        this.mobRegistry = mobRegistry;
        this.factory = factory;
        this.defaultTexture = new TextureDefinition(mobRegistry.getModId(), name);
        this.textureBuilder = new CreatureTextureBuilder<>(this);
        this.animationBuilder = new CreatureAnimationBuilder<>(this);
        this.aiGoalBuilder = new CreatureAIGoalBuilder<>(this);
        this.nbtBuilder = new CreatureNbtBuilder<>(this);
    }

    public MobRegistry getMobRegistry() {
        return mobRegistry;
    }

    public String getName() {
        return name;
    }

    public CreatureTextureBuilder<T> texture() {
        return textureBuilder;
    }

    public CreatureAnimationBuilder<T> animation() {
        return animationBuilder;
    }

    public CreatureAnimationBuilder<T> animationResources(String animatorName, ResourcePath fallbackTexture) {
        return animation().withFallback(animatorName, fallbackTexture);
    }

    public CreatureAIGoalBuilder<T> ai() {
        return aiGoalBuilder;
    }

    public CreatureNbtBuilder<T> nbt() {
        return nbtBuilder;
    }

    public CreatureBuilder<T> withShadowSize(float shadowSize) {
        this.shadowSize = shadowSize;
        return this;
    }

    public CreatureBuilder<T> allowRiding() {
        this.rideable = true;
        return this;
    }

    public AttributeSupplier.Builder createAttributes() {
        return Mob.createMobAttributes().add(Attributes.MAX_HEALTH, 20.0).add(Attributes.MOVEMENT_SPEED, 0.25);
    }

    public CreatureFactory<T> getFactory() {
        return this.factory;
    }

    public TextureDefinition getDefaultTexture() {
        return defaultTexture;
    }

    public List<Function<T, AIGoal>> getGoals() {
        return goals;
    }

    public Map<String, TextureDefinition> getTextures() {
        return textures;
    }

    public Map<String, NbtDataType> getNbtSchema() {
        return nbtSchema;
    }

    public void ensureGoalAnimator(AIGoalDefinition<T> goalDefinition) {
        if (!goalDefinition.hasAnimatorBinding()) {
            return;
        }

        this.animators.computeIfAbsent(goalDefinition.getAnimatorName(), animator -> AnimationHandler.fromStateHandler(state -> null));
    }

    public void ensureTintFieldConfigured(String fieldPath, NbtDataType expectedType) {
        NbtDataType existingType = this.getNbtFieldType(fieldPath);
        if (existingType == null) {
            this.withNbtField(fieldPath, expectedType, true);
            return;
        }

        if (existingType != expectedType) {
            throw new IllegalArgumentException("NBT field '" + fieldPath + "' is configured as " + expectedType + " but tint layer requires " + expectedType);
        }

        this.withSyncedNbtField(fieldPath);
    }

    public NbtDataType getNbtFieldType(String key) {
        if (!StringUtils.isValid(key)) {
            return null;
        }

        return this.nbtSchema.get(key);
    }

    public CreatureConfiguration<T> buildConfiguration() {
        return new CreatureConfiguration<>(
            name,
            List.copyOf(goals),
            List.copyOf(maskLayers),
            List.copyOf(nbtMaskTintLayers),
            Map.copyOf(animators),
            Map.copyOf(textures),
            Map.copyOf(nbtSchema),
            Set.copyOf(syncedNbtFields),
            rideable,
            shadowSize
        );
    }

    public CreatureRegistrar<T> register() {
        var registry = this.mobRegistry.register(this);
        var config = buildConfiguration();

        var registrar = new CreatureRegistrar<T>(config, registry, this::createAttributes);
        this.mobRegistry.entities.put(this.name, registrar);

        return registrar;
    }

    public CreatureBuilder<T> addAnimator(String name, AnimationHandler<T> handler) {
        this.animators.put(name, handler);
        return this;
    }

    public static int rgba(int red, int green, int blue, int alpha) {
        return ((red & 0xFF) << 24) | ((green & 0xFF) << 16) | ((blue & 0xFF) << 8) | (alpha & 0xFF);
    }

    public static AnimationResource animationResource(String animationName, ResourcePath resource) {
        return new AnimationResource(animationName, resource);
    }

    // Internal helpers for builders
    void withNbtField(String key, NbtDataType type, boolean sync) {
        this.nbtSchema.put(key, type);
        if (sync) {
            this.withSyncedNbtField(key);
        }
    }

    void withSyncedNbtField(String key) {
        if (!StringUtils.isValid(key)) {
            return;
        }

        if (!this.nbtSchema.containsKey(key)) {
            throw new IllegalArgumentException("Cannot sync undefined NBT schema field: " + key);
        }

        this.syncedNbtFields.add(key);
    }

    public List<NbtMaskTintLayer> getNbtMaskTintLayers() {
        return nbtMaskTintLayers;
    }
}
