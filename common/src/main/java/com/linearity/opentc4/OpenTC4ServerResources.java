package com.linearity.opentc4;

import net.minecraft.server.packs.resources.PreparableReloadListener;
import thaumcraft.api.crafting.InfusionRecipeReloadListener;

import java.util.List;

//keep as example
public class OpenTC4ServerResources {
    public final InfusionRecipeReloadListener infusionRecipeReloadListener = new InfusionRecipeReloadListener();
    public List<PreparableReloadListener> listeners() {
        return List.of(infusionRecipeReloadListener);
    }
}
