package thaumcraft.api.listeners.worldgen.node.consts;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.Level;
import thaumcraft.api.listeners.worldgen.node.CreateNodeContext;
import thaumcraft.api.listeners.worldgen.node.listeners.CreateNodeListener;
import thaumcraft.api.nodes.INodeBlockEntity;
import thaumcraft.api.nodes.NodeModifier;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.tiles.abstracts.AbstractNodeBlockEntity;

import static com.linearity.opentc4.utils.LevelBlockEntityAccessing.getExistingBlockEntity;

public class CreateNodeListeners {
    public static CreateNodeListener DEFAULT_NODE_CREATOR = new CreateNodeListener(0) {
        @Override
        public boolean onCreateNode(Level world, CreateNodeContext context) {
            return defaultOnCreateNode(world, context);
        }

        @Override
        public boolean onCreateNode(WorldGenLevel world, CreateNodeContext context) {
            return defaultOnCreateNode(world, context);
        }
    };

    public static boolean defaultOnCreateNode(LevelAccessor world, CreateNodeContext context) {
        if (world.getBlockState(context.pos).isAir()) {
            world.setBlock(context.pos, ThaumcraftBlocks.ThaumcraftBlockInstances.AURA_NODE().defaultBlockState(), 3);
        }

        BlockEntity te = getExistingBlockEntity(world, context.pos);
        if (te == null) {return false;}
        if (te instanceof INodeBlockEntity nodeBlockEntity) {
            nodeBlockEntity.setNodeType(context.nodeType);
            nodeBlockEntity.setNodeModifier(context.nodeModifier == null ? NodeModifier.EMPTY : context.nodeModifier);
            nodeBlockEntity.setAspectsWithBase(context.aspects);
        }
        return false;
    }
}
