package com.linearity.opentc4.mixin.client.effectinjection.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.fx.migrated.particles.FXSpark;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.blocks.technique.StaticFieldBlock;

@Environment(EnvType.CLIENT)
@Mixin(StaticFieldBlock.class)
public class StaticFieldBlockMixin extends Block {
    public StaticFieldBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource random) {
        if (!level.isClientSide) {return;}
        if (!(level instanceof ClientLevel clientLevel)) {return;}
        var x = blockPos.getX();
        var y = blockPos.getY();
        var z = blockPos.getZ();
        float h = random.nextFloat() * 0.33F;
        FXSpark ef = new FXSpark(clientLevel,
                (float)x + clientLevel.random.nextFloat(),
                (float)y + 0.1515F + h / 2.0F,
                (float)z + clientLevel.random.nextFloat(), 0.33F + h);
        ef.setRGBColorF(0.65F + clientLevel.random.nextFloat() * 0.1F, 1.0F, 1.0F);
        ef.setAlphaF(0.8F);
        Minecraft.getInstance().particleEngine.add(ef);

        if (random.nextInt(50) == 0) {
            clientLevel.playLocalSound(
                    blockPos,
                    ThaumcraftSounds.JACOBS,
                    SoundSource.BLOCKS,
                    0.5F,
                    1.0F + (random.nextFloat() - random.nextFloat()) * 0.2F,
                    false
            );
        }
    }
}

