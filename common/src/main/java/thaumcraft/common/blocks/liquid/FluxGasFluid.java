package thaumcraft.common.blocks.liquid;

import net.minecraft.core.Direction;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.material.FluidState;
import org.jetbrains.annotations.NotNull;

import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.FLUX_GAS;

public class FluxGasFluid extends FiniteFlowingFluid {


    public FluxGasFluid(Direction gravityDirection) {
        super(gravityDirection);
    }
    public FluxGasFluid(){
        this(Direction.UP);
    }

    @Override
    public int getTickDelay(LevelReader levelReader) {
        return 20;
    }

    @Override
    protected @NotNull BlockState createLegacyBlock(FluidState fluidState) {
        return FLUX_GAS().defaultBlockState().setValue(getLiquidLevelProp(), fluidState.getValue(getLiquidLevelProp()));
    }

    public static final int MAX_LEVEL = 8;
    public static final IntegerProperty LIQUID_LEVEL = FluxGooFluid.LIQUID_LEVEL;
    @Override
    public IntegerProperty getLiquidLevelProp() {
        return LIQUID_LEVEL;
    }

    @Override
    public int getMaxLevel() {
        return MAX_LEVEL;
    }
}
