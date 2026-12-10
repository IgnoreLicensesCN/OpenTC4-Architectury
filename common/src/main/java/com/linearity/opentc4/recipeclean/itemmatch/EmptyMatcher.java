package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

//obviously,we need only one
public class EmptyMatcher implements RecipeItemMatcher {
    public static final EmptyMatcher EMPTY_MATCHER = new EmptyMatcher();
    public static final Codec<EmptyMatcher> CODEC = Codec.unit(EMPTY_MATCHER);

    private static final List<ItemStack> EMPTY_SINGLE = List.of(ItemStack.EMPTY);
    private EmptyMatcher() {}
    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        return stack.isEmpty();
    }

    @Override
    public @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        return EMPTY_SINGLE;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"empty");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}
