package com.linearity.opentc4.mixin.client;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.properties.ChestType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static net.minecraft.client.renderer.Sheets.CHEST_SHEET;
import static thaumcraft.common.tiles.ThaumcraftBlockEntities.BlockEntityTypeInstances.HUNGRY_CHEST;

@Mixin(Sheets.class)
public class SheetsMixin {
    //TODO:[maybe wont finished]api
    @Unique
    private static final Material HUNGRY_CHEST_MATERIAL = new Material(
            CHEST_SHEET, new ResourceLocation(OpenTC4.MOD_ID, "entity/chest/hungry_chest")
    );

    @Inject(
            method = "chooseMaterial(" +
                    "Lnet/minecraft/world/level/block/entity/BlockEntity;" +
                    "Lnet/minecraft/world/level/block/state/properties/ChestType;" +
                    "Z)" +
                    "Lnet/minecraft/client/resources/model/Material;",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void opentc4$chooseMaterial(
            BlockEntity be,
            ChestType type,
            boolean xmas,
            CallbackInfoReturnable<Material> cir
    ) {
        if (be.getType() == HUNGRY_CHEST()) {
            cir.setReturnValue(HUNGRY_CHEST_MATERIAL);
        }
    }
}

