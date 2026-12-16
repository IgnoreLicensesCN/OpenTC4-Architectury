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
        var sprites = (
                (ParticleEngine.MutableSpriteSet)((ParticleEngineAccessor)(Minecraft.getInstance()).particleEngine)
                .opentc4$getSpriteSets()
                        .get(
                BuiltInRegistries.PARTICLE_TYPE.getKey(ParticleTypes.SMOKE)
        )).sprites;
        setSprite(sprites.get(
                (int) (
                        (1-Mth.clamp((this.age / (float) this.lifetime),0,1))
                                *(sprites.size()-1)
                )
        ));
        var camPos = camera.getPosition();
        var camX = camPos.x;
        var camY = camPos.y;
        var camZ = camPos.z;
//        GL11.glColor4f(1.0F, 1.0F, 1.0F, 0.66F * this.alpha);
        float r1 = (float) this.start + 720.0F * (((float) this.age + partialTicks) / (float) this.lifetime);
        float r2 = 90.0F - 180.0F * (((float) this.age + partialTicks) / (float) this.lifetime);
        float rotationVecX = -MathHelper.sin(r1 / 180.0F * (float) Math.PI) * MathHelper.cos(r2 / 180.0F * (float) Math.PI);
        float rotationVecZ = MathHelper.cos(r1 / 180.0F * (float) Math.PI) * MathHelper.cos(r2 / 180.0F * (float) Math.PI);
        float rotationVecY = -MathHelper.sin(r2 / 180.0F * (float) Math.PI);
        rotationVecX *= this.radius;
        rotationVecY *= this.radius;
        rotationVecZ *= this.radius;
        float size = 0.15F/* * this.quadSize*/;
        var renderX = this.x +  rotationVecX - camX;
        var renderY = Math.max(this.y + (double) rotationVecY, (float) this.miny + 0.1F) - camY;
        var renderZ = this.z +  rotationVecZ - camZ;
        float var16 = 1.0F;

        double px, py, pz;
        double ox, oy, oz;

        {
            if (Math.abs(renderX) < Math.abs(renderY) && Math.abs(renderX) < Math.abs(renderZ)) {
                px = 0.0F;
                py = renderZ;
                pz = -renderY;
            } else if (Math.abs(renderY) < Math.abs(renderZ)) {
                px = -renderZ;
                py = 0.0F;
                pz = renderX;
            } else {
                px = renderY;
                py = -renderX;
                pz = 0.0F;
            }
            double len = Math.sqrt(px * px + py * py + pz * pz);
            if (len > 1e-8F) {
                px *= size / len;
                py *= size / len;
                pz *= size / len;
            } else {
                return;
            }

            ox = py * renderZ - pz * renderY;
            oy = pz * renderX - px * renderZ;
            oz = px * renderY - py * renderX;
            var oLen = Math.sqrt(ox * ox + oy * oy + oz * oz);
            if (oLen > 1e-8F) {
                ox *= size / oLen;
                oy *= size / oLen;
                oz *= size / oLen;
            } else {
                return;
            }
        }

        vertexSubmitPart(consumer,
                renderX - px - ox,
                renderY - py - oy,
                renderZ - pz - oz,
                getU0(), getV1(),
                rCol, gCol, bCol, 0.66F * this.alpha);
        vertexSubmitPart(consumer,
                renderX - px + ox,
                renderY - py + oy,
                renderZ - pz + oz,
                getU1(), getV1(),
                rCol, gCol, bCol, 0.66F * this.alpha);
        vertexSubmitPart(consumer,
                renderX + px + ox,
                renderY + py + oy,
                renderZ + pz + oz,
                getU1(), getV0(),
                rCol, gCol, bCol, 0.66F * this.alpha);
        vertexSubmitPart(consumer,
                renderX + px - ox,
                renderY + py - oy,
                renderZ + pz - oz,
                getU0(),getV0(),
                rCol, gCol, bCol, 0.66F * this.alpha);
    }

    public int getFXLayer() {
        return 1;
    }

    @Override
    public void tick() {
        this.setAlphaF((float)(this.lifetime - this.age) / (float) this.lifetime);
        if (this.age++ >= this.lifetime) {
            this.setDead();
        }
    }
}
