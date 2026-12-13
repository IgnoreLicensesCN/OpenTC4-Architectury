package com.linearity.opentc4.chatcomponent.parsers;

import com.linearity.opentc4.chatcomponent.componentcontent.StyleAttachedChatComponent;
import net.minecraft.resources.ResourceLocation;

public interface StyleAttachedChatComponentParser {
    ResourceLocation getChatComponentType();
    StyleAttachedChatComponent parseChatComponent(String parserContent);
}
