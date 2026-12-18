package thaumcraft.client.fx.migrated.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

import static thaumcraft.client.fx.migrated.Particles.BUBBLE;
import static thaumcraft.client.fx.migrated.Particles.PARTICLE_SPRITE;

public class FXSlimyBubble extends ThaumcraftParticle {
    public FXSlimyBubble(ClientLevel world, double d, double d1, double d2, float f) {
        super(world, d, d1, d2, 0.0F, 0.0F, 0.0F);
        this.rCol = 1.0F;
        this.gCol = 1.0F;
        this.bCol = 1.0F;
        this.gravity = 0.0F;
        this.xd = this.yd = this.zd = 0.0F;
        this.quadSize = f;
        this.lifetime = 15 + world.getRandom()
                .nextInt(5);
        this.hasPhysics = true;
        this.setSize(0.01F, 0.01F);
        this.setSprite(PARTICLE_SPRITE);
    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
        float var12 = this.quadSize;
        var age = this.age + partialTicks;
        var particlePercent = 0F;
        if (age - 1 < 6) {
            particlePercent = age / (2 * lifetime);
        } else if (age < this.lifetime - 4) {
            particlePercent = 0.5F + age % 4 / (2 * lifetime);
        } else {
            particlePercent = 1 - (this.lifetime - age) / (2 * lifetime);
        }
        switchSpriteWithPercent(BUBBLE, particlePercent);
        renderAtCurrentPos(consumer, camera, partialTicks, var12);
    }

    public int getFXLayer() {
        return 1;
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ >= this.lifetime) {
            this.setDead();
        }

        if (this.age - 1 < 6) {
            if (this.age == 5) {
                this.y += 0.1;
            }
        } else if (this.age < this.lifetime - 4) {
            this.yd += 0.005;
        } else {
            this.yd /= 2.0F;
        }

        this.y += this.yd;
    }

}
