package com.linearity.opentc4.fabric;

import terrablender.api.TerraBlenderApi;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomes;

public class OpenTC4TerraBlenderFabric implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {
        ThaumcraftBiomes.init();
    }
}
