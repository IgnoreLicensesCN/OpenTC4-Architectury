package thaumcraft.client.fx.migrated.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;
/*not used...*/
public class FXWispArcing extends ThaumcraftParticle {
    private double field_70568_aq;
    private double field_70567_ar;
    private double field_70566_as;
    float moteParticleScale;
    int moteHalfLife;
    public boolean tinkle;
    public int blendmode;

    public FXWispArcing(ClientLevel world, double d, double d1, double d2, float f, float red, float green, float blue) {
        super(world, d, d1, d2, 0.0F, 0.0F, 0.0F);
        this.tinkle = false;
        this.blendmode = 1;
        if (red == 0.0F) {
            red = 1.0F;
        }

        this.field_70568_aq = this.x = d;
        this.field_70567_ar = this.y = d1;
        this.field_70566_as = this.z = d2;
        this.rCol = red;
        this.gCol = green;
        this.bCol = blue;
        this.gravity = 0.0F;
        this.quadSize *= f;
        this.moteParticleScale = this.quadSize;
        this.lifetime = (int)((double)36.0F / (Math.random() * 0.3 + 0.7));
        this.moteHalfLife = this.lifetime / 2;
        this.hasPhysics = true;
        this.setSize(0.01F, 0.01F);
        removeIfTooFar();

        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
    }

    public FXWispArcing(ClientLevel world, double d, double d1, double d2, double x, double y, double z, float f, float red, float green, float blue) {
        this(world, d, d1, d2, f, red, green, blue);
        this.xd = x - d;
        this.yd = y - d1;
        this.zd = z - d2;
//        this.setLocationAndAngles(x, y, z, 0.0F, 0.0F);//TODO?
    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {

        float agescale;
        agescale =  (this.age + partialTicks) /  this.moteHalfLife;
        if (agescale > 1.0F) {
            agescale = 2.0F - agescale;
        }

        this.quadSize = this.moteParticleScale * agescale;
        float f10 = 0.5F * this.quadSize;
        float var8 = 0.0F;
        float var9 = 0.0F;
        float var10 = 0.875F;
        float var11 = 1.0F;
        this.alpha = 0.5F;
        renderAtCurrentPos(consumer,camera,partialTicks,f10);

    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        float var1 = (float) this.age / (float) this.lifetime;
        float var2 = (float) this.age / ((float) this.lifetime / 2.0F);
        var1 = 1.0F - var1;
        var2 = 1.0F - var2;
        var2 *= var2;
        this.x = this.field_70568_aq + this.xd * (double)var1;
        this.y = this.field_70567_ar + this.yd * (double)var1 - (double)var2 + (double)1.0F;
        this.z = this.field_70566_as + this.zd * (double)var1;
        if (this.age++ >= this.lifetime) {
            this.setDead();
        }
    }
}
