package thaumcraft.common.lib.network.misc;

import com.linearity.opentc4.OpenTC4;
import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.BaseC2SMessage;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.InteractionHand;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;
import thaumcraft.common.items.wands.WandManager;

//TODO:Key and renderings to change focus
public class PacketChangeFocusC2S extends BaseC2SMessage implements IChangeFocusPacketC2S{
    public static final String ID = "change_focus";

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
            if (!focusEngine.canApplyFocus(wandStack)) {
                OpenTC4.LOGGER.warn("player {} tried to change focus for {} which cannot apply focus",player, wandStack);
                return;
            }
            if (isUnload) {
                WandManager.unloadFocus(player,player.getInventory(), wandStack, focusEngine);
            }else {
                WandManager.loadFocus(player, inv, wandStack, focusEngine,baubleSlotType,slotIndex,atBagIndex);
            }
            player.getInventory().setChanged();
        });
    }

}
