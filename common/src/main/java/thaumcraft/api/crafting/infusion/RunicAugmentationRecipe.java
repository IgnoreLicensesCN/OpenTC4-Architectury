package thaumcraft.api.crafting.infusion;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.HashAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.ThaumcraftResearches;
import thaumcraft.common.lib.resourcelocations.InfusionRecipeResourceLocation;
import thaumcraft.common.runicshield.IAugmentationRunicShieldProviderItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.linearity.opentc4.SomeRecipeItemMatchers.DIAMOND_MATCHER;
import static com.linearity.opentc4.SomeRecipeItemMatchers.SALIS_MUNDUS_MATCHER;

public class RunicAugmentationRecipe extends InfusionRecipe {
    public static final InfusionRecipeResourceLocation ID =
            InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID, "runic_augmentation");

    public RunicAugmentationRecipe() {
        super(ID);
    }

    @Override
    public boolean matches(
            List<ItemStack> input,
            ItemStack central,
            Level world,
            LivingEntity entityExecutingRecipe,
            BlockPos probablyInfusionMatrixPos
    ) {
        if (!getResearch().isLivingEntityCompletedResearch(entityExecutingRecipe)) {
            return false;
        }
        return simpleMatch(
                input, central, entityExecutingRecipe, getResearch(),
                getRequiredItemsForAugmentation(central),
                null
        );
    }

    @Override
    public ResearchItem getResearch() {
        return ThaumcraftResearches.RUNIC_SHIELD_AUGMENTATION;
    }

    protected List<ItemStack> EXAMPLE_INPUT = null;

    protected List<ItemStack> generateExampleInput() {
        List<ItemStack> result = new ArrayList<>();
        for (var item : BuiltInRegistries.ITEM) {
            if (item instanceof IAugmentationRunicShieldProviderItem augProvider) {
                result.add(item.getDefaultInstance());
                var toAdd = item.getDefaultInstance();
                for (int i = 0; i < 5; i++) {
                    toAdd = toAdd.copy();
                    augProvider.setAugmentationForStack(
                            toAdd,
                            augProvider.getAugmentationForStack(toAdd) + 1
                    );
                    result.add(toAdd);
                }
            }
        }
        if (result.isEmpty()) {
            return null;
        }
        Collections.shuffle(result);
        return result;
    }


    @Override
    public List<ItemStack> getExampleRecipeInput() {
        if (EXAMPLE_INPUT == null) {
            EXAMPLE_INPUT = generateExampleInput();
        }
        return EXAMPLE_INPUT == null ? List.of() : EXAMPLE_INPUT;
    }

    @Override
    public ItemStack getRecipeOutput(ItemStack input) {
        var item = input.getItem();
        if (!(item instanceof IAugmentationRunicShieldProviderItem augProvider)) {
            return ItemStack.EMPTY;
        }
        input = input.copy();
        var aug = augProvider.getAugmentationForStack(input);
        augProvider.setAugmentationForStack(input, aug + 1);
        return input;
    }

    @Override
    public AspectList<Aspect> getAspects(ItemStack input) {
        return getRequiredAspectsForAugmentation(input);
    }

    @Override
    public int getInstability(ItemStack input) {
        return getItemAugmentation(input) * 2;
    }

    @Override
    public List<ItemStack> getRemainingStacks(List<ItemStack> inputsNotCenter) {
        return inputsNotCenter.stream().map(in -> in.getItem().getCraftingRemainingItem() == null ? ItemStack.EMPTY : in.getItem().getCraftingRemainingItem().getDefaultInstance()).toList();
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "runic_augmentation");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @Override
    public boolean matchViaOutput(ItemStack res) {
        return getItemAugmentation(res) >= 1;
    }

    protected int getItemAugmentation(ItemStack input) {
        var item = input.getItem();
        if (!(item instanceof IAugmentationRunicShieldProviderItem augProvider)) {
            return 0;
        }
        return augProvider.getAugmentationForStack(input);
    }

    public static final List<RecipeItemMatcher> BASIC_ITEMS_REQUIRED_HEAD =
            List.of(DIAMOND_MATCHER, SALIS_MUNDUS_MATCHER);
    public static final List<RecipeItemMatcher> BASIC_ITEMS_REQUIRED_MULTIPLIED =
            List.of(SALIS_MUNDUS_MATCHER);
    private final Int2ObjectMap<List<RecipeItemMatcher>> itemsRequired =
            new Int2ObjectOpenHashMap<>();

    public List<RecipeItemMatcher> getRequiredItemsForAugmentation(ItemStack in) {
        var m = Math.max(0, getItemAugmentation(in));
        return itemsRequired.computeIfAbsent(
                m, multiplier -> {
                    List<RecipeItemMatcher> required =
                            new ArrayList<>(BASIC_ITEMS_REQUIRED_HEAD.size() * 2 + BASIC_ITEMS_REQUIRED_MULTIPLIED.size() * multiplier);
                    required.addAll(BASIC_ITEMS_REQUIRED_HEAD);
                    if (multiplier > 0) {
                        required.addAll(BASIC_ITEMS_REQUIRED_HEAD);
                    }
                    for (int i = 0; i < multiplier; i++) {
                        required.addAll(BASIC_ITEMS_REQUIRED_MULTIPLIED);
                    }
                    return required;
                }
        );
    }

    public static final AspectList<Aspect> BASIC_ESSENTIA_REQUIRED = UnmodifiableAspectList.of(
            Aspects.ARMOR, 32,
            Aspects.MAGIC, 32,
            Aspects.ENERGY, 64
    );
    public static final AspectList<Aspect> BASIC_ESSENTIA_REQUIRED_ALL_FULL =
            UnmodifiableAspectList.of(
                    Aspects.ARMOR, Integer.MAX_VALUE,
                    Aspects.MAGIC, Integer.MAX_VALUE,
                    Aspects.ENERGY, Integer.MAX_VALUE
            );
    private final Int2ObjectMap<AspectList<Aspect>> aspectsRequired = new Int2ObjectOpenHashMap<>();
    protected int allMaxAt = Integer.MAX_VALUE;

    public AspectList<Aspect> getAspectForAugmentation(int ownedAugmentationCurrent) {
        ownedAugmentationCurrent = Math.max(0, ownedAugmentationCurrent);
        if (ownedAugmentationCurrent <= 1) {
            return aspectsRequired.computeIfAbsent(1, _ignored -> BASIC_ESSENTIA_REQUIRED);
        }
        if (ownedAugmentationCurrent >= allMaxAt) {
            return aspectsRequired.get(allMaxAt);
        }
        AspectList<Aspect> result = aspectsRequired.get(ownedAugmentationCurrent);
        if (result == null) {
            result = new HashAspectList<>();
            var resultBefore = getAspectForAugmentation(ownedAugmentationCurrent - 1);
            boolean allMax = true;
            for (var pair : resultBefore) {
                int i = (int) Math.min(Integer.MAX_VALUE, ((long) pair.rightInt()) * 2);
                if (i < Integer.MAX_VALUE) {
                    allMax = false;
                }
                result.addAll(pair.left(), i);
            }
            if (allMax) {
                allMaxAt = ownedAugmentationCurrent;
            }
            aspectsRequired.put(ownedAugmentationCurrent, result);
        }
        return result;
    }

    public AspectList<Aspect> getRequiredAspectsForAugmentation(ItemStack inputCenter) {
        return getAspectForAugmentation(getItemAugmentation(inputCenter));
    }
}
