package thaumcraft.common.items.wands.foci;

import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import net.minecraft.world.entity.LivingEntity;

import java.util.function.Supplier;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;

public class AbstractFocusEffectsFakeField implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<FocusEffectsFakeField> {

    public static <T extends AbstractFocusEffectsFakeField> T getCachedFocusEffectFieldFrom(
            LivingEntity living,
            Class<T> clazz
    ) {
        return opentc4$getOrCreateCachedObjectFrom(
                living,
                FocusEffectsFakeField.class,
                FocusEffectsFakeField::new
        ).opentc4$getCachedObjectFrom(clazz);
    }

    public static <T extends AbstractFocusEffectsFakeField> void putCachedFocusEffectFieldInto(
            LivingEntity living,
            Class<T> clazz,
            T instance
    ) {
        opentc4$getOrCreateCachedObjectFrom(
                living,
                FocusEffectsFakeField.class,
                FocusEffectsFakeField::new
        ).opentc4$putCachedObjectInto(clazz, instance);
    }

    public static <T extends AbstractFocusEffectsFakeField> void removeCachedFocusEffectFieldFrom(
            LivingEntity living,
            Class<T> clazz
    ) {
        opentc4$getOrCreateCachedObjectFrom(
                living,
                FocusEffectsFakeField.class,
                FocusEffectsFakeField::new
        ).opentc4$removeCachedObjectFrom(clazz);
    }

    public static <T extends AbstractFocusEffectsFakeField> T getOrCreateCachedFocusEffectFieldFrom(
            LivingEntity living,
            Class<T> clazz,
            Supplier<T> createIfNotExist
    ) {
        return opentc4$getOrCreateCachedObjectFrom(
                living,
                FocusEffectsFakeField.class,
                FocusEffectsFakeField::new
        ).opentc4$getOrCreateCachedObjectFrom(clazz,createIfNotExist);
    }

}
