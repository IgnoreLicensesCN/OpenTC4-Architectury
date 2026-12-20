package thaumcraft.client.renderers.item.itembe;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.tiles.crafted.HungryChestBlockEntity;

import static thaumcraft.common.items.ThaumcraftItemInstances.HUNGRY_CHEST;


public class HungryChestItemRenderer implements BlockEntityProviderWithoutLevelProviderByItemContext {

    public static final HungryChestItemRenderer INSTANCE = new HungryChestItemRenderer();


    private BlockEntity beForRendering = null;

    @Override
    public @Nullable BlockEntity getBlockEntityFor(ItemStack stack, ItemDisplayContext ctx) {
        if (stack.getItem() == HUNGRY_CHEST()) {
            if (beForRendering == null) {
                beForRendering = new HungryChestBlockEntity(BlockPos.ZERO, HUNGRY_CHEST().getBlock().defaultBlockState());
            }
            return beForRendering;
        }
        return null;
    }
}
