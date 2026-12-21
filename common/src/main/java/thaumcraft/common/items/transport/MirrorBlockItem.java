package thaumcraft.common.items.transport;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.tiles.crafted.mirror.AbstractMirrorBlockEntity;

import java.util.List;

import static com.linearity.opentc4.Consts.AbstractMirrorBlockEntityTagAccessors.LINKED_DIM;
import static com.linearity.opentc4.Consts.AbstractMirrorBlockEntityTagAccessors.LINKED_POS;
import static com.linearity.opentc4.utils.LevelBlockEntityAccessing.getExistingBlockEntity;

public class MirrorBlockItem extends BlockItem {
    public MirrorBlockItem(Block block, Properties properties) {
        super(block, properties);
    }

    @Override
    public void appendHoverText(ItemStack itemStack, @Nullable Level level, List<Component> list, TooltipFlag tooltipFlag) {
        super.appendHoverText(itemStack, level, list, tooltipFlag);
        if (itemStack.hasTag()) {
            var tag = itemStack.getTag();
            if (tag != null) {
                if (LINKED_POS.compoundTagHasKey(tag) && LINKED_DIM.compoundTagHasKey(tag)) {
                    list.add(Component.translatable("tooltip.thaumcraft.mirror.linked_to"));
                    list.add(Component.literal(LINKED_POS.readFromCompoundTag(tag).toString()));
                    list.add(Component.literal(LINKED_DIM.readFromCompoundTag(tag).toString()));
                }
            }
        }
    }

    @Override
    public InteractionResult useOn(UseOnContext useOnContext) {
        Level level = useOnContext.getLevel();
        BlockPos clickedPos = useOnContext.getClickedPos();
        var stack = useOnContext.getItemInHand();
        if (!level.isClientSide){
            if (getExistingBlockEntity(level, (clickedPos)) instanceof AbstractMirrorBlockEntity mirror) {
                if (mirror.getBlockState().getBlock().asItem() == this) {
                    var splitStack = stack.split(1);
                    mirror.writeTagLinkToSelf(splitStack.getOrCreateTag());
                    level.addFreshEntity(new ItemEntity(level, clickedPos.getX() + 0.5F, clickedPos.getY() + 0.5F, clickedPos.getZ() + 0.5F, splitStack));
                }
            }
        }
        return super.useOn(useOnContext);
    }
}
