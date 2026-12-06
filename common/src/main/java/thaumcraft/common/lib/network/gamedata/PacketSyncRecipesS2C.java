package thaumcraft.common.lib.network.gamedata;

import com.google.gson.JsonElement;
import com.linearity.opentc4.OpenTC4;
import dev.architectury.networking.NetworkManager;
import dev.architectury.networking.simple.BaseS2CMessage;
import dev.architectury.networking.simple.MessageType;
import lombok.AllArgsConstructor;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.api.crafting.InfusionRecipeReloadListener;

import java.util.Map;

//well i don't want this since it costs.
//so you may want to add more recipes?place here,i will keep this an example for myself or others
@AllArgsConstructor
public class PacketSyncRecipesS2C extends BaseS2CMessage {
    //TODO:[maybe wont finished]sha512 and file number verification and REQUEST sync
    public static final int JSON_LENGTH_LIMIT = 262144;

    public static MessageType messageType;
    public static String ID = OpenTC4.MOD_ID + ":sync_recipes";
    @Override
    public MessageType getType() {
        return messageType;
    }

    public PacketSyncRecipesS2C() {
        infusionRecipeJsonWithJSONIDs = InfusionRecipeReloadListener.validJsons;
    }
    private final Map<ResourceLocation, JsonElement> infusionRecipeJsonWithJSONIDs;

    @Override
    public void write(FriendlyByteBuf buf) {
        buf.writeMap(InfusionRecipeReloadListener.validJsons,
                FriendlyByteBuf::writeResourceLocation,
                (friendlyByteBuf, jsonElement) -> friendlyByteBuf.writeUtf(InfusionRecipeReloadListener.GSON.toJson(jsonElement),JSON_LENGTH_LIMIT));
    }

    public static PacketSyncRecipesS2C decode(FriendlyByteBuf buf) {
        var infusionMap = buf.readMap(FriendlyByteBuf::readResourceLocation, (b) -> InfusionRecipeReloadListener.GSON.toJsonTree(b.readUtf(JSON_LENGTH_LIMIT)));
        var result = new PacketSyncRecipesS2C(infusionMap);
        return result;
    }

    @Override
    public void handle(NetworkManager.PacketContext context) {
        InfusionRecipeReloadListener.CLIENT_INSTANCE.apply(infusionRecipeJsonWithJSONIDs);
    }
}
