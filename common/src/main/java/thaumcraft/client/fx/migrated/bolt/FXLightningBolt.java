package thaumcraft.client.fx.migrated.bolt;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.OpenTC4CommonProxy;
import com.mojang.blaze3d.vertex.VertexConsumer;
import lombok.Setter;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.Vec3;
import org.lwjgl.opengl.GL11;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;
import thaumcraft.client.fx.migrated.Vector3f;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

import static thaumcraft.client.fx.migrated.Particles.LIGHTING_BOLT_LARGE;
import static thaumcraft.client.fx.migrated.Particles.LIGHTING_BOLT_SMALL;
import static thaumcraft.client.lib.UtilsFXMigrated.vertexSubmitPart;

public class FXLightningBolt extends ThaumcraftParticle {

    //        this.ctx.type = type;
    @Setter
    private int type = 0;
    @Setter
    private float width = 0.03F;
    private final int lifeSpeed;
    private final BoltNode firstNode;
    private final BoltNode firstToTargetNode;
    private final Vec3 targetPos;
    private final double multiplier;
    private final double length;


    public FXLightningBolt(ClientLevel world, Entity detonator, Entity target, long seed) {
        this(world, detonator, target, seed, 1);
    }

    public FXLightningBolt(ClientLevel world, Entity detonator, Entity target, long seed, int speed) {
        this(world, detonator.getEyePosition(), target.getEyePosition(), seed, speed);
    }

    public FXLightningBolt(ClientLevel world, BlockEntity detonator, Entity target, long seed) {
        this(world, detonator.getBlockPos().getCenter(), target.getEyePosition(), seed, 1);
    }

    public FXLightningBolt(ClientLevel world, Vec3 startPos, Vec3 targetPos, long seed, int lifeSpeed) {
        this(world, startPos.x, startPos.y, startPos.z, targetPos.x, targetPos.y, targetPos.z, seed, 3, 1, lifeSpeed);
    }

    public FXLightningBolt(ClientLevel world, double x1, double y1, double z1, double x, double y, double z, long seed, int duration, float multi) {
        this(world, x1, y1, z1, x, y, z, seed, duration, multi, 1);
    }


    public FXLightningBolt(ClientLevel world, double x1, double y1, double z1, double x, double y, double z, long seed, int duration) {
        this(world, x1, y1, z1, x, y, z, seed, duration, 1, 1);
    }

    public FXLightningBolt(ClientLevel world, double x1, double y1, double z1, double x, double y, double z, long seed, int duration, float multi, int lifeSpeed) {
        super(world, x1, y1, z1, 0.0F, 0.0F, 0.0F);

        this.firstNode = new BoltNode(
                (float) x1, (float) y1, (float) z1,
                (float) x1, (float) y1 + 1F, (float) z1,
                0.1F, 0
        );
        this.firstToTargetNode = new BoltNode(
                (float) x1, (float) y1, (float) z1,
                (float) x1, (float) y1 + 1F, (float) z1,
                0.1F, 0
        );
        this.targetPos = new Vec3(x, y, z);
        this.setVelocity(0.0F, 0.0F, 0.0F);
        this.lifetime = duration + this.random.nextInt(duration)/* - duration / 2*/;
        this.lifeSpeed = lifeSpeed;
        this.multiplier = multi;
        this.length = targetPos.subtract(x1, y1, z1).length();
        defaultFractal();
    }

    public FXLightningBolt(ClientLevel world, BlockEntity detonator, double x, double y, double z, long seed) {
        this(world, detonator.getBlockPos().getCenter().x, detonator.getBlockPos().getCenter().y, detonator.getBlockPos().getCenter().z, x, y, z, seed, 3, 1, 1);
    }

    private static final float[][] ARGS = {
            {2, 1 / 8F, 0.7F, 0.1F, 45},
            {2, 1 / 12F, 0.5F, 0.1F, 50},
            {2, 1 / 17F, 0.5F, 0.1F, 55},
//            {2, 1 / 23F, 0.5F, 0.1F, 60},
            {2, 1 / 30F, 0, 0, 0.0F},
            {2, 1 / 34F, 0, 0, 0},
            {2, 1 / 40F, 0, 0, 0},
    };

