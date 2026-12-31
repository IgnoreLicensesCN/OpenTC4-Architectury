package com.linearity.opentc4.mixinattachments;

import com.linearity.annotations.InterfaceShouldAttachTo;
import com.linearity.opentc4.chatcomponent.componentcontent.StyleAttachedChatComponent;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Nullable;

@InterfaceShouldAttachTo(Style.class)
public interface IAttachedChatComponentStyle {
    static Style emptyStyleWithChatComponentIDAndData(ResourceLocation id,String data) {
        var result = Style.EMPTY.withBold(false);
        IAttachedChatComponentStyle r = (IAttachedChatComponentStyle) result;
        r.opentc4$setChatComponentID(id);
        r.opentc4$setParserData(data);
        return result;
    }
    Style opentc4$withoutChatComponent();

    @Nullable ResourceLocation opentc4$getAttachedChatComponentID();
    @Nullable String opentc4$getParserData();
    @ApiStatus.Internal
    void opentc4$setChatComponentID(ResourceLocation id);
    @ApiStatus.Internal
    void opentc4$setParserData(String parserData);

}
