package com.github.syren_dev_tech.scylla.mobs.client;

import com.github.syren_dev_tech.hydra.cache.object.BakedHydraModel;
import com.github.syren_dev_tech.hydra.renderer.HydraEntityRenderer;
import com.github.syren_dev_tech.hydra.renderer.HydraRenderer;
import com.github.syren_dev_tech.hydra.renderer.layer.HydraRenderLayer;
import com.github.syren_dev_tech.scylla.mobs.NbtMaskTintLayer;
import com.github.syren_dev_tech.scylla.mobs.creatures.CreatureConfiguration;
import com.github.syren_dev_tech.scylla.mobs.creatures.CreatureState;
import com.github.syren_dev_tech.scylla.mobs.creatures.CustomCreature;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class CustomCreatureRenderer<T extends CustomCreature> extends HydraEntityRenderer<T> {

    private final CreatureConfiguration<T> configuration;

    public CustomCreatureRenderer(CreatureConfiguration<T> configuration, EntityRendererProvider.Context context) {
        super(context, new CustomCreatureModel<>(configuration));
        this.shadowRadius = configuration.shadowSize(); // Set shadow size
        this.configuration = configuration;

        this.addRenderLayer(new MyColorLayer(this));
    }

    @Override
    public ResourceLocation getTextureLocation(T pEntity) {
        CreatureState<T> state = getTypedState(pEntity);
        // Use default texture for now
        return configuration.textures().getOrDefault("default", configuration.textures().values().stream().findFirst().orElse(null)).getTexture().get();
    }

    @SuppressWarnings("unchecked")
    private CreatureState<T> getTypedState(T animatable) {
        return (CreatureState<T>) animatable.getState();
    }

    public class MyColorLayer extends HydraRenderLayer<T> {

        public MyColorLayer(HydraRenderer<T> entityRendererIn) {
            super(entityRendererIn);
        }

        @Override
        public void render(PoseStack poseStack, T animatable, BakedHydraModel model, RenderType renderType, MultiBufferSource bufferSource, VertexConsumer buffer, float partialTick, int packedLight, int packedOverlay) {
            CreatureState<T> state = getTypedState(animatable);

            for (var maskLayer : configuration.maskLayers()) {
                var mask = maskLayer.getMask().apply(state);
                ResourceLocation maskResource = mask == null ? null : mask.get();

                if (maskResource != null) {
                    var layerRenderType = RenderType.entityCutoutNoCull(maskResource);
                    var layerBuffer = bufferSource.getBuffer(layerRenderType);
                    int rgba = rgbaToArgb(maskLayer.getColor().apply(state));

                    getRenderer().reRender(model, poseStack, bufferSource, animatable, layerRenderType, layerBuffer, partialTick, packedLight, packedOverlay, rgba);
                }
            }

            for (var tintLayer : configuration.nbtMaskTintLayers()) {
                ResourceLocation maskResource = tintLayer.getMask().get();
                if (maskResource == null) {
                    continue;
                }

                int rgba = this.resolveTintColor(animatable, tintLayer);
                var layerRenderType = RenderType.entityCutoutNoCull(maskResource);
                var layerBuffer = bufferSource.getBuffer(layerRenderType);

                getRenderer().reRender(model, poseStack, bufferSource, animatable, layerRenderType, layerBuffer, partialTick, packedLight, packedOverlay, rgbaToArgb(rgba));
            }
        }

        private int rgbaToArgb(int rgba) {
            int red = (rgba >> 24) & 0xFF;
            int green = (rgba >> 16) & 0xFF;
            int blue = (rgba >> 8) & 0xFF;
            int alpha = rgba & 0xFF;

            return (alpha << 24) | (red << 16) | (green << 8) | blue;
        }

        private int resolveTintColor(T animatable, NbtMaskTintLayer tintLayer) {
            return switch (tintLayer.getMode()) {
                case RANGE -> CustomNbtTintUtil.tintFromRange(animatable.getCustomNbtInt(tintLayer.getFieldPath(), tintLayer.getMinValue()), tintLayer.getMinValue(), tintLayer.getMaxValue(), tintLayer.getMinColor(), tintLayer.getMaxColor());
                case BOOLEAN -> CustomNbtTintUtil.tintFromBoolean(animatable.getCustomNbtBoolean(tintLayer.getFieldPath(), false), tintLayer.getMinColor(), tintLayer.getMaxColor());
            };
        }
    }
}
