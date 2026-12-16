package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.crafted.jars.BrainJarBlock;
import thaumcraft.common.tiles.crafted.jars.BrainJarBlockEntity;

@Environment(EnvType.CLIENT)
@Mixin(BrainJarBlock.class)
public class BrainJarBlockMixin extends Block {
    public BrainJarBlockMixin(Properties properties) {
        super(properties);
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        super.animateTick(blockState, level, blockPos, randomSource);
        if (!(level instanceof ClientLevel clientLevel)){
            return;
        }
        var be = LevelBlockEntityAccessing.getExistingBlockEntity(clientLevel, blockPos);
        if (be instanceof BrainJarBlockEntity brainJar && brainJar.xp >= brainJar.getExpCapacity()) {

            double xx = (double) blockPos.getX() + 0.3 + (double) (randomSource.nextFloat() * 0.4F);
            double yy = (double) blockPos.getY() + 0.9;
            double zz = (double) blockPos.getZ() + 0.3 + (double) (randomSource.nextFloat() * 0.4F);
            float r = 0.0F;
            float g = 0.4F + level.random.nextFloat() * 0.1F;
            float b = 0.3F + level.random.nextFloat() * 0.2F;
            clientLevel.addParticle(
                    ParticleTypes.ENTITY_EFFECT,  // 比 ENCHANT 更自由
                    xx, yy, zz,
                    r, g, b
            );
        }
    }
}
