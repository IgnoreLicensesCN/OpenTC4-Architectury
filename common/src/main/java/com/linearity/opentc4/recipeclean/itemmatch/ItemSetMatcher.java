package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import lombok.Getter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Collections;
import java.util.List;
import java.util.Set;

public class ItemSetMatcher implements RecipeItemMatcher{
    public static final Codec<ItemSetMatcher> CODEC = BuiltInRegistries.ITEM.byNameCodec()
            .listOf()
            .fieldOf("item_set")
            .xmap(ItemSetMatcher::new, matcher -> matcher.items.stream().toList())
            .codec();
    @Getter
    private final Set<Item> items;
    private final List<ItemStack> sample;
    public ItemSetMatcher(Set<Item> items){
        this.items = Collections.unmodifiableSet(items);
        this.sample = items.stream().map(Item::getDefaultInstance).toList();
    }
    public ItemSetMatcher(List<Item> items){
        this(Set.copyOf(items));
    }

    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        return items.contains(stack.getItem());
    }

    @Override
    public @NotNull("empty -> not supported") List<ItemStack> opentc4$getAvailableItemStackSample() {
        return sample;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"item_set");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}
