package com.linearity.opentc4.mixin.accessors;

import com.linearity.opentc4.mixinattachments.DropExperienceBlockXpOwner;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.block.DropExperienceBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(DropExperienceBlock.class)
public interface DropExperienceBlockAccessor extends DropExperienceBlockXpOwner {
    @Accessor("xpRange")
    IntProvider getXpRange();
}
