package com.linearity.opentc4.utils.vanilla1710;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.world.level.biome.BiomeGenerationSettings;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.SimpleStateProvider;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;
import java.util.Locale;
import java.util.Objects;

public class BiomeTypeUtils {
    public static boolean hasTreeType(Iterable<Holder<PlacedFeature>> featureHolders,String treeName) {
        for (var placedFeatureHolder : featureHolders) {
            PlacedFeature placedFeature = placedFeatureHolder.value();
            for (ConfiguredFeature<?, ?> configuredFeature : placedFeature.getFeatures().toList()) {
                if (configuredFeature.config() instanceof TreeConfiguration treeConfig) {
                    if (treeConfig.trunkProvider instanceof SimpleStateProvider simpleStateProvider
                            && treeConfig.trunkProvider.getClass() == SimpleStateProvider.class) {
                        if(simpleStateProvider.getState(null,null).getBlock().arch$registryName().getPath().contains(treeName)
                        ) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }
    public static boolean hasTreeType(List<Iterable<Holder<PlacedFeature>>> generationSettingsFeatures,String treeName) {
        treeName = treeName.toLowerCase(Locale.ROOT);
        for (var featurePart : generationSettingsFeatures) {
            if (hasTreeType(featurePart,treeName)) {
                return true;
            }
        }
        return false;
    }
    public static boolean hasTreeTypeForHolderSets(List<HolderSet<PlacedFeature>> generationSettingsFeatures,String treeName) {
        treeName = treeName.toLowerCase(Locale.ROOT);
        for (var featurePart : generationSettingsFeatures) {
            if (hasTreeType(featurePart,treeName)) {
                return true;
            }
        }
        return false;
    }
}
