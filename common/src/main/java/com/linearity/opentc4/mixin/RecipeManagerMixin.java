package com.linearity.opentc4.mixin;

import com.google.common.collect.ImmutableMap;
import com.google.gson.JsonElement;
import com.linearity.opentc4.mixinattachments.RecipeManagerAccessor;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.util.profiling.ProfilerFiller;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.item.crafting.RecipeType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Mixin(RecipeManager.class)
public class RecipeManagerMixin implements RecipeManagerAccessor {
    @Shadow
    private Map<RecipeType<?>, Map<ResourceLocation, Recipe<?>>> recipes = ImmutableMap.of();
    @Shadow
    private Map<ResourceLocation, Recipe<?>> byName = ImmutableMap.of();

    @WrapMethod(
            method = "apply(Ljava/util/Map;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V"
    )
    private void opentc4$apply$makeMapMutable(Map<ResourceLocation, JsonElement> map, ResourceManager resourceManager, ProfilerFiller profilerFiller, Operation<Void> original){
        original.call(map,resourceManager,profilerFiller);
        recipes = new HashMap<>(recipes);
        byName = new HashMap<>(byName);
    }
    @WrapMethod(
            method = "replaceRecipes"
    )
    private void opentc4$replaceRecipes$makeMapMutable(Iterable<Recipe<?>> iterable, Operation<Void> original){
        original.call(iterable);
        recipes = new HashMap<>(recipes);
        byName = new HashMap<>(byName);
    }

    @Override
    public void opentc4$addRecipes(Collection<Recipe<?>> recipesToAdd) {
        opentc4$ensureModification();
        for (var recipe:recipesToAdd) {
            var type = recipe.getType();
//            System.out.println(recipe);
            recipes.computeIfAbsent(type,_ignored -> new ConcurrentHashMap<>()).put(recipe.getId(), recipe);
            byName.put(recipe.getId(), recipe);
        }
    }

    @Unique
    private void opentc4$ensureModification(){
        if (!(this.recipes instanceof ConcurrentHashMap)) {
            this.recipes = new ConcurrentHashMap<>(this.recipes);
        }
        for (var key: this.recipes.keySet()) {
            recipes.computeIfPresent(key,(recipeType, resourceLocationRecipeMap) -> {
                if (resourceLocationRecipeMap instanceof ConcurrentHashMap) {
                    return resourceLocationRecipeMap;
                }
                return new ConcurrentHashMap<>(resourceLocationRecipeMap);
            });
        }
        if (!(this.byName instanceof ConcurrentHashMap)) {
            this.byName = new ConcurrentHashMap<>(this.byName);
        }
    }
}
