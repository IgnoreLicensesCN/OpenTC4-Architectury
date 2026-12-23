package thaumcraft.client.renderers.waveanimation;

import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.lwjgl.opengl.GL11;
import thaumcraft.client.renderers.item.ItemRenderListener;
import thaumcraft.client.renderers.item.ItemStackHeldByEntityFakeField;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getCachedObjectFrom;

public interface WavingRenderableWandWaveAnimation extends IRenderableWandWaveAnimation{
    @Override
    default void opentc4$preRenderWaveAnimation(ItemRenderListener.Context context,LivingEntity waver) {
        IRenderableWandWaveAnimation.super.opentc4$preRenderWaveAnimation(context,waver);
        var poseStack = context.poseStack;
        poseStack.pushPose();
        float pt = Minecraft.getInstance().getFrameTime();
        float wave =
                (float) (Math.sin(((float) waver.getTicksUsingItem() + pt) / 10.0F) * 10.0F);
        poseStack.mulPose(Axis.ZP.rotationDegrees(wave));
        wave = (float) (Math.sin(((float) waver.getTicksUsingItem() + pt) / 15.0F) * 10.0F);
        poseStack.mulPose(Axis.XP.rotationDegrees(wave));
    }
    @Override
    default void opentc4$postRenderWaveAnimation(ItemRenderListener.Context context,LivingEntity waver) {
        var poseStack = context.poseStack;
        poseStack.popPose();
        IRenderableWandWaveAnimation.super.opentc4$postRenderWaveAnimation(context,waver);
    }
}
