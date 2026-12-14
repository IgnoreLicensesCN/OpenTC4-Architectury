package thaumcraft.common.lib.resourcelocations;

import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

//LocationReferredType and ResourceLocationType just for copy and paste
public abstract class VariedResourceLocation<
        LocationReferredType,//this is purly documented for usage
        ResourceLocationType extends VariedResourceLocation<LocationReferredType, ResourceLocationType>
        > extends ResourceLocation {

    protected VariedResourceLocation(String string, String string2, @Nullable ResourceLocation.Dummy dummy) {
        super(string, string2, dummy);
    }

    public VariedResourceLocation(String string, String string2) {
        super(string, string2);
    }

    public VariedResourceLocation(String string) {
        super(string);
    }

    public VariedResourceLocation(ResourceLocation resourceLocation) {
        super(resourceLocation.getNamespace(),resourceLocation.getPath());
    }

    public static final Map<String,String> NAMESPACE_MAPPING/*shorten namespace to namespace*/ = new HashMap<String,String>();
    static {
        NAMESPACE_MAPPING.put("tc", "thaumcraft");
    }

}
