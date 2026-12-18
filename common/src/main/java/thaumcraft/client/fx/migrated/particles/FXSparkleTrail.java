package thaumcraft.client.fx.migrated.particles;

import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.world.entity.Entity;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

public class FXSparkleTrail extends ThaumcraftParticle {
    private Entity target;
    public int particle = 24;

    public FXSparkleTrail(ClientLevel par1World, double x, double y, double z, Entity target, float r, float g, float b) {
        super(par1World, x, y, z, 0.0F, 0.0F, 0.0F);
        this.rCol = r;
        this.gCol = g;
        this.bCol = b;
        this.quadSize = this.random.nextFloat() * 0.5F + 0.5F;
        this.target = target;
        double dx = target.getX() - this.x;
        double dy = target.getY() - this.y;
        double dz = target.getZ() - this.z;
        int base = (int)(MathHelper.sqrt_double(dx * dx + dy * dy + dz * dz) * 3.0F);
        if (base < 1) {
            base = 1;
        }

        this.lifetime = base / 2 + this.random.nextInt(base);
        float f3 = 0.1F;
        this.xd = (this.random.nextFloat() - this.random.nextFloat()) * f3;
        this.yd = (this.random.nextFloat() - this.random.nextFloat()) * f3;
        this.zd = (this.random.nextFloat() - this.random.nextFloat()) * f3;
        this.gravity = 0.2F;
        this.hasPhysics = true;
        removeIfTooFar();

    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
        var age = this.age + partialTicks;
        float bob = MathHelper.sin(age / 3.0F) * 0.5F + 1.0F;
        float size = 0.1F * this.quadSize * bob;
//        GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.75F);
//        int part = this.particle + age % 16;
//        float var8 = (float)(part % 8) / 8.0F;
//        float var9 = var8 + 0.124875F;
//        float var10 = (float)(part / 8) / 8.0F;
//        float var11 = var10 + 0.124875F;

        this.alpha = 0.75F;
        renderAtCurrentPos(consumer,camera,partialTicks,size);
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ < this.lifetime && !(this.getDistanceSqToEntity(this.target) < (double)1.0F)) {
            if (this.hasPhysics) {
                this.pushOutOfBlocksUnified();
            }

            this.moveEntity(this.xd, this.yd, this.zd);
            this.xd *= 0.985;
            this.yd *= 0.985;
            this.zd *= 0.985;
            double dx = this.target.getX() - this.x;
            double dy = this.target.getY() - this.y;
            double dz = this.target.getZ() - this.z;
            double d13 = 0.3;
            double d11 = MathHelper.sqrt_double(dx * dx + dy * dy + dz * dz);
            if (d11 < (double)4.0F) {
                this.quadSize *= 0.9F;
                d13 = 0.6;
            }

            dx /= d11;
            dy /= d11;
            dz /= d11;
            this.xd += dx * d13;
            this.yd += dy * d13;
            this.zd += dz * d13;
            this.xd = MathHelper.clamp_float((float)this.xd, -0.35F, 0.35F);
            this.yd = MathHelper.clamp_float((float)this.yd, -0.35F, 0.35F);
            this.zd = MathHelper.clamp_float((float)this.zd, -0.35F, 0.35F);
        } else {
            this.setDead();
        }
    }

}
