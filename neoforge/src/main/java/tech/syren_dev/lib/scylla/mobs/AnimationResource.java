package tech.syren_dev.lib.scylla.mobs;

import tech.syren_dev.lib.scylla.files.ResourcePath;

/**
 * Represents an animation resource with its name and resource location.
 *
 * @param animationName The name identifier of the animation
 * @param resource The resource path to the animation file
 */
public record AnimationResource(String animationName, ResourcePath resource) {
}
