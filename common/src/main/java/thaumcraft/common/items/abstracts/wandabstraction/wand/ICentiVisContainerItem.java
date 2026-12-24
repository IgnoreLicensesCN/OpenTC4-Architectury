package thaumcraft.common.items.abstracts.wandabstraction.wand;

import com.linearity.annotations.Modifiable;
import com.linearity.annotations.ModifiableCopy;
import com.linearity.opentc4.annotations.forvalue.CentiVisAmount;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.baseimpl.centivis.LinkedHashCentiVisList;
import thaumcraft.api.listeners.wandconsumption.ThaumcraftWandConsumptionTypes;
import thaumcraft.api.listeners.wandconsumption.WandConsumptionType;

import static thaumcraft.api.listeners.wandconsumption.ConsumptionModifierCalculator.getConsumptionModifier;

//Oh I forgot that (Thaumic Horizon)crystal disposable wand.
//In that case you may want to make capacity returns centivis owning.
public interface ICentiVisContainerItem<Asp extends Aspect> {
    int CENTIVIS_MULTIPLIER = 100;
    boolean tryCastAspectClass(Class<? extends Aspect> aspClass);
    /**
     *
     * @param stack which owns vis
     * @return a map showing owing vis but may not thread-safe
     */
    @ModifiableCopy
    CentiVisList<Asp> getAllCentiVisOwning(ItemStack stack);
    default int getCentiVisOwning(ItemStack stack, Asp aspect) {
        return this.getAllCentiVisOwning(stack).getOrDefault(aspect,0);
    }

    /**
     * warning:no capacity check
     * @param itemStack vis owner
     * @param aspects to store
     */
    void storeCentiVisOwning(ItemStack itemStack, CentiVisList<? extends Asp> aspects);
    default void storeCentiVisOwning(ItemStack itemStack, Asp aspect, int vis){
        var centiVisList = getAllCentiVisOwning(itemStack);
        centiVisList.put(aspect,vis);
        storeCentiVisOwning(itemStack,centiVisList);
    }
    @UnmodifiableView
    CentiVisList<Asp> getAllCentiVisCapacity(ItemStack stack);
    default int getCentiVisCapacity(ItemStack stack, Asp aspect){
        return this.getAllCentiVisCapacity(stack).getOrDefault(aspect,0);
    }

    //amount 1 -> showing 0.01
    //return overflow amount

    default int addCentiVis(ItemStack stack, Aspect aspect, int centiVisAmount /*alert:not multiplied by CENTIVIS_MULTIPLIER*/){
        return addCentiVis(stack, aspect, centiVisAmount, true);
    }
    /**
     * add vis to this stack
     * @param stack stack will be added vis inside
     * @param aspect to add
     * @param centiVisAmount to add (centiVisAmount 1 -> showing 0.01)
     * @return overflow centiVis Amount
     */
    @SuppressWarnings("unchecked")
    default @CentiVisAmount int addCentiVis(ItemStack stack, Aspect aspect, int centiVisAmount /*alert:not multiplied by CENTIVIS_MULTIPLIER*/, boolean doIt) {
        int capacity = getAllCentiVisCapacity(stack).getOrDefault(aspect,0);
        if (capacity == 0){
            return centiVisAmount;
        }
        var visOwning = getAllCentiVisOwning(stack);
        int currentVis = visOwning.getOrDefault(aspect,0);
        currentVis += centiVisAmount;
        int result = Math.max(currentVis - capacity, 0);
        currentVis = Math.min(capacity,currentVis);
        visOwning.put((Asp/*owns capacity means we have this aspect*/)aspect,currentVis);
        if (doIt){
            storeCentiVisOwning(stack, visOwning);
        }
        return result;
    }

    default CentiVisList<Asp> addAllVis(ItemStack stack, CentiVisList<Asp> centiVisList){
        return addAllCentiVis(stack,centiVisList);
    }

