package com.linearity.opentc4.mixin.accessors;

import net.minecraft.world.entity.ai.goal.Goal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(Goal.class)
public interface GoalAccessor {
    @Invoker("adjustedTickDelay")
    int opentc4$adjustedTickDelay(int i);
}
