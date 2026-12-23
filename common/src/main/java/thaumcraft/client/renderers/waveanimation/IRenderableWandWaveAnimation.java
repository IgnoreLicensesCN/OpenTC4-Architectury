package thaumcraft.client.renderers.waveanimation;

import com.mojang.math.Axis;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import thaumcraft.client.renderers.item.ItemRenderListener;

import static thaumcraft.client.renderers.RenderConsts.*;

@Environment(EnvType.CLIENT)
public interface IRenderableWandWaveAnimation {
    default void opentc4$preRenderWaveAnimation(ItemRenderListener.Context context,LivingEntity waver) {
        var poseStack = context.poseStack;
        poseStack.pushPose();

        float pt = Minecraft.getInstance().getFrameTime();
        float t = Math.clamp((waver.getTicksUsingItem() + pt)/20F, 0, 1);
        if (!context.itemDisplayContext.firstPerson()) {
            if (context.itemDisplayContext == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND) {
                poseStack.mulPose(ROT_Z30);
            }else {
                poseStack.mulPose(ROT_ZN30);
            }
            poseStack.mulPose(Axis.XP.rotationDegrees((-60.0F * t) + 60F));
        } else {
            poseStack.mulPose(ROT_X10);
            poseStack.mulPose(ROT_Z10);
            poseStack.mulPose(Axis.XP.rotationDegrees(-60.0F * t));
        }
    }

    default void opentc4$postRenderWaveAnimation(ItemRenderListener.Context context,LivingEntity waver) {
        context.poseStack.popPose();
    }
}
