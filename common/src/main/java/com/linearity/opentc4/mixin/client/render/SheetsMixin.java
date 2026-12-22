package com.linearity.opentc4.mixin.client.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.Material;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.ChestType;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.client.renderers.material.BlockEntityMaterialInject;

@Mixin(Sheets.class)
public class SheetsMixin {
    @WrapMethod(
            method = "chooseMaterial(Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/level/block/state/properties/ChestType;Z)Lnet/minecraft/client/resources/model/Material;"
    )
    private static Material opentc4$chooseMaterialForBE$injectMaterial(BlockEntity blockEntity, ChestType chestType, boolean bl, Operation<Material> original){
        var got = BlockEntityMaterialInject.BLOCK_ENTITIES_TO_MATERIALS.get(blockEntity.getType());
        if (got != null){
            return got;
        }
        return original.call(blockEntity, chestType, bl);
    }
}

