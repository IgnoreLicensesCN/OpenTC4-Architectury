package thaumcraft.common.blocks.crafted.pavingstone;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RedstoneTorchBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.tiles.ThaumcraftBlockEntities;
import thaumcraft.common.tiles.crafted.WardingStoneBlockEntity;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;

public class PavingStoneWardingBlock extends SuppressedWarningBlock implements EntityBlock {
    public PavingStoneWardingBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(LIT, false)
        );
    }

    public PavingStoneWardingBlock() {
        this(Properties.copy(Blocks.STONE)
                .strength(2.f, 10.f)
        );
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        if (blockState.getBlock() != this){
            return null;
        }
        return new WardingStoneBlockEntity(blockPos, blockState);
    }

    @Override
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> blockEntityType) {
        if (blockState.getBlock() != this){
            return null;
        }
        if (level.isClientSide()) {
            return null;
        }
        if (blockEntityType != ThaumcraftBlockEntities.BlockEntityTypeInstances.WARDING_STONE()) {
            return null;
        }
        if (level.isClientSide){
            return null;
        }
        return (level1, blockPos, blockState1, blockEntity) -> {
            if (blockEntity instanceof WardingStoneBlockEntity wardingStoneBlockEntity){
                wardingStoneBlockEntity.serverTick();
            }
        };
    }



    //redstone lamp
    public static final BooleanProperty LIT = RedstoneTorchBlock.LIT;
    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext arg) {
        return this.defaultBlockState().setValue(LIT, arg.getLevel().hasNeighborSignal(arg.getClickedPos()));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(LIT);
    }

    public boolean isCharged(BlockState state) {
        return state.getValue(LIT);
    }


    @Override
    public void neighborChanged(BlockState arg, Level arg2, BlockPos arg3, Block arg4, BlockPos arg5, boolean bl) {
        if (!arg2.isClientSide) {
            boolean bl2 = arg.getValue(LIT);
            if (bl2 != arg2.hasNeighborSignal(arg3)) {
                if (bl2) {
                    arg2.scheduleTick(arg3, this, 4);
                } else {
                    arg2.setBlock(arg3, arg.cycle(LIT), 2);
                }
            }
        }
    }
    @Override
    public void tick(BlockState arg, ServerLevel arg2, BlockPos arg3, RandomSource arg4) {
        if (arg.getValue(LIT) && !arg2.hasNeighborSignal(arg3)) {
            arg2.setBlock(arg3, arg.cycle(LIT), 2);
        }
    }
}
