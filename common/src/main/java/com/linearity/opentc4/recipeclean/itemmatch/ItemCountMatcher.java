package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ItemCountMatcher extends RecipeItemMatcher {
    public static final Codec<ItemCountMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    Codec.INT.fieldOf("count").forGetter(ItemCountMatcher::getCount)
            ).apply(i, ItemCountMatcher::of)
    );
    private static final Int2ObjectMap<ItemCountMatcher> cache = new Int2ObjectOpenHashMap<>();
    @Getter
    private final int count;
    private final List<ItemStack> sample;
    private ItemCountMatcher(final int count) {
        this.count = count;
        this.sample = List.of(ItemStack.EMPTY);
    }

    @Override
    public boolean matches(@NotNull ItemStack stack) {
        return stack.getCount() == this.count;
    }

    @Override
    public @NotNull List<ItemStack> getAvailableItemStackSample() {
        return this.sample;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ItemCountMatcher that)) return false;
        return this.count == that.count;
    }

    @Override
    public int hashCode() {
        return count;
    }

    public static @NotNull ItemCountMatcher of(int count) {
        return cache.computeIfAbsent(count, ItemCountMatcher::new);
    }

    @Override
    public String toString() {
        return "ItemCountMatcher{" + "count=" + count +'}';
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"count");
    @Override
    public @NotNull ResourceLocation type() {
        return TYPE;
    }
}

