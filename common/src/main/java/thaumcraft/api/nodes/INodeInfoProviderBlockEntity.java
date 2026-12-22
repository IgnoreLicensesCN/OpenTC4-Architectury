package thaumcraft.api.nodes;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.world.level.block.entity.BlockEntity;

@InterfaceShouldAttachTo(BlockEntity.class)
public interface INodeInfoProviderBlockEntity {
    NodeInfo getNodeInfo();
}
