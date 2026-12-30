package thaumcraft.common.lib.resourcelocations;

import thaumcraft.api.research.ResearchItem;
//#include VariedResourceLocationImports
//#include VariedResourceLocationAnnotations
public class ResearchItemResourceLocation extends VariedResourceLocation<ResearchItem,ResearchItemResourceLocation> {
    //#include VariedResourceLocationSource("ResearchItemResourceLocation", "ResearchItem")
    public ClueResourceLocation convertToClueResLoc() {
        return ClueResourceLocation.of(getNamespace(), getPath());
    }
}
