package thaumcraft.common.lib.network.fx;

import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.MessageType;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import thaumcraft.client.fx.migrated.particles.FXBoreParticles;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.lib.network.ThaumcraftBaseS2CMessage;

public class PacketFXBlockDigS2C extends ThaumcraftBaseS2CMessage {
    public static final String ID = "block_dig";
    public static MessageType messageType;

    private final int x;
    private final int y;
    private final int z;
    private final byte xd;
    private final byte yd;
    private final byte zd;
    private final ResourceLocation item;

    public PacketFXBlockDigS2C(int x, int y, int z, byte xd, byte yd, byte zd, Item item) {
        this(x, y, z, xd, yd, zd, item.arch$registryName());
    }

    public PacketFXBlockDigS2C(int x, int y, int z, byte xd, byte yd, byte zd, ResourceLocation item) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.xd = xd;
        this.yd = yd;
        this.zd = zd;
        this.item = item;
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
        buf.writeByte(xd);
        buf.writeByte(yd);
        buf.writeByte(zd);
        buf.writeResourceLocation(item);
    }

    public static PacketFXBlockDigS2C decode(FriendlyByteBuf buf) {
        return new PacketFXBlockDigS2C(
                buf.readInt(),
                buf.readInt(),
                buf.readInt(),
                buf.readByte(),
                buf.readByte(),
                buf.readByte(),
                buf.readResourceLocation()
        );
    }

    @Override
    public void handle(NetworkManager.PacketContext context) {

    }
}
