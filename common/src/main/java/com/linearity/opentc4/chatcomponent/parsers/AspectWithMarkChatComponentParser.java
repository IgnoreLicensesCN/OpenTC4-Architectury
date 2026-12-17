package com.linearity.opentc4.chatcomponent.parsers;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.chatcomponent.componentcontent.AspectWithMarkChatComponent;
import com.linearity.opentc4.chatcomponent.componentcontent.StyleAttachedChatComponent;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;

import java.util.regex.Pattern;

import static com.linearity.opentc4.chatcomponent.componentcontent.AspectWithMarkChatComponent.TYPE;
import static thaumcraft.api.aspects.Aspects.ALL_ASPECTS;

public class AspectWithMarkChatComponentParser implements ComponentElementParser,StyleAttachedChatComponentParser {
    public static final AspectWithMarkChatComponentParser INSTANCE = new AspectWithMarkChatComponentParser();
    private AspectWithMarkChatComponentParser(){}
    public final int weight = 50;
    public static final Pattern ASPECT_RES_LOC_PATTERN = Pattern.compile(
            "\\[AspWM]\\{([a-z0-9_.\\-]+:[a-z0-9_.\\-/]+)}\\{([^]]+)}"
    );

    public static String wrapAspectResourceLocation(@NotNull AspectResourceLocation aspectResourceLocation, String mark) {
        mark = mark.replace("]","");
        return "[AspWM]{" + aspectResourceLocation + "}{" + mark + "}";
    }
    public static @Nullable SimplePair<AspectResourceLocation,String> unwrapAspectResourceLocation(String wrapped) {
//        if (wrapped == null) {
//            return null; // 或者抛出异常 / 返回默认值
//        }

        try {
            var matcher = ASPECT_RES_LOC_PATTERN.matcher(wrapped);
            if (matcher.matches()) {
                String locStr = matcher.group(1);
                String mark = matcher.group(2);
                AspectResourceLocation loc = AspectResourceLocation.ofExisting(locStr);
                return new SimplePair<>(loc, mark);
            }
        }catch (Exception e){
            OpenTC4.LOGGER.warn("failed to parse aspect with amount",e);
        }
        return null;
//        throw new IllegalArgumentException("Invalid wrapped AspectResourceLocation: " + wrapped);
    }

    @Override
    public int getWeight() {
        return weight;
    }

    @Override
    public @Nullable("if not found") ParsedComponentElementGroup getFirstGroupFrom(String toParseFrom) {
        var matcher = ASPECT_RES_LOC_PATTERN.matcher(toParseFrom);
        if (matcher.find()) {
            String part1 = toParseFrom.substring(0, matcher.start()); // Everything before
            String part2 = toParseFrom.substring(matcher.start(),matcher.end());                   // The matched pattern
            String part3 = toParseFrom.substring(matcher.end());     // Everything after
            var unwrapped = unwrapAspectResourceLocation(part2);
            if (unwrapped == null){
                return null;
            }
            Aspect aspect = ALL_ASPECTS.get(unwrapped.a());
            if (aspect == null) {
                return null;
            }
            return new ParsedComponentElementGroup(part1, new AspectWithMarkChatComponent(aspect.aspectKey,unwrapped.b()), part3);
        }

        return null;
    }

    @Override
    public ResourceLocation getChatComponentType() {
        return TYPE;
    }

    @Override
    public @Nullable StyleAttachedChatComponent parseChatComponent(String parserContent) {
        var result = unwrapAspectResourceLocation(parserContent);
        if (result == null) {
            return null;
        }
        return new AspectWithMarkChatComponent(result);
    }
}
