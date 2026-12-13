package thaumcraft.common.lib.network.fx;

import com.linearity.opentc4.mixinattachments.client.clientbe.InfusionMatrixBlockEntityClientAccessor;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import com.linearity.opentc4.utils.collectionlike.ObjectIntPair;
import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.level.block.entity.BlockEntity;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import thaumcraft.common.tiles.abstracts.IInfusionComponentStackProvider;
import thaumcraft.common.tiles.crafted.infusion.InfusionMatrixBlockEntity;

public class PacketFXInfusionSourceS2C extends ThaumcraftBaseS2CMessage {

   public static final String ID = "fx_infusion_source";
   public static MessageType messageType;

   private final int x, y, z;
   private final byte dx, dy, dz;
   private final int color;

   public PacketFXInfusionSourceS2C(int x, int y, int z, byte dx, byte dy, byte dz, int color) {
      this.x = x;
      this.y = y;
      this.z = z;
      this.dx = dx;
      this.dy = dy;
      this.dz = dz;
      this.color = color;
   }

   @Override
   public MessageType getType() {
      return messageType;
   }

   @Override
   public void write(FriendlyByteBuf buf) {
      encode(this, buf);
   }

   public static void encode(PacketFXInfusionSourceS2C msg, FriendlyByteBuf buf) {
      buf.writeInt(msg.x);
      buf.writeInt(msg.y);
      buf.writeInt(msg.z);
      buf.writeInt(msg.color);
      buf.writeByte(msg.dx);
      buf.writeByte(msg.dy);
      buf.writeByte(msg.dz);
   }

   public static PacketFXInfusionSourceS2C decode(FriendlyByteBuf buf) {
      return new PacketFXInfusionSourceS2C(
              buf.readInt(),
              buf.readInt(),
              buf.readInt(),
              buf.readByte(),
              buf.readByte(),
              buf.readByte(),
              buf.readInt()
      );
   }

   @Override
   public void handle(NetworkManager.PacketContext context) {
   }
}
