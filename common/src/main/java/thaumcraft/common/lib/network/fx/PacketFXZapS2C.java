package thaumcraft.common.lib.network.fx;

import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.MessageType;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import thaumcraft.client.fx.migrated.bolt.FXLightningBolt;
import thaumcraft.common.lib.network.IMessageCollapser;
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

   public static final String ID = "fx_zap";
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

   }
}
