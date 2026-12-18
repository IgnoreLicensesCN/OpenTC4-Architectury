package thaumcraft.client.fx.migrated.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import org.joml.Vector3f;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

import static thaumcraft.client.fx.migrated.Particles.BUBBLE;
import static thaumcraft.client.lib.UtilsFXMigrated.vertexSubmitPart;

public class FXBubble extends ThaumcraftParticle {
    public int particle = 16;
    public double bubblespeed = 0.002;

    public FXBubble(ClientLevel par1World, double x, double y, double z, double dx, double dy, double dz, int age) {
        super(par1World, x, y, z, dx, dy, dz);
        this.rCol = 1.0F;
        this.gCol = 0.0F;
        this.bCol = 0.5F;

        this.setSize(0.02F, 0.02F);
        this.hasPhysics = false;
        this.quadSize *= this.random.nextFloat() * 0.3F + 0.2F;
        this.xd = dx * (double) 0.2F + (double) ((float) (Math.random() * (double) 2.0F - (double) 1.0F) * 0.02F);
        this.yd = dy * (double) 0.2F + (double) ((float) Math.random() * 0.02F);
        this.zd = dz * (double) 0.2F + (double) ((float) (Math.random() * (double) 2.0F - (double) 1.0F) * 0.02F);
        this.lifetime = (int) ((double) (age + 2) + (double) 8.0F / (Math.random() * 0.8 + 0.2));
        removeIfTooFar();

        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
    }

    public void setFroth() {
        this.quadSize *= 0.75F;
        this.lifetime = 4 + this.random.nextInt(3);
        this.bubblespeed = -0.001;
        this.xd /= 5.0F;
        this.yd /= 10.0F;
        this.zd /= 5.0F;
    }

    public void setFroth2() {
        this.quadSize *= 0.75F;
        this.lifetime = 12 + this.random.nextInt(12);
        this.bubblespeed = -0.005;
        this.xd /= 5.0F;
        this.yd /= 10.0F;
        this.zd /= 5.0F;
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.yd += this.bubblespeed;
        if (this.bubblespeed > (double) 0.0F) {
            this.xd += (this.level.random.nextFloat() - this.level.random.nextFloat()) * 0.01F;
            this.zd += (this.level.random.nextFloat() - this.level.random.nextFloat()) * 0.01F;
        }

        this.x += this.xd;
        this.y += this.yd;
        this.z += this.zd;
        this.xd *= 0.85F;
        this.yd *= 0.85F;
        this.zd *= 0.85F;
        if (this.lifetime-- <= 0) {
            this.remove();
        } else if (this.lifetime <= 2) {
            ++this.particle;
        }

    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
        switchSpriteWithIndex(BUBBLE,3);
        renderAtCurrentPos(consumer,camera,partialTicks,0.1f * quadSize);
    }

}
