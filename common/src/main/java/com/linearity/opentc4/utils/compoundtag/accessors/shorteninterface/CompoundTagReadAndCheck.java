package com.linearity.opentc4.utils.compoundtag.accessors.shorteninterface;

import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagExistenceChecker;
import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagReader;
import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagRemover;
import com.linearity.opentc4.utils.compoundtag.accessors.CompoundTagWriter;

public interface CompoundTagReadAndCheck<T>
extends CompoundTagExistenceChecker<T>,
        CompoundTagReader<T>,
        CompoundTagRemover<T> {
}
