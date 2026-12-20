package thaumcraft.client.renderers.item.itembe;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.tiles.crafted.HungryChestBlockEntity;
import thaumcraft.common.tiles.crafted.infusion.InfusionMatrixBlockEntity;

import static thaumcraft.common.items.ThaumcraftItemInstances.HUNGRY_CHEST;
import static thaumcraft.common.items.ThaumcraftItemInstances.INFUSION_MATRIX;


public class InfusionMatrixItemRenderer implements BlockEntityProviderWithoutLevelProviderByItemContext {

    public static final InfusionMatrixItemRenderer INSTANCE = new InfusionMatrixItemRenderer();


    private BlockEntity beForRendering = null;

    @Override
    public @Nullable BlockEntity getBlockEntityFor(ItemStack stack, ItemDisplayContext ctx) {
        if (stack.getItem() == INFUSION_MATRIX()) {
            if (beForRendering == null) {
                beForRendering = new InfusionMatrixBlockEntity(BlockPos.ZERO, INFUSION_MATRIX().getBlock().defaultBlockState());
            }
            return beForRendering;
        }
        return null;
    }
}
