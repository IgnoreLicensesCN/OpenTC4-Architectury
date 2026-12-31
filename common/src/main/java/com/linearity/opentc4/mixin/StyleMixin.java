package com.linearity.opentc4.mixin;

import com.google.gson.*;
import com.linearity.opentc4.mixinattachments.IAttachedChatComponentStyle;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.lang.reflect.Type;
import java.util.Objects;
import java.util.Optional;

import static com.linearity.opentc4.chatcomponent.componentcontent.StyleAttachedChatComponent.*;

@Mixin(Style.class)
public abstract class StyleMixin implements IAttachedChatComponentStyle {
    @Override
    public Style opentc4$withoutChatComponent() {
        var result = ((IAttachedChatComponentStyle)(this.withUnderlined(this.underlined != Boolean.TRUE ? Boolean.FALSE : Boolean.TRUE)));
        result.opentc4$setChatComponentID(null);
        result.opentc4$setParserData(null);
        return (Style) result;
    }

    @Unique
    private @Nullable ResourceLocation opentc4$attachedWithChatComponent = null;

    @Unique
    private @Nullable String opentc4$parserData = null;

    @Override
    public @Nullable String opentc4$getParserData() {
        return opentc4$parserData;
    }

    @Override
    public ResourceLocation opentc4$getAttachedChatComponentID() {
        return opentc4$attachedWithChatComponent;
    }


    @Override
    public void opentc4$setChatComponentID(ResourceLocation id) {
        this.opentc4$attachedWithChatComponent = id;
    }

    @Override
    public void opentc4$setParserData(String parserData) {
        this.opentc4$parserData = parserData;
    }

    @Shadow
    @Final
    @Mutable
    public static Codec<Style> FORMATTING_CODEC;

    @Shadow
    public abstract Style withColor(int i);

    @Shadow
    @Nullable
    public abstract TextColor getColor();

    @Shadow
    @Final
    @Nullable Boolean underlined;

    @Shadow
    public abstract Style withUnderlined(Boolean boolean_);

    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void wrapFormattingCodec(CallbackInfo ci) {
        FORMATTING_CODEC = RecordCodecBuilder.create(instance -> instance.group(
                ((MapCodec.MapCodecCodec/*wtf*/<Style>) FORMATTING_CODEC).codec().forGetter(style -> style),
                ResourceLocation.CODEC.optionalFieldOf(CUSTOM_CHAT_COMPONENT_ID_KEY)
                        .forGetter(style -> Optional.ofNullable(((IAttachedChatComponentStyle) style).opentc4$getAttachedChatComponentID())),
                Codec.STRING.optionalFieldOf(CUSTOM_CHAT_COMPONENT_PARSER_DATA_KEY)
                        .forGetter(style -> Optional.ofNullable(((IAttachedChatComponentStyle) style).opentc4$getParserData()))
        ).apply(
                instance, (style, idOptional, parserData) -> {
                    if (style == Style.EMPTY){
                        style = Style.EMPTY.withColor((TextColor) null);
                    }
                    var id = idOptional.orElse(null);
                    var data = parserData.orElse(null);
                    ((IAttachedChatComponentStyle) style).opentc4$setChatComponentID(id);
                    ((IAttachedChatComponentStyle) style).opentc4$setParserData(data);
                    return style;
                }
        ));
    }

