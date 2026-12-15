package com.linearity.opentc4.mixin.client.render;

import net.minecraft.client.renderer.ItemBlockRenderTypes;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.Map;

import static com.linearity.opentc4.client.ThaumcraftItemBlockRenderTypes.fillInBlocks;
import static com.linearity.opentc4.client.ThaumcraftItemBlockRenderTypes.fillInFluids;

@Mixin(ItemBlockRenderTypes.class)
public class ItemBlockRenderTypesMixin {
    @Mutable
    @Shadow
    @Final
    @Deprecated
    private static Map<Block, RenderType> TYPE_BY_BLOCK;

    @Mutable
    @Shadow
    @Final
    @Deprecated
    private static Map<Fluid, RenderType> TYPE_BY_FLUID;

    @Inject(
            method = "<clinit>", // 或具体目标方法
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/renderer/ItemBlockRenderTypes;TYPE_BY_BLOCK:Ljava/util/Map;",
                    opcode = Opcodes.PUTSTATIC,
                    shift = At.Shift.AFTER // 赋值完成后抓新值；用 BEFORE 可抓赋值前
            )
    )
    private static void opentc4$addMoreToBlockMap(CallbackInfo ci){
        fillInBlocks(TYPE_BY_BLOCK);
    }
    @Inject(
            method = "<clinit>", // 或具体目标方法
            at = @At(
                    value = "FIELD",
                    target = "Lnet/minecraft/client/renderer/ItemBlockRenderTypes;TYPE_BY_FLUID:Ljava/util/Map;",
                    opcode = Opcodes.PUTSTATIC,
                    shift = At.Shift.AFTER // 赋值完成后抓新值；用 BEFORE 可抓赋值前
            )
    )
    private static void opentc4$addMoreToFluidMap(CallbackInfo ci){
        fillInFluids(TYPE_BY_FLUID);
    }
}
