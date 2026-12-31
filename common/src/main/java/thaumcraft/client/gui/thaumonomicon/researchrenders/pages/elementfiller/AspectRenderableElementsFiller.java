package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.elementfiller;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.AspectRenderableElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

import static thaumcraft.api.aspects.Aspects.ALL_ASPECTS;


public class AspectRenderableElementsFiller implements IResearchPageElementsFiller {
    private static final Map<Aspect,ResearchPageRenderableElement> CACHED_ELEMENTS = new ConcurrentHashMap<>();
    public static final Function<Aspect, ResearchPageRenderableElement> MAPPER = a -> CACHED_ELEMENTS.computeIfAbsent(a, AspectRenderableElement::new);
    private final List<ResearchPageRenderableElement> additionalElements =
            ALL_ASPECTS
                    .values()
                    .stream()
                    .map(MAPPER)
                    .toList();
    @Override
    public List<ResearchPageRenderableElement> getElements() {
        if (Minecraft.getInstance().player != null) {
            return ALL_ASPECTS
                    .values().stream()
                    .filter(a -> a.hasDiscoveredBy(Minecraft.getInstance().player))
                    .map(MAPPER).toList();
        }
        return additionalElements;
    }

    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"aspect_elements");
    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
