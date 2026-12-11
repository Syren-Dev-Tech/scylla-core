package com.github.syren_dev_tech.scylla.mobs;

import com.github.syren_dev_tech.scylla.files.ResourcePath;
import com.github.syren_dev_tech.scylla.mobs.creatures.AnimationDefinition;
import com.github.syren_dev_tech.scylla.mobs.creatures.CustomCreature;
import com.github.syren_dev_tech.scylla.mobs.creatures.CreatureState;
import java.util.Arrays;
import java.util.function.Function;

public class CreatureAnimationBuilder<T extends CustomCreature> {
    private final CreatureBuilder<T> parent;
    private String animatorName;
    private ResourcePath fallbackTexture;
    private ResourcePath texture;
    private String[] animations;

    public CreatureAnimationBuilder(CreatureBuilder<T> parent) {
        this.parent = parent;
    }

    public CreatureAnimationBuilder<T> withFallback(String animatorName, ResourcePath fallbackTexture) {
        this.animatorName = animatorName;
        this.fallbackTexture = fallbackTexture;
        return this;
    }

    public CreatureAnimationBuilder<T> forAnimations(ResourcePath texture, String... animations) {
        this.texture = texture;
        this.animations = animations;
        return this;
    }

    public CreatureAnimationBuilder<T> withGoal(Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal> goal) {
        parent.getGoals().add(goal);
        return this;
    }

    public CreatureAnimationBuilder<T> withGoal(com.github.syren_dev_tech.scylla.mobs.ai.AIGoalDefinition<T> goalDefinition) {
        parent.ensureGoalAnimator(goalDefinition);
        parent.getGoals().add(entity -> this.createGoalFromDefinition(entity, goalDefinition));
        return this;
    }

    public CreatureAnimationBuilder<T> withGoal(Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal> goal, String animatorName, String movingAnimation, String idleAnimation) {
        return this.withGoal(this.createGoalDefinition(goal, animatorName, movingAnimation, idleAnimation));
    }

    public CreatureAnimationBuilder<T> withGoal(Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal> goal, String animatorName, String... animations) {
        return this.withGoal(this.createGoalDefinition(goal, animatorName, animations));
    }

    public CreatureAnimationBuilder<T> withGoals(java.util.List<Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal>> goals) {
        parent.getGoals().addAll(goals);
        return this;
    }

    public CreatureAnimationBuilder<T> withGoalsFromDefinitions(java.util.List<com.github.syren_dev_tech.scylla.mobs.ai.AIGoalDefinition<T>> goalDefinitions) {
        goalDefinitions.forEach(this::withGoal);
        return this;
    }

    public CreatureAnimationBuilder<T> withGoals(java.util.List<Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal>> goals, String animatorName, String movingAnimation, String idleAnimation) {
        goals.forEach(goal -> this.withGoal(goal, animatorName, movingAnimation, idleAnimation));
        return this;
    }

    public CreatureAnimationBuilder<T> withGoals(java.util.List<Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal>> goals, String animatorName, String... animations) {
        goals.forEach(goal -> this.withGoal(goal, animatorName, animations));
        return this;
    }

    public CreatureAnimationBuilder<T> withAnimatedGoal(Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal> goal, String animatorName, String movingAnimation, String idleAnimation) {
        return this.withGoal(goal, animatorName, movingAnimation, idleAnimation);
    }

    public CreatureAnimationBuilder<T> withAnimatedGoal(Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal> goal, String animatorName, String... animations) {
        return this.withGoal(goal, animatorName, animations);
    }

    public CreatureAnimationBuilder<T> withAnimatedGoals(java.util.List<Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal>> goals, String animatorName, String movingAnimation, String idleAnimation) {
        goals.forEach(goal -> this.withAnimatedGoal(goal, animatorName, movingAnimation, idleAnimation));
        return this;
    }

    public CreatureAnimationBuilder<T> withAnimatedGoals(java.util.List<Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal>> goals, String animatorName, String... animations) {
        goals.forEach(goal -> this.withAnimatedGoal(goal, animatorName, animations));
        return this;
    }

    public Function<CreatureState<T>, ResourcePath> build() {
        return state -> {
            if (animatorName != null && animations != null) {
                for (String anim : animations) {
                    if (state.isCurrentAnimation(animatorName, anim)) {
                        return texture;
                    }
                }
            }
            return fallbackTexture;
        };
    }

    private com.github.syren_dev_tech.scylla.mobs.ai.AIGoal createGoalFromDefinition(T entity, com.github.syren_dev_tech.scylla.mobs.ai.AIGoalDefinition<T> goalDefinition) {
        com.github.syren_dev_tech.scylla.mobs.ai.AIGoal baseGoal = goalDefinition.getGoalFactory().apply(entity);

        if (!goalDefinition.hasAnimatorBinding()) {
            return baseGoal;
        }

        com.github.syren_dev_tech.scylla.mobs.ai.goals.AnimatedGoal<T> animatedGoal = new com.github.syren_dev_tech.scylla.mobs.ai.goals.AnimatedGoal<>(entity, baseGoal);
        animatedGoal.withAnimation(goalDefinition.getAnimatorName(), goalDefinition.getAnimations());
        return animatedGoal;
    }

    private com.github.syren_dev_tech.scylla.mobs.ai.AIGoalDefinition<T> createGoalDefinition(Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal> goal, String animatorName, String movingAnimation, String idleAnimation) {
        return com.github.syren_dev_tech.scylla.mobs.ai.AIGoalDefinition.<T>define(goal).withAnimator(animatorName, movingAnimation, idleAnimation).build();
    }

    private com.github.syren_dev_tech.scylla.mobs.ai.AIGoalDefinition<T> createGoalDefinition(Function<T, com.github.syren_dev_tech.scylla.mobs.ai.AIGoal> goal, String animatorName, String... animations) {
        return com.github.syren_dev_tech.scylla.mobs.ai.AIGoalDefinition.<T>define(goal).withAnimator(animatorName, animations).build();
    }

    public CreatureBuilder<T> end() {
        return parent;
    }
}
