package thaumcraft.api.nodes.types;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import thaumcraft.api.ThaumcraftApiHelper;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspect.IAspectReducibleToPrimal;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.config.Config;
import thaumcraft.common.lib.resourcelocations.NodeTypeResourceLocation;

import java.util.List;

import static thaumcraft.api.listeners.aspects.entity.basic.EntityBasicAspectGetterManager.getAspectsForEntity;

public class HungryNodeType extends NodeType {
    public static final HungryNodeType INSTANCE = new HungryNodeType();
    public static final NodeTypeResourceLocation
            ID = NodeTypeResourceLocation.of(OpenTC4.MOD_ID, "hungry");

    private HungryNodeType() {
        this(ID);
    }

    protected HungryNodeType(NodeTypeResourceLocation id) {
        super(id);
    }

    @Override
    public int getAttackAnotherNodePeriod(INodeBlockEntity thisNode) {
        return 1;
    }

    @Override
    public boolean nodeTypeTick(INodeBlockEntity thisNode) {
        var result = super.nodeTypeTick(thisNode);

        var pos = thisNode.getBlockPos();
        var level = thisNode.getLevel();
        if (level instanceof ClientLevel clientLevel) {
            for (int a = 0; a < ClientFXUtils.particleCount(1); ++a) {
                int tx =
                        pos.getX() + clientLevel.random.nextInt(16) - clientLevel.random.nextInt(16);
                int ty =
                        pos.getY() + clientLevel.random.nextInt(16) - clientLevel.random.nextInt(16);
                int tz =
                        pos.getZ() + clientLevel.random.nextInt(16) - clientLevel.random.nextInt(16);
                var heightAt = clientLevel.getHeight(Heightmap.Types.WORLD_SURFACE, tx, tz);
                if (ty > heightAt) {
                    ty = heightAt;
                }

                Vec3 v1 = new Vec3(
                        (double) pos.getX() + (double) 0.5F, (double) pos.getY() + (double) 0.5F,
                        (double) pos.getZ() + (double) 0.5F
                );
                Vec3 v2 = new Vec3(
                        (double) tx + (double) 0.5F,
                        (double) ty + (double) 0.5F,
                        (double) tz + (double) 0.5F
                );
                HitResult mop = ThaumcraftApiHelper.rayTraceIgnoringSource(
                        clientLevel, v1, v2, true);

                if (mop != null && mop.getLocation()
                        .distanceToSqr(pos.getX(), pos.getY(), pos.getZ()) < (double) 256.0F) {
                    var rayTraceLoc = mop.getLocation();
                    tx = (int) rayTraceLoc.x;
                    ty = (int) rayTraceLoc.y;
                    tz = (int) rayTraceLoc.z;
                    var bi = clientLevel.getBlockState(new BlockPos(tx, ty, tz));
                    if (!bi.isAir()) {
                        ClientFXUtils.hungryNodeFX(
                                clientLevel,
                                tx,
                                ty,
                                tz,
                                pos.getX(),
                                pos.getY(),
                                pos.getZ(),
                                bi.getBlock()
                        );
                    }
                }
            }
        }

        if (Config.hardNode) {
            AABB box = new AABB(
                    pos.getX(), pos.getY(), pos.getZ(),
                    pos.getX() + 1, pos.getY() + 1, pos.getZ() + 1
            ).inflate(15.0D);
            if (level instanceof ServerLevel serverLevel) {

                List<Entity> ents = level.getEntities(null, box);

                if (!ents.isEmpty()) {
                    for (Entity entity : ents) {
                        if (entity instanceof Player player && player.getAbilities().invulnerable) {
                            continue;
                        }

                        if (!entity.isAlive() || entity.isInvulnerable()) continue;

                        double distSq = entity.distanceToSqr(
                                pos.getX() + 0.5,
                                pos.getY() + 0.5,
                                pos.getZ() + 0.5
                        );
                        if (distSq < (double) 2.0F) {
                            entity.hurt(
                                    level.damageSources()
                                            .fellOutOfWorld(), 1.0F
                            );
                            if (!entity.isAlive()) {
                                AspectList<Aspect> al = getAspectsForEntity(entity);
                                if (!al.isEmpty()) {
                                    al =
                                            (AspectList<Aspect>) (AspectList<?>) IAspectReducibleToPrimal.reduceToPrimals(
                                                    al);
                                    if (!al.isEmpty()) {
                                        Aspect a = al
                                                .keySet()
                                                .toArray(new Aspect[0])[serverLevel.random.nextInt(
                                                al.size())];
                                        if (thisNode.getAspects()
                                                .get(a) < thisNode.getNodeVisBase(a)) {
                                            thisNode.addToContainer(a, 1);
                                            result = true;
                                        } else if (serverLevel.random.nextInt(
                                                1 + thisNode.getNodeVisBase(a) * 2) < al.get(a)) {
                                            thisNode.getAspectsBase().addAll(a, 1);
                                            result = true;
                                        }
                                    }
                                }
                            }
                        }

                        double dx = (pos.getX() + 0.5 - entity.getX()) / 15.0;
                        double dy = (pos.getY() + 0.5 - entity.getY()) / 15.0;
                        double dz = (pos.getZ() + 0.5 - entity.getZ()) / 15.0;

                        double dist = Math.sqrt(dx * dx + dy * dy + dz * dz);
                        double strength = 1.0 - dist;

                        if (strength > 0.0) {
                            strength *= strength;

                            Vec3 motion = entity.getDeltaMovement();
                            entity.setDeltaMovement(
                                    motion.x + dx / dist * strength * 0.15,
                                    motion.y + dy / dist * strength * 0.25,
                                    motion.z + dz / dist * strength * 0.15
                            );
                            entity.hurtMarked = true; // Forge/vanilla 同步用
                        }
                    }
                }
            }
        }
        if (thisNode.getTickCount() % 50 == 0 && level instanceof ServerLevel serverLevel) {
            int tx = pos.getX() + level.random.nextInt(16) - serverLevel.random.nextInt(16);
            int tz = pos.getZ() + serverLevel.random.nextInt(16) - serverLevel.random.nextInt(16);
            int ty = Math.min(
                    serverLevel.getHeight(Heightmap.Types.WORLD_SURFACE, tx, tz),
                    pos.getY() + serverLevel.random.nextInt(16) - serverLevel.random.nextInt(16)
            );


            Vec3 v1 = new Vec3(
                    (double) pos.getX() + (double) 0.5F, (double) pos.getY() + (double) 0.5F,
                    (double) pos.getZ() + (double) 0.5F
            );
            Vec3 v2 = new Vec3(
                    (double) tx + (double) 0.5F,
                    (double) ty + (double) 0.5F,
                    (double) tz + (double) 0.5F
            );
            HitResult mop = ThaumcraftApiHelper.rayTraceIgnoringSource(serverLevel, v1, v2, true);
            if (mop != null) {
                var mopPos = mop.getLocation();
                if (mopPos.distanceToSqr(pos.getCenter()) < 256.0F * 256.0F) {
                    tx = (int) mopPos.x;
                    ty = (int) mopPos.y;
                    tz = (int) mopPos.z;
                    var posToBreak = new BlockPos(tx, ty, tz);

                    BlockState bState = serverLevel.getBlockState(posToBreak);

                    if (!bState.isAir()) {
                        float strength = bState.getBlock().defaultDestroyTime();
                        if (strength >= 0.0F && strength < 5.0F) {
                            serverLevel.destroyBlock(posToBreak, true);
                        }
                    }
                }
            }
        }

        return result;
    }

    @Override
    public AspectList<Aspect> getScanAdditionalAspects() {
        return UnmodifiableAspectList.of(Aspects.HUNGER, 4);
    }

    @Override
    public float getAttackBiggerNodeChanceModifier() {
        return super.getAttackBiggerNodeChanceModifier() * 1.5F;
    }
}
