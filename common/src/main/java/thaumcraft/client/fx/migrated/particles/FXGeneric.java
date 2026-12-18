package thaumcraft.client.fx.migrated.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import lombok.Setter;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

//TODO:Split
public class FXGeneric extends ThaumcraftParticle {

    @Setter
    boolean loop = false;
    int delay = 0;
//    int startParticle = 0;
//    int numParticles = 1;
//    int particleInc = 1;

    public FXGeneric(ClientLevel world, double x, double y, double z, double xx, double yy, double zz) {
        super(world, x, y, z, xx, yy, zz);
        this.setSize(0.1F, 0.1F);
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.xd = xx;
        this.yd = yy;
        this.zd = zz;
        this.hasPhysics = false;
    }

    public void setMaxAge(int max, int delay) {
        setMaxAge(max + delay);
        this.delay = delay;
    }

    private ResourceLocation particleType = null;

    protected ResourceLocation setupParticleType() {
        return BuiltInRegistries.PARTICLE_TYPE.getKey(ParticleTypes.FIREWORK);
    }

    protected final ResourceLocation getParticleType() {
        if (particleType == null) {
            particleType = setupParticleType();
        }
        return particleType;
    }

    @Override
    protected void setSprite() {
        this.switchSprite(getParticleType());
    }

    //Right = ( f1,  0, f3 )
    //Up    = ( f4, f2, f5 )
    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
        var age = this.age + partialTicks;
        if (age >= this.delay) {
            float t = age;
            if (age <= 1 || age >= this.lifetime - 1) {
                this.alpha = t / 2.0F;
            }
            float percent = Math.abs(age / (float) lifetime);
            if (loop) {
                percent %= 1;
            } else {
                percent = Math.clamp(percent, 0, 1);
            }
            switchSpriteWithPercent(getParticleType(), percent);

            float scale = this.quadSize;

            float size = 0.25F * scale;
            renderAtCurrentPos(consumer, camera, partialTicks, size);

            this.alpha = t;
        }
    }

}
