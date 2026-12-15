package com.linearity.opentc4.client;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public interface ICrackOverrideBlock {
    void opentc4$crackOverride(ClientLevel clientLevel, BlockPos pos, Direction direction);
}
