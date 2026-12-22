package thaumcraft.api.nodes.types;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.block.LevelEvent;
import net.minecraft.world.phys.AABB;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.config.Config;
import thaumcraft.common.entities.monster.zombies.GiantBrainyZombieEntity;
import thaumcraft.common.lib.resourcelocations.NodeTypeResourceLocation;
import thaumcraft.common.lib.utils.Utils;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomeLookups;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomes;

public class DarkNodeType extends NodeType {
    public static final NodeTypeResourceLocation
            ID = NodeTypeResourceLocation.of(OpenTC4.MOD_ID, "dark");
    public static final DarkNodeType INSTANCE = new DarkNodeType();

    private DarkNodeType() {
        this(ID);
    }

    protected DarkNodeType(NodeTypeResourceLocation id) {
        super(id);
    }

    @Override
    public boolean nodeTypeTick(INodeBlockEntity thisNode) {
        var result = super.nodeTypeTick(thisNode);

        if (!(thisNode.getLevel() instanceof ServerLevel serverLevel)) return false;
        var pos = thisNode.getBlockPos();
//            int dimbl = ThaumcraftWorldGenerator.getDimBlacklist(serverLevel.dimension());
//            int biobl = ThaumcraftWorldGenerator.getBiomeBlacklist(
//                    serverLevel.getBiomeGenForCoords(pos.getX(), pos.getZ()).biomeID);
        if (
//                    biobl != 0 
//                    && biobl != 2 
//                    && serverLevel.dimension() != -1 
//                    && serverLevel.dimension() != 1 
//                    && dimbl != 0 
//                    && dimbl != 2 
//                    && thisNode.getVisNetNodeType() == NodeType.DARK &&
                thisNode.getTickCount() % 50 == 0
        ) {
            var randomPickPos = pos.offset(
                    serverLevel.random.nextInt(23) - 11,
                    serverLevel.random.nextInt(23) - 11,
                    serverLevel.random.nextInt(23) - 11
            );
            var biome = serverLevel.getBiome(randomPickPos);
            if (!biome.is(ThaumcraftBiomes.EERIE_ID)) {
                var holderEerie = ThaumcraftBiomeLookups.biomeHolderForLevel(
                        serverLevel,
                        ThaumcraftBiomes.EERIE_KEY
                );
                Utils.setBiomeAt(serverLevel, randomPickPos, holderEerie);
            }

            if (Config.hardNode && serverLevel.random.nextBoolean() && serverLevel.hasNearbyAlivePlayer(
                    (double) pos.getX() + (double) 0.5F,
                    (double) pos.getY() + (double) 0.5F,
                    (double) pos.getZ() + (double) 0.5F,
                    24.0F
            )) {
                var entity = new GiantBrainyZombieEntity(serverLevel);
                AABB box = new AABB(pos).inflate(10.0D, 6.0D, 10.0D);
                int j = serverLevel.getEntitiesOfClass(GiantBrainyZombieEntity.class, box).size();
//                    int j = serverLevel.getEntitiesWithinAABB(
//                                    entity.getClass(),
//                                    AxisAlignedBB.getBoundingBox(
//                                                    pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1,
//                                                    pos.getY() + 1, pos.getZ() + 1
//                                            )
//                                            .expand(10.0F, 6.0F, 10.0F)
//                            )
//                            .size();
                if (j <= 3) {
                    double d0 =
                            (double) pos.getX() + (serverLevel.random.nextDouble() - serverLevel.random.nextDouble()) * (double) 5.0F;
                    double d3 = pos.getY() + serverLevel.random.nextInt(3) - 1;
                    double d4 =
                            (double) pos.getZ() + (serverLevel.random.nextDouble() - serverLevel.random.nextDouble()) * (double) 5.0F;
                    entity.moveTo(d0, d3, d4, serverLevel.random.nextFloat() * 360.0F, 0.0F);
                    if (entity.checkSpawnRules(serverLevel, MobSpawnType.EVENT)
                            && entity.checkSpawnObstruction(serverLevel)) {
                        serverLevel.addFreshEntity(entity);
                        serverLevel.levelEvent(LevelEvent.PARTICLES_MOBBLOCK_SPAWN, pos, 0);
//                            serverLevel.playAuxSFX(2004, pos.getX(), pos.getY(), pos.getZ(), 0);
                        entity.spawnAnim();
                    }
                }
            }
        }

        return result;
    }

    @Override
    public AspectList<Aspect> getScanAdditionalAspects() {
        return UnmodifiableAspectList.of(Aspects.DEATH, 2, Aspects.DARKNESS, 2);
    }
}
