package thaumcraft.common.lib.network.misc;

import com.linearity.opentc4.OpenTC4;
import dev.architectury.networking.NetworkManager;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
//import thaumcraft.client.lib.RenderEventHandler;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.lib.effects.DeathGazeEffect;

//TODO:Mist
public class PacketMistEventS2C extends ThaumcraftBaseS2CMessage {
    public static final String ID = "misc_event";
    public static MessageType messageType;
    private short type;
    public static final short WARP_EVENT = 0;
    public static final short MIST_EVENT = 1;
    public static final short MIST_EVENT_SHORT = 2;

    public PacketMistEventS2C(short type){
        this.type = type;
    }

    public static PacketMistEventS2C decode(FriendlyByteBuf buf) {
        short type = buf.readShort();
        return new PacketMistEventS2C(type);
    }

    public static void encode(PacketMistEventS2C msg, FriendlyByteBuf buf) {
        buf.writeShort(msg.type);
    }

    @Override
    public MessageType getType() {
        return messageType;
    }


    @Override
    public void write(FriendlyByteBuf buf) {
        encode(this, buf);
    }

    @Override
    public void handle(NetworkManager.PacketContext context) {
        Player p = Minecraft.getInstance().player;
        switch (type) {
            case 0:
                DeathGazeEffect.warpVignette = 100;
                p.level().playSound(
                        p,
                        p.getX(), p.getY(), p.getZ(),
                        ThaumcraftSounds.HEARTBEAT, SoundSource.AMBIENT,
                        1.0F, 1.0F);
                break;
            case 1:
//                RenderEventHandler.fogFiddled = true;
//                RenderEventHandler.fogDuration = 2400;
                break;
            case 2:
//                RenderEventHandler.fogFiddled = true;
//                if (RenderEventHandler.fogDuration < 200) {
//                    RenderEventHandler.fogDuration = 200;
//                }
            case 3:
        }
    }
}
