package com.github.syren_dev_tech.scylla.mobs;

import com.github.syren_dev_tech.scylla.mobs.ai.AIGoal;
import com.github.syren_dev_tech.scylla.mobs.ai.AIGoalDefinition;
import com.github.syren_dev_tech.scylla.mobs.ai.goals.AnimatedGoal;
import com.github.syren_dev_tech.scylla.mobs.creatures.CustomCreature;
import java.util.List;
import java.util.function.Function;

public class CreatureAIGoalBuilder<T extends CustomCreature> {
    private final CreatureBuilder<T> parent;

    public CreatureAIGoalBuilder(CreatureBuilder<T> parent) {
        this.parent = parent;
    }

    public CreatureAIGoalBuilder<T> withGoal(Function<T, AIGoal> goal) {
        parent.getGoals().add(goal);
        return this;
    }

    public CreatureAIGoalBuilder<T> withGoal(AIGoalDefinition<T> goalDefinition) {
        parent.ensureGoalAnimator(goalDefinition);
        parent.getGoals().add(entity -> this.createGoalFromDefinition(entity, goalDefinition));
        return this;
    }

    public CreatureAIGoalBuilder<T> withGoal(Function<T, AIGoal> goal, String animatorName, String movingAnimation, String idleAnimation) {
        return this.withGoal(this.createGoalDefinition(goal, animatorName, movingAnimation, idleAnimation));
    }

    public CreatureAIGoalBuilder<T> withGoal(Function<T, AIGoal> goal, String animatorName, String... animations) {
        return this.withGoal(this.createGoalDefinition(goal, animatorName, animations));
    }

    public CreatureAIGoalBuilder<T> withGoals(List<Function<T, AIGoal>> goals) {
        parent.getGoals().addAll(goals);
        return this;
    }

    public CreatureAIGoalBuilder<T> withGoalsFromDefinitions(List<AIGoalDefinition<T>> goalDefinitions) {
        goalDefinitions.forEach(this::withGoal);
        return this;
    }

    public CreatureAIGoalBuilder<T> withGoals(List<Function<T, AIGoal>> goals, String animatorName, String movingAnimation, String idleAnimation) {
        goals.forEach(goal -> this.withGoal(goal, animatorName, movingAnimation, idleAnimation));
        return this;
    }

    public CreatureAIGoalBuilder<T> withGoals(List<Function<T, AIGoal>> goals, String animatorName, String... animations) {
        goals.forEach(goal -> this.withGoal(goal, animatorName, animations));
        return this;
    }

    public CreatureAIGoalBuilder<T> withAnimatedGoal(Function<T, AIGoal> goal, String animatorName, String movingAnimation, String idleAnimation) {
        return this.withGoal(goal, animatorName, movingAnimation, idleAnimation);
    }

    public CreatureAIGoalBuilder<T> withAnimatedGoal(Function<T, AIGoal> goal, String animatorName, String... animations) {
        return this.withGoal(goal, animatorName, animations);
    }

    public CreatureAIGoalBuilder<T> withAnimatedGoals(List<Function<T, AIGoal>> goals, String animatorName, String movingAnimation, String idleAnimation) {
        goals.forEach(goal -> this.withAnimatedGoal(goal, animatorName, movingAnimation, idleAnimation));
        return this;
    }

    public CreatureAIGoalBuilder<T> withAnimatedGoals(List<Function<T, AIGoal>> goals, String animatorName, String... animations) {
        goals.forEach(goal -> this.withAnimatedGoal(goal, animatorName, animations));
        return this;
    }

    private AIGoal createGoalFromDefinition(T entity, AIGoalDefinition<T> goalDefinition) {
        AIGoal baseGoal = goalDefinition.getGoalFactory().apply(entity);

        if (!goalDefinition.hasAnimatorBinding()) {
            return baseGoal;
        }

        AnimatedGoal<T> animatedGoal = new AnimatedGoal<>(entity, baseGoal);
        animatedGoal.withAnimation(goalDefinition.getAnimatorName(), goalDefinition.getAnimations());
        return animatedGoal;
    }

    private AIGoalDefinition<T> createGoalDefinition(Function<T, AIGoal> goal, String animatorName, String movingAnimation, String idleAnimation) {
        return AIGoalDefinition.<T>define(goal).withAnimator(animatorName, movingAnimation, idleAnimation).build();
    }

    private AIGoalDefinition<T> createGoalDefinition(Function<T, AIGoal> goal, String animatorName, String... animations) {
        return AIGoalDefinition.<T>define(goal).withAnimator(animatorName, animations).build();
    }

    public CreatureBuilder<T> end() {
        return parent;
    }
}
