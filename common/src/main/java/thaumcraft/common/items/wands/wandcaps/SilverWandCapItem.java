package thaumcraft.common.items.wands.wandcaps;

import com.linearity.opentc4.utils.collectionlike.UnmodifiableAspectFloatEntry;
import it.unimi.dsi.fastutil.objects.Object2FloatMap;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.common.items.abstracts.wandabstraction.component.ICraftingCostAspectOwnerComponentItem;
import thaumcraft.common.items.wands.componentbase.ThaumcraftWandCapItem;

import static thaumcraft.api.wands.WandUtils.getPrimalAspectCentiVisListWithValueCastedUnmodifiable;

public class SilverWandCapItem extends ThaumcraftWandCapItem implements ICraftingCostAspectOwnerComponentItem<Aspect> {//itemWandCap:4
    public SilverWandCapItem() {
        super(new Properties());
    }


    @Override
    public float getBaseCostModifier(ItemStack stack) {
        return 0;
    }

    private final Object2FloatMap<Aspect> specialCostModifierAspects = Object2FloatMap.ofEntries(
            new UnmodifiableAspectFloatEntry<>(Aspects.AIR,.05f),
            new UnmodifiableAspectFloatEntry<>(Aspects.EARTH,.05f),
            new UnmodifiableAspectFloatEntry<>(Aspects.FIRE,.05f),
            new UnmodifiableAspectFloatEntry<>(Aspects.WATER,.05f)
    );
    @Override
    public @NotNull Object2FloatMap<Aspect> getSpecialCostModifierAspects(ItemStack stack) {
        return specialCostModifierAspects;
    }

    private final CentiVisList<Aspect> cost = getPrimalAspectCentiVisListWithValueCastedUnmodifiable(400);
    @Override
    public CentiVisList<Aspect> getCraftingCostCentiVis() {
        return cost;
    }
}
