package com.linearity.opentc4.mixin.client;

import com.linearity.opentc4.chatcomponent.ComponentParsing;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(Component.class)
public interface ComponentMixin {
    @WrapMethod(
            method = "literal"
    )
    private static MutableComponent opentc4$literal(String string, Operation<MutableComponent> original){
        return ComponentParsing.literal(string,original);
    }
}
