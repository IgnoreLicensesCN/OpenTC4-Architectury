package thaumcraft.common.tiles.abstracts;

import com.linearity.annotations.UtilityLikeAbstraction;
import com.linearity.opentc4.annotations.forvalue.VisAmount;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem;

import static thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem.CENTIVIS_MULTIPLIER;

@UtilityLikeAbstraction(reason = "easy overriding")
public interface IWandRechargePedestalAspectAdder {
    //return remaining amount
    default @VisAmount int addCentiVisForContainer(Aspect toAdd, int centiVisAmount, ItemStack containerStack, ICentiVisContainerItem<? extends Aspect> container, CentiVisList<? extends Aspect> requiringCentiVis){
        int remainingCentiVis = container.addCentiVis(containerStack,toAdd,centiVisAmount);
        int addedCentiVis = centiVisAmount - remainingCentiVis;
        requiringCentiVis.reduceAndRemoveIfNotPositive(toAdd,addedCentiVis);
        return Math.floorDiv(remainingCentiVis,CENTIVIS_MULTIPLIER);
    }
}
