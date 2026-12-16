package thaumcraft.common.lib.network.gamedata;

import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.item.Item;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.listeners.aspects.item.basic.getters.ItemBasicAspectGetter;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;

import java.util.Map;

import static thaumcraft.common.lib.network.ByteBufUtil.ITEM_ASPECTS_MAP_WRITER_SERVER_PALETTE;
import static thaumcraft.common.lib.network.ByteBufUtil.ITEM_ASPECT_MAP_READER_CLIENT_PALETTE;


public class PacketAddItemAspectsS2C extends ThaumcraftBaseS2CMessage {
    public static MessageType messageType;
    public static String ID = "add_item_aspects_result";

    @Override
    public MessageType getType() {
        return messageType;
    }

    private final Map<Item, AspectList<Aspect>> addResult;

    public PacketAddItemAspectsS2C(
            Map<Item, AspectList<Aspect>> addResult
    ) {
        this.addResult = addResult;
    }

    @Override
    public void write(FriendlyByteBuf bufOuter) {
//        addResult.forEach((item, aspectList) -> {
//            aspectList.forEach((a,i) -> {
//                if (a == null || a.isEmpty()) {
//                    throw new IllegalArgumentException("aspect list error:" + item + aspectList);
//                }
//            });
//        });
        ITEM_ASPECTS_MAP_WRITER_SERVER_PALETTE.accept(bufOuter, addResult);
    }

    public static PacketAddItemAspectsS2C decode(FriendlyByteBuf bufOuter) {
        return new PacketAddItemAspectsS2C(ITEM_ASPECT_MAP_READER_CLIENT_PALETTE.apply(bufOuter));
    }

    @Override
    public void handle(NetworkManager.PacketContext context) {
//        System.out.println(addResult);
        ItemBasicAspectGetter.CLIENT_CACHE.putAll(addResult);
    }
}
