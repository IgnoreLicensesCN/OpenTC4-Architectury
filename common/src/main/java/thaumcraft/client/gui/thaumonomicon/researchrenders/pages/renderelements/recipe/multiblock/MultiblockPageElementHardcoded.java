package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.multiblock;


import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.NonNullParsedValue;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

@AllArgsConstructor
@NoArgsConstructor
public class MultiblockPageElementHardcoded extends MultiblockPageElement{
    @NonNullParsedValue
    private ResearchPageRenderableElement[][][] toRender = EMPTY_MULTIPART_TO_RENDER;

    @Override
    protected @Nullable ResearchPageRenderableElement[][][] getBlocksToRender() {
        return toRender;
    }

    @Override
    protected CentiVisList<?> getCentiVisCost() {
        return UnmodifiableCentiVisList.of();
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"multiblock_hardcoded");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
