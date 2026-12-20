package com.linearity.opentc4.mixin.block.blockentity;

import com.linearity.opentc4.mixinattachments.ChestBlockEntityAccessor;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(ChestBlockEntity.class)
public class ChestBlockEntityMixin implements ChestBlockEntityAccessor {
    @Shadow
    @Final
    @Mutable
    public ContainerOpenersCounter openersCounter;

    @Override
    public ContainerOpenersCounter opentc4$getOpenersCounter() {
        return openersCounter;
    }

    @Override
    public void opentc4$setOpenersCounter(ContainerOpenersCounter openersCounter) {
        this.openersCounter = openersCounter;
    }
}
