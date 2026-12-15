package com.linearity.opentc4.client;

import com.linearity.annotations.InterfaceShouldAttachTo;
import com.linearity.annotations.UtilityLikeAbstraction;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.phys.Vec3;
import thaumcraft.common.ClientFXUtils;

import static thaumcraft.api.ThaumcraftApiHelper.rayTraceIgnoringSource;

@UtilityLikeAbstraction
@InterfaceShouldAttachTo(Block.class)
public interface IWardedBlockParticle extends ICrackOverrideBlock{
    @Override
    default void opentc4$crackOverride(ClientLevel level, BlockPos blockPos, Direction direction) {
        var player = Minecraft.getInstance().player;
        var lookVec = player.getLookAngle();

        var blockHitResult = rayTraceIgnoringSource
                (level,
                        player.getEyePosition(),
                        player.getEyePosition().add(lookVec.normalize().multiply(new Vec3(10,10,10))),
                        true,
                        player
                );
        if (blockHitResult == null) {return;}
        var hitVec = blockHitResult.getLocation();


        float f = (float) (hitVec.x - blockPos.getX());
        float f1 = (float) (hitVec.y - blockPos.getY());
        float f2 = (float) (hitVec.z - blockPos.getZ());
        ClientFXUtils.blockWard(level, blockPos.getX(), blockPos.getY(), blockPos.getZ(), direction, f, f1, f2);
    }

    default void opentc4$wardedBlockSpawnDestroyParticles(Level level, Player player, BlockPos blockPos) {
        if (!(level instanceof ClientLevel clientLevel)) return;
        var lookVec = player.getLookAngle();

        var blockHitResult = rayTraceIgnoringSource
                (level,
                        player.getEyePosition(),
                        player.getEyePosition().add(lookVec.normalize().multiply(new Vec3(10,10,10))),
                        true,
                        player
                );
        if (blockHitResult == null) {return;}
        var hitVec = blockHitResult.getLocation();


        float f = (float) (hitVec.x - blockPos.getX());
        float f1 = (float) (hitVec.y - blockPos.getY());
        float f2 = (float) (hitVec.z - blockPos.getZ());
        ClientFXUtils.blockWard(clientLevel, blockPos.getX(), blockPos.getY(), blockPos.getZ(), blockHitResult.getDirection(), f, f1, f2);
    }
}
