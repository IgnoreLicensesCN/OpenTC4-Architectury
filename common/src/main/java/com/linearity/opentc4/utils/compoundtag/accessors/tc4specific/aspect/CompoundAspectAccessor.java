package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.compoundtag.accessors.resourcelocation.AspectResourceLocationTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.InstanceConversionAccessor;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.CompoundAspect;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;

import java.util.NoSuchElementException;

public class CompoundAspectAccessor extends InstanceConversionAccessor<CompoundAspect, AspectResourceLocation> {

    public CompoundAspectAccessor(String tagKey) {
        super(tagKey, new AspectResourceLocationTagAccessor(tagKey));
    }

    @Override
    protected CompoundAspect convertedToInstance(AspectResourceLocation resLoc) {
        if (resLoc.getPath().isEmpty() || resLoc.getNamespace().isEmpty()) {
            return Aspects.EMPTY_COMPOUND;
        }
        var result = Aspects.ALL_ASPECTS.get(resLoc);
        if (result == null) {
            OpenTC4.LOGGER.error(
                    "Couldn't find aspect {} in tag",
                    resLoc,
                    new NoSuchElementException()
            );
            return Aspects.EMPTY_COMPOUND;
        }
        return result instanceof CompoundAspect ? (CompoundAspect) result : Aspects.EMPTY_COMPOUND;
    }

    @Override
    protected AspectResourceLocation instanceToConverted(CompoundAspect instance) {
        return instance.aspectKey;
    }

}
