package thaumcraft.client.fx.migrated.particles;

import com.linearity.opentc4.Color;
import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;
import thaumcraft.common.ClientFXUtils;

import static thaumcraft.client.fx.migrated.Particles.ESSENTIA_TRIAL;


public class FXEssentiaTrail extends ThaumcraftParticle {
    private final double targetX;
    private final double targetY;
    private final double targetZ;
    private final double startX;
    private final double startY;
    private final double startZ;
    private final int color;
    private final long count;
    private int countOffset;
    private float getScaleForCountOffset(int countOffset){
        if (countOffset > 5){
            return 1;
        }else {
            return countOffset * countOffset / 25.F;
        }
    }
    public int particle = 24;
    public FXEssentiaTrail(
            ClientLevel par1World, double par2, double par4, double par6,
            double tx, double ty, double tz, int color, float scale
    ){
        this(par1World,par2,par4,par6,tx,ty,tz,15,color,scale);
    }
    public FXEssentiaTrail(
            ClientLevel par1World, double par2, double par4, double par6,
            double tx, double ty, double tz,int countOffset, int color, float scale
    ) {
        super(par1World, par2, par4, par6, 0.0F, 0.0F, 0.0F);
        this.color = color;
        this.startX = par2;
        this.startY = par4;
        this.startZ = par6;
        long count = level.getGameTime() + countOffset;
        this.quadSize = (float) ((MathHelper.getPeriodic( count * 41) * 0.1F + 1.0F) * scale);//TODO:[maybe wont finished]Change 41 to performance-friendly value
        this.rCol = this.gCol = this.bCol = 0.6F;
        this.count = count;
        this.targetX = tx;
        this.targetY = ty;
        this.targetZ = tz;
        double dx = tx - this.x;
        double dy = ty - this.y;
        double dz = tz - this.z;
        int base = (int) (MathHelper.sqrt_double(dx * dx + dy * dy + dz * dz) * 30.0F);
        if (base < 1) {
            base = 1;
        }

        this.lifetime = base / 2 + this.random.nextInt(base);
        this.xd = (MathHelper.getPeriodic(count * 20) * 0.015F) + this.random.nextGaussian() * (double) 0.002F;
        this.yd = 0.1F + MathHelper.getPeriodic( count *27) * 0.01F;
        this.zd = (MathHelper.getPeriodic(count * 41) * 0.015F) + this.random.nextGaussian() * (double) 0.002F;
        Color c = new Color(color);
        float mr = (float) c.getRed() / 255.0F * 0.2F;
        float mg = (float) c.getGreen() / 255.0F * 0.2F;
        float mb = (float) c.getBlue() / 255.0F * 0.2F;
        this.rCol = (float) c.getRed() / 255.0F - mr + this.random.nextFloat() * mr;
        this.gCol = (float) c.getGreen() / 255.0F - mg + this.random.nextFloat() * mg;
        this.bCol = (float) c.getBlue() / 255.0F - mb + this.random.nextFloat() * mb;
        this.gravity = 0.2F;
        this.hasPhysics = true;
        removeIfTooFar();
    }

    @Override
    public void tick() {
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;
        if (this.age++ >= this.lifetime) {
            this.remove();
        } else {
            this.yd += 0.01 * (double) this.gravity;
            if (this.hasPhysics) {
                this.pushOutOfBlocksUnified((level,pos) -> {
                    var state = level.getBlockState(pos);
                    if (state.isAir()) {
                        return false;
                    }
                    if (!state.getBlock().defaultBlockState().isCollisionShapeFullBlock(level, pos)) {
                        return false;
                    }
                    return state.getFluidState().isEmpty();
                });
            }

            this.move(this.xd, this.yd, this.zd);
            this.xd *= 0.985;
            this.yd *= 0.985;
            this.zd *= 0.985;
            this.xd = MathHelper.clamp_float((float) this.xd, -0.05F, 0.05F);
            this.yd = MathHelper.clamp_float((float) this.yd, -0.05F, 0.05F);
            this.zd = MathHelper.clamp_float((float) this.zd, -0.05F, 0.05F);
            double dx = this.targetX - this.x;
            double dy = this.targetY - this.y;
            double dz = this.targetZ - this.z;
            double d13 = 0.01;
            double d11 = MathHelper.sqrt_double(dx * dx + dy * dy + dz * dz);
            if (d11 < (double) 2.0F) {
                this.quadSize *= 0.98F;
            }

            if (this.quadSize < 0.2F) {
                this.remove();
            } else {
                dx /= d11;
                dy /= d11;
                dz /= d11;
                this.xd += dx * (d13 / Math.min(1.0F, d11));
                this.yd += dy * (d13 / Math.min(1.0F, d11));
                this.zd += dz * (d13 / Math.min(1.0F, d11));
            }
        }
        if (this.countOffset > 1) {
            var nextTickCount = this.countOffset - 1;

            ClientFXUtils.essentiaTrailFx(this.level,
                    (int) this.startX, (int)this.startY, (int)this.startZ,
                    (int) this.targetX, (int) this.targetY, (int) this.targetZ,
                    nextTickCount>=5?0:-(5-this.countOffset),
                    this.color,
                    getScaleForCountOffset(nextTickCount)
            );
        }
        this.countOffset = -1;
    }

    //   //Right = ( f1,  0, f3 )
//   //Up    = ( f4, f2, f5 )

    @Override
    protected void setSprite() {
        switchSprite(ESSENTIA_TRIAL);
    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
        float s = (float) (MathHelper.getPeriodic( (this.age + (int)partialTicks - this.count) *16) * 0.25F + 1.0F);
        float var12 = 0.1F * this.quadSize * s;
        renderAtCurrentPos(consumer,camera,partialTicks,var12);
    }
}
