package com.linearity.opentc4.mixin.client.component;

import com.linearity.opentc4.chatcomponent.componentcontent.AspectChatComponent;
import com.linearity.opentc4.chatcomponent.renderer.RenderableAspectChatComponent;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AspectChatComponent.class)
public class AspectChatComponentMixin implements RenderableAspectChatComponent {
}
