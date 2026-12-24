package thaumcraft.common.items.wands.foci;

import com.google.common.collect.ClassToInstanceMap;
import com.google.common.collect.MutableClassToInstanceMap;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Unique;
import thaumcraft.client.renderers.item.IExtendableFakeField;

public class FocusEffectsFakeField implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<LivingEntity>, IObjectCacheableFakeFieldOwner {

    @Unique
    private final ClassToInstanceMap<Object> opentc4$objectCacheMap =
            MutableClassToInstanceMap.create();

    @Override
    public <T> @Nullable T opentc4$getCachedObjectFrom(Class<T> clazz) {
        return opentc4$objectCacheMap.getInstance(clazz);
    }

    @Override
    public <T> void opentc4$putCachedObjectInto(Class<T> clazz, T object) {
        opentc4$objectCacheMap.putInstance(clazz, object);
    }

    @Override
    public void opentc4$removeCachedObjectFrom(Class<?> clazz) {
        opentc4$objectCacheMap.remove(clazz);
    }

    @SuppressWarnings({"unchecked","rawtypes"})
    @Override
    public void opentc4$extendFakeFieldTo(Object toObj){
        if (this == toObj) {
            return;
        }
        if (!(toObj instanceof FocusEffectsFakeField another)){
            return;
        }
        for (var entry:opentc4$objectCacheMap.entrySet()){
            if (entry.getValue() instanceof IExtendableFakeField<?> extendableFakeFieldNotCasted){
                IExtendableFakeField<FocusEffectsFakeField> extendableFakeField = (IExtendableFakeField<FocusEffectsFakeField>) extendableFakeFieldNotCasted;
                if (extendableFakeField.canExtendTo(this,another)){
                    another.opentc4$putCachedObjectInto(
                            (Class)entry.getKey(),
                            (IExtendableFakeField)entry.getValue()
                    );
                }
            }
        }
    }
}
