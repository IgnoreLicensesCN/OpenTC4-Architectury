package thaumcraft.common.items.wands.wandtypes;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.MapMaker;
import com.google.common.collect.Multimap;
import it.unimi.dsi.fastutil.objects.Object2IntLinkedOpenHashMap;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.common.items.abstracts.wandabstraction.component.IArcaneCraftingVisDiscountOwnerItem;

import java.util.Map;

public class SceptreCastingItem extends WandCastingItem implements IArcaneCraftingVisDiscountOwnerItem {

    public static final float SCEPTRE_CENTIVIS_CAPACITY_MULTIPLIER = 1.5f;

    public SceptreCastingItem() {
        super();
    }

    @Override
    public boolean canApplyFocus() {
        return false;
    }

    @Override
    public Component getComponentName() {
        return Component.translatable("item.Wand.sceptre.obj");
    }



    private static final Map<CentiVisList<Aspect>,CentiVisList<Aspect>> convertedCapacity = new MapMaker().weakKeys().makeMap();
    @Override
    public CentiVisList<Aspect> getAllCentiVisCapacity(ItemStack usingWand) {
        return convertedCapacity.computeIfAbsent(
                super.getAllCentiVisCapacity(usingWand),originalResult -> {
                    Object2IntLinkedOpenHashMap<Aspect> centiVisCapacity = new Object2IntLinkedOpenHashMap<>(originalResult.size());
                    originalResult.forEach((key, value) -> centiVisCapacity.put(
                            key,
                            (int) (value*SCEPTRE_CENTIVIS_CAPACITY_MULTIPLIER)
                    ));
                    return UnmodifiableCentiVisList.of(centiVisCapacity);
                }
        );
    }

    @Override
    public float getCraftingVisDecreasePercent(ItemStack usingWand, Aspect aspect) {
        return super.getCraftingVisDecreasePercent(usingWand, aspect) + 0.05F;
    }
}
