package com.linearity.opentc4.chatcomponent;

import com.linearity.opentc4.chatcomponent.componentcontent.StyleAttachedChatComponent;
import com.linearity.opentc4.chatcomponent.parsers.AspectChatComponentParser;
import com.linearity.opentc4.chatcomponent.parsers.AspectWithMarkChatComponentParser;
import com.linearity.opentc4.chatcomponent.parsers.ComponentElementParser;
import com.linearity.opentc4.chatcomponent.parsers.StyleAttachedChatComponentParser;
import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;

//force parsing
public class ComponentParsing {
    public static final ListenerManager<ComponentElementParser> INJECT_LITERAL_PARSERS = new ListenerManager<>();
    public static void init(){
        INJECT_LITERAL_PARSERS.registerListener(AspectChatComponentParser.INSTANCE);
        INJECT_LITERAL_PARSERS.registerListener(AspectWithMarkChatComponentParser.INSTANCE);

        registerChatComponentParser(AspectChatComponentParser.INSTANCE);
        registerChatComponentParser(AspectWithMarkChatComponentParser.INSTANCE);
    }
    public static MutableComponent literal(String s, Operation<MutableComponent> original){
        ComponentElementParser.ParsedComponentElementGroup group = null;
        for (var parser: INJECT_LITERAL_PARSERS.getListeners()){
            group = parser.getFirstGroupFrom(s);
            if (group != null){
                var pre = Component.literal(group.pre());
                var center = group.componentContents();
                var post = Component.literal(group.post());
                return pre.append(MutableComponent.create(center).withStyle(center.getStyle())).append(post);
            }
        }
        return original.call(s);
    }

    private static final Map<ResourceLocation,StyleAttachedChatComponentParser> parserMap = new HashMap<>();
    public static void registerChatComponentParser(StyleAttachedChatComponentParser parser){
        parserMap.put(parser.getChatComponentType(),parser);
    }

    public static @Nullable StyleAttachedChatComponent parseChatComponent(ResourceLocation parserID, String parserContent){
        var got = parserMap.get(parserID);
        if (got == null){
            return null;
        }
        return got.parseChatComponent(parserContent);
    }
}