    public void defaultFractal() {
//        this.fractal(2, this.length * this.multiplier / 8.0F, 0.7F, 0.1F, 45.0F);
//        this.fractal(2, this.length * this.multiplier / 12.0F, 0.5F, 0.1F, 50.0F);
//        this.fractal(2, this.length * this.multiplier / 17.0F, 0.5F, 0.1F, 55.0F);
//        this.fractal(2, this.length * this.multiplier / 23.0F, 0.5F, 0.1F, 60.0F);
//        this.fractal(2, this.length * this.multiplier / 30.0F, 0.0F, 0.0F, 0.0F);
//        this.fractal(2, this.length * this.multiplier / 34.0F, 0.0F, 0.0F, 0.0F);
//        this.fractal(2, this.length * this.multiplier / 40.0F, 0.0F, 0.0F, 0.0F);
        List<List<BoltNode>> listA = new ArrayList<>();
        listA.add(List.of(firstNode));
        List<List<BoltNode>> listB = new ArrayList<>();
        for (float[] argsCurrent : ARGS) {
            for (var nodes : listA) {
                for (var node : nodes) {
                    node.growWithoutTarget(
                            random,
                            (int) argsCurrent[0], (float) (length * this.multiplier * argsCurrent[1]), argsCurrent[2], argsCurrent[3], argsCurrent[4]
                    );
                    if (!node.children.isEmpty()) {
                        listB.add(node.children);
                    }
                }
            }
            var temp = listA;
            listA = listB;
            listB = temp;
            listB.clear();
        }

        listA.clear();
        listA.add(List.of(firstToTargetNode));
        for (float[] argsCurrent : ARGS) {
            for (var nodes : listA) {
                if (nodes.isEmpty()) {
                    continue;
                }
                for (var node : nodes) {
                    node.growWithTarget(
                            random,
                            (int) argsCurrent[0], (float) (length * this.multiplier * argsCurrent[1]), argsCurrent[2], argsCurrent[3], argsCurrent[4],
                            targetPos,1
                    );
                    if (!node.children.isEmpty()) {
                        listB.add(node.children);
                    }
                }
            }
            var temp = listA;
            listA = listB;
            listB = temp;
            listB.clear();
        }
//        System.out.println("========");
//        System.out.println(firstNode);
//        System.out.println(firstToTargetNode);
    }

    public void finalizeBolt() {
//        this.ctx.finalizeBolt();
        Minecraft.getInstance().particleEngine.add(this);
    }

    @Override
    public void tick() {
        this.age += this.lifeSpeed;
        if (this.age >= this.lifetime) {
            this.setDead();
        }
    }

