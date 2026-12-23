package thaumcraft.client.renderers.entity;

import com.linearity.opentc4.OpenTC4;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.common.entities.projectile.firefocus.EmberEntity;

import static thaumcraft.client.fx.migrated.Particles.SCORCH;
import static thaumcraft.client.fx.migrated.ThaumcraftParticle.getSpriteWithPercent;

public class EmberRenderer extends ThaumcraftEntityRenderer<EmberEntity> {
    public EmberRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(
            EmberEntity entity,
            float entityYaw,
            float partialTicks,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int light
    ) {
        float duration = entity.getDuration();
        float tickCount = entity.tickCount;
        float percent = Math.clamp((tickCount + partialTicks) / duration, 0, 1);
        var sprite = getSpriteWithPercent(SCORCH, percent);
        if (sprite == null) {
            return;
        }
        float particleScale = 0.25F + percent;
        var vc = multiBufferSource.getBuffer(getRenderType());
        renderAtCurrentPos(vc, poseStack, particleScale, 1, 1, 1, 0.9F, sprite, light);
    }

    @Override
    public ResourceLocation getTextureLocation(EmberEntity entity) {
        return new ResourceLocation(OpenTC4.MOD_ID, "textures/particle/scorch/particle_0.png");
    }
}
