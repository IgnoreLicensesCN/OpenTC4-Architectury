package thaumcraft.common.blocks.crafted.noderelated;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import thaumcraft.api.nodes.INodeLockBlock;
import thaumcraft.common.blocks.abstracts.AbstractNodeLockBlock;
import thaumcraft.common.lib.resourcelocations.NodeLockResourceLocation;

//TODO:Render(use client-local map to keep state)
public class AdvancedNodeStabilizerBlock extends AbstractNodeLockBlock {
    public static final NodeLockResourceLocation NODE_LOCK_ID =
            NodeLockResourceLocation.of(OpenTC4.MOD_ID, "advanced_node_stabilizer");

    public AdvancedNodeStabilizerBlock(Properties properties) {
        super(properties);
    }

    public AdvancedNodeStabilizerBlock() {
        super();
        INodeLockBlock.registerNodeLock(NODE_LOCK_ID, this);
    }

    @Override
    public NodeLockResourceLocation getNodeLockId() {
        return NODE_LOCK_ID;
    }

    @Override
    public int nodeRegenerationDelayMultiplier(Level atLevel, BlockPos lockAtPos) {
        return 20;
    }

    @Override
    public int getHealUnstableNodeChanceDivisor() {
        return Math.max(1, super.getHealUnstableNodeChanceDivisor() / 2);
    }

    @Override
    public int getHealFadingNodeChanceDivisor() {
        return Math.max(1, super.getHealFadingNodeChanceDivisor() / 2);
    }
}
