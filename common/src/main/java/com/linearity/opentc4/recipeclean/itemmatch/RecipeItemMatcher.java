package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.annotations.JEILikeOnly;
import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

//oh i mean using List<Object> to make this is terrible.
public interface RecipeItemMatcher extends ReturnItemStackAfterConsume {
    public static final Map<ResourceLocation,Codec<? extends RecipeItemMatcher>> ID_TO_CODEC = new HashMap<>();
    public static final Codec<RecipeItemMatcher> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            RecipeItemMatcher::type,
            ID_TO_CODEC::get
    );
    public static void init(){
        ID_TO_CODEC.put(EmptyMatcher.TYPE,EmptyMatcher.CODEC);
        ID_TO_CODEC.put(EnchantableMatcher.TYPE,EnchantableMatcher.CODEC);
        ID_TO_CODEC.put(EnchantableResultMatcher.TYPE,EnchantableResultMatcher.CODEC);
        ID_TO_CODEC.put(IgnoresDamageAndCountItemStackMatcher.TYPE,IgnoresDamageAndCountItemStackMatcher.CODEC);
        ID_TO_CODEC.put(ItemAndDamageMatcher.TYPE,ItemAndDamageMatcher.CODEC);
        ID_TO_CODEC.put(ItemCountMatcher.TYPE,ItemCountMatcher.CODEC);
        ID_TO_CODEC.put(ItemMatcher.TYPE,ItemMatcher.CODEC);
        ID_TO_CODEC.put(MatcherAnd.TYPE, MatcherAnd.CODEC);
        ID_TO_CODEC.put(MatcherOr.TYPE, MatcherOr.CODEC);
        ID_TO_CODEC.put(StrictItemStackMatcher.TYPE,StrictItemStackMatcher.CODEC);
        ID_TO_CODEC.put(StrictItemStackNoCountMatcher.TYPE,StrictItemStackNoCountMatcher.CODEC);
        ID_TO_CODEC.put(TagItemMatcher.TYPE,TagItemMatcher.CODEC);
    }
    //should not modify stack
    public abstract boolean matches(@NotNull ItemStack stack);

    //fill as many as possible,except tool with different durability.
    @JEILikeOnly
    public abstract @NotNull("empty -> not supported") List<ItemStack> opentc4$getAvailableItemStackSample();
    default ItemStack getRemainingStack(ItemStack stack) {
        var remaining = stack.getItem().getCraftingRemainingItem();
        if (remaining == null) {
            return ItemStack.EMPTY;
        }
        return new ItemStack(remaining,stack.getCount());
    }
    public abstract @NotNull ResourceLocation type();
}
