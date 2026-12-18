package thaumcraft.client.renderers.item;

import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;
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

    @Override
    protected void renderCapTop(BakedModel model, ItemRendererAccessor renderer, ItemStack stack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, Context context) {
        super.renderCapTop(model, renderer, stack, light, overlay, poseStack, consumer, context);
        var player = Minecraft.getInstance().player;
        if (player != null){
            poseStack.pushPose();
            int randomOffset = System.identityHashCode(stack) % 16;
            for(int rot = 0; rot < 10; ++rot) {
                float tickCount = player.tickCount + Minecraft.getInstance().getFrameTime()+ randomOffset;
                var rotQf = Axis.YP.rotationDegrees(36 * rot + tickCount);
                poseStack.mulPose(rotQf);
                this.drawRune(context,0.16, -0.01F, -0.125F, rot, tickCount);
            }
            poseStack.popPose();
        }
    }
}
