package thaumcraft.common.blocks.multipartcomponent.infernalfurnace;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;

public abstract class InfernalFurnaceEdgeBlock extends AbstractInfernalFurnaceComponent {
    public InfernalFurnaceEdgeBlock(Properties properties) {
        super(properties);
    }
    public InfernalFurnaceEdgeBlock() {
        super(BlockBehaviour.Properties
                .copy(Blocks.STONE)
                .strength(10.0f,500.f)
                .lightLevel(s -> 1)
                .requiresCorrectToolForDrops()
        );

    }

}
