package thaumcraft.client.renderers.item;

import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.lwjgl.opengl.GL11;

public class SceptreCastingItemRenderer extends AbstractWandCastingItemRenderer{
    public static final SceptreCastingItemRenderer INSTANCE = new SceptreCastingItemRenderer();
    protected SceptreCastingItemRenderer() {
        super(100);
    }
    protected String getCapTopPathFromItemPath(String itemPath){
        return "models/misc/sceptre_caps/"+itemPath+"/sceptre_cap_top.json";
    }
    protected String getCapBottomPathFromItemPath(String itemPath){
        return "models/misc/sceptre_caps/"+itemPath+"/sceptre_cap_bottom.json";
    }

    private static final float ROT_STEP = (float) Math.toRadians(36.0F);
    @Override
    protected void renderCapTop(BakedModel model, ItemRendererAccessor renderer, ItemStack capStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, Context context) {
        super.renderCapTop(model, renderer, capStack, light, overlay, poseStack, consumer, context);
        var player = Minecraft.getInstance().player;
        if (player != null){
            var randomOffset = System.identityHashCode(capStack) % 36 + Minecraft.getInstance().getFrameTime();
            float tickCount = player.tickCount + randomOffset;
            var particleVC = context.multiBufferSource.getBuffer(RenderType.entityTranslucent(TextureAtlas.LOCATION_PARTICLES));
            poseStack.pushPose();
            Matrix4f mat = poseStack.last().pose();
            mat.rotateY(tickCount * Mth.DEG_TO_RAD);
            for(int rot = 0; rot < 10; ++rot) {
                mat.rotateY(ROT_STEP);
                this.drawRune(particleVC,context,0.16, -0.01F, -0.125F, rot, tickCount);
            }
            poseStack.popPose();
            context.multiBufferSource.getBuffer(RENDER_TYPE);
        }
    }
}
