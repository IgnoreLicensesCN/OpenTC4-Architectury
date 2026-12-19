package com.linearity.opentc4.mixin.client.effectinjection.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.fx.migrated.particles.FXSparkle;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.crafted.NitorBlock;

@Environment(EnvType.CLIENT)
@Mixin(NitorBlock.class)
public class NitorBlockMixin extends Block {
    public NitorBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState state, Level world, BlockPos pos, RandomSource rand) {
        if (!(world instanceof ClientLevel clientLevel)) return;
        FXSparkle ef2 = new FXSparkle(
                clientLevel, pos.getX() + .5, pos.getY() + .5, pos.getZ() + .5,
                (float) pos.getX() + 0.5F + (rand.nextFloat() - rand.nextFloat()) / 3.0F,
                (float) pos.getY() + 0.5F + (rand.nextFloat() - rand.nextFloat()) / 3.0F,
                (float) pos.getZ() + 0.5F + (rand.nextFloat() - rand.nextFloat()) / 3.0F, 1.0F, 6, 3
        );
        ef2.setGravity(0.05F);
        ef2.setNoClip(true);
        Minecraft.getInstance().particleEngine.add(ef2);
        if (rand.nextInt(9 - ClientFXUtils.particleCount(2)) < 2) {
            ClientFXUtils.wispFX3(
                    clientLevel,
                    (float) pos.getX() + 0.5F,
                    (float) pos.getY() + 0.5F,
                    (float) pos.getZ() + 0.5F,
                    (float) pos.getX() + 0.3F + rand.nextFloat() * 0.4F,
                    (float) pos.getY() + 0.5F,
                    (float) pos.getZ() + 0.3F + rand.nextFloat() * 0.4F,
                    0.5F, 4, true, -0.025F
            );
        }

        if (rand.nextInt(Math.clamp(15 - ClientFXUtils.particleCount(4),1,Integer.MAX_VALUE)) < 2) {
            ClientFXUtils.wispFX3(
                    clientLevel,
                    (float) pos.getX() + 0.5F,
                    (float) pos.getY() + 0.5F,
                    (float) pos.getZ() + 0.5F,
                    (float) pos.getX() + 0.4F + rand.nextFloat() * 0.2F,
                    (float) pos.getY() + 0.5F,
                    (float) pos.getZ() + 0.4F + rand.nextFloat() * 0.2F,
                    0.25F, 1, true, -0.02F
            );
        }
    }
}

