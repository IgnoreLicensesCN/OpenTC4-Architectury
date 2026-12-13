package thaumcraft.common.lib.network.fx;

import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.fx.migrated.beams.FXBeamGolemBoss;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;

public class PacketFXBeamPulseGolemBossS2C extends ThaumcraftBaseS2CMessage {

   public static final String ID = "fx_beam_pulse";
   public static MessageType messageType;

   private final int source;
   private final int target;

   public PacketFXBeamPulseGolemBossS2C(int source, int target) {
      this.source = source;
      this.target = target;
   }

   @Override
   public MessageType getType() {
      return messageType;
   }

   @Override
   public void write(FriendlyByteBuf buf) {
      buf.writeInt(source);
      buf.writeInt(target);
   }

   public static PacketFXBeamPulseGolemBossS2C decode(FriendlyByteBuf buf) {
      return new PacketFXBeamPulseGolemBossS2C(buf.readInt(), buf.readInt());
   }

   @Override
   public void handle(NetworkManager.PacketContext context) {
   }
}