    public static final AtomicInteger c =  new AtomicInteger(0);
    private void renderSingleBolt(
            BoltNode node,
            VertexConsumer consumer,
            float partialframe,
            boolean isBigBall,
            float mainalpha,
            Camera camera,
            boolean isFirst
    ) {
        var camPos = camera.getPosition();
        var camX = camPos.x;
        var camY = camPos.y;
        var camZ = camPos.z;
        var startX = node.startX - camX;
        var startY = node.startY - camY;
        var startZ = node.startZ - camZ;
        var endX = node.endX - camX;
        var endY = node.endY - camY;
        var endZ = node.endZ - camZ;
//        i j k
//      sX sY sZ
//      eX eY eZ
        var crossX = startY * endZ - startZ * endY;
        var crossY = - startX * endZ + startZ * endX;
        var crossZ = startX * endY - startY * endX;
        var crossSizeSqr = crossX * crossX + crossY * crossY + crossZ * crossZ;
        if (crossSizeSqr<10E-8){return;}
        var width = this.width * (1.0F + node.light);
        crossSizeSqr = width * (1.0F + node.light)/Math.sqrt(crossSizeSqr);
        crossX *= crossSizeSqr;
        crossY *= crossSizeSqr;
        crossZ *= crossSizeSqr;
        var uMid = (getU0() + getU1())/2;
        var vMin = Math.min(getV0(), getV1());
        var vMax = Math.max(getV0(), getV1());
        vertexSubmitPart(consumer, endX - crossX,endY - crossY,endZ - crossZ, uMid, vMin, rCol, gCol, bCol, alpha);
        vertexSubmitPart(consumer, startX - crossX,startY - crossY,startZ - crossZ, uMid, vMin, rCol, gCol, bCol, alpha);
        vertexSubmitPart(consumer, startX + crossX,startY + crossY,startZ + crossZ, uMid, vMax, rCol, gCol, bCol, alpha);
        vertexSubmitPart(consumer, endX + crossX,endY + crossY,endZ + crossZ, uMid, vMax, rCol, gCol, bCol, alpha);

//        vertexSubmitPart(consumer, rx2 - diff2.x, ry2 - diff2.y, rz2 - diff2.z, 0.5F, 0.0F, this.rCol, this.gCol, this.bCol, mainalpha * rendersegment.light);
//        vertexSubmitPart(consumer, rx1 - diff1.x, ry1 - diff1.y, rz1 - diff1.z, 0.5F, 0.0F, this.rCol, this.gCol, this.bCol, mainalpha * rendersegment.light);
//        vertexSubmitPart(consumer, rx1 + diff1.x, ry1 + diff1.y, rz1 + diff1.z, 0.5F, 1.0F, this.rCol, this.gCol, this.bCol, mainalpha * rendersegment.light);
//        vertexSubmitPart(consumer, rx2 + diff2.x, ry2 + diff2.y, rz2 + diff2.z, 0.5F, 1.0F, this.rCol, this.gCol, this.bCol, mainalpha * rendersegment.light);
        if (node.children.isEmpty()) {
            var roundedX = endX + (endX - startX)*width;
            var roundedY = endY + (endY - startY)*width;
            var roundedZ = endZ + (endZ - startZ)*width;
            float rx3 = (float) (roundedX);
            float ry3 = (float) (roundedY);
            float rz3 = (float) (roundedZ);

            vertexSubmitPart(consumer, rx3 - crossX, ry3 - crossY, rz3 - crossZ, uMid, vMin, this.rCol, this.gCol, this.bCol, mainalpha);
            vertexSubmitPart(consumer, endX - crossX, endY - crossY, endZ - crossZ, uMid, vMin, this.rCol, this.gCol, this.bCol, mainalpha);
            vertexSubmitPart(consumer, endX + crossX, endY + crossY, endZ + crossZ, uMid, vMax, this.rCol, this.gCol, this.bCol, mainalpha);
            vertexSubmitPart(consumer, rx3 + crossX, ry3 + crossY, rz3 + crossZ, uMid, vMax, this.rCol, this.gCol, this.bCol, mainalpha);
        }
//
//        if (isFirst) {
//            Vector3f roundend = rendersegment.startpoint.point.copy()
//                    .sub(rendersegment.diff.copy()
//                            .normalize()
//                            .scale(width));
//            float rx3 = (float) ((double) roundend.x - interpPosX);
//            float ry3 = (float) ((double) roundend.y - interpPosY);
//            float rz3 = (float) ((double) roundend.z - interpPosZ);
//            vertexSubmitPart(consumer, rx1 - diff1.x, ry1 - diff1.y, rz1 - diff1.z, 0.5F, 0.0F, this.rCol, this.gCol, this.bCol, mainalpha * rendersegment.light);
//            vertexSubmitPart(consumer, rx3 - diff1.x, ry3 - diff1.y, rz3 - diff1.z, 0.5F, 0.0F, this.rCol, this.gCol, this.bCol, mainalpha * rendersegment.light);
//            vertexSubmitPart(consumer, rx3 + diff1.x, ry3 + diff1.y, rz3 + diff1.z, 0.5F, 1.0F, this.rCol, this.gCol, this.bCol, mainalpha * rendersegment.light);
//            vertexSubmitPart(consumer, rx1 + diff1.x, ry1 + diff1.y, rz1 + diff1.z, 0.5F, 1.0F, this.rCol, this.gCol, this.bCol, mainalpha * rendersegment.light);
//
//        }
    }


