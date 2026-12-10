package com.linearity.opentc4.recipeclean.itemmatch;

import com.linearity.annotations.JEILikeOnly;
import com.linearity.opentc4.OpenTC4;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ItemClassInstanceOfMatcher implements RecipeItemMatcher{

    private final Class<?> clazz;
    private final List<ItemStack> examples;
    public ItemClassInstanceOfMatcher(Class<?> clazz,List<ItemStack> exampleStacks) {
        this.clazz = clazz;
        this.examples = exampleStacks;
    }
    @Override
    public boolean opentc4$matches(@NotNull ItemStack stack) {
        return clazz.isInstance(stack.getItem());
    }

    @Override
    public @JEILikeOnly @NotNull List<ItemStack> opentc4$getAvailableItemStackSample() {
        return examples;
    }
    private static final Map<Class<?>, ItemClassInstanceOfMatcher> CACHE = new HashMap<>();
    public static ItemClassInstanceOfMatcher of(Class<?> clazz,List<ItemStack> exampleStacks) {
        return CACHE.computeIfAbsent(clazz, clazz1 -> new ItemClassInstanceOfMatcher(clazz1, exampleStacks));
    }

    @Override
    public String toString() {
        return "ItemClassInstanceOfMatcher{" +
                "clazz=" + clazz +
                '}';
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"clazz");
    @Override
    public @NotNull ResourceLocation opentc4$type() {
        return TYPE;
    }
}
