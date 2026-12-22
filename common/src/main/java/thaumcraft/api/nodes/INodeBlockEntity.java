package thaumcraft.api.nodes;

import com.linearity.annotations.InterfaceShouldAttachTo;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.IWorldlyCentiVisContainerBlockEntity;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.nodes.modifiers.NodeModifier;
import thaumcraft.api.nodes.types.NodeType;
import thaumcraft.common.lib.resourcelocations.NodeLockResourceLocation;

@InterfaceShouldAttachTo(BlockEntity.class)
public interface INodeBlockEntity extends IWorldlyCentiVisContainerBlockEntity<Aspect>, INodeInfoProviderBlockEntity {

    /**
     * @return Unique identifier to distinguish nodes. Normal node id's are based on world id and coordinates
     */
    ResourceLocation getId();

    AspectList<Aspect> getAspectsBase();

    /**
     * @return the type of node
     */
    NodeType getNodeType();

    /**
     * Set the type of node
     */
    void setNodeType(NodeType nodeType);

    /**
     * Set the node modifier
     */
    void setNodeModifier(NodeModifier nodeModifier);

    /**
     * @return the node modifier
     */
    NodeModifier getNodeModifier();

    /**
     * @return the maximum capacity of each aspect the node can hold
     */
    int getNodeVisBase(Aspect aspect);

    /**
     * Set the maximum capacity of each aspect the node can hold
     */
    void setNodeVisBase(Aspect aspect, short nodeVisBase);

    @Nullable INodeLockBlock getCurrentNodeLock();

    @NotNull BlockPos getNodeLockPos();

    Level getLevel();

    BlockPos getBlockPos();


    void setRegenerationTickPeriod(int regenerationTickPeriod);

    int getRegenerationTickPeriod();

    void setChanged();

    BlockState getBlockState();

    NodeLockResourceLocation getLockId();

    Aspect takeRandomPrimalFromSource();

    int getTickCount();

    void nodeChange();

    void setWait(int wait);
}