    @Unique
    private void opentc4$keepFieldDuringClone(Style newStyle){
        if (newStyle == Style.EMPTY || newStyle == (Object) this || newStyle == null || (Object)(this) == Style.EMPTY){
            return;
        }
        ((IAttachedChatComponentStyle)newStyle).opentc4$setChatComponentID(opentc4$attachedWithChatComponent);
        ((IAttachedChatComponentStyle)newStyle).opentc4$setParserData(opentc4$parserData);
    }
    @Mixin(Style.Serializer.class)
    public static class SerializerMixin{
        @WrapMethod(
                method = "deserialize(Lcom/google/gson/JsonElement;Ljava/lang/reflect/Type;Lcom/google/gson/JsonDeserializationContext;)Lnet/minecraft/network/chat/Style;"
        )
        private Style opentc4$injectIDWhenDeserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext, Operation<Style> original){
            var result = original.call(jsonElement, type,jsonDeserializationContext);
            if (result == null){
                return null;
            }
            if (jsonElement.isJsonObject()) {
                JsonObject jsonObject = jsonElement.getAsJsonObject();
                if (jsonObject == null) {
                    return null;
                } else {
                    ResourceLocation id = opentc4$getCustomComponentID(jsonObject);
                    String parserData = opentc4$getCustomComponentParserData(jsonObject);
                    ((IAttachedChatComponentStyle) result).opentc4$setChatComponentID(id);
                    ((IAttachedChatComponentStyle) result).opentc4$setParserData(parserData);
                    return result;
                }
            }
            return null;
        }
        @WrapMethod(
                method = "serialize(Lnet/minecraft/network/chat/Style;Ljava/lang/reflect/Type;Lcom/google/gson/JsonSerializationContext;)Lcom/google/gson/JsonElement;"
        )
        private JsonElement opentc4$injectIDWhenSerialize(Style style, Type type, JsonSerializationContext jsonSerializationContext, Operation<JsonElement> original){
            var result = original.call(style, type,jsonSerializationContext);
            if (result == null){
                return null;
            }
            var id = ((IAttachedChatComponentStyle)style).opentc4$getAttachedChatComponentID();
            var parserData = ((IAttachedChatComponentStyle)style).opentc4$getParserData();
            if (id != null) {
                ((JsonObject)result).addProperty(CUSTOM_CHAT_COMPONENT_ID_KEY, id.toString());
                ((JsonObject)result).addProperty(CUSTOM_CHAT_COMPONENT_PARSER_DATA_KEY, parserData);
            }
            return result;
        }
    }


    @ModifyReturnValue(
            method = "withColor*",
            at = @At("RETURN")
    )
    private Style opentc4$withColor$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "withBold*",
            at = @At("RETURN")
    )
    private Style opentc4$withBold$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "withItalic*",
            at = @At("RETURN")
    )
    private Style opentc4$withItalic$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "withUnderlined*",
            at = @At("RETURN")
    )
    private Style opentc4$withUnderlined$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "withStrikethrough*",
            at = @At("RETURN")
    )
    private Style opentc4$withStrikethrough$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "withObfuscated*",
            at = @At("RETURN")
    )
    private Style opentc4$withObfuscated$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "withClickEvent*",
            at = @At("RETURN")
    )
    private Style opentc4$withClickEvent$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "withHoverEvent*",
            at = @At("RETURN")
    )
    private Style opentc4$withHoverEvent$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "withInsertion*",
            at = @At("RETURN")
    )
    private Style opentc4$withInsertion$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "withFont*",
            at = @At("RETURN")
    )
    private Style opentc4$withFont$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "applyFormat*",
            at = @At("RETURN")
    )
    private Style opentc4$applyFormat$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "applyLegacyFormat*",
            at = @At("RETURN")
    )
    private Style opentc4$applyLegacyFormat$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "applyFormats*",
            at = @At("RETURN")
    )
    private Style opentc4$applyFormats$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }
    @ModifyReturnValue(
            method = "applyTo*",
            at = @At("RETURN")
    )
    private Style opentc4$applyTo$keepCustomField(Style original){
        opentc4$keepFieldDuringClone(original);
        return original;
    }

    @WrapMethod(
            method = "equals"
    )
    private boolean opentc4$equals(Object object, Operation<Boolean> original){
        if (object instanceof IAttachedChatComponentStyle style){
            if (!(
                    Objects.equals(style.opentc4$getParserData(),opentc4$getParserData())
                    && Objects.equals(style.opentc4$getAttachedChatComponentID(),opentc4$getAttachedChatComponentID())
                    )){
                return false;
            }
        }
        return original.call(object);
    }
}
