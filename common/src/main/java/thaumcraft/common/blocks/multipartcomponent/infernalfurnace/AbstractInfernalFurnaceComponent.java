package thaumcraft.common.blocks.multipartcomponent.infernalfurnace;

import com.linearity.opentc4.VecTransformations;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.blocks.abstracts.AbstractMultipartComponentBlock;
import thaumcraft.common.multiparts.MultipartMatchInfo;


public abstract class AbstractInfernalFurnaceComponent extends AbstractMultipartComponentBlock {
    public AbstractInfernalFurnaceComponent(Properties properties) {
        super(properties);
    }
    public AbstractInfernalFurnaceComponent() {
        this(Properties
                .copy(Blocks.OBSIDIAN)
                .strength(10.0f,500.f)
                .lightLevel(s -> 1)
        );
    }
}
