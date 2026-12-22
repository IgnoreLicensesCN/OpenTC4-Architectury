package thaumcraft.api.nodes;

import com.linearity.annotations.InterfaceShouldAttachTo;
import com.linearity.annotations.UtilityLikeAbstraction;
import net.minecraft.world.level.block.Blocks;
import thaumcraft.api.nodes.modifiers.NodeModifiers;
import thaumcraft.api.nodes.types.NodeTypes;
import thaumcraft.common.tiles.abstracts.AbstractNodeBlockEntity;

@InterfaceShouldAttachTo(Blocks.class)
@UtilityLikeAbstraction
public interface IThaumcraftNodeLockBlock extends INodeLockBlock {
    @Override
    default boolean nodeLockTick(AbstractNodeBlockEntity thisNode) {
        var level = thisNode.getLevel();
        if (level == null) {
            return false;
        }
        if (thisNode.getNodeType() == NodeTypes.UNSTABLE
                && level.random.nextInt(Math.max(1,getHealUnstableNodeChanceDivisor())) == 0
        ) {
            thisNode.setNodeType(NodeTypes.NORMAL);
            return true;
        }
        if (thisNode.getNodeModifier() == NodeModifiers.FADING && level.random.nextInt(Math.max(1,getHealFadingNodeChanceDivisor())) == 0
        ) {
            thisNode.setNodeModifier(NodeModifiers.PALE);
            return true;
        }
        return false;
    }
    default int getHealUnstableNodeChanceDivisor(){
        return 10000;
    }
    default int getHealFadingNodeChanceDivisor(){
        return 12500;
    }
}
