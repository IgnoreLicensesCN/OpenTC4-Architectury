package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.annotations.JEILikeOnly;
import com.linearity.opentc4.utils.jsonparse.GsonDispatcher;
import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//oh i mean using List<Object> to make this is terrible.
public interface RecipeItemMatcher extends ReturnItemStackAfterConsume , GsonDispatcher.ResourceLocationTypeOwner {
    GsonDispatcher<RecipeItemMatcher> DISPATCHER = new GsonDispatcher<>(RecipeItemMatcher.class);
    static void init(){
        DISPATCHER.register(EmptyMatcher.TYPE,EmptyMatcher.class);
        DISPATCHER.register(EnchantableMatcher.TYPE,EnchantableMatcher.class);
        DISPATCHER.register(EnchantableResultMatcher.TYPE,EnchantableResultMatcher.class);
        DISPATCHER.register(IgnoresDamageAndCountItemStackMatcher.TYPE,IgnoresDamageAndCountItemStackMatcher.class);
        DISPATCHER.register(ItemAndDamageMatcher.TYPE,ItemAndDamageMatcher.class);
        DISPATCHER.register(ItemCountMatcher.TYPE,ItemCountMatcher.class);
        DISPATCHER.register(ItemMatcher.TYPE,ItemMatcher.class);
        DISPATCHER.register(ItemSetMatcher.TYPE,ItemSetMatcher.class);
        DISPATCHER.register(MatcherAnd.TYPE, MatcherAnd.class);
        DISPATCHER.register(MatcherOr.TYPE, MatcherOr.class);
        DISPATCHER.register(StrictItemStackMatcher.TYPE,StrictItemStackMatcher.class);
        DISPATCHER.register(StrictItemStackNoCountMatcher.TYPE,StrictItemStackNoCountMatcher.class);
        DISPATCHER.register(TagItemMatcher.TYPE,TagItemMatcher.class);
    }
    //should not modify stack
    boolean opentc4$matches(@NotNull ItemStack stack);

    //fill as many as possible,except tool with different durability.
    @JEILikeOnly
    @NotNull("empty -> not supported") List<ItemStack> opentc4$getAvailableItemStackSample();
    default ItemStack opentc4$getRemainingStack(ItemStack stack) {
        var remaining = stack.getItem().getCraftingRemainingItem();
        if (remaining == null) {
            return ItemStack.EMPTY;
        }
        return new ItemStack(remaining,stack.getCount());
    }
}
