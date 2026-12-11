package thaumcraft.common.blocks.crafted.essentia;

import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.util.RandomSource;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.blocks.abstracts.AbstractExtendedMenuProviderContainerBlock;
import thaumcraft.common.tiles.ThaumcraftBlockEntities;
import thaumcraft.common.tiles.crafted.essentiabe.AlchemicalFurnaceBlockEntity;

import static com.linearity.opentc4.utils.LevelBlockEntityAccessing.getExistingBlockEntity;

public class AlchemicalFurnaceBlock extends AbstractExtendedMenuProviderContainerBlock {
    public static final DirectionProperty FACING = AbstractFurnaceBlock.FACING;
    public static final BooleanProperty LIT = AbstractFurnaceBlock.LIT;
    public static final BooleanProperty HAS_ASPECT = BooleanProperty.create("has_aspect");
    public AlchemicalFurnaceBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(
                this.stateDefinition.any()
                .setValue(FACING, Direction.NORTH)
                .setValue(LIT, false)
                .setValue(HAS_ASPECT, false)
        );
    }
    public AlchemicalFurnaceBlock(){
        this(Properties.copy(Blocks.FURNACE).strength(3,25).lightLevel(state -> state.getValue(LIT) ? 12 : 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING, LIT, HAS_ASPECT);
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext arg) {
        return this.defaultBlockState().setValue(FACING, arg.getHorizontalDirection().getOpposite());
    }


    @Override
    public @NotNull RenderShape getRenderShape(BlockState arg) {
        return RenderShape.MODEL;
    }

    @Override
    public @NotNull BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING,rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public @NotNull BlockState mirror(BlockState state, Mirror mirror) {
        return state.setValue(FACING,mirror.mirror(state.getValue(FACING)));
    }
    
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        if (blockState.getBlock() == this){
            return new AlchemicalFurnaceBlockEntity(blockPos,blockState);
        }
        return null;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> blockEntityType) {
        if (
                level != null
                && blockState.getBlock() == this
                        && blockEntityType == ThaumcraftBlockEntities.BlockEntityTypeInstances.ALCHEMICAL_FURNACE()
        ) {
            if ((!level.isClientSide)){
                return (level1, blockPos, blockState2, blockEntity) ->{
                    if (blockEntity instanceof AlchemicalFurnaceBlockEntity alchemicalFurnace) {
                        alchemicalFurnace.serverTick();
                    }
                };
            }else {
                return (level1, blockPos, blockState2, blockEntity) ->{
                    if (blockEntity instanceof AlchemicalFurnaceBlockEntity alchemicalFurnace) {
                        alchemicalFurnace.clientTick();
                    }
                };
            }

        }
        return null;
    }

    @Override
    public void animateTick(BlockState blockState, Level w, BlockPos blockPos, RandomSource r) {
        var i = blockPos.getX();
        int j = blockPos.getY();
        int k = blockPos.getZ();
        float f = (float)i + 0.5F;
        float f1 = (float)j + 0.2F + r.nextFloat() * 5.0F / 16.0F;
        float f2 = (float)k + 0.5F;
        float f3 = 0.52F;
        float f4 = r.nextFloat() * 0.5F - 0.25F;
        w.addParticle(ParticleTypes.SMOKE, f - f3, f1, f2 + f4, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.FLAME, f - f3, f1, f2 + f4, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.SMOKE, f + f3, f1, f2 + f4, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.FLAME, f + f3, f1, f2 + f4, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.SMOKE, f + f4, f1, f2 - f3, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.FLAME, f + f4, f1, f2 - f3, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.SMOKE, f + f4, f1, f2 + f3, 0.0F, 0.0F, 0.0F);
        w.addParticle(ParticleTypes.FLAME, f + f4, f1, f2 + f3, 0.0F, 0.0F, 0.0F);
    }

    @Override
    public boolean hasAnalogOutputSignal(BlockState arg) {
        return true;
    }

    @Override
    public int getAnalogOutputSignal(BlockState arg, Level arg2, BlockPos arg3) {
        return AbstractContainerMenu.getRedstoneSignalFromBlockEntity(LevelBlockEntityAccessing.getExistingBlockEntity(arg2, arg3));
    }
}
