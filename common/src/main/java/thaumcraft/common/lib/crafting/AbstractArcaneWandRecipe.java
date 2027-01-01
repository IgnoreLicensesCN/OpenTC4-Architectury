package thaumcraft.common.lib.crafting;

import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.baseimpl.centivis.HashCentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.crafting.arcane.AbstractArcaneRecipe;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.items.abstracts.wandabstraction.component.ICraftingCostAspectOwnerComponentItem;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;
import thaumcraft.common.tiles.abstracts.IArcaneWorkbenchContainer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.IntBinaryOperator;

import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_CAP_ACCESSOR;
import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_ROD_ACCESSOR;
import static com.linearity.opentc4.SomeRecipeItemMatchers.WAND_CAP_MATCHER;
import static com.linearity.opentc4.SomeRecipeItemMatchers.WAND_ROD_MATCHER;

public abstract class AbstractArcaneWandRecipe extends AbstractArcaneRecipe {
    public AbstractArcaneWandRecipe(@NotNull AbstractArcaneRecipeResourceLocation recipeID) {
        super(recipeID);
    }

    public abstract List<RecipeItemMatcher>/*size:9*/ getInMatchers();

    public int mergeCost(int costOld,int costNew) {
        return  ((costOld * costNew) / 100);
    }

    public abstract Item getItemOfResult();

    public @Nullable ResearchItem getResearch() {
        return null;
    }

    @Override
    public boolean matches(
            IArcaneWorkbenchContainer inv,
            Level world,
            LivingEntity entityExecutingRecipe
    ) {
        var research = getResearch();
        if (research != null && !research.isLivingEntityCompletedResearch(entityExecutingRecipe)) {
            return false;
        }
        var stacks = inv.getInputItemStacks();
        var result = getResult(stacks);
        return result != null;
    }

    @Override
    public ItemStack getCraftingResult(IArcaneWorkbenchContainer var1) {
        var result = getResult(var1.getInputItemStacks());
        if (result == null) {
            return ItemStack.EMPTY;
        }
        return result.a().copy();
    }

    @Override
    public int getRecipeSize() {
        return 9;
    }

    @Override
    public CentiVisList<Aspect> getCentiVisCost(IArcaneWorkbenchContainer var1) {
        var stacks = var1.getInputItemStacks();
        return getCost(stacks);
    }

    public CentiVisList<Aspect> getCost(List<ItemStack> stacks) {
        var result = getResult(stacks);
        if (result == null) {
            return UnmodifiableCentiVisList.of();
        }
        return result.b();
    }

    @Override
    public boolean matchViaOutput(ItemStack res) {
        return res.getItem() == getItemOfResult();
    }

    protected Map<RecipeItemMatcher, ItemStack> retrieveComponentToItemStackMap(List<ItemStack> stacks) {
        if (stacks.size() != 9) {
            return null;
        }
        Map<RecipeItemMatcher, ItemStack> result = new HashMap<>();
        var inMatchers = getInMatchers();
        for (int i = 0; i < 9; i++) {
            var currentStack = stacks.get(i);
            var currentMatcher = inMatchers.get(i);
            if (!currentMatcher.opentc4$matches(currentStack)) {
                return null;
            }
            var inside = result.put(currentMatcher, currentStack);
            if (inside != null && !ItemStack.isSameItemSameTags(inside, currentStack)) {
                return null;
            }
        }
        return result;
    }


    public @Nullable ItemStack assembleResult(Map<RecipeItemMatcher, ItemStack> componentMap) {
        var cap = componentMap.get(WAND_CAP_MATCHER);
        var rod = componentMap.get(WAND_ROD_MATCHER);
        if (cap == null || rod == null) {
            return null;
        }
        var stack = getItemOfResult().getDefaultInstance();
        var tag = stack.getOrCreateTag();
        WAND_CAP_ACCESSOR.writeToCompoundTag(tag, cap);
        WAND_ROD_ACCESSOR.writeToCompoundTag(tag, rod);
        return stack;
    };

    public @Nullable SimplePair<ItemStack/*result*/, CentiVisList<Aspect>> getResult(List<ItemStack> stacks) {
        var componentMap = retrieveComponentToItemStackMap(stacks);
        if (componentMap == null) {
            return null;
        }

        return buildResult(componentMap);
    }

    protected @Nullable SimplePair<ItemStack, CentiVisList<Aspect>> buildResult(
            Map<RecipeItemMatcher, ItemStack> componentMap
    ) {
        var requiredCentiVis = new HashCentiVisList<>();
        IntBinaryOperator mergeCostFunction = this::mergeCost;
        for (var itemStackComponent : componentMap.values()) {
            if (itemStackComponent.getItem() instanceof ICraftingCostAspectOwnerComponentItem<?> costOwner) {
                for (var costPair : costOwner.getCraftingCostCentiVis()) {
                    requiredCentiVis.merge(costPair.left(), costPair.rightInt(), mergeCostFunction);
                }
            }
        }
        var wandResult = assembleResult(componentMap);
        if (wandResult == null) {
            return null;
        }
        return new SimplePair<>(wandResult, requiredCentiVis);
    }
}
