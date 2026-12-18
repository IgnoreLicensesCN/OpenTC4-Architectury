package thaumcraft.client.fx.migrated.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

import static thaumcraft.client.fx.migrated.Particles.SPARK;

public class FXSpark extends ThaumcraftParticle {

    int particle = 0;
    boolean flip = false;

    public FXSpark(ClientLevel world, double d, double d1, double d2, float f) {
        super(world, d, d1, d2, 0.0F, 0.0F, 0.0F);
        this.rCol = 1.0F;
        this.gCol = 1.0F;
        this.bCol = 1.0F;
        this.gravity = 0.0F;
        this.xd = this.yd = this.zd = 0.0F;
        this.quadSize = f;
        this.lifetime = 5 + world.getRandom().nextInt(5);
        this.hasPhysics = true;
        this.setSize(0.01F, 0.01F);
        this.particle = world.getRandom().nextInt(3) * 8;
        this.flip = world.getRandom().nextBoolean();
    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
        var age = this.age + partialTicks;
        switchSpriteWithPercent(SPARK,( age / (float) this.lifetime * 7.0F)%1);
        float size = this.quadSize;

        renderAtCurrentPos(consumer,camera,partialTicks,size);

    }

    @Override
    protected float getU0() {
        if (this.flip){
            return super.getU1();
        }
        return super.getU0();
    }

    @Override
    protected float getU1() {
        if (this.flip){
            return super.getU0();
        }
        return super.getU1();
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ >= this.lifetime) {
            this.setDead();
        }

    }
}
