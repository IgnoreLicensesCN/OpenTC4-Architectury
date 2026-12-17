package com.linearity.opentc4.chatcomponent.parsers;

import com.linearity.opentc4.chatcomponent.componentcontent.AspectChatComponent;
import com.linearity.opentc4.chatcomponent.componentcontent.StyleAttachedChatComponent;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;

import java.util.regex.Pattern;

import static com.linearity.opentc4.chatcomponent.componentcontent.AspectChatComponent.TYPE;
import static thaumcraft.api.aspects.Aspects.ALL_ASPECTS;

public class AspectChatComponentParser implements ComponentElementParser,StyleAttachedChatComponentParser {
    public static final AspectChatComponentParser INSTANCE = new AspectChatComponentParser();
    private AspectChatComponentParser(){}
    public static final Pattern ASPECT_RES_LOC_PATTERN = Pattern.compile("(\\[AspRL]\\{[a-z0-9_.\\-]+:[a-z0-9_.\\-/]+})");
    public final int weight = 100;

    public static String wrapAspectResourceLocation(@NotNull AspectResourceLocation aspectResourceLocation) {
        return "[AspRL]{" + aspectResourceLocation + "}";
    }

    public static @Nullable AspectResourceLocation unwrapAspectResourceLocation(String wrapped) {
        int start = wrapped.indexOf('{') + 1;
        int end = wrapped.lastIndexOf('}');
        if (start == 0 || end == -1){
            return null;
        }
        return AspectResourceLocation.ofExisting(wrapped.substring(start, end));
    }

    @Override
    public int getWeight() {
        return weight;
    }

    @Override
    public @Nullable("if not found") ParsedComponentElementGroup getFirstGroupFrom(String toParseFrom) {
        var matcher = AspectChatComponentParser.ASPECT_RES_LOC_PATTERN.matcher(toParseFrom);
        if (matcher.find()) {
            String part1 = toParseFrom.substring(0, matcher.start()); // Everything before
            String part2 = matcher.group(1);                   // The matched pattern
            String part3 = toParseFrom.substring(matcher.end());     // Everything after
            Aspect aspect = ALL_ASPECTS.get(unwrapAspectResourceLocation(part2));
            if (aspect == null) {
                return null;
            }
            return new ParsedComponentElementGroup(part1, aspect.getComponentContents(), part3);
        }

        return null;
    }

    @Override
    public ResourceLocation getChatComponentType() {
        return TYPE;
    }

    @Override
    public StyleAttachedChatComponent parseChatComponent(String parserContent) {
        return new AspectChatComponent(unwrapAspectResourceLocation(parserContent));
    }
}
