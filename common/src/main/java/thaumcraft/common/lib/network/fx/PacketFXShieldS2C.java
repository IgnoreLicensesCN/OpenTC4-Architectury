package thaumcraft.common.lib.network.fx;

import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import thaumcraft.client.fx.migrated.other.FXShieldRunes;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;

public class PacketFXShieldS2C extends ThaumcraftBaseS2CMessage {

   public static final String ID = "fx_shield";
   public static MessageType messageType;

   private final int source;
   private final int target;

   public PacketFXShieldS2C(int source, int target) {
      this.source = source;
      this.target = target;
   }

   @Override
   public MessageType getType() {
      return messageType;
   }

   @Override
   public void write(FriendlyByteBuf buf) {
      encode(this, buf);
   }

   public static void encode(PacketFXShieldS2C msg, FriendlyByteBuf buf) {
      buf.writeInt(msg.source);
      buf.writeInt(msg.target);
   }

   public static PacketFXShieldS2C decode(FriendlyByteBuf buf) {
      return new PacketFXShieldS2C(buf.readInt(), buf.readInt());
   }

   @Override
   public void handle(NetworkManager.PacketContext context) {
   }
}
