package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.elementfiller;

import com.google.gson.annotations.SerializedName;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.fakefilesys.IReadableSingleTypedFakeFileSystem;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import com.linearity.opentc4.utils.jsonparse.annotations.impl.ImmutableListValue;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static thaumcraft.client.gui.thaumonomicon.researchrenders.pages.elementfiller.IResearchPageElementsFiller.Companion.LOADED_RESEARCH_PAGE_ELEMENT_FILLER_READABLE;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ReferencedElementsFiller implements IResearchPageElementsFiller {
    @SerializedName("fillers")
    @ImmutableListValue
    private List<String> fillerPaths = List.of();
    @NoJsonSerialization
    private List<IResearchPageElementsFiller> fillerInstances = null;

    public @NotNull List<IResearchPageElementsFiller> getFillerInstances() {
        if (fillerInstances == null) {
            fillerInstances = new ArrayList<>();
            fillerPaths.forEach(
                    str ->
                            IReadableSingleTypedFakeFileSystem.handleItemsWithWildcardInPath(
                                    LOADED_RESEARCH_PAGE_ELEMENT_FILLER_READABLE,
                                    str,
                                    fillerInstances::add
                            )
            );
        }
        return fillerInstances;
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "referenced_elements_filler");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    private static final ThreadLocal<Set<ReferencedElementsFiller>> RECURSIVE_CALL_PROTECTION = ThreadLocal.withInitial(LinkedHashSet::new);
    @Override
    public List<ResearchPageRenderableElement> getElements() {
        var stackTraceElements = RECURSIVE_CALL_PROTECTION.get();
        if (!stackTraceElements.add(this)){
            OpenTC4.LOGGER.warn("found recursive call,stop filling elements:fillers:{}\n{}",fillerPaths,stackTraceElements,new Exception());
            return List.of();
        }

        List<ResearchPageRenderableElement> elements = new ArrayList<>();
        for (IResearchPageElementsFiller filler : getFillerInstances()) {
            elements.addAll(filler.getElements());
        }
        stackTraceElements.remove(this);
        return elements;
    }
}
