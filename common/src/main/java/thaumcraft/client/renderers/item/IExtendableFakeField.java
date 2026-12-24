package thaumcraft.client.renderers.item;

import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;

public interface IExtendableFakeField<T> extends IObjectCacheableFakeFieldOwner.FakeFieldAttachable<T>{
    boolean canExtendTo(T from,T to);
}
