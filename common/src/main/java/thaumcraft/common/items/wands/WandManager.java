package thaumcraft.common.items.wands;

import com.linearity.annotations.Modifiable;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.equip.bauble.EquippedBaubleSlot;
import net.minecraft.world.Container;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.listeners.wandconsumption.WandConsumptionType;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusBagItem;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;

import java.util.function.Function;

import static com.linearity.opentc4.utils.equip.bauble.BaubleUtils.forEachBauble;

public class WandManager /*implements IWandTriggerManager*/ {
//    static Map<Entity, Long> cooldownServer = new MapMaker().weakKeys().makeMap();
//    static Map<Entity, Long> cooldownClient = new MapMaker().weakKeys().makeMap();


    public static boolean consumeCentiVisFromInventory(Entity entityToCost, CentiVisList<Aspect> cost, WandConsumptionType consumptionType) {
        return consumeCentiVisFromInventory(entityToCost, cost, ignore -> true, consumptionType);
    }

    //do some mixin?
    public static <A extends Aspect> boolean consumeCentiVisFromInventory(
            Entity entity,
            CentiVisList<A> cost,
            Function<ItemStack, Boolean> checkCondition,
            WandConsumptionType consumptionType
    ) {
        if (entity instanceof LivingEntity living) {
            return forEachBauble(living, ICentiVisContainerItem.class,
                    (slot, stack, centiVisContainerItem) -> {
                        if (!checkCondition.apply(stack)) {
                            return false;
                        }
                        return ((ICentiVisContainerItem<?>)centiVisContainerItem).consumeAllCentiVis(
                                stack, living, cost, true, consumptionType, !living.level().isClientSide);
                    }
            );
        }
        return false;
    }

    public static void loadFocus(
            LivingEntity entityChangingFocus,
            Container inv,
            ItemStack wandStack,
            IWandFocusEngineItem focusEngine,
            String baubleSlotType,/*empty -> container*/
            int slotIndex,
            int atBagIndex
    ) {
        if (baubleSlotType.isEmpty()) {

            var containerSize = inv.getContainerSize();
            if (containerSize <= slotIndex || slotIndex < 0) {
                OpenTC4.LOGGER.warn("tried to change focus out of bound! container size {} but got {}", containerSize, slotIndex);
                return;
            }
            var stackInInv = inv.getItem(slotIndex);

            changeFocusWithStackInSlot(focusEngine, stackInInv, wandStack, entityChangingFocus, inv, baubleSlotType, slotIndex, atBagIndex);
        } else {
            var stackInBaubleSlot = new EquippedBaubleSlot(baubleSlotType, slotIndex).getEquippedStack(entityChangingFocus);
            if (stackInBaubleSlot == null || stackInBaubleSlot.isEmpty()) {
                OpenTC4.LOGGER.warn("failed to find item stack for {} {}", baubleSlotType, slotIndex);
                return;
            }
            changeFocusWithStackInSlot(focusEngine, stackInBaubleSlot, wandStack, entityChangingFocus, inv, baubleSlotType, slotIndex, atBagIndex);
        }
        entityChangingFocus.level().playSound(null,entityChangingFocus.blockPosition(),ThaumcraftSounds.CAMERA_TICKS,entityChangingFocus.getSoundSource(), 0.3F, 0.9F);
    }

    public static void changeFocusWithStackInSlot(
            IWandFocusEngineItem focusEngine,
            ItemStack stackInSlot,
            ItemStack wandStack,
            LivingEntity living,
            Container inv,
            int atBagIndex
    ) {
        changeFocusWithStackInSlot(focusEngine, stackInSlot, wandStack, living, inv, "unknown", -1, atBagIndex);
    }

    public static void changeFocusWithStackInSlot(
            IWandFocusEngineItem focusEngine,
            ItemStack stackInSlot,
            ItemStack wandStack,
            LivingEntity living,
            Container inv,
            String baubleSlotType,/*only for logs*/
            int slotIndex,/*only for logs*/
            int atBagIndex
    ) {
        Item item = stackInSlot.getItem();
        if (item instanceof IWandFocusItem<?>) {
            var unloaded = focusEngine.changeFocusItemStack(wandStack, stackInSlot);
            putRemainingFocus(living, inv, unloaded);
        } else if (item instanceof IWandFocusBagItem bag) {
            if (checkInvalidFocusIndex(baubleSlotType, slotIndex, atBagIndex)) {
                return;
            }
            changeFocusFromBag(focusEngine, bag, stackInSlot, wandStack, living, inv, baubleSlotType, slotIndex, atBagIndex);
        } else {
            OpenTC4.LOGGER.warn("failed to handle stack {} for {} to change focus", stackInSlot, living);
        }
    }

//    public static void changeFocusFromBag(
//            IWandFocusEngineItem focusEngine,
//            IWandFocusBagItem bag,
//            ItemStack bagStack,
//            ItemStack wandStack,
//            LivingEntity entityChangingFocus,
//            Container inv,
//            int atBagIndex
//    ) {
//        changeFocusFromBag(focusEngine, bag, bagStack, wandStack, entityChangingFocus, inv, "unknown", -1, atBagIndex);
//    }

