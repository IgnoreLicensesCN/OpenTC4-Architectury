package thaumcraft.client.fx.migrated.bolt;

import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntOpenHashMap;
import lombok.Setter;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.joml.Quaternionf;
import org.joml.Vector3f;

import java.util.*;

public class FXLightningBoltContextCommon {
//    ArrayList<FXLightningBoltContextCommon.Segment> segments;
//    Vector3f start;//outer used
//    Vector3f end;
//    Int2IntMap splitparents;
////    @Setter
//    public final float multiplier;//outer used
//    public float length;//outer used
//    public int numsegments0;//outer used
//    public int increment;
//    public int type;//always 0
////    public boolean nonLethal;
//    private int numsplits;
//    private boolean finalized;
//    private Random random;
//    public int age;//outer used
//    public int lifetime;//outer used
//    public static final float SPEED = 3.0F;
//    public static final int FADE_TIME = 20;
//
//    public FXLightningBoltContextCommon(ClientLevel world, Vector3f jammervec, Vector3f targetvec, long seed) {
//        this.type = 0;
////        this.nonLethal = false;
//        this.segments = new ArrayList<>();
//        this.splitparents = new Int2IntOpenHashMap();
//        this.start = jammervec;
//        this.end = targetvec;
//        this.random = new Random(seed);
//        this.numsegments0 = 1;
//        this.increment = 1;
//        this.length = new Vector3f(this.end)
//                .sub(this.start)
//                .length();
//        this.lifetime = 3 + this.random.nextInt(3) - 1;
//        this.multiplier = 1.0F;
//        this.age = -((int) (this.length * 3.0F));
//        this.segments.add(new FXLightningBoltContextCommon.Segment(this.start, this.end));
//    }
//
//    public FXLightningBoltContextCommon(ClientLevel world, Entity detonator, Entity target, long seed) {
//        this(world, detonator.position().toVector3f(), target.position().toVector3f(), seed);
//    }
//
//    public FXLightningBoltContextCommon(ClientLevel world, Entity detonator, Entity target, long seed, int speed) {
//        this(world, detonator.position().toVector3f(), new Vector3f(
//                (float) target.getX(),
//                (float) (target.getY() + (double)target.getEyeHeight() - (double)0.7F),
//                (float) target.getZ()
//        ), seed);
//        this.increment = speed;
//        this.multiplier = 0.4F;
//    }
//
//    public FXLightningBoltContextCommon(ClientLevel world, BlockEntity detonator, Entity target, long seed) {
//        this(world, detonator.getBlockPos().getCenter().toVector3f(), target.position().toVector3f(), seed);
//    }
//
//    public FXLightningBoltContextCommon(ClientLevel world, BlockEntity detonator, double x, double y, double z, long seed) {
//        this(world, detonator.getBlockPos().getCenter().toVector3f(), new Vector3f((float) x, (float) y, (float) z), seed);
//    }
//
//    public FXLightningBoltContextCommon(ClientLevel world, double x1, double y1, double z1, double x, double y, double z, long seed, int duration, float multi) {
//        this(world, new Vector3f((float) x1, (float) y1, (float) z1), new Vector3f((float) x, (float) y, (float) z), seed);
//        this.lifetime = duration + this.random.nextInt(duration) - duration / 2;
//        this.multiplier = multi;
//    }
//
//    public FXLightningBoltContextCommon(ClientLevel world, double x1, double y1, double z1, double x, double y, double z, long seed, int duration, float multi, int speed) {
//        this(world, new Vector3f((float) x1, (float) y1, (float) z1), new Vector3f((float) x, (float) y, (float) z), seed);
//        this.lifetime = duration + this.random.nextInt(duration) - duration / 2;
//        this.multiplier = multi;
//        this.increment = speed;
//    }
//
//    public void fractal(int splits, float amount, float splitchance, float splitlength, float splitangle) {
//        if (!this.finalized) {
//            var oldsegments = this.segments;
//            this.segments = new ArrayList<>();
//            FXLightningBoltContextCommon.Segment prev = null;
//
//            for(FXLightningBoltContextCommon.Segment segment : oldsegments) {
//                prev = segment.prev;
//                Vector3f subsegment = new Vector3f(segment.diff).div(splits);
//                FXLightningBoltContextCommon.BoltPoint[] newpoints = new FXLightningBoltContextCommon.BoltPoint[splits + 1];
//                Vector3f startpoint = segment.startpoint.point;
//                newpoints[0] = segment.startpoint;
//                newpoints[splits] = segment.endpoint;
//
//                for(int i = 1; i < splits; ++i) {
//                    Vector3f randoff = perpendicular(segment.diff).rotate(
//                             new Quaternionf().fromAxisAngleRad(
//                                     segment.diff,
//                                     this.random.nextFloat() * Mth.TWO_PI),
//                            segment.diff);
//                    randoff.mul((this.random.nextFloat() - 0.5F) * amount);
//                    Vector3f basepoint = new Vector3f(startpoint).add(new Vector3f(subsegment).mul((float)i));
//                    newpoints[i] = new FXLightningBoltContextCommon.BoltPoint(basepoint, randoff);
//                }
//
//                for(int i = 0; i < splits; ++i) {
//                    FXLightningBoltContextCommon.Segment next = new FXLightningBoltContextCommon.Segment(
//                            newpoints[i], newpoints[i + 1], segment.light, segment.segmentno * splits + i,
//                            segment.splitno
//                    );
//                    next.prev = prev;
//                    if (prev != null) {
//                        prev.next = next;
//                    }
//
//                    if (i != 0 && this.random.nextFloat() < splitchance) {
//                        Vector3f splitrot = next.diff.cross(1,0,0).rotate(
//                                new Quaternionf().fromAxisAngleRad(
//                                        next.diff,
//                                        this.random.nextFloat() * Mth.TWO_PI));
//                        Vector3f diff = new Vector3f(next.diff).rotate(
//                                new Quaternionf().fromAxisAngleRad(
//                                        splitrot,
//                                        (this.random.nextFloat() * 0.66F + 0.33F) * splitangle * Mth.PI)
//                                ).mul(splitlength);
//                        ++this.numsplits;
//                        this.splitparents.put(this.numsplits, next.splitno);
//                        FXLightningBoltContextCommon.Segment split = new FXLightningBoltContextCommon.Segment(
//                                newpoints[i], new BoltPoint(
//                                newpoints[i + 1].basepoint, new Vector3f(newpoints[i + 1].offsetvec)
//                                .add(diff)
//                        ), segment.light / 2.0F, next.segmentno, this.numsplits
//                        );
//                        split.prev = prev;
//                        this.segments.add(split);
//                    }
//
//                    prev = next;
//                    this.segments.add(next);
//                }
//
//                if (segment.next != null) {
//                    segment.next.prev = prev;
//                }
//            }
//
//            this.numsegments0 *= splits;
//        }
//    }
//
//    public void defaultFractal() {
//        this.fractal(2, this.length * this.multiplier / 8.0F, 0.7F, 0.1F, 45.0F);
//        this.fractal(2, this.length * this.multiplier / 12.0F, 0.5F, 0.1F, 50.0F);
//        this.fractal(2, this.length * this.multiplier / 17.0F, 0.5F, 0.1F, 55.0F);
//        this.fractal(2, this.length * this.multiplier / 23.0F, 0.5F, 0.1F, 60.0F);
//        this.fractal(2, this.length * this.multiplier / 30.0F, 0.0F, 0.0F, 0.0F);
//        this.fractal(2, this.length * this.multiplier / 34.0F, 0.0F, 0.0F, 0.0F);
//        this.fractal(2, this.length * this.multiplier / 40.0F, 0.0F, 0.0F, 0.0F);
//    }
//
//    private void calculateCollisionAndDiffs() {
//        var lastactivesegment = new Int2IntOpenHashMap();
//        this.segments.sort(FXLightningBoltContextCommon::comparingNo);
//        int lastsplitcalc = 0;
//        int lastactiveseg = 0;
//
//        for (Segment segment : this.segments) {
//            if (segment.splitno > lastsplitcalc) {
//                lastactivesegment.put(lastsplitcalc, lastactiveseg);
//                lastsplitcalc = segment.splitno;
//                lastactiveseg = lastactivesegment.get(this.splitparents.get(segment.splitno));
//            }
//
//            lastactiveseg = segment.segmentno;
//        }
//
//        lastactivesegment.put(lastsplitcalc, lastactiveseg);
//        lastsplitcalc = 0;
//        lastactiveseg = (Integer)lastactivesegment.get(0);
//
//        FXLightningBoltContextCommon.Segment segment;
//        for(Iterator<Segment> iterator = this.segments.iterator(); iterator.hasNext(); segment.calcEndDiffs()) {
//            segment = iterator.next();
//            if (lastsplitcalc != segment.splitno) {
//                lastsplitcalc = segment.splitno;
//                lastactiveseg = (Integer)lastactivesegment.get(segment.splitno);
//            }
//
//            if (segment.segmentno > lastactiveseg) {
//                iterator.remove();
//            }
//        }
//
//    }
//
//    public void finalizeBolt() {
//        if (!this.finalized) {
//            this.finalized = true;
//            this.calculateCollisionAndDiffs();
//            this.segments.sort(FXLightningBoltContextCommon::comparingLight);
//        }
//    }
//
//    public void onUpdate() {
//        this.age += this.increment;
//        if (this.age > this.lifetime) {
//            this.age = this.lifetime;
//        }
//
//    }
//
//    public class BoltPoint {
//        Vector3f point;
//        Vector3f basepoint;
//        Vector3f offsetvec;
//
//        public BoltPoint(Vector3f basepoint, Vector3f offsetvec) {
//            this.point = new Vector3f(basepoint)
//                    .add(offsetvec);
//            this.basepoint = basepoint;
//            this.offsetvec = offsetvec;
//        }
//    }
//
//    public class Segment {
//        public FXLightningBoltContextCommon.BoltPoint startpoint;
//        public FXLightningBoltContextCommon.BoltPoint endpoint;
//        public Vector3f diff;
//        public FXLightningBoltContextCommon.Segment prev;
//        public FXLightningBoltContextCommon.Segment next;
//        public Vector3f nextdiff;
//        public Vector3f prevdiff;
//        public float sinprev;
//        public float sinnext;
//        public float light;
//        public int segmentno;
//        public int splitno;
//
//        public void calcDiff() {
//            this.diff = new Vector3f(this.endpoint.point)
//                    .sub(this.startpoint.point);
//        }
//
//        public void calcEndDiffs() {
//            if (this.prev != null) {
//                Vector3f prevdiffnorm = new Vector3f(this.prev.diff).normalize();
//                Vector3f thisdiffnorm = new Vector3f(this.diff).normalize();
//                this.prevdiff = thisdiffnorm.add(prevdiffnorm)
//                        .normalize();
//
//                this.sinprev = (float) Math.sin(thisdiffnorm.angle(prevdiffnorm.mul(-1.0F)) / 2.0F);
//            } else {
//                this.prevdiff = new Vector3f(this.diff)
//                        .normalize();
//                this.sinprev = 1.0F;
//            }
//
//            if (this.next != null) {
//                Vector3f nextdiffnorm = new Vector3f(this.next.diff).normalize();
//                Vector3f thisdiffnorm = new Vector3f(this.diff).normalize();
//                this.nextdiff = thisdiffnorm.add(nextdiffnorm)
//                        .normalize();
//                this.sinnext = (float) Math.sin(thisdiffnorm.angle(nextdiffnorm.mul(-1.0F)) / 2.0F);
//            } else {
//                this.nextdiff = new Vector3f(this.diff)
//                        .normalize();
//                this.sinnext = 1.0F;
//            }
//
//        }
//
//        public String toString() {
//            return this.startpoint.point.toString() + " " + this.endpoint.point.toString();
//        }
//
//        public Segment(FXLightningBoltContextCommon.BoltPoint start, FXLightningBoltContextCommon.BoltPoint end, float light, int segmentnumber, int splitnumber) {
//            this.startpoint = start;
//            this.endpoint = end;
//            this.light = light;
//            this.segmentno = segmentnumber;
//            this.splitno = splitnumber;
//            this.calcDiff();
//        }
//
//        public Segment(Vector3f start, Vector3f end) {
//            this(FXLightningBoltContextCommon.this.new BoltPoint(start, new Vector3f(0.0F, 0.0F, 0.0F)), FXLightningBoltContextCommon.this.new BoltPoint(end, new Vector3f(0.0F, 0.0F, 0.0F)), 1.0F, 0, 0);
//        }
//    }
//
//
//    public static int comparingLight(Segment o1, Segment o2) {
//        return Float.compare(o1.light, o2.light);
//    }
//    public static int comparingNo(Segment o1, Segment o2) {
//        return Integer.compare(o1.splitno, o2.splitno);
//    }
//
//    private static Vector3f perpendicular(Vector3f v){
//        return v.z == 0 ? v.cross(0,0,1):v.cross(1,0,0);
//    }

}
