package thaumcraft.common.blocks.abstracts;

import com.linearity.annotations.UtilityLikeAbstraction;
import com.linearity.opentc4.mixinattachments.ExtendedItemStack;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.Container;
import net.minecraft.world.Containers;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.tiles.abstracts.AbstractPedestalBlockEntity;

import static com.linearity.opentc4.utils.LevelBlockEntityAccessing.getExistingBlockEntity;

@UtilityLikeAbstraction(reason = "lazy to write #use everywhere")
public abstract class AbstractPedestalBlock extends SuppressedWarningBlock implements EntityBlock {
    public AbstractPedestalBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }


    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        if (LevelBlockEntityAccessing.getExistingBlockEntity(level, pos) instanceof Container container){
            Containers.dropContents(level,pos,container);
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }

    @Override
    public @NotNull InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        if (!level.isClientSide) {
            if (LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos) instanceof AbstractPedestalBlockEntity pedestal) {
                if (!pedestal.isEmpty()){
                    var centerPos = blockPos.above().getCenter();
                    boolean dropped = false;
                    for (var stack:pedestal.getInventory()){
                        if (!stack.isEmpty()){
                            dropItemStack(level,centerPos.x,centerPos.y,centerPos.z,stack);
                            pedestal.markDirtyAndUpdateSelf();
                            dropped = true;
                        }
                    }
                    if (dropped){
                        playPickupSound(level, blockPos);
                    }
                } else {
                    var usingStack = player.getItemInHand(interactionHand);
                    if (!usingStack.isEmpty() && pedestal.canPlaceItem(0,usingStack)){
                        var stackToPut = ExtendedItemStack.split(usingStack,1);
                        pedestal.setItem(0, stackToPut);
                        playPickupSound(level,blockPos);
                    }
                }
                return InteractionResult.SUCCESS;
            }
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    private static void playPickupSound(Level level,BlockPos blockPos){
        level.playSound(
                null,
                blockPos,
                SoundEvents.ITEM_PICKUP,
                SoundSource.BLOCKS,
                0.2F,
                ((level.getRandom().nextFloat() - level.getRandom().nextFloat())
                        * 0.7F + 1.0F) * 1.5F);

    }

    private static void dropItemStack(Level level, double d, double e, double f, ItemStack itemStack) {
        ItemEntity itemEntity = new ItemEntity(level, d,e,f, ExtendedItemStack.splitAll(itemStack));
        level.addFreshEntity(itemEntity);
    }


    @Override
    public boolean hasAnalogOutputSignal(BlockState blockState) {
        return true;
    }

    @Override
    public int getAnalogOutputSignal(BlockState blockState, Level level, BlockPos blockPos) {
        if (LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos) instanceof Container container){
            return AbstractContainerMenu.getRedstoneSignalFromContainer(container);
        }
        return 0;
    }
}