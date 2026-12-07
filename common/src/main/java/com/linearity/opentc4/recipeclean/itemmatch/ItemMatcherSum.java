package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.opentc4.OpenTC4;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.Arrays;
import java.util.List;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;

public class ItemMatcherSum extends RecipeItemMatcher{
    public static final Codec<ItemMatcherSum> CODEC = RecordCodecBuilder.create(
            i -> i.group(
                    RecipeItemMatcher.DISPATCH_CODEC.listOf().fieldOf("matchers").forGetter(a -> Arrays.asList(a.getMatchers()))
            ).apply(i, ItemMatcherSum::new)
    );
    @Getter
    private final RecipeItemMatcher[] matchers;
    private final List<RecipeItemMatcher> matchersForSample;
    public ItemMatcherSum(RecipeItemMatcher... matchers) {
        this.matchers = matchers;
        matchersForSample = Arrays.stream(matchers).filter(m -> !(m instanceof ItemCountMatcher)).toList();
    }

    public ItemMatcherSum(List<RecipeItemMatcher> recipeItemMatchers) {
        this.matchers = recipeItemMatchers.toArray(new RecipeItemMatcher[0]);
        matchersForSample = recipeItemMatchers.stream().filter(m -> !(m instanceof ItemCountMatcher)).toList();
    }

    @Override
    public boolean matches(@NotNull ItemStack stack) {
        for (RecipeItemMatcher matcher : matchers) {
            if (matcher.matches(stack)){
                return true;
            }
        }
        return false;
    }

    @Override
    public @NotNull List<ItemStack> getAvailableItemStackSample() {
        return pickByTime(matchersForSample).getAvailableItemStackSample();
    }

    @Override
    public String toString() {
        return Arrays.toString(matchers);
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"matcher_sum");
    @Override
    public @NotNull ResourceLocation type() {
        return TYPE;
    }
}
