package thaumcraft.client.fx.migrated.bolt;

import com.linearity.annotations.forvalue.RadianValue;
import com.linearity.opentc4.annotations.forvalue.DegreeValue;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.ArrayList;
import java.util.List;

public class BoltNode {
    private static final ThreadLocal<float[]> STORER = ThreadLocal.withInitial(() -> new float[]{0, 0, 0});
    public final float startX;
    public final float startY;
    public final float startZ;

    public final float endX;
    public final float endY;
    public final float endZ;

    public final float light;
    public final int depth;
    public final List<BoltNode> children = new ArrayList<>();

    public BoltNode(
            float startX, float startY, float startZ,
            float endX, float endY, float endZ,
            float light, int depth) {
        this.startX = startX;
        this.startY = startY;
        this.startZ = startZ;
        this.endX = endX;
        this.endY = endY;
        this.endZ = endZ;
        this.light = light;
        this.depth = depth;
    }

    private static final float TO_TARGET_DRAG = 0.25F;

    public void growWithoutTarget(
            RandomSource random,
            int splits,
            float splitOffsetLength,
            float anotherSplitChance,
            float splitLength,
            @DegreeValue float splitAngleLimit
    ) {
        splitAngleLimit *= Mth.DEG_TO_RAD;
        var diffX = endX - startX;
        var diffY = endY - startY;
        var diffZ = endZ - startZ;
        float len/*sqr now*/ = diffX * diffX + diffY * diffY + diffZ * diffZ;
        if (len <= 1e-8F) {
            return;
        }
        len = Mth.sqrt(len);
        diffX = diffX / len;
        diffY = diffY / len;
        diffZ = diffZ / len;

        forkWithNormalizedForwardVec(
                diffX, diffY, diffZ,
                random, splits, splitOffsetLength, anotherSplitChance, splitLength, splitAngleLimit
        );
    }

    protected void forkWithNormalizedForwardVec(
            float forwardX, float forwardY, float forwardZ,
            RandomSource random,
            int splits,
            float splitOffsetLength,
            float anotherSplitChance,
            float splitLength,
            @RadianValue float splitAngleLimit
    ) {
//        OpenTC4.LOGGER.info("{} {} {} {} {}",splits, splitOffsetLength, anotherSplitChance, splitLength, splitAngleLimit,new Exception());
        if (splitOffsetLength == 0){
            return;
        }
        int count = Math.max(1, splits);
//        OpenTC4.LOGGER.info("{}",count);
        for (int i = 1; i <= count; i++) {
            if (random.nextFloat() > anotherSplitChance) {
                continue;
            }
            float t = (float) i / count;
            var nextX = endX;
            var nextY = endY;
            var nextZ = endZ;
            randomPerpendicularOffset(random, forwardX, forwardY, forwardZ, splitAngleLimit);
            var offsetResult = STORER.get();

//                OpenTC4.LOGGER.info("{}",offsetResult);
            if (offsetResult[0] == 0 && offsetResult[1] == 0 && offsetResult[2] == 0) {
                continue;
            }
            nextX += forwardX * splitLength + offsetResult[0] * (2*random.nextFloat()-1)*splitOffsetLength;
            nextY += forwardY * splitLength + offsetResult[1] * (2*random.nextFloat()-1)*splitOffsetLength;
            nextZ += forwardZ * splitLength + offsetResult[2] * (2*random.nextFloat()-1)*splitOffsetLength;

//            OpenTC4.LOGGER.info("{} {} {}",nextX, nextY, nextZ);
            this.children.add(new BoltNode(
                    endX, endY, endZ,
                    nextX, nextY, nextZ,
                    this.light, depth + 1
            ));
//                maybeSpawnBranch(random, sub, prevPos, nextPos, len, splitchance, splitlength, splitangle, segProgress);
        }
    }

    public void/*reached target*/ growWithTarget(
            RandomSource random,
            int splits,
            float splitOffsetLength,
            float anotherSplitChance,
            float splitLength,
            float splitAngleLimit,
            Vec3 target,
            double reachDistanceSqr
    ) {
        splitAngleLimit *= Mth.DEG_TO_RAD;
        var diffX = (float) target.x - endX;
        var diffY = (float) target.y - endY;
        var diffZ = (float) target.z - endZ;
        float len/*sqr now*/ = diffX * diffX + diffY * diffY + diffZ * diffZ;
        if (len <10E-10F) {
            return;
        }
        if (len <= reachDistanceSqr || len < 10E-8){
            children.add(new BoltNode(
                    endX,endY,endZ,
                    (float)target.x,(float)target.y,(float)target.z,
                    light,depth+1
            ));
            return;
        }
        len = Mth.sqrt(len);
        diffX = diffX / len;
        diffY = diffY / len;
        diffZ = diffZ / len;

        forkWithNormalizedForwardVec(
                diffX, diffY, diffZ,
                random, splits, splitOffsetLength, anotherSplitChance, splitLength, splitAngleLimit
        );
    }

