package thaumcraft.client.renderers.item;

import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.lang.ref.WeakReference;

import static com.linearity.opentc4.Consts.getEmptyWeakRef;

public class ItemStackHeldByEntityFakeField implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<ItemStack> {
    public @NotNull WeakReference<LivingEntity> holderRef = getEmptyWeakRef();

    @Override
    public String toString() {
        return "ItemStackHeldByEntityFakeField{" +
                "holderRef=" + holderRef.get() +
                '}';
    }
}
