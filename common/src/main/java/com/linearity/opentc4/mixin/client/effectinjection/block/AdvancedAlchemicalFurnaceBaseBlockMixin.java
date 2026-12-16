package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.fx.migrated.particles.FXSlimyBubble;
import thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace.AdvancedAlchemicalFurnaceBaseBlock;
import thaumcraft.common.tiles.crafted.essentiabe.advancedalchemicalfurnace.AdvancedAlchemicalFurnaceBlockEntity;

@Environment(EnvType.CLIENT)
@Mixin(AdvancedAlchemicalFurnaceBaseBlock.class)
public class AdvancedAlchemicalFurnaceBaseBlockMixin extends Block {
    public AdvancedAlchemicalFurnaceBaseBlockMixin(Properties properties) {
        super(properties);
    }
    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource rand) {
        if (LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos) instanceof AdvancedAlchemicalFurnaceBlockEntity furnace && furnace.aspects.visSize() > 0 && level.isClientSide) {
            if (level instanceof ClientLevel clientLevel) {
                var x = blockPos.getX();
                var y = blockPos.getY();
                var z = blockPos.getZ();
                FXSlimyBubble ef = new FXSlimyBubble(
                        clientLevel,
                        (float) x + rand.nextFloat(),
                        y + 1,
                        (float) z + rand.nextFloat(),
                        0.06F + rand.nextFloat() * 0.06F
                );
                ef.setAlphaF(0.8F);
                ef.setRGBColorF(0.6F - rand.nextFloat() * 0.2F, 0.0F, 0.6F + rand.nextFloat() * 0.2F);
                Minecraft.getInstance().particleEngine.add(ef);

                if (rand.nextInt(50) == 0) {
                    double var21 = (float) x + rand.nextFloat();
                    double var22 = (double) y + 1;
                    double var23 = (float) z + rand.nextFloat();
                    level.playSound(
                            null,
                            var21,
                            var22,
                            var23,
                            SoundEvents.LAVA_POP,
                            SoundSource.BLOCKS,
                            0.1F + rand.nextFloat() * 0.1F,
                            0.9F + rand.nextFloat() * 0.15F
                    );
                }

                int q = rand.nextInt(2);
                int w = rand.nextInt(2);
                FXSlimyBubble ef2 = new FXSlimyBubble(
                        clientLevel,
                        (double) x - 0.6 + (double) rand.nextFloat() * 0.2 + (double) (q * 2),
                        y + 2,
                        (double) z - 0.6 + (double) rand.nextFloat() * 0.2 + (double) (w * 2),
                        0.06F + rand.nextFloat() * 0.06F
                );
                ef2.setAlphaF(0.8F);
                ef2.setRGBColorF(0.6F - rand.nextFloat() * 0.2F, 0.0F, 0.6F + rand.nextFloat() * 0.2F);
                Minecraft.getInstance().particleEngine.add(ef2);
            }

        }
    }
}

