package com.linearity.opentc4.chatcomponent.componentcontent;

import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.linearity.opentc4.mixinattachments.IAttachedChatComponentStyle;
import net.minecraft.ChatFormatting;
import net.minecraft.ResourceLocationException;
import net.minecraft.network.chat.ComponentContents;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;

public interface StyleAttachedChatComponent extends ComponentContents {
    String ONE_CHARACTER_BLANK = "\u3000";
    String CUSTOM_CHAT_COMPONENT_ID_KEY = "opentc4_chat_component_id";
    String CUSTOM_CHAT_COMPONENT_PARSER_DATA_KEY = "opentc4_chat_component_parser_data";
    static ResourceLocation opentc4$getCustomComponentID(JsonObject jsonObject) {
        if (jsonObject.has(CUSTOM_CHAT_COMPONENT_ID_KEY)) {
            String string = GsonHelper.getAsString(jsonObject, CUSTOM_CHAT_COMPONENT_ID_KEY);

            try {
                return new ResourceLocation(string);
            } catch (ResourceLocationException var3) {
                throw new JsonSyntaxException("Invalid chat component id: " + string);
            }
        } else {
            return null;
        }
    }
    static String opentc4$getCustomComponentParserData(JsonObject jsonObject) {
        if (jsonObject.has(CUSTOM_CHAT_COMPONENT_PARSER_DATA_KEY)) {
            return GsonHelper.getAsString(jsonObject, CUSTOM_CHAT_COMPONENT_PARSER_DATA_KEY);
        } else {
            return null;
        }
    }

    ResourceLocation getChatComponentType();

    String getParsingStringForComponentParser();

    default Style getStyle(){
        return IAttachedChatComponentStyle.emptyStyleWithChatComponentIDAndData(getChatComponentType(), getParsingStringForComponentParser());
    }
}
