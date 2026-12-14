package com.linearity.opentc4.chatcomponent.componentcontent;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.chatcomponent.parsers.AspectChatComponentParser;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.*;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;

import java.util.Optional;

//also make a parser then you can type text into aspect image!
//make a renderable interface and attach with mixin to render!(this one attached,goto RenderableAspectChatComponent)
public class AspectChatComponent extends TranslatableContents/*so that we can cheat mojang's serialization
...or maybe you attach interface on Literal?but harmful since that is record(final class not extendable)*/
        implements /*Component,*/StyleAttachedChatComponent {
    public static final Object[] EMPTY_ARR = new Object[0];
    public final AspectResourceLocation aspectResourceLocation;
    public AspectChatComponent(@NotNull AspectResourceLocation aspectResourceLocation) {
        super(ONE_CHARACTER_BLANK,null,EMPTY_ARR);
        this.aspectResourceLocation = aspectResourceLocation;
    }
    public static final ResourceLocation TYPE = new ResourceLocation(OpenTC4.MOD_ID,"aspect");
    @Override
    public <T> @NotNull Optional<T> visit(FormattedText.ContentConsumer<T> contentConsumer) {
        return contentConsumer.accept("[AspRL]"+aspectResourceLocation+" ");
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
        return AspectChatComponentParser.wrapAspectResourceLocation(aspectResourceLocation);
    }
}
