package thaumcraft.client.renderers.item;

import com.linearity.opentc4.mixinattachments.SelfWeakReferenceOwner;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.lang.ref.WeakReference;

import static com.linearity.opentc4.Consts.getEmptyWeakRef;
import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;

public class ItemStackHeldByEntityFakeField implements IExtendableFakeField<ItemStack> {
    public @NotNull WeakReference<LivingEntity> holderRef = getEmptyWeakRef();

    @Override
    public String toString() {
        return "ItemStackHeldByEntityFakeField{" +
                "holderRef=" + holderRef.get() + '}';
    }

    public static void setHandsItemStackHeldFor(LivingEntity living) {
        var mainHand = living.getMainHandItem();
        var offHand = living.getOffhandItem();
        if (!mainHand.isEmpty()){
            setItemStackHeldBy(living, mainHand);
        }
        if (!offHand.isEmpty()){
            setItemStackHeldBy(living, offHand);
        }
    }

    public static void setItemStackHeldBy(
            LivingEntity living,
            ItemStack stack
    ) {
        if (stack.isEmpty()){
            return;
        }
        var ref = (WeakReference<LivingEntity>) ((SelfWeakReferenceOwner) living).opentc4$getSelfWeakRef();
        var fakeField = opentc4$getOrCreateCachedObjectFrom(stack, ItemStackHeldByEntityFakeField.class, ItemStackHeldByEntityFakeField::new);
        if (fakeField.holderRef.get() != living){
            fakeField.holderRef = ref;
        }
    }

    @Override
    public boolean canExtendTo(ItemStack from, ItemStack to) {
        return from.getItem() == to.getItem();
    }
}
