package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.annotations.InterfaceShouldAttachTo;
import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@InterfaceShouldAttachTo(Item.class)
public interface ItemMatcher extends RecipeItemMatcher {
    Codec<ItemMatcher> CODEC = BuiltInRegistries.ITEM.byNameCodec()
            .fieldOf("item")
            .xmap(ItemMatcher::of, matcher -> (Item) matcher)
            .codec();

    static @NotNull ItemMatcher of(@NotNull final ItemStack stack){
        return of(stack.getItem());
    }

    static @NotNull ItemMatcher of(@NotNull final Item item) {
        return (ItemMatcher) item;
    }
    ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"item");
    @Override
    default @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }

    @Override
    @SuppressWarnings("EqualsBetweenInconvertibleTypes")/*mixin apply this interface to Item.class makes an item must be ItemMatcher*/
    default boolean opentc4$matches(@NotNull ItemStack stack) {
        return stack.getItem() == this;
    }

    //then you may replace this with tagMatcher impl?GLHF
    void opentc4$replaceWith(RecipeItemMatcher matcher);
}
