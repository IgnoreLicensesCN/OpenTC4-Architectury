package com.linearity.opentc4.fabric;

import com.linearity.opentc4.OpenTC4;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import net.fabricmc.loader.api.entrypoint.EntrypointContainer;
import terrablender.api.TerraBlenderApi;
import thaumcraft.common.lib.world.biomes.ThaumcraftBiomes;

public final class OpenTC4Fabric implements ModInitializer {
    @Override
    public void onInitialize() {
        PlatformUniqueUtilsFabric platformUniqueUtilsFabric = new PlatformUniqueUtilsFabric();
        OpenTC4.init(platformUniqueUtilsFabric);
        OpenTC4.onInitialize();
        OpenTC4.onCommonSetup();
        ServerLifecycleEvents.SERVER_STARTING.register(server -> {
            platformUniqueUtilsFabric.server = server;
        });
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resourceManager, success) -> {
            OpenTC4.onDatapackReload();
        });
        // This code runs as soon as Minecraft is in a mod-load-ready state.
        // However, some things (like resources) may still be uninitialized.
        // Proceed with mild caution.

        // Run our common setup.
    }
}
