package thaumcraft.client.renderers.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.entity.Entity;

public abstract class ThaumcraftEntityRenderer<T extends Entity> extends EntityRenderer<T> {
    protected ThaumcraftEntityRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public abstract void render(
            T entity,
            float entityYaw,
            float partialTicks,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int light
    );

    public static final RenderType DEFAULT_RENDER_TYPE = RenderType.entityTranslucent(TextureAtlas.LOCATION_PARTICLES);
    protected RenderType getRenderType() {
        return DEFAULT_RENDER_TYPE;
    }

    protected void renderAtCurrentPos(
            VertexConsumer consumer,
            PoseStack poseStack,
            float size,
            TextureAtlasSprite sprite,
            int light
    ){
        renderAtCurrentPos(consumer,poseStack,size,1,1,1,1,sprite,light);
    }
    protected void renderAtCurrentPos(
            VertexConsumer consumer,
            PoseStack poseStack,
            float size,
            float r, float g, float b, float a,
            TextureAtlasSprite sprite,
            int light
    ) {
        poseStack.pushPose();
        poseStack.mulPose(this.entityRenderDispatcher.cameraOrientation());
        {
            submitVertex(
                    consumer,
                    poseStack,
                    -size, -size, 0f,
                    sprite.getU0(), sprite.getV1(),
                    r, g, b, a,light
            );
            submitVertex(
                    consumer,
                    poseStack,
                    size, -size, 0f,
                    sprite.getU1(), sprite.getV1(),
                    r, g, b, a,light
            );
            submitVertex(
                    consumer,
                    poseStack,
                    size,size, 0f,
                    sprite.getU1(), sprite.getV0(),
                    r, g, b, a,light
            );
            submitVertex(
                    consumer,
                    poseStack,
                    -size,size, 0f,
                    sprite.getU0(), sprite.getV0(),
                    r, g, b, a,light
            );
        }
        poseStack.popPose();
    }

    protected void submitVertex(
            VertexConsumer vc,
            PoseStack poseStack,
            float x, float y, float z,
            float u, float v,
            float r, float g, float b, float a,
            int light
    ){
        submitVertex(vc, poseStack,
                x, y, z,
                u, v,
                r, g, b, a,
                light,OverlayTexture.NO_OVERLAY,
                0,0,1
        );
    }
    protected void submitVertex(
            VertexConsumer vc,
            PoseStack poseStack,
            float x, float y, float z,
            float u, float v,
            float r, float g, float b, float a,
            int light, int overlay,
            float normalX,float normalY,float normalZ
    ) {
        var m4f = poseStack.last().pose();
        var m3f = poseStack.last().normal();
        vc.vertex(m4f,x,y,z)
                .color(r,g,b,a)
                .uv(u, v)
                .overlayCoords(overlay)
                .uv2(light)
                .normal(normalX, normalY, normalZ)
                .endVertex();
    }
}
