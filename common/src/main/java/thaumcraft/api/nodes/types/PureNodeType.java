package thaumcraft.api.nodes.types;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.server.level.ServerLevel;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.common.lib.resourcelocations.NodeTypeResourceLocation;
import thaumcraft.common.lib.utils.Utils;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomeLookups;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomeTags;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomes;

import static com.linearity.opentc4.Consts.PURE_NODE_Y_RANGE;

public class PureNodeType extends NodeType {
    public static final PureNodeType INSTANCE = new PureNodeType();
    public static final NodeTypeResourceLocation
            ID = NodeTypeResourceLocation.of(OpenTC4.MOD_ID, "pure");

    private PureNodeType() {
        this(ID);
    }

    protected PureNodeType(NodeTypeResourceLocation id) {
        super(id);
    }

    @Override
    public boolean nodeTypeTick(INodeBlockEntity thisNode) {

        if (!(thisNode.getLevel() instanceof ServerLevel serverLevel)) return false;
        var pos = thisNode.getBlockPos();
        if (thisNode.getTickCount() % 50 == 0) {
            var randomPickPos = pos.offset(
                    serverLevel.random.nextInt(15) - 7,
                    serverLevel.random.nextInt(15) - 7,
                    serverLevel.random.nextInt(15) - 7
            );
            var biome = serverLevel.getBiome(randomPickPos);
//                int biobl = ThaumcraftWorldGenerator.getBiomeBlacklist(bg.biomeID);//TODO:Impl black list
            if (
//                        biobl != 0 && biobl != 2 &&
                    !biome.is(ThaumcraftBiomes.MAGICAL_FOREST_KEY)
            ) {
                if (biome.is(ThaumcraftBiomeTags.TAINTED)) {
                    var holderMagicalForest = ThaumcraftBiomeLookups.biomeHolderForLevel(
                            serverLevel,
                            ThaumcraftBiomes.MAGICAL_FOREST_KEY
                    );
                    for (int i = -PURE_NODE_Y_RANGE; i <= PURE_NODE_Y_RANGE; i += 1) {
                        Utils.setBiomeAt(serverLevel, randomPickPos.above(i), holderMagicalForest);
                    }
                }
//                    else if (serverLevel.getBlockState(pos).getBlock() == ThaumcraftBlocks.SILVERWOOD_KNOT) {
//                        Utils.setBiomeAt(serverLevel, randomPickPos, ThaumcraftWorldGenerator.biomeMagicalForest);
//                    }
            }
        }

        return false;
    }

    @Override
    public AspectList<Aspect> getScanAdditionalAspects() {
        return UnmodifiableAspectList.of(Aspects.HEAL, 2, Aspects.ORDER, 2);
    }
}
