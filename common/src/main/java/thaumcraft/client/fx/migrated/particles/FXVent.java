package thaumcraft.client.fx.migrated.particles;

import com.linearity.opentc4.Color;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

import static thaumcraft.client.fx.migrated.Particles.PARTICLE_SPRITE;
import static thaumcraft.client.fx.migrated.Particles.SMOKE_TRAIL;

public class FXVent extends ThaumcraftParticle {
    float psm = 1.0F;
    public FXVent(ClientLevel par1World, double par2, double par4, double par6, double par8, double par10, double par12, int color) {
        super(par1World, par2, par4, par6, par8, par10, par12);
        this.setSize(0.02F, 0.02F);
        this.quadSize = this.random.nextFloat() * 0.1F + 0.05F;
        this.xd = par8;
        this.yd = par10;
        this.zd = par12;
        this.hasPhysics = false;
        Color c = new Color(color);
        this.rCol = (float)c.getRed() / 255.0F;
        this.bCol = (float)c.getBlue() / 255.0F;
        this.gCol = (float)c.getGreen() / 255.0F;
        this.setHeading(this.xd, this.yd, this.zd, 0.125F, 5.0F);

        removeIfTooFar();

        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.setSprite(PARTICLE_SPRITE);
    }

    public void setScale(float f) {
        this.quadSize *= f;
        this.psm *= f;
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        ++this.age;
        if (this.quadSize > this.psm) {
            this.setDead();
        }

        this.yd += 0.0025;
        this.moveEntity(this.xd, this.yd, this.zd);
        this.xd *= 0.8500000190734863;
        this.yd *= 0.8500000190734863;
        this.zd *= 0.8500000190734863;
        if (this.quadSize < this.psm) {
            this.quadSize = (float)((double) this.quadSize * 1.15);
        }

        if (this.onGround) {
            this.xd *= 0.7F;
            this.zd *= 0.7F;
        }

    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {

        switchSpriteWithPercent(SMOKE_TRAIL, (float) (Math.clamp(this.quadSize * Math.pow(1.15,partialTicks),0,this.psm) / this.psm));
        float var12 = 0.3F * this.quadSize;
        renderAtCurrentPos(consumer,camera,partialTicks,var12);
    }
}
