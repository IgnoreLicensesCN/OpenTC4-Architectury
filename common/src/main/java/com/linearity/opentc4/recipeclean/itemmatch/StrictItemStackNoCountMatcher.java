package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

public class StrictItemStackNoCountMatcher implements RecipeItemMatcher {
    public static final Codec<StrictItemStackNoCountMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ItemStack.CODEC.fieldOf("item_stack").forGetter(StrictItemStackNoCountMatcher::getStack)
            ).apply(i, StrictItemStackNoCountMatcher::new)
    );
    @Getter
    private final ItemStack stack;
    private final List<ItemStack> sample;
    public StrictItemStackNoCountMatcher(final ItemStack stack) {
        this.stack = stack.copy();
        stack.setCount(1);
        this.sample = List.of(stack);
    }

    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        return ItemStack.isSameItemSameTags(this.stack,stack);
    }

    @Override
    public @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        return this.sample;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof StrictItemStackNoCountMatcher that)) return false;
        return ItemStack.isSameItemSameTags(this.stack,that.stack);
    }

    @Override
    public int hashCode() {
        return stack.hashCode();
    }

    @Override
    public String toString() {
        return "StrictItemStackNoCountMatcher{" + "stack=" + stack + '}';
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"strict_stack_no_count");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}
