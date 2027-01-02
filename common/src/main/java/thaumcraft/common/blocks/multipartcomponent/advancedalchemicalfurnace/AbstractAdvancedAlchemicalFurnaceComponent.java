package thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Blocks;
import thaumcraft.common.blocks.abstracts.AbstractMultipartComponentBlock;

public abstract class AbstractAdvancedAlchemicalFurnaceComponent extends AbstractMultipartComponentBlock {
    public AbstractAdvancedAlchemicalFurnaceComponent(Properties properties) {
        super(properties);
    }
    public AbstractAdvancedAlchemicalFurnaceComponent() {
        super(Properties
                .copy(Blocks.IRON_BLOCK)
                .strength(3,17)
        );
    }
}
