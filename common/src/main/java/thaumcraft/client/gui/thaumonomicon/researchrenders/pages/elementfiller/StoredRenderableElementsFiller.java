package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.elementfiller;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
public class StoredRenderableElementsFiller implements IResearchPageElementsFiller {
    @Override
    public List<ResearchPageRenderableElement> getElements() {
        return pageElements;
    }

    @ImmutableListValue
    private List<ResearchPageRenderableElement> pageElements = List.of();

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"stored_elements");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
