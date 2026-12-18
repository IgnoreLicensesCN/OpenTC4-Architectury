package com.linearity.opentc4.mixin.client;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.VertexConsumer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = VertexConsumer.class,priority = Integer.MIN_VALUE/2/*do it*/)
public interface VertexConsumerMixin {
    //hope sodium can fix this...i can fix but i may fight with them so you have to goto ask them for help
//    static final class VertexConsumerArrays {
//        static final float[] FLOAT_ARR_WITH_1 = {1,1,1,1};
//        static final ThreadLocal<float[]> WHITE_4F = ThreadLocal.withInitial(() -> new float[]{1.0F, 1.0F, 1.0F, 1.0F});
//        static final ThreadLocal<float[]> FLOAT_4 = ThreadLocal.withInitial(() -> new float[4]);
//        static final ThreadLocal<int[]> INT_4 = ThreadLocal.withInitial(() -> new int[4]);
//    }

//    @Expression("new float[4]")
//    @ModifyExpressionValue(
//            method = "putBulkData(Lcom/mojang/blaze3d/vertex/PoseStack$Pose;Lnet/minecraft/client/renderer/block/model/BakedQuad;FFFII)V",
//            at = @At("MIXINEXTRAS:EXPRESSION")
//    )
//    private float[] opentc4$replaceNewArray(byte arrLen){
//        float[] result = VertexConsumerArrays.WHITE_4F.get();
//        System.arraycopy(VertexConsumerArrays.FLOAT_ARR_WITH_1, 0, result, 0, 4);
//        return result;
//    }
}
