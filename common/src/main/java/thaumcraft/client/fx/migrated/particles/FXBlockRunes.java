package thaumcraft.client.fx.migrated.particles;

import com.linearity.opentc4.mixin.client.accessors.ParticleEngineAccessor;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

import static thaumcraft.client.lib.UtilsFXMigrated.vertexConsumerDrawSimple;


public class FXBlockRunes extends ThaumcraftParticle {

//    private final int runeIndex;
    protected final Direction side = Direction.Plane.HORIZONTAL.getRandomDirection(random);
    protected final double ofy = -0.3f + random.nextFloat() * 0.6f;
    protected final double sidedOffsetX = side.getStepX()*0.5 + (side.getStepX() == 0?random.nextFloat()-0.3:0);
    protected final double sidedOffsetZ = side.getStepZ()*0.5 + (side.getStepZ() == 0?random.nextFloat()-0.3:0);
    protected final double[/*4*/][/*3*/] quadBase;
    protected final double[][] quadWithOffsetCache = new double[4][3];
    {
        float half = 0.3f * (1.0f + (float) random.nextGaussian() * 0.1f) * 0.5f;
        var rot = new Quaternionf()
                .rotateY(-getHorizontalRotationRadFor(side))
                .rotateZ(DEG_90_RAD);

        Vector3f v = new Vector3f();
        double[][] quad = new double[4][3];
        float[][] base = {
                {-half,  half, 0f},
                { half,  half, 0f},
                { half, -half, 0f},
                {-half, -half, 0f}
        };
        for (int i = 0; i < 4; i++) {
            v.set(base[i][0], base[i][1], base[i][2]);
            rot.transform(v);
            quad[i][0] = v.x /*+ pushX*/ /*+ ofx*/;
            quad[i][1] = v.y /*+ pushY*/;
            quad[i][2] = v.z /*+ pushZ*/ /*- 0.51*/;
        }
        quadBase = quad;
    }

    public FXBlockRunes(
            ClientLevel level, double x, double y, double z,
            float r, float g, float b, int multiplier
    ) {
        this(level, x, y, z, r, g, b, multiplier, null, 0.F, 0.F, 0.F);
    }

    public FXBlockRunes(
            ClientLevel level, double x, double y, double z,
            float r, float g, float b, int multiplier,
            SpriteSet sprites
    ) {
        this(level, x, y, z, r, g, b, multiplier, sprites, 0.F, 0.F, 0.F);
    }

    public FXBlockRunes(
            ClientLevel level, double x, double y, double z,
            float r, float g, float b, int multiplier,
            SpriteSet sprites,
            double dx, double dy, double dz
    ) {
        super(level, x, y, z, dx, dy, dz);
        this.x += sidedOffsetX;
        this.y += ofy;
        this.z += sidedOffsetZ;
        this.rCol = r;
        this.gCol = g;
        this.bCol = b;
        this.setParticleSpeed(0, 0, 0);
        this.lifetime = 3 * multiplier;
        this.alpha = 0f;
    }

    @Override
    protected void setSprite(){
        this.setSprite(((ParticleEngineAccessor) Minecraft.getInstance().particleEngine)
                .opentc4$getSpriteSets().get(
                        BuiltInRegistries.PARTICLE_TYPE.getKey(ParticleTypes.ENCHANT)
                ).get(PARTICLE_THREAD_LOCAL_RANDOM.get()));
    }

    @Override
    public void tick() {
        this.yo = this.y;
        if (this.age++ >= this.lifetime) {
            this.remove();
            return;
        }

        // alpha 渐入 / 渐出
        float threshold = this.lifetime / 5f;
        if (this.age <= threshold) {
            this.alpha = this.age / threshold;
        } else {
            this.alpha = (this.lifetime - this.age) / (float) this.lifetime;
        }
        this.yd -= 0.04F * this.gravity;
        this.y += this.yd;
    }


    @Override
    protected int getLightColor(float partialTicks) {
        return 0xF000F0;
    }


    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
        Vec3 camPos = camera.getPosition();
        for (int i = 0; i < quadBase.length; i++) {
            System.arraycopy(quadBase[i], 0, quadWithOffsetCache[i], 0, quadBase[i].length);
        }
        for (var v:quadWithOffsetCache){
            v[0] += x - camPos.x;
            v[1] += Mth.lerp(partialTicks, yo, y) - camPos.y;
            v[2] += z - camPos.z;
        }

        vertexConsumerDrawSimple(
                buffer,quadWithOffsetCache,
                sprite.getU0(),sprite.getU1(),sprite.getV0(),sprite.getV1(),
                rCol,gCol, bCol,
                alpha * 0.5F
        );
    }

}