    public static void changeFocusFromBag(
            IWandFocusEngineItem focusEngine,
            IWandFocusBagItem bag,
            ItemStack bagStack,
            ItemStack wandStack,
            LivingEntity entityChangingFocus,
            Container inv,
            String baubleSlotType,/*only for logs*/
            int slotIndex,/*only for logs*/
            int atBagIndex
    ) {
        int bagSize = bag.getBagSize(bagStack);
        if (atBagIndex >= bagSize) {
            OpenTC4.LOGGER.warn("tried to change focus out of bound! bag size {} but got {}", bagSize, atBagIndex);
            return;
        }
        var focus = bag.extractStackAtFocusBag(bagStack, atBagIndex);
        if (!(focus.getItem() instanceof IWandFocusItem<?>)) {
            OpenTC4.LOGGER.warn("tried to change focus with which is not focus! wanted to change into {} at {} at {} at {}", focus, baubleSlotType, slotIndex, atBagIndex);
            bag.insertStackToFocusBag(bagStack, focus);
            return;
        }
        var unloaded = focusEngine.changeFocusItemStack(wandStack, focus);
        putRemainingFocus(entityChangingFocus, inv, unloaded);
        putRemainingFocus(entityChangingFocus, inv, focus);
    }

    public static boolean checkInvalidFocusIndex(String baubleSlotType, int slotIndex, int atBagIndex) {
        if (atBagIndex < 0) {
            OpenTC4.LOGGER.warn("tried to change focus directly from slot but got a bag!at slot {}{} at bag index {}",
                    baubleSlotType, slotIndex, atBagIndex
            );
            return true;
        }
        return false;
    }

    public static void unloadFocus(
            LivingEntity entityUnloadingFocus,
            Container containerToUnloadInto,
            ItemStack wandStack,
            IWandFocusEngineItem focusEngine
    ) {
        var currentFocusStack = focusEngine.changeFocusItemStack(wandStack, ItemStack.EMPTY);

        if (currentFocusStack.isEmpty()) {
            OpenTC4.LOGGER.warn("entity {} tried to unload focus for IWandFocusEngineItem without a focus {}", entityUnloadingFocus, wandStack);
            return;
        }

        putRemainingFocus(entityUnloadingFocus, containerToUnloadInto, currentFocusStack);
        entityUnloadingFocus.level().playSound(null,entityUnloadingFocus.blockPosition(),ThaumcraftSounds.CAMERA_TICKS,entityUnloadingFocus.getSoundSource(), 0.3F, 0.9F);
    }

    public static void putRemainingFocus(LivingEntity entityUnloadingFocus, Container containerToUnloadInto, ItemStack currentFocusStack) {
        //try insert to bag
        if (currentFocusStack.isEmpty()) {
            return;
        }
        if (insertFocusIntoInventoryBag(containerToUnloadInto, currentFocusStack)) {
            return;
        }
        if (forEachBauble(entityUnloadingFocus, IWandFocusBagItem.class,
                (slot, bagStack, bagItem) ->
                        insertIntoBag(currentFocusStack, bagStack, bagItem)
        )) {
            return;
        }
        if (!currentFocusStack.isEmpty()) {
            if (entityUnloadingFocus instanceof Player player) {
                if (!player.addItem(currentFocusStack)) {
                    player.drop(currentFocusStack, true);
                }
                return;
            }
            entityUnloadingFocus.spawnAtLocation(currentFocusStack);
            //failed insert into bag if reached here
        }
    }

    public static boolean insertFocusIntoInventoryBag(Container intoContainer, ItemStack currentFocus) {
        var containerSize = intoContainer.getContainerSize();
        for (int i = 0; i < containerSize; i++) {
            var stackMayInsertInto = intoContainer.getItem(i);
            if (stackMayInsertInto.getItem() instanceof IWandFocusBagItem bag) {
                if (insertIntoBag(currentFocus, stackMayInsertInto, bag)) return true;
            }
        }
        return false;
    }

    public static boolean/*all inserted into*/ insertIntoBag(@Modifiable /*the count will be modified*/ ItemStack currentFocus, ItemStack bagStack, IWandFocusBagItem bag) {
        bag.insertStackToFocusBag(bagStack, currentFocus);
        //all inserted
        return currentFocus.isEmpty();
    }
}
