package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ItemCountMatcher implements RecipeItemMatcher {
    public static final Codec<ItemCountMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    Codec.INT.fieldOf("count").forGetter(ItemCountMatcher::getCount),
                    RecipeItemMatcher.DISPATCH_CODEC.fieldOf("another_matcher").forGetter(ItemCountMatcher::getInnerMatcher)
            ).apply(i, ItemCountMatcher::of)
    );
    @Getter
    private final int count;
    @Getter
    public final RecipeItemMatcher innerMatcher;
    private final List<ItemStack> sample;
    private ItemCountMatcher(final int count, final RecipeItemMatcher innerMatcher) {
        this.count = count;
        this.sample = innerMatcher.opentc4$getAvailableItemStackSample().stream().map(i -> {
            i = i.copy();
            i.setCount(count);
            return i;
        }).toList();
        this.innerMatcher = innerMatcher;
    }

    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        return stack.getCount() == this.count && this.innerMatcher.opentc4$matches(stack);
    }

    @Override
    public @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        return this.sample;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ItemCountMatcher that)) return false;
        return this.count == that.count && this.innerMatcher.equals(that.innerMatcher);
    }

    @Override
    public int hashCode() {
        return count;
    }

    public static @NotNull ItemCountMatcher of(int count, @NotNull RecipeItemMatcher matcher) {
        return new ItemCountMatcher(count, matcher);
    }

    @Override
    public String toString() {
        return "ItemCountMatcher{" + "count=" + count +'}';
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"count");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}

