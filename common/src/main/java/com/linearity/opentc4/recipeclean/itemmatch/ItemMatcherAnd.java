package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.util.internal.UnstableApi;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;

@UnstableApi//i dont suggest...how do you sample it?
public class ItemMatcherAnd extends RecipeItemMatcher{
    public static final Codec<ItemMatcherAnd> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    RecipeItemMatcher.DISPATCH_CODEC.listOf().fieldOf("matchers").forGetter(a -> Arrays.asList(a.getMatchers()))
            ).apply(i, ItemMatcherAnd::new)
    );
    @Getter
    private final RecipeItemMatcher[] matchers;
    public ItemMatcherAnd(RecipeItemMatcher... matchers) {
        this.matchers = matchers;
    }

    public ItemMatcherAnd(List<RecipeItemMatcher> recipeItemMatchers) {
        this.matchers = recipeItemMatchers.toArray(new RecipeItemMatcher[0]);
    }

    @Override
    public boolean matches(@NotNull ItemStack stack) {
        for (RecipeItemMatcher matcher : matchers) {
            if (!matcher.matches(stack)){
                return false;
            }
        }
        return true;
    }
    @ApiStatus.Experimental
    @Override
    public @NotNull List<ItemStack> getAvailableItemStackSample() {
        return pickByTime(matchers).getAvailableItemStackSample();
    }

    @Override
    public String toString() {
        return Arrays.toString(matchers);
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"matcher_and");
    @Override
    public @NotNull ResourceLocation type() {
        return TYPE;
    }
}
