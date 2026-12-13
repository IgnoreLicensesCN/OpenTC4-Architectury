package thaumcraft.common.lib.network.fx;

import com.linearity.opentc4.Color;
import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import thaumcraft.client.fx.migrated.beams.FXBeam;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;

public class PacketFXBeamPulseS2C extends ThaumcraftBaseS2CMessage {

   public static final String ID = "fx_beam_pulse";
   public static MessageType messageType;

   private final int sourceId;
   private final int targetId;
   private final int color;

   public PacketFXBeamPulseS2C(int sourceId, int targetId, int color) {
      this.sourceId = sourceId;
      this.targetId = targetId;
      this.color = color;
   }

   @Override
   public MessageType getType() {
      return messageType;
   }

   @Override
   public void write(FriendlyByteBuf buf) {
      buf.writeInt(sourceId);
      buf.writeInt(targetId);
      buf.writeInt(color);
   }

   public static PacketFXBeamPulseS2C decode(FriendlyByteBuf buf) {
      return new PacketFXBeamPulseS2C(
              buf.readInt(),
              buf.readInt(),
              buf.readInt()
      );
   }

   @Override
   public void handle(NetworkManager.PacketContext context) {

   }
}
