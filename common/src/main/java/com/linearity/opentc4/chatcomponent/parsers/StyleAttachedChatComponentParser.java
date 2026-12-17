package com.linearity.opentc4.chatcomponent.parsers;

import com.linearity.opentc4.chatcomponent.componentcontent.StyleAttachedChatComponent;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

public interface StyleAttachedChatComponentParser {
    ResourceLocation getChatComponentType();
    @Nullable StyleAttachedChatComponent parseChatComponent(String parserContent);
}
