package com.linearity.opentc4.fabric.client;

import com.linearity.opentc4.OpenTC4;
import io.github.fabricators_of_create.porting_lib.models.geometry.RegisterGeometryLoadersCallback;
import io.github.fabricators_of_create.porting_lib.models.obj.ObjLoader;
import io.github.fabricators_of_create.porting_lib.models.obj.ObjModel;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.resources.ResourceLocation;

public final class OpenTC4FabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        OpenTC4.onInitializeClient();
        RegisterGeometryLoadersCallback.EVENT.register(loaders -> loaders.put(new ResourceLocation("forge", "obj"), ObjLoader.INSTANCE));

    }
}
