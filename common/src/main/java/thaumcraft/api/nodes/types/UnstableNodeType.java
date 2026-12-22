package thaumcraft.api.nodes.types;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.server.level.ServerLevel;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.centivis.LinkedHashCentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.api.nodes.INodeLockBlock;
import thaumcraft.common.entities.AspectOrbEntity;
import thaumcraft.common.lib.resourcelocations.NodeTypeResourceLocation;
import thaumcraft.common.tiles.crafted.vis.visnet.EnergizedAuraNodeBlockEntity;

public class UnstableNodeType extends NodeType{
    public static final NodeTypeResourceLocation
            ID = NodeTypeResourceLocation.of(OpenTC4.MOD_ID,"unstable");
    public static final UnstableNodeType INSTANCE = new UnstableNodeType();
    private UnstableNodeType(){
        this(ID);
    }
    protected UnstableNodeType(NodeTypeResourceLocation id){
        super(id);
    }
    @Override
    public boolean nodeTypeTick(INodeBlockEntity thisNode) {
        var level = thisNode.getLevel();
        var pos = thisNode.getBlockPos();

        if (!(level instanceof ServerLevel serverLevel)) return false;
        var result = super.nodeTypeTick(thisNode);


        if (level.random.nextBoolean()) {
            var nodeLock = INodeLockBlock.getNodeLock(thisNode.getLockId());
            if (nodeLock == null) {
                Aspect aspect = null;
                if ((aspect = thisNode.takeRandomPrimalFromSource()) != null) {
                    var orb = new AspectOrbEntity(
                            level, (double) pos.getX() + (double) 0.5F,
                            (double) pos.getY() + (double) 0.5F,
                            (double) pos.getZ() + (double) 0.5F, aspect, 1
                    );
                    level.addFreshEntity(orb);

                    result = true;
                }
            }
        }
        return result;
    }

    @Override
    public void nodeTypeTickEnergized(EnergizedAuraNodeBlockEntity node) {
        var level = node.getLevel();
        if (level != null) {
            if (level.random.nextInt(500) == 0){
                node.setCentiVisBase(new LinkedHashCentiVisList<>());
            }
        }
        super.nodeTypeTickEnergized(node);
    }

    @Override
    public int onSetupEnergizedNodeAspectAmount(EnergizedAuraNodeBlockEntity node, Aspect aspect, int centiVisAmount) {
        var level = node.getLevel();
        if (level != null) {
            centiVisAmount += level.random.nextInt(5) - 2;
        }
        return centiVisAmount;
    }

    @Override
    public AspectList<Aspect> getScanAdditionalAspects() {
        return UnmodifiableAspectList.of(Aspects.ENTROPY, 4);
    }
}