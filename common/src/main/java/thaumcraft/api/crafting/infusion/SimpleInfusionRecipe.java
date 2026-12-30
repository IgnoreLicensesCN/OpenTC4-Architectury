package thaumcraft.api.crafting.infusion;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.StrictItemStackMatcher;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.crafting.AbstractResourceLocationIdentifiedRecipe;
import thaumcraft.api.listeners.aspects.item.basic.reciperesolver.calculateutils.SameValueList;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.resourcelocations.InfusionRecipeResourceLocation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;

//the usual form of infusion recipe
//items in and the only possible itemStack out
@Getter
public class SimpleInfusionRecipe extends InfusionRecipe {
    public static final Codec<SimpleInfusionRecipe> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                            InfusionRecipeResourceLocation.CODEC.fieldOf("id").forGetter(
                                    AbstractResourceLocationIdentifiedRecipe::getRecipeID),
                            RecipeItemMatcher.DISPATCHER.asDispatchCodec.fieldOf("central_input_matcher").forGetter(
                                    SimpleInfusionRecipe::getCentralInput),
                            RecipeItemMatcher.DISPATCHER.asDispatchCodec.listOf().fieldOf(
                                    "components_matchers").forGetter(SimpleInfusionRecipe::getComponents),
                            ItemStack.CODEC.fieldOf("output").forGetter(SimpleInfusionRecipe::getOutput),
                            UnmodifiableAspectList.CODEC.fieldOf("essentia_required").forGetter(
                                    SimpleInfusionRecipe::getAspectsRequiring),
                            ResearchItem.CODEC.fieldOf("required_research").orElse(null).forGetter(
                                    SimpleInfusionRecipe::getResearch),
                            Codec.INT.fieldOf("instability").orElse(1).forGetter(SimpleInfusionRecipe::getInstability)
                    ).apply(instance, SimpleInfusionRecipe::new)
            );
    protected final @Unmodifiable List<RecipeItemMatcher> components;
    protected final RecipeItemMatcher centralInput;
    protected final ItemStack output;
    protected final AspectList<Aspect> aspectsRequiring;
    public final @Nullable ResearchItem research;
    protected final RecipeItemMatcher recipeOutputMatcher;

    protected final int instability;

    public SimpleInfusionRecipe(
            InfusionRecipeResourceLocation id,
            RecipeItemMatcher centralInput,
            List<RecipeItemMatcher> components,
            ItemStack output,
            AspectList<Aspect> aspectsRequiring,
            @Nullable ResearchItem research,
            int instability
    ) {
        super(id);
        this.components = Collections.unmodifiableList(components);
        this.centralInput = centralInput;
        this.output = output;
        this.recipeOutputMatcher = new StrictItemStackMatcher(output);
        this.aspectsRequiring = aspectsRequiring;
        this.research = research;
        this.instability = instability;
        List<List<ItemStack>> inputsForAspectCalc = new ArrayList<>(components.size() + 1);
        List<List<Function<ItemStack, ItemStack>>> remainingForAspectCalculation =
                new ArrayList<>(components.size() + 1);
        for (var component : components) {
            var inSample = component.opentc4$getAvailableItemStackSample();
            inputsForAspectCalc.add(inSample);
            remainingForAspectCalculation.add(new SameValueList<>(
                    inSample.size(),
                    component::opentc4$getRemainingStack
            ));
        }
        var centralSample = centralInput.opentc4$getAvailableItemStackSample();
        inputsForAspectCalc.add(centralSample);
        remainingForAspectCalculation.add(new SameValueList<>(
                centralSample.size(),
                centralInput::opentc4$getRemainingStack
        ));
        this.inputForAspectCalculation = inputsForAspectCalc;
        this.remainingForAspectCalculation = remainingForAspectCalculation;
    }


    @Override
    public List<ItemStack> getExampleRecipeInput() {
        return centralInput.opentc4$getAvailableItemStackSample();
    }

    @Override
    public ItemStack getRecipeOutput(ItemStack input) {
        return output.copy();
    }

    @Override
    public boolean matches(
            List<ItemStack> input,
            ItemStack central,
            Level world,
            LivingEntity entityExecutingRecipe,
            BlockPos probablyInfusionMatrixPos
    ) {
        //infusionEnchantment check XP here
        return simpleMatch(
                input,
                central,
                entityExecutingRecipe,
                research,
                components,
                centralInput
        );
    }

    @Override
    public AspectList<Aspect> getAspects(ItemStack input) {
        return aspectsRequiring;
    }

    @Override
    public int getInstability(ItemStack input) {
        return instability;
    }

    @Override
    public boolean matchViaOutput(ItemStack res) {
        return recipeOutputMatcher.opentc4$matches(res);
    }


    protected final @NotNull List<List<ItemStack>> inputForAspectCalculation;
    protected final @NotNull List<List<Function<ItemStack, ItemStack>>>
            remainingForAspectCalculation;

    @Override
    public boolean supportsAspectCalculation() {
        return true;
    }

    @Override
    public @NotNull List<List<ItemStack>> getAspectCalculationInputs() {
        return inputForAspectCalculation;
    }

    @Override
    public @NotNull ItemStack getAspectCalculationOutput() {
        return output;
    }

    @Override
    public @NotNull ItemStack getAspectCalculationRemaining(ItemStack from) {
        var i = from.getItem().getCraftingRemainingItem();
        return i == null ? ItemStack.EMPTY : i.getDefaultInstance();
    }

    @Override
    public @NotNull AspectList<Aspect> getAspectCalculationAspectsList() {
        return aspectsRequiring;
    }

    @Override
    public @NotNull CentiVisList<Aspect> getAspectCalculationCentiVisList() {
        return UnmodifiableCentiVisList.EMPTY;
    }

    @Override
    public List<ItemStack> getRemainingStacks(List<ItemStack> inputsNotCenter) {
        List<ItemStack> outStacks = new ArrayList<>(inputsNotCenter.size());
        for (var stack : inputsNotCenter) {
            var i = stack.getItem().getCraftingRemainingItem();
            outStacks.add(i == null ? ItemStack.EMPTY : i.getDefaultInstance());
        }
        return outStacks;
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "simple_infusion_recipe");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    @Override
    public String toString() {
        return "SimpleInfusionRecipe{" +
                "components=" + components +
                ", centralInput=" + centralInput +
                ", output=" + output +
                ", aspectsRequiring=" + aspectsRequiring +
                ", research=" + research +
                ", recipeOutputMatcher=" + recipeOutputMatcher +
                ", instability=" + instability +
                ", inputForAspectCalculation=" + inputForAspectCalculation +
                ", remainingForAspectCalculation=" + remainingForAspectCalculation +
                '}';
    }
}
