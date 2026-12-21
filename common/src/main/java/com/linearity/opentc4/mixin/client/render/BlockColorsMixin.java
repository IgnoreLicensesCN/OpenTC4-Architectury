package com.linearity.opentc4.mixin.client.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.color.block.BlockColors;
import org.spongepowered.asm.mixin.Mixin;

import static thaumcraft.common.blocks.ThaumcraftBlockAndItemColors.handleBlockColors;

@Mixin(BlockColors.class)
public class BlockColorsMixin {
    @WrapMethod(
            method = "createDefault"
    )
    private static BlockColors createDefault(Operation<BlockColors> original) {
        var result = original.call();
        handleBlockColors(result);
        return result;
    }

}
