package com.linearity.opentc4.mixin.client.effectinjection.block;

import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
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
import thaumcraft.client.fx.migrated.particles.FXSpark;
import thaumcraft.common.blocks.worldgenerated.eldritch.AncientLockInsertedBlock;

@Environment(EnvType.CLIENT)
@Mixin(AncientLockInsertedBlock.class)
public abstract class AncientLockInsertedBlockMixin extends Block {

    public AncientLockInsertedBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        if (Platform.getEnvironment() != Env.CLIENT) {
            return;
        }
        if (!(level instanceof ClientLevel clientLevel)){
            return;
        }
        final int i = blockPos.getX();
        final int j = blockPos.getY();
        final int k = blockPos.getZ();
        FXSpark ef = new FXSpark(clientLevel, (float)i + randomSource.nextFloat(), (float)j + randomSource.nextFloat(), (float)k + randomSource.nextFloat(), 0.5F);
        ef.setRGBColorF(0.65F + randomSource.nextFloat() * 0.1F, 1.0F, 1.0F);
        ef.setAlphaF(0.8F);
        Minecraft.getInstance().particleEngine.add(ef);
    }
}
