package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.infusion;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;

import java.util.List;
import java.util.function.Supplier;

import static com.linearity.opentc4.utils.IndexPicker.pickByTime;

@AllArgsConstructor
@NoArgsConstructor
public class InfusionRecipePageElementHardcoded extends InfusionRecipePageElement {
    @ImmutableListValue
    private List<DisplayRecipeHardcoded> recipes = List.of();

    @AllArgsConstructor
    @NoArgsConstructor
    public static class DisplayRecipeHardcoded extends DisplayRecipe {
        @ImmutableListValue
        private List<ItemStack> inputStack = List.of();
        @NoJsonSerialization
        private List<Supplier<ItemStack>> inputStackAdapted = null;
        @NonNullParsedValue
        private ItemStack outputStack = ItemStack.EMPTY;
        @NonNullParsedValue
        private ItemStack centerStack = ItemStack.EMPTY;
        private int instability = 0;
        private AspectList<?> aspectList = UnmodifiableAspectList.of();
        private Component additionalHint = EMPTY_COMPONENT;

        @Override
        public List<Supplier<ItemStack>> getInputStack() {
            if (inputStackAdapted == null) {
                inputStackAdapted =
                        inputStack.stream().<Supplier<ItemStack>>map(i -> () -> i).toList();
            }
            return inputStackAdapted;
        }

        @Override
        public Supplier<ItemStack> getCenterStack() {
            return () -> centerStack;
        }

        @Override
        public Supplier<ItemStack> getOutputStack() {
            return () -> outputStack;
        }

        @Override
        public int getInstability() {
            return instability;
        }

        @Override
        public AspectList<?> getRequiredAspects() {
            return aspectList;
        }

        @Override
        public Component getAdditionalHint() {
            return additionalHint;
        }

    }

    @Override
    protected @Nullable DisplayRecipe getDisplayRecipe() {
        return pickByTime(recipes);
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "infusion_recipe_hardcoded");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
