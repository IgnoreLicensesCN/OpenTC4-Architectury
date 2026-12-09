package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.annotations.InterfaceShouldAttachTo;
import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

@InterfaceShouldAttachTo(Item.class)
public interface ItemMatcher extends RecipeItemMatcher {
    Codec<ItemMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    BuiltInRegistries.ITEM.byNameCodec().fieldOf("item").forGetter(itemMatcher -> (Item) itemMatcher)
            ).apply(i, ItemMatcher::of)
    );

    static @NotNull ItemMatcher of(@NotNull final ItemStack stack){
        return of(stack.getItem());
    }

    static @NotNull ItemMatcher of(@NotNull final Item item) {
        return (ItemMatcher) item;
    }
    ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"item");
    default @NotNull ResourceLocation type() {
        return TYPE;
    }

    default boolean matches(@NotNull ItemStack stack) {
        return stack.getItem() == this;
    }
}
