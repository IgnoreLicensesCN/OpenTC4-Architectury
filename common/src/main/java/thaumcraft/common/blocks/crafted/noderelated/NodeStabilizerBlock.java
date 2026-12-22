package thaumcraft.common.blocks.crafted.noderelated;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import thaumcraft.api.nodes.INodeLockBlock;
import thaumcraft.api.nodes.modifiers.NodeModifiers;
import thaumcraft.api.nodes.types.NodeTypes;
import thaumcraft.common.blocks.abstracts.AbstractNodeLockBlock;
import thaumcraft.common.lib.resourcelocations.NodeLockResourceLocation;
import thaumcraft.common.tiles.abstracts.AbstractNodeBlockEntity;

//TODO:Render(use client-local map to keep state)
public class NodeStabilizerBlock extends AbstractNodeLockBlock {
    public static final NodeLockResourceLocation NODE_LOCK_ID = NodeLockResourceLocation.of(OpenTC4.MOD_ID,"node_stabilizer");
    public NodeStabilizerBlock(Properties properties) {
        super(properties);
    }
    public NodeStabilizerBlock() {
        super();
        INodeLockBlock.registerNodeLock(NODE_LOCK_ID,this);
    }

    @Override
    public NodeLockResourceLocation getNodeLockId() {
        return NODE_LOCK_ID;
    }

    @Override
    public int nodeRegenerationDelayMultiplier(Level atLevel, BlockPos lockAtPos) {
        return 2;
    }
    @Override
    public boolean nodeLockTick(AbstractNodeBlockEntity thisNode) {
        var level = thisNode.getLevel();
        if (level == null){
            return false;
        }
        if (thisNode.getNodeType() == NodeTypes.UNSTABLE
                && level.random.nextInt(5000) == 0
        ) {
            thisNode.setNodeType(NodeTypes.NORMAL);
            return true;
        }
        if (thisNode.getNodeModifier() == NodeModifiers.FADING && level.random.nextInt(
                6750) == 0
        ){
            thisNode.setNodeModifier(NodeModifiers.PALE);
            return true;
        }
        return false;
    }


}
