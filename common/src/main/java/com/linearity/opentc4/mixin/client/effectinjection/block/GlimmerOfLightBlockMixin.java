package com.linearity.opentc4.mixin.client.effectinjection.block;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.blocks.technique.GlimmerOfLightBlock;

@Environment(EnvType.CLIENT)
@Mixin(GlimmerOfLightBlock.class)
public class GlimmerOfLightBlockMixin extends Block {
    public GlimmerOfLightBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        if (level instanceof ClientLevel clientLevel &&  randomSource.nextInt(500) == 0){
            var fromPos = blockPos.offset(
                    randomSource.nextInt(5) - 2,
                    randomSource.nextInt(5) - 2,
                    randomSource.nextInt(5) - 2
            );
            var toPos = fromPos.offset(
                    randomSource.nextInt(5) - 2,
                    randomSource.nextInt(5) - 2,
                    randomSource.nextInt(5) - 2
            );
            ClientFXUtils.wispFX3(clientLevel,
                    fromPos,
                    toPos,
                    0.1F + randomSource.nextFloat() * 0.1F,
                    7,
                    false,
                    randomSource.nextBoolean() ? -0.033F : 0.033F
            );
        }
    }
}
