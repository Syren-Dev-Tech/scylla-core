package com.github.syren_dev_tech.scylla.mobs;

import com.github.syren_dev_tech.scylla.files.ResourcePath;
import com.github.syren_dev_tech.scylla.mobs.client.TextureDefinition;
import com.github.syren_dev_tech.scylla.mobs.creatures.CustomCreature;
import com.github.syren_dev_tech.scylla.utils.StringUtils;

public class CreatureTextureBuilder<T extends CustomCreature> {
    private final CreatureBuilder<T> parent;

    public CreatureTextureBuilder(CreatureBuilder<T> parent) {
        this.parent = parent;
    }

    public CreatureTextureBuilder<T> withTexture(String textureName, String... animations) {
        if (!StringUtils.isValid(textureName)) {
            return this;
        }

        String modId = parent.getMobRegistry().getModId();

        if (animations == null || animations.length == 0) {
            parent.getDefaultTexture().setTexture(new TextureDefinition(modId, textureName).getTexture());
            return this;
        }

        TextureDefinition textureDefinition = new TextureDefinition(modId, textureName);
        for (String animation : animations) {
            if (StringUtils.isValid(animation)) {
                parent.getTextures().computeIfAbsent(animation, anim -> textureDefinition).setTexture(textureDefinition.getTexture());
            }
        }

        return this;
    }

    public CreatureTextureBuilder<T> withMask(ResourcePath maskName, String... animations) {
        if (maskName == null) {
            return this;
        }

        if (animations == null || animations.length == 0) {
            parent.getDefaultTexture().setMask(maskName);
            return this;
        }

        for (String animation : animations) {
            if (StringUtils.isValid(animation)) {
                parent.getTextures().computeIfAbsent(animation, anim -> new TextureDefinition(parent.getDefaultTexture().getTexture(), maskName)).setMask(maskName);
            }
        }

        return this;
    }

    public CreatureBuilder<T> end() {
        return parent;
    }
}
