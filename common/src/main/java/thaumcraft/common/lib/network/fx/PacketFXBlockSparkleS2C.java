package thaumcraft.common.lib.network.fx;

import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.OpenTC4;
import dev.architectury.networking.NetworkManager;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import thaumcraft.common.lib.network.IMessageCollapser;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.lib.network.ThaumcraftSendNextTickS2CMessage;

import java.util.ArrayList;
import java.util.List;

@Getter
public class PacketFXBlockSparkleS2C extends ThaumcraftSendNextTickS2CMessage<PacketFXBlockSparkleS2C> {
   public static class Collapser implements IMessageCollapser<PacketFXBlockSparkleS2C> {
      public static final Collapser INSTANCE = new Collapser();
      @Override
      public boolean canCollapseMessage(PacketFXBlockSparkleS2C a, PacketFXBlockSparkleS2C b) {
         return a.color == b.color;
      }

      @Override
      public PacketFXBlockSparkleS2C collapseMessage(PacketFXBlockSparkleS2C a, PacketFXBlockSparkleS2C b) {
         List<BlockPos> poses = new ArrayList<>(a.pos.size() + b.pos.size());
         poses.addAll(a.pos);
         poses.addAll(b.pos);
         return new PacketFXBlockSparkleS2C(poses,a.color);
      }
   }

   @Override
   protected IMessageCollapser<PacketFXBlockSparkleS2C> getMessageCollapser() {
      return Collapser.INSTANCE;
   }

   public static final String ID = OpenTC4.MOD_ID + ":block_sparkle";
   public static MessageType messageType;

   private final List<BlockPos> pos;
   private final int color;
   public PacketFXBlockSparkleS2C(List<BlockPos> pos, @RGBColor int color) {
      this.pos = pos;
      this.color = color;
   }
   public PacketFXBlockSparkleS2C(BlockPos pos, @RGBColor int color) {
      this.pos = List.of(pos);
      this.color = color;
   }
   public PacketFXBlockSparkleS2C(int x, int y, int z,@RGBColor int color) {
      this(new BlockPos(x, y, z), color);
   }

   @Override
   public MessageType getType() {
      return messageType;
   }

   @Override
   public void write(FriendlyByteBuf buf) {
      buf.writeInt(pos.size());
      for (BlockPos p : pos) {
         buf.writeBlockPos(p);
      }
      buf.writeInt(color);
   }

   public static PacketFXBlockSparkleS2C decode(FriendlyByteBuf buf) {
      int size = buf.readInt();
      List<BlockPos> posList = new ArrayList<>(size);
      for (int i = 0; i < size; i++) {
         posList.add(buf.readBlockPos());
      }
      return new PacketFXBlockSparkleS2C(
              posList,
              buf.readInt()
      );
   }

   @Override
   public void handle(NetworkManager.PacketContext context) {
      context.queue(() -> {
         for (var p:pos){
            var world = Minecraft.getInstance().level;
            if (world != null) {
               ClientFXUtils.blockSparkle(world, p.getX(),p.getY(),p.getZ(), color, 7);
            }
         }
      });
   }
}
