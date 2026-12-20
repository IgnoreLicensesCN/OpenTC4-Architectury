package thaumcraft.client.renderers.block;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.util.Mth;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thaumcraft.common.tiles.abstracts.AbstractPedestalBlockEntity;

public class SimplePedestalItemRenderer<T  extends AbstractPedestalBlockEntity> implements BlockEntityRenderer<T> {
    public SimplePedestalItemRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(
            T be, float partialTick,
            PoseStack poseStack,
            MultiBufferSource bufferSource, int packedLight, int packedOverlay) {

        ItemRenderer itemRenderer = Minecraft.getInstance().getItemRenderer();
        ItemStack stack = be.getInventory().getFirst();
        if (stack.isEmpty()) {
            return;
        }
        Level level = be.getLevel();
        if (level == null) {
            return;
        }

        poseStack.pushPose();
        var time = ((int)(level.getGameTime()) + partialTick);
        float bob = (float) Math.sin(time / 16.0) * 0.05F;

        poseStack.translate(0.5, 1.15 + bob, 0.5);
        poseStack.last().pose().rotateY(
                (time % 360F) * Mth.DEG_TO_RAD
        );

        if (stack.getItem() instanceof BlockItem) {
            poseStack.scale(2,2,2);
        }

        itemRenderer.renderStatic(
                stack,
                ItemDisplayContext.GROUND,
                packedLight,
                packedOverlay,
                poseStack,
                bufferSource,
                level,
                0
        );
        poseStack.popPose();
    }
}
