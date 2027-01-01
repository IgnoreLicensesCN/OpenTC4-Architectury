package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.infusion;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.Class2FunctionInputMap;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.crafting.infusion.InfusionRecipe;
import thaumcraft.api.crafting.infusion.RunicAugmentationRecipe;
import thaumcraft.api.crafting.infusion.SimpleInfusionEnchantmentRecipe;
import thaumcraft.api.crafting.infusion.SimpleInfusionRecipe;
import thaumcraft.common.lib.resourcelocations.InfusionRecipeResourceLocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Supplier;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;

public class InfusionRecipePageElementByID extends InfusionRecipePageElement {
    @ImmutableListValue
    @SerializedName("recipes")
    private List<InfusionRecipeResourceLocation> recipeResourceLocations = List.of();
    @NoJsonSerialization
    private List<DisplayRecipe> displayRecipes = null;

    protected List<DisplayRecipe> initAndGetDisplayRecipes() {
        if (displayRecipes == null) {
            displayRecipes = new ArrayList<>();

            for (var r:recipeResourceLocations.stream()
                    .map(r -> {
                        var result = InfusionRecipe.INFUSION_RECIPES_VIEW.get(r);
                        if (result == null) {
                            OpenTC4.RESOURCE_MANAGER_LOGGER.warn("recipe not found for {}",r,new Exception());
                        }
                        return result;
                    })
                    .filter(Objects::nonNull)
                    .map(this::fromRecipe)
                    .filter(Objects::nonNull)
                    .toList()){
                displayRecipes.addAll(r);
            }
        }
        return displayRecipes;
    }

    @Override
    protected @Nullable DisplayRecipe getDisplayRecipe() {
        return pickByTime(initAndGetDisplayRecipes());
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "infusion_recipe_by_id");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @SuppressWarnings("unchecked")
    protected <T extends InfusionRecipe> @Nullable List<DisplayRecipe> fromRecipe(T recipe) {
        var clz = recipe.getClass();
        var func = DISPLAY_RECIPE_GETTER.getOrTryCast(clz);
        if (func == null) {
            OpenTC4.LOGGER.error("not supported recipe to display:{}",recipe);
            return null;
        }
        return ((Function<T, List<DisplayRecipe>>)func).apply(recipe);
    }
    public static final Class2FunctionInputMap<List<DisplayRecipe>> DISPLAY_RECIPE_GETTER =
            new Class2FunctionInputMap<>();

    static {
        DISPLAY_RECIPE_GETTER.put(
                SimpleInfusionRecipe.class,
                InfusionRecipePageElementByID::getRecipesForSimpleInfusion
        );
        DISPLAY_RECIPE_GETTER.put(
                SimpleInfusionEnchantmentRecipe.class,
                InfusionRecipePageElementByID::getRecipesForSimpleInfusionEnchantment
        );
        DISPLAY_RECIPE_GETTER.put(
                RunicAugmentationRecipe.class,
                InfusionRecipePageElementByID::getRecipesForRunicAugmentation
        );

    }

    public static List<DisplayRecipe> getRecipesForSimpleInfusionEnchantment(
            SimpleInfusionEnchantmentRecipe infusionRecipe
    ) {
        return infusionRecipe.getExampleRecipeInput()
                .stream()
                .<DisplayRecipe>map(in -> {
                    var out = infusionRecipe.getRecipeOutput(in);
                    var components =
                            infusionRecipe.getComponents().stream().<Supplier<ItemStack>>map(m -> () -> pickByTime(
                                    m.opentc4$getAvailableItemStackSample())).toList();
                    var inst = infusionRecipe.getInstability();
                    var aspects = infusionRecipe.getAspects(in);
                    return new DisplayRecipe() {
                        @Override
                        public List<Supplier<ItemStack>> getInputStack() {
                            return components;
                        }

                        @Override
                        public Supplier<ItemStack> getCenterStack() {
                            return () -> in;
                        }

                        @Override
                        public Supplier<ItemStack> getOutputStack() {
                            return () -> out;
                        }

                        @Override
                        public int getInstability() {
                            return inst;
                        }

                        @Override
                        public AspectList<?> getRequiredAspects() {
                            return aspects;
                        }

                        final Component text = Component.literal(infusionRecipe.calcXP(in) + " levels").withStyle(s -> s.withColor(0x508850));
                        @Override
                        public Component getAdditionalHint() {

                            return text;
                        }
                    };
                }).toList()
                ;
    }

    public static List<DisplayRecipe> getRecipesForSimpleInfusion(SimpleInfusionRecipe infusionRecipe) {
        return infusionRecipe.getExampleRecipeInput()
                .stream()
                .<DisplayRecipe>map(in -> {
                    var out = infusionRecipe.getRecipeOutput(in);
                    var components =
                            infusionRecipe.getComponents().stream()
                                    .<Supplier<ItemStack>>map(m -> () -> pickByTime(m.opentc4$getAvailableItemStackSample())).toList();
                    var inst = infusionRecipe.getInstability();
                    var aspects = infusionRecipe.getAspects(in);
                    return new DisplayRecipe() {
                        @Override
                        public List<Supplier<ItemStack>> getInputStack() {
                            return components;
                        }

                        @Override
                        public Supplier<ItemStack> getCenterStack() {
                            return () -> in;
                        }

                        @Override
                        public Supplier<ItemStack> getOutputStack() {
                            return () -> out;
                        }

                        @Override
                        public int getInstability() {
                            return inst;
                        }

                        @Override
                        public AspectList<?> getRequiredAspects() {
                            return aspects;
                        }
                    };
                }).toList();
    }

    public static List<DisplayRecipe> getRecipesForRunicAugmentation(RunicAugmentationRecipe infusionRecipe) {
        return infusionRecipe.getExampleRecipeInput()
                .stream()
                .<DisplayRecipe>map(in -> {
                    var out = infusionRecipe.getRecipeOutput(in);
                    var components =
                            infusionRecipe.getRequiredItemsForAugmentation(in).stream().<Supplier<ItemStack>>map(
                                    m -> () -> pickByTime(m.opentc4$getAvailableItemStackSample())).toList();
                    var inst = infusionRecipe.getInstability(in);
                    var aspects = infusionRecipe.getAspects(in);
                    return new DisplayRecipe() {
                        @Override
                        public List<Supplier<ItemStack>> getInputStack() {
                            return components;
                        }

                        @Override
                        public Supplier<ItemStack> getCenterStack() {
                            return () -> in;
                        }

                        @Override
                        public Supplier<ItemStack> getOutputStack() {
                            return () -> out;
                        }

                        @Override
                        public int getInstability() {
                            return inst;
                        }

                        @Override
                        public AspectList<?> getRequiredAspects() {
                            return aspects;
                        }
                    };
                }).toList();
    }

}
