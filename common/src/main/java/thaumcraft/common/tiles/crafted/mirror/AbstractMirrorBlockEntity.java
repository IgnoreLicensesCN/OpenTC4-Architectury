package thaumcraft.common.tiles.crafted.mirror;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import com.linearity.opentc4.utils.compoundtag.accessors.resourcelocation.ResourceLocationTagAccessor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.tiles.TileThaumcraft;

import static com.linearity.opentc4.Consts.AbstractMirrorBlockEntityTagAccessors.LINKED_DIM;
import static com.linearity.opentc4.Consts.AbstractMirrorBlockEntityTagAccessors.LINKED_POS;
import static com.linearity.opentc4.OpenTC4.platformUtils;
import static com.linearity.opentc4.utils.compoundtag.accessors.mc.BlockPosAccessor.NULL_POS_TO_WRITE;
import static thaumcraft.common.blocks.crafted.mirror.AbstractMirrorBlock.LINKED;

public class AbstractMirrorBlockEntity extends TileThaumcraft {
    protected int tickCount = System.identityHashCode(this) & 63;
    protected int inc = 40;

    public AbstractMirrorBlockEntity(BlockEntityType<? extends AbstractMirrorBlockEntity> blockEntityType, BlockPos blockPos, BlockState blockState) {
        super(blockEntityType, blockPos, blockState);
    }
    public @Nullable BlockPos linkedPos = null;
    public @Nullable ResourceKey<Level> linkedDim = null;

    @Override
    public void readCustomNBT(CompoundTag compoundTag) {
        super.readCustomNBT(compoundTag);
        linkedPos = LINKED_POS.readFromCompoundTag(compoundTag);
        if (linkedPos == NULL_POS_TO_WRITE){
            linkedDim = null;
        }
        readDimFromTag(compoundTag);
    }
    protected void readDimFromTag(CompoundTag compoundTag) {
        var dimResLoc = LINKED_DIM.readFromCompoundTag(compoundTag);
        var server = platformUtils.getServer();
        if (server == null){
            return;
        }
        linkedDim = ResourceKey.create(Registries.DIMENSION,dimResLoc);
    }

    @Override
    public void writeCustomNBT(CompoundTag compoundTag) {
        super.writeCustomNBT(compoundTag);
        LINKED_POS.writeToCompoundTag(compoundTag,linkedPos != null ? linkedPos : NULL_POS_TO_WRITE);
        LINKED_DIM.writeToCompoundTag(compoundTag,linkedDim != null ? linkedDim.location() : ResourceLocationTagAccessor.EMPTY);
    }

    protected boolean inited = false;

    protected void setLinkedInfoForLinked(){
        var mirror = getValidLinkedMirror();
        if (mirror != null/* && mirror.checkBeingLinkedFrom(this)*/) {
            mirror.linkedPos = getBlockPos();
            assert this.level != null;
            mirror.linkedDim = this.level.dimension();
            mirror.markDirtyAndUpdateSelf();
        }
    }
    protected void setUnlinkedInfoForLinked(){
        var mirror = getValidLinkedMirror();
        if (mirror != null /*&& mirror.checkBeingLinkedFrom(this)*/) {
            mirror.linkedPos = null;
            mirror.linkedDim = null;
            mirror.markDirtyAndUpdateSelf();
        }
        this.linkedDim = null;
        this.linkedPos = null;
    }

    public @Nullable AbstractMirrorBlockEntity getValidLinkedMirror(){
        if (linkedPos == null || linkedDim == null || this.level == null) {
            return null;
        }
        var server = level.getServer();
        if (server == null){
            return null;
        }
        var linkedToLevel = server.getLevel(linkedDim);
        if (!(linkedToLevel instanceof ServerLevel serverLevel)) {
            return null;
        }
        if (!(LevelBlockEntityAccessing.getExistingBlockEntity(serverLevel, this.linkedPos) instanceof AbstractMirrorBlockEntity mirror)) {
            return null;
        }
        return mirror;
    }

    //current has link now
    public boolean checkBeingLinkedFrom(){
        var mirror = getValidLinkedMirror();
        if (mirror == null) {
            return false;
        }
        return checkBeingLinkedFrom(mirror);
    }
    public boolean checkBeingLinkedFrom(AbstractMirrorBlockEntity anotherMirror) {
        if (this.level == null){
            return false;
        }
        return anotherMirror.linkedPos == this.getBlockPos()
                && anotherMirror.linkedDim == this.level.dimension();
    }
    public void blockOnRemoved(){
        setUnlinkedInfoForLinked();
        onDropStack();
    }
    protected void onDropStack(){
        if (this.level == null) {
            return;
        }
        var pos = getBlockPos();
//        OpenTC4.LOGGER.error("dropping stack",new Exception());
        Containers.dropItemStack(this.level,pos.getX(),pos.getY(),pos.getZ(),getDroppedSelfStack());
    }
    public void writeLinkedToTag(@NotNull CompoundTag tag){
        if (this.linkedDim != null && this.linkedPos != null) {
            LINKED_POS.writeToCompoundTag(tag,this.linkedPos);
            LINKED_DIM.writeToCompoundTag(tag,this.linkedDim.location());
        }
    }
    public void writeTagLinkToSelf(@NotNull CompoundTag tag){
        if (this.level == null){
            return;
        }
        LINKED_POS.writeToCompoundTag(tag,getBlockPos());
        LINKED_DIM.writeToCompoundTag(tag,level.dimension().location());
    }
    public void readLinkedFromTag(@NotNull CompoundTag tag){
        this.linkedPos = LINKED_POS.readFromCompoundTag(tag);
        readDimFromTag(tag);
    }
    protected ItemStack getDroppedSelfStack(){
        var stack = new ItemStack(getBlockState().getBlock().asItem());
        if (this.linkedDim != null && this.linkedPos != null) {
            writeLinkedToTag(stack.getOrCreateTag());
        }
        return stack;
    }

    public void serverTick(){
        if (this.level != null && !inited) {
            inited = true;
            setLinkedInfoForLinked();
        }
        this.tickCount += 1;
        if (this.tickCount % this.inc == 0) {
            if (!this.checkBeingLinkedFrom()) {
                if (this.inc < 600) {
                    this.inc += 20;
                }

                this.setLinkedInfoForLinked();
            } else {
                this.inc = 40;
            }
        }
        if (this.tickCount % 32 == 0) {
            boolean linked = this.checkBeingLinkedFrom();
            if (this.level != null && linked != getBlockState().getValue(LINKED)) {
                this.level.setBlockAndUpdate(getBlockPos(),getBlockState().setValue(LINKED,linked));
            }
        }
    }

    @Override
    public String toString() {
        return "AbstractMirrorBlockEntity{" +
                "pos=" + getBlockPos() +
                ", inc=" + inc +
                ", linkedPos=" + linkedPos +
                ", linkedDim=" + linkedDim +
                ", inited=" + inited +
                '}';
    }
}
