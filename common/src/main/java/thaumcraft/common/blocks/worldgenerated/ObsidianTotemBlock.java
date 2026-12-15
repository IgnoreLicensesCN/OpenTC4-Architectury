package thaumcraft.common.blocks.worldgenerated;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;

public class ObsidianTotemBlock extends SuppressedWarningBlock {
    public static final BooleanProperty UP_HAS_TOTEM = BooleanProperty.create("up_has_totem");
    public static final BooleanProperty BOTTOM_HAS_TOTEM = BooleanProperty.create("bottom_has_totem");
    public ObsidianTotemBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(
                this.stateDefinition.any()
                        .setValue(UP_HAS_TOTEM, false)
                        .setValue(BOTTOM_HAS_TOTEM, false)
        );
    }
    public ObsidianTotemBlock() {
        this(BlockBehaviour.Properties.copy(Blocks.OBSIDIAN).explosionResistance(999));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Level level = ctx.getLevel();
        BlockPos pos = ctx.getClickedPos();
        boolean up = level.getBlockState(pos.above()).getBlock() instanceof ObsidianTotemBlock;
        boolean bottom = level.getBlockState(pos.below()).getBlock() instanceof ObsidianTotemBlock;
        return this.defaultBlockState().setValue(UP_HAS_TOTEM, up).setValue(BOTTOM_HAS_TOTEM, bottom);
    }
    @Override
    public @NotNull BlockState updateShape(BlockState prevState, Direction changeFromDirection, BlockState neighborState, LevelAccessor level, BlockPos pos, BlockPos changedPos) {
        boolean up = level.getBlockState(pos.above()).getBlock() instanceof ObsidianTotemBlock;
        boolean bottom = level.getBlockState(pos.below()).getBlock() instanceof ObsidianTotemBlock;
        return this.defaultBlockState().setValue(UP_HAS_TOTEM, up).setValue(BOTTOM_HAS_TOTEM, bottom);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(UP_HAS_TOTEM,BOTTOM_HAS_TOTEM);
    }

}
