package thaumcraft.client.fx.migrated.other;

import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;
import thaumcraft.client.fx.migrated.ThaumcraftParticleRenderTypes;

import static thaumcraft.client.fx.migrated.Particles.HEMIS;

//TODO
public class FXBlockWard extends ThaumcraftParticle {
    Direction side;
    int rotation = 0;
    float sx = 0.0F;
    float sy = 0.0F;
    float sz = 0.0F;

    public FXBlockWard(ClientLevel world, double d, double d1, double d2, Direction side, float f, float f1, float f2) {
        super(world, d, d1, d2, 0.0F, 0.0F, 0.0F);
        this.side = side;
        this.gravity = 0.0F;
        this.xd = this.yd = this.zd = 0.0F;
        this.lifetime = 12 + this.random.nextInt(5);
        this.setSize(0.01F, 0.01F);
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.hasPhysics = false;
        this.quadSize = (float) (1.4 + this.random.nextGaussian() * (double) 0.3F);
        this.rotation = this.random.nextInt(360);
        this.sx = MathHelper.clamp_float(f - 0.6F + this.random.nextFloat() * 0.2F, -0.4F, 0.4F);
        this.sy = MathHelper.clamp_float(f1 - 0.6F + this.random.nextFloat() * 0.2F, -0.4F, 0.4F);
        this.sz = MathHelper.clamp_float(f2 - 0.6F + this.random.nextFloat() * 0.2F, -0.4F, 0.4F);
        if (side.getStepX() != 0) {
            this.sx = 0.0F;
        }

        if (side.getStepY() != 0) {
            this.sy = 0.0F;
        }

        if (side.getStepZ() != 0) {
            this.sz = 0.0F;
        }

    }

    @Override
    public @NotNull ParticleRenderType getRenderType() {
        return ThaumcraftParticleRenderTypes.PARTICLE_SHEET_TRANSLUCENT_RUNE;
    }

    @Override
    public void render(VertexConsumer vc, Camera camera, float partialTicks) {
        int frame = Mth.clamp((int) (15f * ((age + partialTicks) / lifetime)), 0, 15);
        switchSprite(HEMIS.get(frame));
//        RenderSystem.setShaderTexture(0, new ResourceLocation("thaumcraft", "models/special/hemis/hemis" + frame + ".png"));

        PoseStack pose = new PoseStack();

        Vec3 cam = camera.getPosition();
        float px = (float) (Mth.lerp(partialTicks, xo, x) - cam.x + sx);
        float py = (float) (Mth.lerp(partialTicks, yo, y) - cam.y + sy);
        float pz = (float) (Mth.lerp(partialTicks, zo, z) - cam.z + sz);

        pose.pushPose();
        pose.translate(px, py, pz);

        // 面向 block face
        pose.mulPose(Axis.of(
                new Vector3f(side.getStepY(), -side.getStepX(), side.getStepZ())
        ).rotationDegrees(90));

        pose.mulPose(Axis.ZP.rotationDegrees(rotation));

        if (side.getStepZ() > 0) {
            pose.translate(0, 0, 0.505);
            pose.mulPose(Axis.YN.rotationDegrees(180));
        } else {
            pose.translate(0, 0, -0.505);
        }

        float size = quadSize / 2f;
        float a = alpha / 2f;

        Matrix4f mat = pose.last().pose();


        vc.vertex(mat, -size, size, 0).uv(getU0(), getV1())
                .color(rCol, gCol, bCol, a)
                .uv2(LightTexture.FULL_BRIGHT)
                .endVertex();

        vc.vertex(mat, size, size, 0).uv(getU1(), getV1())
                .color(rCol, gCol, bCol, a)
                .uv2(LightTexture.FULL_BRIGHT)
                .endVertex();

        vc.vertex(mat, size, -size, 0).uv(getU1(), getV0())
                .color(rCol, gCol, bCol, a)
                .uv2(LightTexture.FULL_BRIGHT)
                .endVertex();

        vc.vertex(mat, -size, -size, 0).uv(getU0(), getV0())
                .color(rCol, gCol, bCol, a)
                .uv2(LightTexture.FULL_BRIGHT)
                .endVertex();

        pose.popPose();
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        float threshold = (float) this.lifetime / 5.0F;
        if ((float) this.age <= threshold) {
            this.alpha = (float) this.age / threshold;
        } else {
            this.alpha = (float) (this.lifetime - this.age) / (float) this.lifetime;
        }

        if (this.age++ >= this.lifetime) {
            this.setDead();
        }

        this.yd -= 0.04 * (double) this.gravity;
        this.x += this.xd;
        this.y += this.yd;
        this.z += this.zd;
    }
}
