package com.linearity.opentc4.mixin.client.effectinjection.fluid;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.fx.migrated.particles.FXSlimyBubble;
import thaumcraft.common.blocks.liquid.DeathFluid;
import thaumcraft.common.blocks.liquid.FiniteFlowingFluid;

@Environment(EnvType.CLIENT)
@Mixin(DeathFluid.class)
public abstract class DeathFluidMixin extends FiniteFlowingFluid {
    public DeathFluidMixin(Direction gravityDirection) {
        super(gravityDirection);
    }

    @Override
    protected void animateTick(Level level, BlockPos blockPos, FluidState fluidState, RandomSource rand) {
        super.animateTick(level, blockPos, fluidState, rand);
        if (!level.isClientSide) {return;}
        if (!(level instanceof ClientLevel clientLevel)){return;}
        var pos = blockPos.getCenter();
        var x = pos.x;
        var y = pos.y;
        var z = pos.z;
        var bubble = new FXSlimyBubble(
                clientLevel,
                x + rand.nextFloat(),
                y + 0.1F + (0.225F*fluidState.getValue(getLiquidLevelProp())),
                z + rand.nextFloat(),
                (rand.nextFloat()-0.5F) * 0.075F
        );
        bubble.setAlphaF(0.8F);
        bubble.setRGBColorF(0.3F - rand.nextFloat() * 0.1F, 0.0F, 0.4F + rand.nextFloat() * 0.1F);
        Minecraft.getInstance().particleEngine.add(bubble);
        if (rand.nextInt(50) == 0) {
            double var21 = x + rand.nextFloat();
            double var22 = y + ((double) fluidState.getValue(getLiquidLevelProp()) / getMaxLevel());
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
