package thaumcraft.common.lib.network.fx;

import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.OpenTC4;
import dev.architectury.networking.NetworkManager;
import net.minecraft.core.BlockPos;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import thaumcraft.common.ClientFXUtils;

public class PacketFXBlockSparkleS2C extends ThaumcraftBaseS2CMessage {

   public static final String ID = OpenTC4.MOD_ID + ":block_sparkle";
   public static MessageType messageType;

   private final BlockPos pos;
   private final int color;
   public PacketFXBlockSparkleS2C(BlockPos pos, @RGBColor int color) {
      this.pos = pos;
      this.color = color;
   }
   public PacketFXBlockSparkleS2C(int x, int y, int z,@RGBColor int color) {
      this.pos = new BlockPos(x, y, z);
      this.color = color;
   }

   @Override
   public MessageType getType() {
      return messageType;
   }

   @Override
   public void write(FriendlyByteBuf buf) {
      buf.writeBlockPos(pos);
      buf.writeInt(color);
   }

   public static PacketFXBlockSparkleS2C decode(FriendlyByteBuf buf) {
      return new PacketFXBlockSparkleS2C(
              buf.readBlockPos(),
              buf.readInt()
      );
   }

   @Override
   public void handle(NetworkManager.PacketContext context) {
      context.queue(() -> {
         var world = Minecraft.getInstance().level;
         if (world != null) {
            ClientFXUtils.blockSparkle(world, pos.getX(),pos.getY(),pos.getZ(), color, 7);
         }
      });
   }
}
