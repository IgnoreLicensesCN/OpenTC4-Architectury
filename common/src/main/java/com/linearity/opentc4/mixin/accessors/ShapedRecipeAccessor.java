package com.linearity.opentc4.mixin.accessors;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapedRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Map;

@Mixin(ShapedRecipe.class)
public interface ShapedRecipeAccessor {
    @Invoker("keyFromJson")
    static Map<String, Ingredient> invokeKeyFromJson(JsonObject jsonObject) {
        throw new AssertionError();
    }

    @Invoker("patternFromJson")
    static String[] invokePatternFromJson(JsonArray jsonArray) {
        throw new AssertionError();
    }

    @Invoker("shrink")
    static String[] invokeShrink(String[] pattern) {
        throw new AssertionError();
    }
}