    protected void maybeSpawnBranch(
            RandomSource random,
            BoltNode sub,
            float prevX,
            float prevY,
            float prevZ,
            float nextX,
            float nextY,
            float nextZ,
            float totalDist,
            float splitchance,
            float splitlength,
            float splitOffsetLength,
            float segProgress
    ) {

    }

    protected static void randomPerpendicularOffset(RandomSource random, float dirX, float dirY, float dirZ,@RadianValue float angleLimit) {
        var axisX = dirX;
        var axisY = dirY;
        var axisZ = dirZ;
        float axisSqr = axisX * axisX + axisY * axisY + axisZ * axisZ;
        if (axisSqr <= 1e-8F) {
            axisX = 0;
            axisY = 1;
            axisZ = 0;
        } else {
            var length = Mth.sqrt(axisSqr);
            axisX /= length;
            axisY /= length;
            axisZ /= length;
        }
        randomPerpendicularOffsetNormalized(random, axisX, axisY, axisZ, angleLimit);
    }

    private static void randomPerpendicularOffsetNormalized(
            RandomSource random,
            float axisX, float axisY, float axisZ,
            float angleLimit
    ) {
        //findPerpendicular inlined
        {
            float swapper;
            if (axisY < 0.9F) {
//                xyz
//                010
//                -z,0,x
                swapper = axisX;
                axisX = -axisZ;
                axisZ = swapper;
                axisY = 0;
            } else {
//                xyz
//                100
//                -,-z,y
                axisX = 0;
                swapper = axisY;
                axisY = -axisZ;
                axisZ = swapper;
            }
        }
        var perpSqr = axisX * axisX + axisY * axisY + axisZ * axisZ;
        if (perpSqr <= 1e-8F) {
            var toClear = STORER.get();
            toClear[0] = 0;
            toClear[1] = 0;
            toClear[2] = 0;
            return;
        }
        //normalize
        {
            var perpL = Mth.sqrt(perpSqr);
            axisX /= perpL;
            axisY /= perpL;
            axisZ /= perpL;
        }

        float roll = (2*random.nextFloat()-1) * angleLimit;

        {
            //inlined fromAxisAngleRad
            float hangle = roll / 2.0f;
            float sinAngle = org.joml.Math.sin(hangle);
            var x = axisX;
            var y = axisY;
            var z = axisZ;
            var w = org.joml.Math.cosFromSin(sinAngle, hangle);
            //end fromAxisAngleRad

            float xx = x * x, yy = y * y, zz = z * z, ww = w * w;
            float xy = x * y, xz = x * z, yz = y * z, xw = x * w;
            float zw = z * w, yw = y * w, k = 1 / (xx + yy + zz + ww);

            axisX = org.joml.Math.fma((xx - yy - zz + ww) * k, x, org.joml.Math.fma(2 * (xy - zw) * k, y, (2 * (xz + yw) * k) * z));
            axisY = org.joml.Math.fma(2 * (xy + zw) * k, x, org.joml.Math.fma((yy - xx - zz + ww) * k, y, (2 * (yz - xw) * k) * z));
            axisZ = org.joml.Math.fma(2 * (xz - yw) * k, x, org.joml.Math.fma(2 * (yz + xw) * k, y, ((zz - xx - yy + ww) * k) * z));
        }

        var toSetIn = STORER.get();
        toSetIn[0] = axisX;
        toSetIn[1] = axisY;
        toSetIn[2] = axisZ;
    }

    private static Vector3f findPerpendicular(Vector3f v) {
        Vector3f ref = Math.abs(v.y) < 0.9F
                ? new Vector3f(0.0F, 1.0F, 0.0F)
                : new Vector3f(1.0F, 0.0F, 0.0F);
        return new Vector3f(v).cross(ref);
    }

    @Override
    public String toString() {
        return "BoltNode{" +
                "startX=" + startX +
                ", startY=" + startY +
                ", startZ=" + startZ +
                ", endX=" + endX +
                ", endY=" + endY +
                ", endZ=" + endZ +
                ", light=" + light +
                ", depth=" + depth +
                ", children=" + children +
                '}';
    }
}
