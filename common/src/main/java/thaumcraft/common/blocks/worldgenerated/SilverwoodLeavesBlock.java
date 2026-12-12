package thaumcraft.common.blocks.worldgenerated;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class SilverwoodLeavesBlock extends LeavesBlock {
    public SilverwoodLeavesBlock() {
        super(BlockBehaviour.Properties.copy(Blocks.OAK_LEAVES).lightLevel(s -> 7));
    }

}
