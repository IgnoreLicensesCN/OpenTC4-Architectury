package com.linearity.opentc4.mixinattachments;

import net.minecraft.world.level.block.entity.ContainerOpenersCounter;

public interface ChestBlockEntityAccessor {
    ContainerOpenersCounter opentc4$getOpenersCounter();
    void opentc4$setOpenersCounter(ContainerOpenersCounter openersCounter);
}
