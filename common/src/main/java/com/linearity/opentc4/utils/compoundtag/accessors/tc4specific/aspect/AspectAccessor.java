package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.InstanceConversionAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.resourcelocation.AspectResourceLocationTagAccessor;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;

import java.util.NoSuchElementException;

public class AspectAccessor extends InstanceConversionAccessor<Aspect,AspectResourceLocation> {

    public AspectAccessor(String tagKey) {
        super(tagKey, new AspectResourceLocationTagAccessor(tagKey));
    }

    @Override
    protected Aspect convertedToInstance(AspectResourceLocation resLoc) {
        if (resLoc.getPath().isEmpty() || resLoc.getNamespace().isEmpty()) {
            return Aspects.EMPTY;
        }
        var result = Aspects.ALL_ASPECTS.get(resLoc);
        if (result == null) {
            OpenTC4.LOGGER.error("Couldn't find aspect {} in tag", resLoc, new NoSuchElementException());
            return Aspects.EMPTY;
        }
        return result;
    }

    @Override
    protected AspectResourceLocation instanceToConverted(Aspect instance) {
        return instance.aspectKey;
    }
}
