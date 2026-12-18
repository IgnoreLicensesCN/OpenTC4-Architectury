package thaumcraft.client.fx.migrated.particles;

import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

import static thaumcraft.client.fx.migrated.Particles.VIS_SPARKLE;

public class FXVisSparkle extends ThaumcraftParticle {
    private final double targetX;
    private final double targetY;
    private final double targetZ;
    float sizeMod = 0.0F;

    public FXVisSparkle(ClientLevel par1World, double par2, double par4, double par6, double tx, double ty, double tz) {
        super(par1World, par2, par4, par6, 0.0F, 0.0F, 0.0F);
        this.rCol = this.gCol = this.bCol = 0.6F;
        this.quadSize = 0.0F;
        this.targetX = tx;
        this.targetY = ty;
        this.targetZ = tz;
        this.lifetime = 1000;
        float f3 = 0.01F;
        this.xd = (float) this.random.nextGaussian() * f3;
        this.yd = (float) this.random.nextGaussian() * f3;
        this.zd = (float) this.random.nextGaussian() * f3;
        this.sizeMod = (float)(45 + this.random.nextInt(15));
        this.rCol = 0.2F;
        this.gCol = 0.6F + this.random.nextFloat() * 0.3F;
        this.bCol = 0.2F;
        this.gravity = 0.2F;
        this.hasPhysics = false;
        removeIfTooFar();
    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
        float bob = MathHelper.sin((this.age + partialTicks) / 3.0F) * 0.3F + 6.0F;
        switchSpriteWithPercent(VIS_SPARKLE,(this.age + partialTicks)/16);
        float var12 = 0.1F * this.quadSize * bob;
        this.alpha = 0.5F;
        renderAtCurrentPos(consumer,camera,partialTicks,var12);
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ >= this.lifetime) {
            this.setDead();
        } else {
            this.moveEntity(this.xd, this.yd, this.zd);
            this.xd *= 0.985;
            this.yd *= 0.985;
            this.zd *= 0.985;
            double dx = this.targetX - this.x;
            double dy = this.targetY - this.y;
            double dz = this.targetZ - this.z;
            double d13 = 0.1F;
            double d11 = MathHelper.sqrt_double(dx * dx + dy * dy + dz * dz);
            if (d11 < (double)2.0F) {
                this.quadSize *= 0.95F;
            }

            if (d11 < 0.2) {
                this.lifetime = this.age;
            }

            if (this.age < 10) {
                this.quadSize = (float) this.age / this.sizeMod;
            }

            dx /= d11;
            dy /= d11;
            dz /= d11;
            this.xd += dx * d13;
            this.yd += dy * d13;
            this.zd += dz * d13;
            this.xd = MathHelper.clamp_float((float) this.xd, -0.1F, 0.1F);
            this.yd = MathHelper.clamp_float((float) this.yd, -0.1F, 0.1F);
            this.zd = MathHelper.clamp_float((float) this.zd, -0.1F, 0.1F);
        }
    }
}
