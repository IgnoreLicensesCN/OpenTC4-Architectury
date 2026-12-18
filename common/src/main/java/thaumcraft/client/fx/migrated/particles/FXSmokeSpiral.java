package thaumcraft.client.fx.migrated.particles;

import com.linearity.opentc4.mixin.client.accessors.ParticleEngineAccessor;
import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

import static thaumcraft.client.fx.migrated.Particles.PARTICLE_SPRITE;
import static thaumcraft.client.fx.migrated.Particles.SMOKE_SPIRAL;
import static thaumcraft.client.lib.UtilsFXMigrated.vertexSubmitPart;

public class FXSmokeSpiral extends ThaumcraftParticle {
    private final float radius;
    private final int start;
    private final int miny;

    public FXSmokeSpiral(ClientLevel world, double d, double d1, double d2, float radius, int start, int miny) {
        super(world, d, d1, d2, 0.0F, 0.0F, 0.0F);
        this.gravity = -0.01F;
        this.xd = this.yd = this.zd = 0.0F;
//        this.quadSize *= 1.0F;
        this.lifetime = 20 + world.getRandom()
                .nextInt(10);
        this.hasPhysics = true;
        this.setSize(0.01F, 0.01F);
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        this.radius = radius;
        this.start = start;
        this.miny = miny;
//        this.setSprite(PARTICLE_SPRITE);
    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
        switchSpriteWithPercent(SMOKE_SPIRAL, (1-Mth.clamp((this.age / (float) this.lifetime),0,1)));
        var camPos = camera.getPosition();
        var camX = camPos.x;
        var camY = camPos.y;
        var camZ = camPos.z;
//        GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.66F * this.alpha);
        var age = this.age + partialTicks;
        float r1 = (float) this.start + 720.0F * (age / (float) this.lifetime);
        float r2 = 90.0F - 180.0F * (age / (float) this.lifetime);
        float rotationVecX = -MathHelper.sin(r1 / 180.0F * (float) Math.PI) * MathHelper.cos(r2 / 180.0F * (float) Math.PI);
        float rotationVecZ = MathHelper.cos(r1 / 180.0F * (float) Math.PI) * MathHelper.cos(r2 / 180.0F * (float) Math.PI);
        float rotationVecY = -MathHelper.sin(r2 / 180.0F * (float) Math.PI);
        rotationVecX *= this.radius;
        rotationVecY *= this.radius;
        rotationVecZ *= this.radius;
        float size = /*0.15F **/ this.quadSize;
        var renderX = this.x +  rotationVecX - camX;
        var renderY = Math.max(this.y + (double) rotationVecY, (float) this.miny + 0.1F) - camY;
        var renderZ = this.z +  rotationVecZ - camZ;

        renderAtCurrentPos(consumer, size,renderX,renderY,renderZ,this.rCol,this.gCol,this.bCol,this.alpha*0.66F);
    }

    @Override
    public void tick() {
        this.setAlphaF((float)(this.lifetime - this.age) / (float) this.lifetime);
        if (this.age++ >= this.lifetime) {
            this.setDead();
        }
    }
}
