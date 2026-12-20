package thaumcraft.client.renderers.item.itembe;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

public interface BlockEntityProviderWithoutLevelProviderByItemContext {

    Map<Item,BlockEntityProviderWithoutLevelProviderByItemContext> RENDERABLE_BE_PROVIDERS_FOR_ITEMS = new HashMap<>();


     @Nullable BlockEntity getBlockEntityFor(ItemStack stack, ItemDisplayContext ctx);
}
