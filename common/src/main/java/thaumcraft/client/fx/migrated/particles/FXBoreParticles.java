package thaumcraft.client.fx.migrated.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.particle.*;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import thaumcraft.api.rendering.ItemColorOwner;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;

public class FXBoreParticles extends ThaumcraftParticle {
    private final Block blockInstance;
    private final Item itemInstance;
    private final Direction side;
    private final double targetX;
    private final double targetY;
    private final double targetZ;

    public FXBoreParticles(ClientLevel level, double x, double y, double z,
                           double tx, double ty, double tz,
                           Block block, Direction side){

        this(level, x, y, z, tx, ty, tz, block, side, null);
    }
    public FXBoreParticles(ClientLevel level, double x, double y, double z,
                           double tx, double ty, double tz,
                           Block block, Direction side,
                           @Nullable SpriteSet sprites) {
        super(level, x, y, z, 0, 0, 0);
        this.side = side;
        this.blockInstance = block;
        this.itemInstance = null;
//        this.metadata = meta;

        this.targetX = tx;
        this.targetY = ty;
        this.targetZ = tz;

        this.quadSize *= 0.4F + random.nextFloat() * 0.3F;

        // 设置颜色为中灰
        this.rCol = this.gCol = this.bCol = 0.6f;

        // 速度微扰
        float f3 = 0.01F;
        this.xd = random.nextGaussian() * f3;
        this.yd = random.nextGaussian() * f3;
        this.zd = random.nextGaussian() * f3;

        double dx = tx - this.x;
        double dy = ty - this.y;
        double dz = tz - this.z;
        int base = (int)(Math.sqrt(dx * dx + dy * dy + dz * dz) * 3.0);
        if (base < 1) base = 1;
        this.lifetime = base / 2 + random.nextInt(base);

        if (sprites != null) {
            this.pickSprite(sprites);
        }else {
            setSprite();
        }
        removeIfTooFar();
    }

    public FXBoreParticles(ClientLevel level, double x, double y, double z,
                           double tx, double ty, double tz,
                           Item item, Direction side){
        this(level, x, y, z, tx, ty, tz, item, side, null);
    }
    public FXBoreParticles(ClientLevel level, double x, double y, double z,
                           double tx, double ty, double tz,
                           Item item, Direction side,
                           @Nullable SpriteSet sprites) {
        super(level, x, y, z, 0, 0, 0);
        this.blockInstance = null;
        this.itemInstance = item;
        this.side = side;
        this.targetX = tx;
        this.targetY = ty;
        this.targetZ = tz;

        this.quadSize *= 0.4F + random.nextFloat() * 0.3F;

        this.rCol = this.gCol = this.bCol = 0.6f;

        float f3 = 0.01F;
        this.xd = random.nextGaussian() * f3;
        this.yd = random.nextGaussian() * f3;
        this.zd = random.nextGaussian() * f3;

        double dx = tx - this.x;
        double dy = ty - this.y;
        double dz = tz - this.z;
        int base = (int)(Math.sqrt(dx * dx + dy * dy + dz * dz) * 3.0);
        if (base < 1) base = 1;
        this.lifetime = base / 2 + random.nextInt(base);

        if (sprites != null) {
            this.pickSprite(sprites);
        }else {
            setSprite();
        }
        removeIfTooFar();
    }

    @Override
    public void tick() {
        // 保存上一帧位置
        this.xo = this.x;
        this.yo = this.y;
        this.zo = this.z;

        // 年龄判断
        if (++this.age >= this.lifetime
                || (Math.floor(this.x) == Math.floor(this.targetX)
                && Math.floor(this.y) == Math.floor(this.targetY)
                && Math.floor(this.z) == Math.floor(this.targetZ))) {
            this.remove();
            return;
        }

        // 推出方块（noClip = false）
        if (!this.hasPhysics) {
            // 这里可以调用你实现的 pushOutOfBlocksUnified 或类似方法
            pushOutOfBlocksUnified((level,pos) -> {
                // pos 是 BlockPos
                boolean notAir = !level.getBlockState(pos).isAir();
                boolean noLiquid = level.getFluidState(pos).isEmpty();
                return notAir && noLiquid;
            });
        }

        // 移动
        move(this.xd, this.yd, this.zd);

        // 阻力
        this.xd *= 0.985;
        this.yd *= 0.985;
        this.zd *= 0.985;

        // 朝目标加速
        double dx = this.targetX - this.x;
        double dy = this.targetY - this.y;
        double dz = this.targetZ - this.z;
        double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
        double speed = 0.3;

        if (distance < 4.0) {
            this.quadSize *= 0.9f; // 对应 particleScale *= 0.9F
            speed = 0.6;
        }

        dx /= distance;
        dy /= distance;
        dz /= distance;

        this.xd += dx * speed;
        this.yd += dy * speed;
        this.zd += dz * speed;

        // 限制最大速度
        this.xd = Mth.clamp((float) this.xd, -0.35f, 0.35f);
        this.yd = Mth.clamp((float) this.yd, -0.35f, 0.35f);
        this.zd = Mth.clamp((float) this.zd, -0.35f, 0.35f);
    }

    public FXBoreParticles applyColourMultiplier(int x, int y, int z) {
        if (blockInstance != null) {
            var pos = new BlockPos(x, y, z);
            BlockState state = level.getBlockState(pos);
            if (state.getBlock() == blockInstance) {
                int color = Minecraft.getInstance().getBlockColors().getColor(state,level,pos);
                this.rCol *= (color >> 16 & 255) / 255f;
                this.gCol *= (color >> 8 & 255) / 255f;
                this.bCol *= (color & 255) / 255f;
            }
        } else if (itemInstance != null && itemInstance instanceof ItemColorOwner colorOwner) {
            var color = colorOwner.opentc4$getColorFromItemStack(itemInstance.getDefaultInstance());
            if (color != null) {
                this.rCol *= (color >> 16 & 255) / 255f;
                this.gCol *= (color >> 8 & 255) / 255f;
                this.bCol *= (color & 255) / 255f;
            }
        }
        return this;
    }

    @Override
    protected void setSprite() {
        if (this.blockInstance != null) {
            var texture = Minecraft.getInstance().getBlockRenderer().getBlockModelShaper().getBlockModel(blockInstance.defaultBlockState()).getParticleIcon();
            setSprite(texture);
        } else if (this.itemInstance != null) {
            var itemModel = Minecraft.getInstance().getItemRenderer().getItemModelShaper().getItemModel(this.itemInstance);
            if (itemModel != null) {
                this.setSprite(itemModel.getParticleIcon());
            }
        }
    }

    //    @Override
//    public @NotNull ParticleRenderType getRenderType() {
//        return ParticleRenderType.PARTICLE_SHEET_OPAQUE;
//    }

    private final Matrix4f cacheMatrix = new Matrix4f();
    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
        this.alpha = 1;
        float size = 0.1f * quadSize;
        renderAtCurrentPos(buffer,camera,partialTicks,size);
    }



}
