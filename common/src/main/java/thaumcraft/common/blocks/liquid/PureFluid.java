package thaumcraft.common.blocks.liquid;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.items.ThaumcraftItemInstances;

import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.PURE_FLUID;

public abstract class PureFluid extends FlowingFluid {

    public @NotNull Item getBucket() {
        return ThaumcraftItemInstances.PURE_FLUID_BUCKET();
    }

    @Override
    public int getTickDelay(LevelReader levelReader) {
        return 5;
    }

    @Override
    protected @NotNull BlockState createLegacyBlock(FluidState fluidState) {
        return PURE_FLUID().defaultBlockState().setValue(LEVEL, fluidState.getValue(LEVEL));
    }

    @Override
    protected void beforeDestroyingBlock(LevelAccessor world, BlockPos pos, BlockState state) {
//        Block.dropResources(state, world instanceof Level lvl ? lvl : null, pos);
    }


    @Override
    public @NotNull Fluid getFlowing() {
        return ThaumcraftFluids.ThaumcraftFluidInstances.PURE_FLUID_FLOWING();
    }

    @Override
    public @NotNull Fluid getSource() {
        return ThaumcraftFluids.ThaumcraftFluidInstances.PURE_FLUID_SOURCE();
    }

    @Override
    protected boolean canConvertToSource(Level level) {
        return false;
    }

    @Override
    protected int getSlopeFindDistance(LevelReader levelReader) {
        return 4;
    }

    @Override
    protected int getDropOff(LevelReader levelReader) {
        return 1;
    }

    @Override
    protected boolean canBeReplacedWith(FluidState fluidState, BlockGetter blockGetter, BlockPos blockPos, Fluid fluid, Direction direction) {
        return false;
    }

    @Override
    protected float getExplosionResistance() {
        return 100000;
    }

    @Override
    public boolean isSource(FluidState fluidState) {
        return false;
    }

    @Override
    public int getAmount(FluidState fluidState) {
        return fluidState.getValue(LEVEL);
    }
    @Override
    public boolean isSame(Fluid fluid) {
        return fluid == ThaumcraftFluids.ThaumcraftFluidInstances.PURE_FLUID_SOURCE() || fluid == ThaumcraftFluids.ThaumcraftFluidInstances.PURE_FLUID_FLOWING();
    }

    @Override
    protected void createFluidStateDefinition(StateDefinition.Builder<Fluid, FluidState> builder) {
        super.createFluidStateDefinition(builder);
        builder.add(LEVEL);
    }

    public static class PureFluidFlowing extends PureFluid {

    }
    public static class PureFluidSource extends PureFluid {

        @Override
        public boolean isSource(FluidState fluidState) {
            return true;
        }

        @Override
        public int getAmount(FluidState fluidState) {
            return 8;
        }
    }
}
