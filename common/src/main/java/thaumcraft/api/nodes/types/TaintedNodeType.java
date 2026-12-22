package thaumcraft.api.nodes.types;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.server.level.ServerLevel;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.blocks.worldgenerated.taint.AbstractTaintFibreBlock;
import thaumcraft.common.config.Config;
import thaumcraft.common.lib.resourcelocations.NodeTypeResourceLocation;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomeLookups;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomeTags;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomes;

import static thaumcraft.common.lib.world.biomes.BiomeUtils.setPosTaint;

public class TaintedNodeType extends NodeType {
    public static final TaintedNodeType INSTANCE = new TaintedNodeType();
    public static final NodeTypeResourceLocation
            ID = NodeTypeResourceLocation.of(OpenTC4.MOD_ID, "tainted");

    private TaintedNodeType() {
        this(ID);
    }

    protected TaintedNodeType(NodeTypeResourceLocation id) {
        super(id);
    }

    @Override
    public boolean nodeTypeTick(INodeBlockEntity thisNode) {
        var level = thisNode.getLevel();
        if (!(level instanceof ServerLevel serverLevel)) return false;
        var pos = thisNode.getBlockPos();
        if (thisNode.getTickCount() % 50 == 0) {

            var randomPickPos = pos.offset(
                    serverLevel.random.nextInt(15) - 7,
                    serverLevel.random.nextInt(15) - 7,
                    serverLevel.random.nextInt(15) - 7
            );
            var biome = serverLevel.getBiome(randomPickPos);
            if (!biome.is(ThaumcraftBiomeTags.TAINTED)) {
                var holderTaint = ThaumcraftBiomeLookups.biomeHolderForLevel(
                        serverLevel,
                        ThaumcraftBiomes.TAINT_KEY
                );
                setPosTaint(serverLevel, randomPickPos, holderTaint);
            }

            if (Config.hardNode && serverLevel.random.nextBoolean()) {
                AbstractTaintFibreBlock.spreadFibres(
                        serverLevel,
                        pos.offset(
                                serverLevel.random.nextInt(9) - 4,
                                serverLevel.random.nextInt(9) - 4,
                                serverLevel.random.nextInt(9) - 4
                        )
                );
            }
        }

        return false;
    }

    @Override
    public AspectList<Aspect> getScanAdditionalAspects() {
        return UnmodifiableAspectList.of(Aspects.TAINT, 4);
    }
}
