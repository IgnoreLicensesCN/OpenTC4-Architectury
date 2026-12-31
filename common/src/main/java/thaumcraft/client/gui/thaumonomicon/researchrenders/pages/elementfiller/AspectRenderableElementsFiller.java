package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.elementfiller;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.AspectRenderableElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.List;

import static thaumcraft.api.aspects.Aspects.ALL_ASPECTS;


public class AspectRenderableElementsFiller implements IResearchPageElementsFiller {
    private final List<ResearchPageRenderableElement> additionalElements =
            ALL_ASPECTS
                    .values()
                    .stream()
                    .<ResearchPageRenderableElement>map(AspectRenderableElement::new)
                    .toList();
    @Override
    public List<ResearchPageRenderableElement> getElements() {
        return additionalElements;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"aspect_elements");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
