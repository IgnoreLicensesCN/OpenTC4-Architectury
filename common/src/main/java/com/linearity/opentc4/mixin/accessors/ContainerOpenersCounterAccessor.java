package com.linearity.opentc4.mixin.accessors;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(ContainerOpenersCounter.class)
public interface ContainerOpenersCounterAccessor {
    @Invoker("onOpen")
    void opentc4$onOpen(Level level, BlockPos blockPos, BlockState blockState);
    @Invoker("onClose")
    void opentc4$onClose(Level level, BlockPos blockPos, BlockState blockState);
    @Invoker("openerCountChanged")
    void opentc4$openerCountChanged(Level level, BlockPos blockPos, BlockState blockState, int i, int j);
    @Invoker("isOwnContainer")
    boolean opentc4$isOwnContainer(Player player);
}
