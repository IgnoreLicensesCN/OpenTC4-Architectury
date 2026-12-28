package com.linearity.opentc4.mixininjections.client.item;

import net.minecraft.client.Minecraft;
import thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreen;

//import static thaumcraft.client.gui.thaumonomicon.ThaumonomiconScreenManager.onDebugResourcePackShouldReload;

public class ThaumonomiconItemInjection {
    public static void openThaumonomiconScreen() {
//        if (Minecraft.getInstance().options.keyShift.isDown()) {
//            onDebugResourcePackShouldReload();
//        }
        Minecraft.getInstance().setScreen(
                new ThaumonomiconScreen()
        );
    }
}
