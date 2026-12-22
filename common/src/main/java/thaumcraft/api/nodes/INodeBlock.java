package thaumcraft.api.nodes;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

//implements to
@InterfaceShouldAttachTo(Block.class)
public interface INodeBlock {
    default boolean preventAttackFromAnotherNode(){
        return false;
    };
    default boolean canBeConvertedToEnergizedNode(Level atLevel, BlockPos pos){
        return false;
    }
}