    private void renderBolts(
            VertexConsumer consumer,
            float partialframe,
            boolean isBigBall,
            float mainalpha,
            Camera camera
    ) {

//        Vector3f playervec = new Vector3f(sinyaw * -cospitch, -cossinpitch / cosyaw, cosyaw * cospitch);
        float boltage = this.age >= 0 ? (float) this.age / (float) this.lifetime : 0.0F;
        if (isBigBall) {
            mainalpha *= (1.0F - boltage) * 0.4F;
        } else {
            mainalpha *= 1.0F - boltage * 0.5F;
        }
        var scaledLength = this.length * 3.0F;
        var lifetimePercent = (this.age + partialframe / (float) this.lifetime);

        float t = Mth.clamp(lifetimePercent, 0.0F, 1.0F);
        int windowLen = 15;

        float rawStart = -windowLen + t * (windowLen);
        float rawEnd = rawStart + windowLen;

        int renderDepthUpperBound = (int) rawEnd;

        Queue<List<BoltNode>> queue = new LinkedList<>();
        queue.add(List.of(isBigBall ? firstToTargetNode : firstNode));
        boolean first = true;
        outer:
        while (queue.peek() != null) {
            var nodes = queue.poll();
            for (var node : nodes) {
                if (node.depth > renderDepthUpperBound) {
                    break;
                }
                renderSingleBolt(node, consumer, partialframe, isBigBall, mainalpha, camera, first);
                first = false;
                if (!node.children.isEmpty()) {
                    queue.add(node.children);
                }
            }
        }
    }

    @Override
    public void render(VertexConsumer consumer, Camera camera, float partialTicks) {
        if (removeIfTooFar()) {
            return;
        }

        this.rCol = this.gCol = this.bCol = 1.0F;
        float ma = 1.0F;
        switch (this.type) {
            case 0:
                this.rCol = 0.6F;
                this.gCol = 0.3F;
                this.bCol = 0.6F;
                GL11.glBlendFunc(770, 1);
                break;
            case 1:
                this.rCol = 0.6F;
                this.gCol = 0.6F;
                this.bCol = 0.1F;
                GL11.glBlendFunc(770, 1);
                break;
            case 2:
                this.rCol = 0.1F;
                this.gCol = 0.1F;
                this.bCol = 0.6F;
                GL11.glBlendFunc(770, 1);
                break;
            case 3:
                this.rCol = 0.1F;
                this.gCol = 1.0F;
                this.bCol = 0.1F;
                GL11.glBlendFunc(770, 1);
                break;
            case 4:
                this.rCol = 0.6F;
                this.gCol = 0.1F;
                this.bCol = 0.1F;
                GL11.glBlendFunc(770, 1);
                break;
            case 5:
                this.rCol = 0.6F;
                this.gCol = 0.2F;
                this.bCol = 0.6F;
                GL11.glBlendFunc(770, 771);
                break;
            case 6:
                this.rCol = 0.75F;
                this.gCol = 1.0F;
                this.bCol = 1.0F;
                ma = 0.2F;
                GL11.glBlendFunc(770, 771);
        }

        switchSprite(LIGHTING_BOLT_LARGE);
//        tessellator.startDrawingQuads();
//        tessellator.setBrightness(15728880);
        this.renderBolts(consumer, partialTicks, true, ma, camera);
//        tessellator.draw();
        switch (this.type) {
            case 0:
                this.rCol = 1.0F;
                this.gCol = 0.6F;
                this.bCol = 1.0F;
                break;
            case 1:
                this.rCol = 1.0F;
                this.gCol = 1.0F;
                this.bCol = 0.1F;
                break;
            case 2:
                this.rCol = 0.1F;
                this.gCol = 0.1F;
                this.bCol = 1.0F;
                break;
            case 3:
                this.rCol = 0.1F;
                this.gCol = 0.6F;
                this.bCol = 0.1F;
                break;
            case 4:
                this.rCol = 1.0F;
                this.gCol = 0.1F;
                this.bCol = 0.1F;
                break;
            case 5:
                this.rCol = 0.0F;
                this.gCol = 0.0F;
                this.bCol = 0.0F;
                GL11.glBlendFunc(770, 771);
                break;
            case 6:
                this.rCol = 0.75F;
                this.gCol = 1.0F;
                this.bCol = 1.0F;
                ma = 0.2F;
                GL11.glBlendFunc(770, 771);
        }

        switchSprite(LIGHTING_BOLT_SMALL);
        this.renderBolts(consumer, partialTicks, false, ma, camera);
    }

//    @Override
//    public @NotNull ParticleRenderType getRenderType() {
//        return ParticleRenderType.CUSTOM;
//    }
}
