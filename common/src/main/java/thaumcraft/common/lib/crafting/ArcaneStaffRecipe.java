package thaumcraft.common.lib.crafting;

import com.google.common.collect.MapMaker;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import lombok.Getter;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.baseimpl.centivis.HashCentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.crafting.arcane.AbstractArcaneRecipe;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.ThaumcraftResearches;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.items.abstracts.wandabstraction.component.ICraftingCostAspectOwnerComponentItem;
import thaumcraft.common.lib.resourcelocations.AbstractArcaneRecipeResourceLocation;
import thaumcraft.common.tiles.abstracts.IArcaneWorkbenchContainer;

import java.util.List;
import java.util.Map;

import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_CAP_ACCESSOR;
import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.WAND_ROD_ACCESSOR;
import static com.linearity.opentc4.SomeRecipeItemMatchers.*;

//tried
public class ArcaneStaffRecipe extends AbstractArcaneWandRecipe {

    @Getter
    private final List<RecipeItemMatcher> inMatchers = List.of(
            EMPTY_MATCHER, EMPTY_MATCHER, WAND_CAP_MATCHER,
            EMPTY_MATCHER, STAFF_ROD_MATCHER, EMPTY_MATCHER,
            WAND_CAP_MATCHER, EMPTY_MATCHER, EMPTY_MATCHER
    );

    public ArcaneStaffRecipe() {
        super(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID, "arcane_staff"));
    }

    @Override
    public @Nullable ItemStack assembleResult(Map<RecipeItemMatcher, ItemStack> componentMap) {
        var cap = componentMap.get(WAND_CAP_MATCHER);
        var rod = componentMap.get(STAFF_ROD_MATCHER);
        if (cap == null || rod == null) {
            return null;
        }
        var stack = getItemOfResult().getDefaultInstance();
        var tag = stack.getOrCreateTag();
        WAND_CAP_ACCESSOR.writeToCompoundTag(tag, cap);
        WAND_ROD_ACCESSOR.writeToCompoundTag(tag, rod);
        return stack;
    };

    @Override
    public ResearchItem getResearch() {
        return ThaumcraftResearches.SILVERWOOD_STAFF_ROD;
    }

    @Override
    public Item getItemOfResult(){
        return ThaumcraftItemInstances.STAFF_CASTING();
    }
}
