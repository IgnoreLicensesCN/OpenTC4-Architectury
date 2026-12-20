package thaumcraft.common.blocks.crafted.infusion;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

public class InfusionMatrixSmallCubeBlock extends Block {
    public static final BooleanProperty LIT = BlockStateProperties.LIT;
    public InfusionMatrixSmallCubeBlock(Properties properties) {
        super(properties);

    }
    public InfusionMatrixSmallCubeBlock() {
        this(
                Properties.of()
                        .strength(3,25)
                        .sound(SoundType.STONE)
                        .requiresCorrectToolForDrops()
                        .noOcclusion()
                        .lightLevel(s -> 10)
        );
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(LIT);
    }
}
