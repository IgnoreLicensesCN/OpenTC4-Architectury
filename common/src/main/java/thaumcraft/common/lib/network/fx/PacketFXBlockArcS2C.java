package thaumcraft.common.lib.network.fx;

import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.entities.monster.boss.CultistPortalEntity;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;

public class PacketFXBlockArcS2C extends ThaumcraftBaseS2CMessage {

   public static final String ID = "fx_block_arc";
   public static MessageType messageType;

   private final int x;
   private final int y;
   private final int z;
   private final int sourceId;

   public PacketFXBlockArcS2C(int x, int y, int z, int sourceId) {
      this.x = x;
      this.y = y;
      this.z = z;
      this.sourceId = sourceId;
   }

   @Override
   public MessageType getType() {
      return messageType;
   }

   @Override
   public void write(FriendlyByteBuf buf) {
      buf.writeInt(x);
      buf.writeInt(y);
      buf.writeInt(z);
      buf.writeInt(sourceId);
   }

   public static PacketFXBlockArcS2C decode(FriendlyByteBuf buf) {
      return new PacketFXBlockArcS2C(
              buf.readInt(),
              buf.readInt(),
              buf.readInt(),
              buf.readInt()
      );
   }

   @Override
   public void handle(NetworkManager.PacketContext context) {

   }
}
