package com.linearity.opentc4.chatcomponent.parsers;

import com.linearity.opentc4.chatcomponent.componentcontent.StyleAttachedChatComponent;
import net.minecraft.network.chat.ComponentContents;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface ComponentElementParser extends Comparable<ComponentElementParser>{

    public abstract int getWeight();

    @Override
    default int compareTo(@NotNull ComponentElementParser o) {
        return Integer.compare(getWeight(), o.getWeight());
    }

    public record ParsedComponentElementGroup(String pre, StyleAttachedChatComponent componentContents, String post) {}
    public abstract @Nullable("if not found") ParsedComponentElementGroup getFirstGroupFrom(String toParseFrom);
}
