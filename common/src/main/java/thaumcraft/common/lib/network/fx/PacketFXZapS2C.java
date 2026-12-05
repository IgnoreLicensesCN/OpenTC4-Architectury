package thaumcraft.common.lib.network.fx;

import com.linearity.opentc4.OpenTC4;
import dev.architectury.networking.NetworkManager;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import thaumcraft.common.lib.network.IMessageCollapser;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.entity.Entity;
import thaumcraft.client.fx.migrated.bolt.FXLightningBolt;
import thaumcraft.common.lib.network.ThaumcraftSendNextTickS2CMessage;

public class PacketFXZapS2C extends ThaumcraftSendNextTickS2CMessage<PacketFXZapS2C> {
   public static class Collapser implements IMessageCollapser<PacketFXZapS2C> {
      public static final Collapser INSTANCE = new Collapser();

      @Override
      public boolean canCollapseMessage(PacketFXZapS2C a, PacketFXZapS2C b) {
         return true;
      }

      @Override
      public PacketFXZapS2C collapseMessage(PacketFXZapS2C a, PacketFXZapS2C b) {
         var result = new IntArrayList(a.sourcesAndTargets.size() + b.sourcesAndTargets.size());
         result.addAll(a.sourcesAndTargets);
         result.addAll(b.sourcesAndTargets);
         return new PacketFXZapS2C(result);
      }
   }
   @Override
   protected IMessageCollapser<PacketFXZapS2C> getMessageCollapser() {
      return Collapser.INSTANCE;
   }

   public static final String ID = OpenTC4.MOD_ID + ":fx_zap";
   public static MessageType messageType;

   private final IntList sourcesAndTargets;
//   private final int sourceId;
//   private final int targetId;

   public PacketFXZapS2C(IntList sourcesAndTargets) {
      this.sourcesAndTargets = sourcesAndTargets;
      if (sourcesAndTargets.size() %2 != 0) {
         throw new IllegalArgumentException("sourcesAndTargets must be a multiple of 2");
      }
   }
   public PacketFXZapS2C(int sourceId, int targetId) {
      this(new IntArrayList());
      sourcesAndTargets.add(sourceId);
      sourcesAndTargets.add(targetId);
   }

   @Override
   public MessageType getType() {
      return messageType;
   }

   @Override
   public void write(FriendlyByteBuf buf) {
      buf.writeIntIdList(sourcesAndTargets);
   }

   public static PacketFXZapS2C decode(FriendlyByteBuf buf) {
      return new PacketFXZapS2C(buf.readIntIdList());
   }

   @Override
   public void handle(NetworkManager.PacketContext context) {
      // 只在客户端执行
      Minecraft mc = Minecraft.getInstance();
      ClientLevel world = mc.level;
      if (world == null) return;
      var iter = sourcesAndTargets.iterator();
      if (!iter.hasNext()) {
         return;
      }
      int sourceId = -1;
      while (iter.hasNext()) {
         if (sourceId == -1){
            sourceId = iter.nextInt();
            continue;
         }
         var targetId = iter.nextInt();
         Entity source = world.getEntity(sourceId);
         Entity target = world.getEntity(targetId);
         if (source != null && target != null) {
            double y1 = source.getY() + source.getBbHeight() / 2.0;
            double y2 = target.getY() + target.getBbHeight() / 2.0;

            FXLightningBolt bolt = new FXLightningBolt(world,
                    source.getX(), y1, source.getZ(),
                    target.getX(), y2, target.getZ(),
                    world.getRandom().nextLong(),
                    6, 0.5f, 8);
            bolt.defaultFractal();
            bolt.setType(2);
            bolt.setWidth(0.125f);
            bolt.finalizeBolt();
         }
      }
   }
}
