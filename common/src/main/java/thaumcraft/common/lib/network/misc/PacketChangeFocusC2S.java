package thaumcraft.common.lib.network.misc;

import com.linearity.annotations.Modifiable;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.equip.bauble.EquippedBaubleSlot;
import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.BaseC2SMessage;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusBagItem;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;

import static com.linearity.opentc4.utils.equip.bauble.BaubleUtils.forEachBauble;

public class PacketChangeFocusC2S extends BaseC2SMessage {
    public static final String ID = OpenTC4.MOD_ID + ":change_focus";

    public static MessageType messageType;

    private final boolean isUnload;
    private final boolean isMainHand;
    private final @NotNull String baubleSlotType;
    private final int slotIndex;
    private final int atBagIndex;

    public PacketChangeFocusC2S(boolean isMainHand) {//unload constructor
        this.isUnload = true;
        this.isMainHand = isMainHand;
        this.baubleSlotType = "";
        this.slotIndex = -1;
        this.atBagIndex = -1;
    }

    public PacketChangeFocusC2S(boolean isMainHand, @NotNull("empty -> playerInventory") String baubleSlotType, int slotIndex, int atBagIndex) {
        this.isUnload = false;
        this.isMainHand = isMainHand;
        this.baubleSlotType = baubleSlotType;
        this.slotIndex = slotIndex;
        this.atBagIndex = atBagIndex;
    }

    public static PacketChangeFocusC2S decode(FriendlyByteBuf buf) {
        boolean isUnload = buf.readBoolean();
        boolean isMainHand = buf.readBoolean();
        if (isUnload) {
            return new PacketChangeFocusC2S(isMainHand);
        }
        return new PacketChangeFocusC2S(isMainHand, buf.readUtf(), buf.readInt(), buf.readInt());
    }

    @Override
    public MessageType getType() {
        return messageType;
    }

    @Override
    public void write(FriendlyByteBuf buf) {
        buf.writeBoolean(isUnload);
        buf.writeBoolean(isMainHand);
        if (isUnload) {
            return;
        }
        buf.writeUtf(baubleSlotType);
        buf.writeInt(slotIndex);
        buf.writeInt(atBagIndex);
    }

    @Override
    public void handle(NetworkManager.PacketContext context) {
        context.queue(() -> {
            var player = context.getPlayer();
            var inv = player.getInventory();
            var inHand = isMainHand ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND;
            var wandStack = player.getItemInHand(inHand);
            if (!(wandStack.getItem() instanceof IWandFocusEngineItem focusEngine)) {
                OpenTC4.LOGGER.warn("player {} tried to change focus for {} which is not IWandFocusEngineItem",player, wandStack);
                return;
            }
            if (!focusEngine.canApplyFocus()) {
                OpenTC4.LOGGER.warn("player {} tried to change focus for {} which cannot apply focus",player, wandStack);
                return;
            }
            if (isUnload) {
                unloadFocus(player,player.getInventory(), wandStack, focusEngine);
            }else {
                loadFocus(player, inv, wandStack, focusEngine,baubleSlotType,slotIndex,atBagIndex);
            }
        });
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
        if (baubleSlotType.isEmpty()){

            var containerSize = inv.getContainerSize();
            if (containerSize <= slotIndex || slotIndex < 0) {
                OpenTC4.LOGGER.warn("tried to change focus out of bound! container size {} but got {}",containerSize, slotIndex);
                return;
            }
            var stackInInv = inv.getItem(slotIndex);

            changeFocusWithStackInSlot(focusEngine, stackInInv, wandStack, entityChangingFocus, inv,baubleSlotType,slotIndex,atBagIndex);
        } else {
            var stackInBaubleSlot = new EquippedBaubleSlot(baubleSlotType,slotIndex).getEquippedStack(entityChangingFocus);
            if (stackInBaubleSlot == null){
                OpenTC4.LOGGER.warn("failed to find item stack for {}{}",baubleSlotType,slotIndex);
                return;
            }
            changeFocusWithStackInSlot(focusEngine, stackInBaubleSlot, wandStack, entityChangingFocus, inv,baubleSlotType,slotIndex,atBagIndex);
        }
    }

    public static void changeFocusWithStackInSlot(
            IWandFocusEngineItem focusEngine,
            ItemStack stackInSlot,
            ItemStack wandStack,
            LivingEntity living,
            Container inv,
            int atBagIndex
    ){
        changeFocusWithStackInSlot(focusEngine,stackInSlot,wandStack,living,inv,"unknown",-1,atBagIndex);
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
            if (checkInvalidFocusIndex(baubleSlotType,slotIndex,atBagIndex)) {
                return;
            }
            changeFocusFromBag(focusEngine, bag, stackInSlot, wandStack, living, inv, baubleSlotType,slotIndex,atBagIndex);
        }else {
            OpenTC4.LOGGER.warn("failed to handle stack {} for {} to change focus", stackInSlot, living);
        }
    }

    public static void changeFocusFromBag(
            IWandFocusEngineItem focusEngine,
            IWandFocusBagItem bag,
            ItemStack bagStack,
            ItemStack wandStack,
            LivingEntity entityChangingFocus,
            Container inv,
            int atBagIndex
    ){
        changeFocusFromBag(focusEngine,bag,bagStack,wandStack,entityChangingFocus,inv,"unknown",-1,atBagIndex);
    }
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
            OpenTC4.LOGGER.warn("tried to change focus out of bound! bag size {} but got {}", bagSize,atBagIndex);
            return;
        }
        var focus = bag.extractStackAtFocusBag(bagStack,atBagIndex);
        if (!(focus.getItem() instanceof IWandFocusItem<?>)) {
            OpenTC4.LOGGER.warn("tried to change focus with which is not focus! wanted to change into {} at {} at {} at {}", focus,baubleSlotType,slotIndex,atBagIndex);
            bag.insertStackToFocusBag(bagStack,focus);
            return;
        }
        var unloaded = focusEngine.changeFocusItemStack(wandStack, focus);
        putRemainingFocus(entityChangingFocus, inv, unloaded);
        putRemainingFocus(entityChangingFocus, inv, focus);
    }

    public static boolean checkInvalidFocusIndex(String baubleSlotType,int slotIndex, int atBagIndex) {
        if (atBagIndex < 0){
            OpenTC4.LOGGER.warn("tried to change focus directly from slot but got a bag!at slot {}{} at bag index {}",
                    baubleSlotType,slotIndex,atBagIndex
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
            OpenTC4.LOGGER.warn("entity {} tried to unload focus for IWandFocusEngineItem without a focus {}",entityUnloadingFocus, wandStack);
            return;
        }

        putRemainingFocus(entityUnloadingFocus, containerToUnloadInto, currentFocusStack);
    }

    private static void putRemainingFocus(LivingEntity entityUnloadingFocus, Container containerToUnloadInto, ItemStack currentFocusStack) {
        //try insert to bag
        if (currentFocusStack.isEmpty()) {
            return;
        }
        if (insertFocusIntoInventoryBag(containerToUnloadInto, currentFocusStack)) {
            return;
        }
        if (forEachBauble(entityUnloadingFocus,IWandFocusBagItem.class,
                (slot,bagStack,bagItem) ->
                        insertIntoBag(currentFocusStack,bagStack, bagItem)
        )){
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
