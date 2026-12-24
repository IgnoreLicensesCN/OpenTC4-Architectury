package com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.compoundtag.accessors.resourcelocation.AspectResourceLocationTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.InstanceConversionAccessor;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.PrimalAspect;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;

import java.util.NoSuchElementException;

public class PrimalAspectAccessor extends InstanceConversionAccessor<PrimalAspect, AspectResourceLocation> {

    public PrimalAspectAccessor(String tagKey) {
        super(tagKey, new AspectResourceLocationTagAccessor(tagKey));
    }

    @Override
    protected PrimalAspect convertedToInstance(AspectResourceLocation resLoc) {
        if (resLoc.getPath().isEmpty() || resLoc.getNamespace().isEmpty()) {
            return Aspects.EMPTY_PRIMAL;
        }
        var result = Aspects.ALL_ASPECTS.get(resLoc);
        if (result == null) {
            OpenTC4.LOGGER.error(
                    "Couldn't find aspect {} in tag",
                    resLoc,
                    new NoSuchElementException()
            );
            return Aspects.EMPTY_PRIMAL;
        }
        return result instanceof PrimalAspect ? (PrimalAspect) result : Aspects.EMPTY_PRIMAL;
    }

    @Override
    protected AspectResourceLocation instanceToConverted(PrimalAspect instance) {
        return instance.aspectKey;
    }
}

