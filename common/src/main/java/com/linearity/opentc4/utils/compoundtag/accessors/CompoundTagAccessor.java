package com.linearity.opentc4.utils.compoundtag.accessors;

import com.linearity.annotations.UtilityLikeAbstraction;
import com.linearity.opentc4.utils.compoundtag.accessors.shorteninterface.CompoundTagReadAndCheck;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.CacheableCompoundTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.InstanceConversionAccessor;
import net.minecraft.nbt.CompoundTag;

import java.util.*;

//2026/10/18:if you want to access my tags,use this.I will cache some objects and save life with this.
//or cache would be invalid.
//if anyone see how i access tags and ignore them just #getCompound("someString") i may...spam in their github issue
@UtilityLikeAbstraction
public abstract class CompoundTagAccessor<T> implements CompoundTagWriter<T>, CompoundTagReadAndCheck<T>
{
//    public static final boolean AVOID_COMPOUND_TAG_KEY_COLLISION = true;
    public static final Map<String,Throwable> TEST_ONLY_COMPOUND_TAG_TRACER = new HashMap<>();
    public static List<Class<?>> AVOID_CHECKING_CLASSES = new ArrayList<>();
    static {
        AVOID_CHECKING_CLASSES.addAll(List.of(
                CacheableCompoundTagAccessor.Wrapped.class,
                InstanceConversionAccessor.class
                )
        );
    }
    protected CompoundTagAccessor(String tagKey) {
        this.tagKey = tagKey;
//        if (AVOID_COMPOUND_TAG_KEY_COLLISION) {
//            for (Class<?> clazz : AVOID_CHECKING_CLASSES) {
//                if (clazz.isInstance(this)){
//                    return;
//                }
//            }
//            var stackTraceCurrent = new IllegalArgumentException("tagKey already exists");
//            var stackTraceBefore = TEST_ONLY_COMPOUND_TAG_TRACER.put(tagKey, stackTraceCurrent);
//            if (stackTraceBefore != null) {
//                OpenTC4.LOGGER.error("",stackTraceBefore);
//                if (throwDuplicateTagKey){
//                    throw stackTraceCurrent;
//                }
//            }
//        }
    }

    public final String tagKey;

    @Override
    public String getKey() {
        return tagKey;
    }

    @Override
    public abstract T readFromCompoundTag(CompoundTag tag);

    @Override
    public abstract void writeToCompoundTag(CompoundTag tag, T value);

    @Override
    public void removeFromCompoundTag(CompoundTag tag){
        tag.remove(tagKey);
    };

    //true when tag(arg of this method) contains tagKey
    @Override
    public abstract boolean compoundTagHasKey(CompoundTag tag);
}
