package com.github.syren_dev_tech.scylla.files;

import net.minecraft.resources.ResourceLocation;

/**
 * Represents a path to a resource within a specific namespace.
 */
public class ResourcePath {

    private final ResourceLocation resourceLocation;

    /**
     * Constructs a new ResourcePath.
     *
     * @param namespace The namespace of the resource.
     * @param path      The path to the resource.
     */
    public ResourcePath(String namespace, String path) {
        this.resourceLocation = ResourceLocation.fromNamespaceAndPath(namespace, path);
    }

    /**
     * Gets the underlying ResourceLocation.
     *
     * @return The ResourceLocation.
     */
    public ResourceLocation get() {
        return this.resourceLocation;
    }
}
