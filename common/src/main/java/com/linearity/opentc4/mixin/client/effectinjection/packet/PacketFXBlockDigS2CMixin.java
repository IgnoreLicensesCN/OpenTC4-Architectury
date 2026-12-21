package com.linearity.opentc4.mixin.client.effectinjection.packet;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import dev.architectury.networking.NetworkManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import thaumcraft.client.fx.migrated.particles.FXBoreParticles;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.lib.network.fx.PacketFXBlockDigS2C;


@Environment(EnvType.CLIENT)
@Mixin(PacketFXBlockDigS2C.class)
public abstract class PacketFXBlockDigS2CMixin extends ThaumcraftBaseS2CMessage {

    private @Shadow(remap=false)
    @Final int x;
    private @Shadow(remap=false)
    @Final int y;
    private @Shadow(remap=false)
    @Final int z;
    private @Shadow(remap=false)
    @Final byte xd;
    private @Shadow(remap=false)
    @Final byte yd;
    private @Shadow(remap=false)
    @Final byte zd;
    private @Shadow(remap=false)
    @Final ResourceLocation item;

    @WrapMethod(
            method = "handle",
            remap = false
    )
    private void opentc4$handle(NetworkManager.PacketContext context, Operation<Void> original) {

        Item item = BuiltInRegistries.ITEM.get(this.item);
        var level = Minecraft.getInstance().level;
        if (level == null) {
            return;
        }
        if (item instanceof BlockItem blockItem) {
            Block block = blockItem.getBlock();
            var soundType = block.getSoundType(block.defaultBlockState());
            for (int a = 0; a < ClientFXUtils.particleCount(20); ++a) {
                FXBoreParticles fb = (new FXBoreParticles(
                        level, (float) this.xd + level.random.nextFloat(),
                        (float) yd + level.random.nextFloat(),
                        (float) zd + level.random.nextFloat(),
                        (double) x + (double) 0.5F, (double) y + (double) 0.5F,
                        (double) z + (double) 0.5F, block, Direction.values()[level.random.nextInt(6)]
                )).applyColourMultiplier(x, y, z);
                Minecraft.getInstance().particleEngine.add(fb);
            }

            level.playSound(
                    null, (float) xd + 0.5F, (float) yd + 0.5F, (float) zd + 0.5F,
                    soundType.getBreakSound(), SoundSource.BLOCKS, (soundType.getVolume() + 1.0F) / 2.0F,
                    soundType.getPitch() * 0.8F
            );
        } else {
            var soundType = Blocks.STONE.getSoundType(Blocks.STONE.defaultBlockState());
            for (int a = 0; a < ClientFXUtils.particleCount(20); ++a) {
                FXBoreParticles fb = (new FXBoreParticles(
                        level, (float) xd + level.random.nextFloat(), (float) yd + level.random.nextFloat(),
                        (float) zd + level.random.nextFloat(), (double) x + (double) 0.5F, (double) y + (double) 0.5F,
                        (double) z + (double) 0.5F, item, Direction.values()[level.random.nextInt(6)]
                )).applyColourMultiplier(x, y, z);
                Minecraft.getInstance().particleEngine.add(fb);
            }

            level.playSound(
                    null, (float) xd + 0.5F, (float) yd + 0.5F, (float) zd + 0.5F,
                    soundType.getBreakSound(), SoundSource.BLOCKS, (soundType.getVolume() + 1.0F) / 2.0F,
                    soundType.getPitch() * 0.8F
            );
        }
        original.call(context);

    }
}

