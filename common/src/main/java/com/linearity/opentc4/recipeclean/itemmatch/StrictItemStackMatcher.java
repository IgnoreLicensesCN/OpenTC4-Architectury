package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;

public class StrictItemStackMatcher implements RecipeItemMatcher {
    public static final Codec<StrictItemStackMatcher> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    ItemStack.CODEC.fieldOf("item_stack").forGetter(StrictItemStackMatcher::getStack)
            ).apply(i, StrictItemStackMatcher::new)
    );
    @Getter
    private final ItemStack stack;
    private final List<ItemStack> sample;
    public StrictItemStackMatcher(final ItemStack stack) {
        this.stack = stack.copy();
        this.sample = List.of(stack);
    }

    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        return ItemStack.matches(this.stack,stack);
    }

    @Override
    public @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        return this.sample;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof StrictItemStackMatcher that)) return false;
        return ItemStack.matches(this.stack,that.stack);
    }

    @Override
    public int hashCode() {
        return stack.hashCode();
    }

    @Override
    public String toString() {
        return "StrictItemStackMatcher{" + "stack=" + stack + '}';
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"strict_stack");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}
