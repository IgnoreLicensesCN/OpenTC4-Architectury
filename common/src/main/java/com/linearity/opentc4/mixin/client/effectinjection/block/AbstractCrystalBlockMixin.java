package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.Color;
import com.linearity.opentc4.client.IRenderTypeProvidedBlock;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.client.fx.migrated.particles.FXSpark;
import thaumcraft.common.blocks.abstracts.AbstractCrystalBlock;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;

@Environment(EnvType.CLIENT)
@Mixin(AbstractCrystalBlock.class)
public abstract class AbstractCrystalBlockMixin extends SuppressedWarningBlock implements IRenderTypeProvidedBlock {

    @Final
    @Shadow(remap = false)
    public int[] particleColors;

    public AbstractCrystalBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource random) {
        if (level instanceof ClientLevel world) {
            var i = blockPos.getX();
            var j = blockPos.getY();
            var k = blockPos.getZ();
            if (random.nextInt(17) == 0) {
                FXSpark ef = new FXSpark(world, (double)i + 0.3 + (double)(world.getRandom().nextFloat() * 0.4F), (double)j + 0.3 + (double)(world.getRandom().nextFloat() * 0.4F), (double)k + 0.3 + (double)(world.getRandom().nextFloat() * 0.4F), 0.2F + random.nextFloat() * 0.1F);
                Color c = new Color(particleColors[random.nextInt(particleColors.length)]);
                ef.setRGBColorF((float)c.getRed() / 255.0F, (float)c.getGreen() / 255.0F, (float)c.getBlue() / 255.0F);
                ef.setAlphaF(0.8F);
                Minecraft.getInstance().particleEngine.add(ef);
            }
        }
    }
}
