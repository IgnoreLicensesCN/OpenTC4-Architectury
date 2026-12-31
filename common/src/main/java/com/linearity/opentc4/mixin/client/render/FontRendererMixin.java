package com.linearity.opentc4.mixin.client.render;

import com.linearity.opentc4.chatcomponent.ComponentParsing;
import com.linearity.opentc4.chatcomponent.renderer.RenderableStyleAttachedChatComponent;
import com.linearity.opentc4.mixinattachments.IAttachedChatComponentStyle;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Style;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//powered by gemini i may have to fix this part(supports itemStack rendering?)
@Mixin(Font.class)
public abstract class FontRendererMixin {


    @Environment(EnvType.CLIENT)
    @Mixin(targets = "net.minecraft.client.gui.Font$StringRenderOutput")
    public abstract static class StringRenderOutputMixin {

        @Shadow @Final MultiBufferSource bufferSource;
        @Shadow @Final private Matrix4f pose;
        @Shadow @Final private int packedLightCoords;
        @Shadow float x;
        @Shadow float y;

        @Inject(method = "accept", at = @At("HEAD"), cancellable = true)
        private void opentc4$onAccept(int position, Style style, int codePoint, CallbackInfoReturnable<Boolean> cir) {
            var castedStyle = (IAttachedChatComponentStyle)style;
            var id = castedStyle.opentc4$getAttachedChatComponentID();
            var info = castedStyle.opentc4$getParserData();
            var parsed = ComponentParsing.parseChatComponent(id,info);
            if (parsed instanceof RenderableStyleAttachedChatComponent renderable){
                this.x += renderable.render(bufferSource,pose,packedLightCoords,x,y, style);
                cir.setReturnValue(true);
            }
        }
    }
}
