package thaumcraft.common.lib.network.playerdata.syncdata;

import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;

import static thaumcraft.common.lib.network.ByteBufUtil.*;
import static thaumcraft.common.lib.network.gamedata.PacketSyncPaletteS2C.CLIENT_READ_ASPECT_PALETTE;

public class PacketSyncResearchAspectsS2C extends ThaumcraftBaseS2CMessage {
    public static final String ID = "sync_aspects";
    public static MessageType messageType;

    public AspectList<Aspect> data;

    public PacketSyncResearchAspectsS2C(AspectList<Aspect> data) {
        this.data = data;
    }

    @Override
    public void write(FriendlyByteBuf buf) {
        writeAspectListWithServerPalette(buf,data);
    }

    public static PacketSyncResearchAspectsS2C decode(FriendlyByteBuf buf) {
        return new PacketSyncResearchAspectsS2C(readAspectListWithPalette(buf,CLIENT_READ_ASPECT_PALETTE));
    }

    @Override
    public void handle(NetworkManager.PacketContext context) {
        var player = Minecraft.getInstance().player;
        if (player != null) {
            ResearchAndScannedInfo.getFromLiving(player).syncResearchAspectClientSide(data);
        }
    }

    @Override
    public MessageType getType() {
        return messageType;
    }

}
