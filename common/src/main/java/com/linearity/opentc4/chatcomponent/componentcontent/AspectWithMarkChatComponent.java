package com.linearity.opentc4.chatcomponent.componentcontent;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.chatcomponent.parsers.AspectWithMarkChatComponentParser;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;

import java.util.Optional;


public class AspectWithMarkChatComponent extends TranslatableContents
        implements /*Component,*/StyleAttachedChatComponent {
    public static final Object[] EMPTY_ARR = new Object[0];
    public final AspectResourceLocation aspectResourceLocation;
    public final String mark;

    public AspectWithMarkChatComponent(@NotNull SimplePair<AspectResourceLocation,String> pair){
        this(pair.a(),pair.b());
    }
    public AspectWithMarkChatComponent(@NotNull AspectResourceLocation aspectResourceLocation, String mark) {
        super(ONE_CHARACTER_BLANK,null,EMPTY_ARR);
        this.aspectResourceLocation = aspectResourceLocation;
        this.mark = mark;
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"aspect_with_mark");
    @Override
    public <T> @NotNull Optional<T> visit(FormattedText.ContentConsumer<T> contentConsumer) {
        return contentConsumer.accept("[AspWM]"+aspectResourceLocation+"_"+mark+" ");
    }

    @Override
    public <T> @NotNull Optional<T> visit(FormattedText.StyledContentConsumer<T> styledContentConsumer, @NotNull Style style) {
        return styledContentConsumer.accept(style.applyTo(getStyle()), ONE_CHARACTER_BLANK);
    }

    @Override
    public @NotNull MutableComponent resolve(@Nullable CommandSourceStack commandSourceStack, @Nullable Entity entity, int i) {
        return MutableComponent.create(this).withStyle(getStyle());
    }

    public @NotNull String toString() {
        return getParsingStringForComponentParser();
    }

    @Override
    public ResourceLocation getChatComponentType() {
        return TYPE;
    }

    @Override
    public String getParsingStringForComponentParser() {
        return AspectWithMarkChatComponentParser.wrapAspectResourceLocation(aspectResourceLocation,mark);
    }
}
