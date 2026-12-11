package com.linearity.opentc4.utils.vanilla1710;

import com.google.common.collect.HashMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Multimap;
import dev.architectury.registry.level.biome.BiomeModifications;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.level.biome.Biome;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.List;

import static com.linearity.opentc4.OpenTC4.platformUtils;
import static com.linearity.opentc4.utils.vanilla1710.BiomeType.convertIntoContext;

public class BiomeWithTypes {

    public static final Multimap<ResourceKey<Biome>, BiomeType> types = HashMultimap.create();

    public static void init() {

    }
    public static RegistryAccess getRegistryAccess() {
        MinecraftServer server = platformUtils.getServer();
        if (server != null) {
            return server.registryAccess();
        }
        var mc = Minecraft.getInstance();
        var connection = mc.getConnection();
        if (connection != null) {
            return connection.registryAccess();
        }
        return null;
    }

    public static void onDatapackReload(){
        cacheAllBiomes();
    }

    private static void cacheAllBiomes() {
        var r = getRegistryAccess();
        if (r == null) {return;}
        var registry = r.registryOrThrow(Registries.BIOME);
        registry.asHolderIdMap().forEach(
            h -> {
                for(BiomeType type:BiomeType.values()){
                    if (type.matches(convertIntoContext(h)) && h.unwrapKey().isPresent()) {
                        types.put(h.unwrapKey().get(), type);
                    }
                }
            }
        );
    }

    public static Collection<BiomeType> getBiomeTypes(Holder<Biome> biome) {
        return getBiomeTypes(convertIntoContext(biome));
    }
    public static Collection<BiomeType> getBiomeTypes(BiomeModifications.BiomeContext ctx){
        List<BiomeType> types = Lists.newArrayList();
        for (BiomeType type : BiomeType.values()) {
            if (type.matches(ctx)) {
                types.add(type);
            }
        }
        return types;

    }

//    public static Collection<BiomeType> getBiomeTypes(ResourceKey<Biome> key) {
//        Collection<BiomeType> result = types.get(key);
//        if (result.isEmpty()) {
//            var biome = getBiome(key);
//            for (BiomeType type : BiomeType.values()) {
//                if (type.matches(biome)) {
//                    types.put(key, type);
//                }
//            }
//        }
//        return types.get(key);
//    }
//    public static Holder<Biome> getBiome(ResourceKey<Biome> key) {
//        var registry = getRegistryAccess().registryOrThrow(Registries.BIOME);
//        return registry.getHolder(key);
//    }

    @Nullable
    public static ResourceKey<Biome> getBiomeResKey(Holder<Biome> key) {
        return key.unwrapKey().orElse(null);
    }
}