    /**
     * like {@link ICentiVisContainerItem#addCentiVis(ItemStack, Aspect, int)} but we do this with a map.Map in WILL be modified.
     * @param stack which will be set in vis.
     * @param addInto a map to add many aspects into.
     * @return remaining centiVis
     */
    default CentiVisList<Asp> addAllCentiVis(ItemStack stack, CentiVisList<Asp> addInto) {
        var capacity = getAllCentiVisCapacity(stack);
        var visOwning = getAllCentiVisOwning(stack);
        CentiVisList<Asp> remainingVis = new LinkedHashCentiVisList<>();
        for (var pair:addInto){
            var aspect = pair.left();
            var amount = pair.rightInt();
            int currentCapacity = capacity.getOrDefault(aspect,0);
            if (currentCapacity == 0){
                continue;
            }
            int currentVis = visOwning.getOrDefault(aspect,0);
            currentVis += addInto.get(aspect);
            int remaining = Math.max(0,currentVis - currentCapacity);
            currentVis = Math.min(currentVis,currentCapacity);
            remainingVis.put(aspect,remaining);
            visOwning.put(aspect,currentVis);
        }
        storeCentiVisOwning(stack, visOwning);
        return remainingVis;
    }
    @Modifiable
    @NotNull
    default CentiVisList<Asp> getAspectsWithRoomRemaining(ItemStack wandstack) {
        var allVis = getAllCentiVisOwning(wandstack);
        var capacity = getAllCentiVisCapacity(wandstack);

        CentiVisList<Asp> res = new LinkedHashCentiVisList<>(allVis.size());

        for (var pair : allVis) {
            var aspect = pair.left();
            var vis = pair.rightInt();
            var remainingRoom = capacity.getOrDefault(aspect, 0) - vis;
            if (remainingRoom > 0) {
                res.put(aspect, remainingRoom);
            }
        }

        return res;
    }

    default boolean consumeCentiVis(@NotNull ItemStack is, @Nullable LivingEntity user, @NotNull Asp aspect, int centiVisAmount, WandConsumptionType consumptionType) {
        centiVisAmount = (int) ((float) centiVisAmount * getConsumptionModifier(is.getItem(),is, user, aspect, consumptionType));
        if (getCentiVisOwning(is, aspect) >= centiVisAmount) {
            storeCentiVisOwning(is, aspect, getCentiVisOwning(is, aspect) - centiVisAmount);
            return true;
        } else {
            return false;
        }
    }
    default boolean consumeCentiVisWithoutModifier(@NotNull ItemStack is, @Nullable LivingEntity user, @NotNull Asp aspect, int centiVisAmount, WandConsumptionType consumptionType) {
        if (getCentiVisOwning(is, aspect) >= centiVisAmount) {
            storeCentiVisOwning(is, aspect, getCentiVisOwning(is, aspect) - centiVisAmount);
            return true;
        } else {
            return false;
        }
    }

    default <A extends Aspect> boolean consumeAllCentiVisWithoutModifier(@NotNull ItemStack is, @NotNull CentiVisList<A> aspectsToConsume, boolean doit,boolean serverLevel) {
        if (!aspectsToConsume.isEmpty()) {
            var allCentiVis = getAllCentiVisOwning(is);//it's a copy so do it
            boolean notEnoughCentiVis = aspectsToConsume.forEachWithBreak(((asp, i) -> !allCentiVis.tryReduce(asp,i)));

            if (notEnoughCentiVis){
                return false;
            }

            if (doit && serverLevel) {
                storeCentiVisOwning(is,allCentiVis);
            }
            return true;
        } else {
            return false;
        }
    }

    default <A/*you may not be able to cost any kind of aspect,
    but you can try it.however if i use "?" here it wont be available--you still need to cast everywhere*/
            extends Aspect> boolean consumeAllCentiVis(
            @NotNull ItemStack is,
            @Nullable LivingEntity user,
            @NotNull CentiVisList<A> aspectsCost,
            boolean doit,
            WandConsumptionType consumptionType,
            boolean serverSide) {
        if (!aspectsCost.isEmpty()) {
            var allCentiVis = getAllCentiVisOwning(is);
            boolean notEnoughCentiVis = aspectsCost.forEachWithBreak((aspect,cost) -> {
                cost = (int) ((float) cost * getConsumptionModifier(is.getItem(),is, user, aspect, consumptionType));
                return !allCentiVis.tryReduce(aspect, cost);
            });
            if (notEnoughCentiVis) {
                return false;
            }
            if (doit && serverSide) {
                storeCentiVisOwning(is,allCentiVis);
            }
            return true;
        } else {
            return false;
        }
    }
}
