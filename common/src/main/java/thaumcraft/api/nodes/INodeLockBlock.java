package thaumcraft.api.nodes;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import thaumcraft.api.nodes.modifiers.NodeModifiers;
import thaumcraft.api.nodes.types.NodeTypes;
import thaumcraft.common.lib.resourcelocations.NodeLockResourceLocation;
import thaumcraft.common.tiles.abstracts.AbstractNodeBlockEntity;

import java.util.HashMap;
import java.util.Map;

//impl on Block and will tick by node.(so that there would be less BE)
//always considered below a node(unless override AbstractNodeBlockEntity#getNodeLockPos)
//always:considered deactivated if redstone signal charged
@InterfaceShouldAttachTo(Blocks.class)
public interface INodeLockBlock {
    NodeLockResourceLocation getNodeLockId();

    //returns:should update self
    default boolean nodeLockTick(AbstractNodeBlockEntity thisNode) {
        var level = thisNode.getLevel();
        if (level == null){
            return false;
        }
        if (thisNode.getNodeType() == NodeTypes.UNSTABLE
                && level.random.nextInt(10000) == 0
        ) {
            thisNode.setNodeType(NodeTypes.NORMAL);
            return true;
        }
        if (thisNode.getNodeModifier() == NodeModifiers.FADING && level.random.nextInt(
                12500) == 0
        ){
            thisNode.setNodeModifier(NodeModifiers.PALE);
            return true;
        }
        return false;
    }

    int nodeRegenerationDelayMultiplier(Level atLevel, BlockPos lockAtPos);

    default boolean allowToAttackAnotherNode(Level atLevel, BlockPos lockAtPos){return true;}
    default boolean allowBeingAttackedFromAnotherNode(Level atLevel, BlockPos lockAtPos){return false;}


    Map<NodeLockResourceLocation, INodeLockBlock> NODE_LOCK_TYPES = new HashMap<>();
    static INodeLockBlock getNodeLock(NodeLockResourceLocation id) {
        return NODE_LOCK_TYPES.get(id);
    }
    static void registerNodeLock(NodeLockResourceLocation id, INodeLockBlock lock) {
        NODE_LOCK_TYPES.put(id, lock);
    }
}
