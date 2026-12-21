package tech.syren_dev.lib.scylla.mobs.creatures;

public record AnimationDefinition(String animation, boolean loop) {

    public static AnimationDefinition loop(String animation) {
        return new AnimationDefinition(animation, true);
    }

    public static AnimationDefinition once(String animation) {
        return new AnimationDefinition(animation, false);
    }
}
