package com.linearity.opentc4.mixin.client.effectinjection.fluid;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.fx.migrated.particles.FXBubble;
import thaumcraft.common.blocks.liquid.PureFluid;

@Environment(EnvType.CLIENT)
@Mixin(PureFluid.class)
public abstract class PureFluidMixin extends FlowingFluid {

    @Override
    protected void animateTick(Level level, BlockPos blockPos, FluidState fluidState, RandomSource rand) {
        super.animateTick(level, blockPos, fluidState, rand);
        if (!level.isClientSide) {return;}
        if (!(level instanceof ClientLevel clientLevel)){return;}

        var pos = blockPos.getCenter();
        var x = pos.x;
        var y = pos.y;
        var z = pos.z;
        var liquidLevelCurrent = fluidState.getValue(LEVEL);
        FXBubble fb = new FXBubble(
                clientLevel,
                (float)x + rand.nextFloat(),
                (float)y + 0.125F * (float)(8 - liquidLevelCurrent),
                (float)z + rand.nextFloat(), 0.0F, 0.0F, 0.0F, 0);
        fb.setAlphaF(0.25F);
        fb.setRGB(1.0F, 1.0F, 1.0F);
        Minecraft.getInstance().particleEngine.add(fb);

        if (rand.nextInt(25) == 0) {
            double var21 = x + rand.nextFloat();
            double var22 = y + ((double) liquidLevelCurrent / 8);
            double var23 = z + rand.nextFloat();

            level.playSound(null,
                    var21,
                    var22,
                    var23,
                    SoundEvents.LAVA_POP,
                    SoundSource.BLOCKS
                    , 0.1F + rand.nextFloat() * 0.1F, 0.9F + rand.nextFloat() * 0.15F);
        }
    }
}
