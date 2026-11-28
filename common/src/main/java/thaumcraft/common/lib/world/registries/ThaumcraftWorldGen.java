package thaumcraft.common.lib.world.registries;

import dev.architectury.registry.level.biome.BiomeModifications;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicateType;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.RandomPatchConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.SimpleBlockConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.TreeConfiguration;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.foliageplacers.BlobFoliagePlacer;
import net.minecraft.world.level.levelgen.feature.stateproviders.BlockStateProvider;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.common.Thaumcraft;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.lib.world.feature.GreatwoodTreeFeature;
import thaumcraft.common.lib.world.feature.SilverwoodTreeFeature;

import java.util.*;

import static com.linearity.opentc4.utils.vanilla1710.BiomeWithTypes.getBiomeTypes;
import static net.minecraft.tags.BiomeTags.IS_OVERWORLD;
import static thaumcraft.common.lib.world.biomes.BiomeHandler.biomeInfo;

public class ThaumcraftWorldGen {
    public static class Features {
        public static Feature<TreeConfiguration> SILVERWOOD_PLAYER_PLANTED_FEATURE() {
            return FeaturesRegistry.SUPPLIER_SILVERWOOD_PLAYER_PLANTED_FEATURE.get();
        }

        public static ResourceKey<Feature<TreeConfiguration>> SILVERWOOD_PLAYER_PLANTED_FEATURE_KEY() {
            return FeaturesRegistry.SUPPLIER_SILVERWOOD_PLAYER_PLANTED_FEATURE.getKey();
        }

        public static Feature<TreeConfiguration> SILVERWOOD_GENERATED_FEATURE() {
            return FeaturesRegistry.SUPPLIER_SILVERWOOD_GENERATED_FEATURE.get();
        }

        public static ResourceKey<Feature<TreeConfiguration>> SILVERWOOD_GENERATED_FEATURE_KEY() {
            return FeaturesRegistry.SUPPLIER_SILVERWOOD_GENERATED_FEATURE.getKey();
        }

        public static Feature<TreeConfiguration> GREATWOOD_PLAYER_PLANTED_FEATURE() {
            return FeaturesRegistry.SUPPLIER_GREATWOOD_PLAYER_PLANTED_FEATURE.get();
        }

        public static ResourceKey<Feature<TreeConfiguration>> GREATWOOD_PLAYER_PLANTED_FEATURE_KEY() {
            return FeaturesRegistry.SUPPLIER_GREATWOOD_PLAYER_PLANTED_FEATURE.getKey();
        }

        public static Feature<TreeConfiguration> GREATWOOD_GENERATED_FEATURE() {
            return FeaturesRegistry.SUPPLIER_GREATWOOD_GENERATED_FEATURE.get();
        }

        public static ResourceKey<Feature<TreeConfiguration>> GREATWOOD_GENERATED_FEATURE_KEY() {
            return FeaturesRegistry.SUPPLIER_GREATWOOD_GENERATED_FEATURE.getKey();
        }
    }

    public static class FeaturesRegistry {

        public static final DeferredRegister<Feature<?>> WORLD_GEN_FEATURES = DeferredRegister.create(
                Thaumcraft.MOD_ID, Registries.FEATURE
        );
        public static final RegistrySupplier<Feature<TreeConfiguration>> SUPPLIER_SILVERWOOD_PLAYER_PLANTED_FEATURE
                = WORLD_GEN_FEATURES.register(
                "silverwood_planted_feature", () -> new SilverwoodTreeFeature(true, 7, 5));

        public static final RegistrySupplier<Feature<TreeConfiguration>> SUPPLIER_SILVERWOOD_GENERATED_FEATURE
                = WORLD_GEN_FEATURES.register(
                "silverwood_generated_feature", () -> new SilverwoodTreeFeature(false, 8, 5));

        public static final RegistrySupplier<Feature<TreeConfiguration>> SUPPLIER_GREATWOOD_PLAYER_PLANTED_FEATURE
                = WORLD_GEN_FEATURES.register("greatwood_planted_feature", () -> new GreatwoodTreeFeature(true));

        public static final RegistrySupplier<Feature<TreeConfiguration>> SUPPLIER_GREATWOOD_GENERATED_FEATURE
                = WORLD_GEN_FEATURES.register("greatwood_generated_feature", () -> new GreatwoodTreeFeature(false));

    }

    public static class Configureds {
        private static final ResourceKey<ConfiguredFeature<TreeConfiguration, ?>> GREATWOOD_PLANTED_CONFIGURED_KEY =
                ConfiguredRegistry.SUPPLIER_GREATWOOD_PLAYER_PLANT_CONFIGURED.getKey();
        private static final ConfiguredFeature<TreeConfiguration, ?> GREATWOOD_GENERATED_CONFIGURED =
                ConfiguredRegistry.SUPPLIER_GREATWOOD_GENERATED_CONFIGURED.get();
        private static final ResourceKey<ConfiguredFeature<TreeConfiguration, ?>> GREATWOOD_GENERATED_CONFIGURED_KEY =
                ConfiguredRegistry.SUPPLIER_GREATWOOD_GENERATED_CONFIGURED.getKey();
        private static final ConfiguredFeature<RandomPatchConfiguration,?> CINDER_PEARL_PATCH_CONFIGURED =
                ConfiguredRegistry.SUPPLIER_CINDER_PEARL_GENERATED_CONFIGURED.get();
        public static final ResourceKey<ConfiguredFeature<RandomPatchConfiguration,?>> CINDER_PEARL_PATCH_CONFIGURED_KEY =
                ConfiguredRegistry.SUPPLIER_CINDER_PEARL_GENERATED_CONFIGURED.getKey();

        public static ConfiguredFeature<TreeConfiguration, ?> SILVERWOOD_PLANTED_CONFIGURED() {
            return ConfiguredRegistry.SUPPLIER_SILVERWOOD_PLAYER_PLANT_CONFIGURED.get();
        }

        public static ResourceKey<ConfiguredFeature<TreeConfiguration, ?>> SILVERWOOD_PLANTED_CONFIGURED_KEY() {
            return ConfiguredRegistry.SUPPLIER_SILVERWOOD_PLAYER_PLANT_CONFIGURED.getKey();
        }

        public static ConfiguredFeature<TreeConfiguration, ?> SILVERWOOD_GENERATED_CONFIGURED() {
            return ConfiguredRegistry.SUPPLIER_SILVERWOOD_GENERATED_CONFIGURED.get();
        }

        public static ResourceKey<ConfiguredFeature<TreeConfiguration, ?>> SILVERWOOD_GENERATED_CONFIGURED_KEY() {
            return ConfiguredRegistry.SUPPLIER_SILVERWOOD_GENERATED_CONFIGURED.getKey();
        }

        public static ConfiguredFeature<TreeConfiguration, ?> GREATWOOD_PLANTED_CONFIGURED() {
            return ConfiguredRegistry.SUPPLIER_GREATWOOD_PLAYER_PLANT_CONFIGURED.get();
        }

        public static ResourceKey<ConfiguredFeature<TreeConfiguration, ?>> GREATWOOD_PLANTED_CONFIGURED_KEY() {
            return GREATWOOD_PLANTED_CONFIGURED_KEY;
        }

        public static ConfiguredFeature<TreeConfiguration, ?> GREATWOOD_GENERATED_CONFIGURED() {
            return GREATWOOD_GENERATED_CONFIGURED;
        }

        public static ResourceKey<ConfiguredFeature<TreeConfiguration, ?>> GREATWOOD_GENERATED_CONFIGURED_KEY() {
            return GREATWOOD_GENERATED_CONFIGURED_KEY;
        }

        public static ConfiguredFeature<RandomPatchConfiguration, ?> CINDER_PEARL_PATCH_CONFIGURED() {
            return CINDER_PEARL_PATCH_CONFIGURED;
        }
    }

    public static class ConfiguredRegistry {
        public static final DeferredRegister<ConfiguredFeature<?, ?>> WORLD_GEN_CONFIGURED_FEATURES = DeferredRegister.create(
                Thaumcraft.MOD_ID, Registries.CONFIGURED_FEATURE
        );

        public static final RegistrySupplier<ConfiguredFeature<TreeConfiguration, ?>> SUPPLIER_SILVERWOOD_PLAYER_PLANT_CONFIGURED
                = WORLD_GEN_CONFIGURED_FEATURES.register(
                "silverwood_planted_configured", () -> new ConfiguredFeature<>(
                        Features.SILVERWOOD_PLAYER_PLANTED_FEATURE(),
                        new TreeConfiguration.TreeConfigurationBuilder(
                                BlockStateProvider.simple(ThaumcraftBlocks.ThaumcraftBlockInstances.SILVERWOOD_LOG()),
                                new StraightTrunkPlacer(7, 2, 0),
                                BlockStateProvider.simple(ThaumcraftBlocks.ThaumcraftBlockInstances.SILVERWOOD_LEAVES()),
                                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                                new TwoLayersFeatureSize(1, 0, 1)
                        ).build()
                )
        );
        public static final RegistrySupplier<ConfiguredFeature<TreeConfiguration, ?>> SUPPLIER_SILVERWOOD_GENERATED_CONFIGURED
                = WORLD_GEN_CONFIGURED_FEATURES.register(
                "silverwood_generated_configured", () -> new ConfiguredFeature<>(
                        Features.SILVERWOOD_GENERATED_FEATURE(),
                        new TreeConfiguration.TreeConfigurationBuilder(
                                BlockStateProvider.simple(ThaumcraftBlocks.ThaumcraftBlockInstances.SILVERWOOD_LOG()),
                                new StraightTrunkPlacer(7, 2, 0),
                                BlockStateProvider.simple(ThaumcraftBlocks.ThaumcraftBlockInstances.SILVERWOOD_LEAVES()),
                                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                                new TwoLayersFeatureSize(1, 0, 1)
                        ).build()
                )
        );
        public static final RegistrySupplier<ConfiguredFeature<TreeConfiguration, ?>> SUPPLIER_GREATWOOD_PLAYER_PLANT_CONFIGURED
                = WORLD_GEN_CONFIGURED_FEATURES.register(
                "greatwood_planted_configured", () -> new ConfiguredFeature<>(
                        Features.GREATWOOD_PLAYER_PLANTED_FEATURE(),
                        new TreeConfiguration.TreeConfigurationBuilder(
                                BlockStateProvider.simple(ThaumcraftBlocks.ThaumcraftBlockInstances.GREATWOOD_LOG()),
                                new StraightTrunkPlacer(7, 2, 0),
                                BlockStateProvider.simple(ThaumcraftBlocks.ThaumcraftBlockInstances.GREATWOOD_LEAVES()),
                                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                                new TwoLayersFeatureSize(1, 0, 1)
                        ).build()
                )
        );
        public static final RegistrySupplier<ConfiguredFeature<TreeConfiguration, ?>> SUPPLIER_GREATWOOD_GENERATED_CONFIGURED
                = WORLD_GEN_CONFIGURED_FEATURES.register(
                "greatwood_generated_configured", () -> new ConfiguredFeature<>(
                        Features.GREATWOOD_GENERATED_FEATURE(),
                        new TreeConfiguration.TreeConfigurationBuilder(
                                BlockStateProvider.simple(ThaumcraftBlocks.ThaumcraftBlockInstances.GREATWOOD_LOG()),
                                new StraightTrunkPlacer(7, 2, 0),
                                BlockStateProvider.simple(ThaumcraftBlocks.ThaumcraftBlockInstances.GREATWOOD_LEAVES()),
                                new BlobFoliagePlacer(ConstantInt.of(2), ConstantInt.of(0), 3),
                                new TwoLayersFeatureSize(1, 0, 1)
                        ).build()
                )
        );
        public static final RegistrySupplier<ConfiguredFeature<RandomPatchConfiguration, ?>> SUPPLIER_CINDER_PEARL_GENERATED_CONFIGURED =
                WORLD_GEN_CONFIGURED_FEATURES.register(
                        "cinder_pearl_patch", () ->
                                new ConfiguredFeature<>(
                                        Feature.RANDOM_PATCH,
                                        new RandomPatchConfiguration(
                                                32, // tries（尝试次数，dead bush 是 32）
                                                7,
                                                3,
                                                PlacementUtils.filtered(
                                                        Feature.SIMPLE_BLOCK,
                                                        new SimpleBlockConfiguration(
                                                                BlockStateProvider.simple(
                                                                        ThaumcraftBlocks.ThaumcraftBlockInstances.CINDER_PEARL()
                                                                )
                                                        ),
                                                        new BlockPredicate() {
                                                            @Override
                                                            public @NotNull BlockPredicateType<?> type() {
                                                                return BlockPredicateType.MATCHING_BLOCKS;
                                                            }

                                                            @Override
                                                            public boolean test(WorldGenLevel level, BlockPos pos) {
                                                                var blockState = level.getBlockState(pos);
                                                                var blockStateDown = level.getBlockState(pos.below());
                                                                return blockState.isAir()
                                                                        && (
                                                                        blockStateDown.is(Blocks.SAND)
                                                                                || blockStateDown.is(Blocks.RED_SAND)
                                                                                || blockStateDown.is(Blocks.TERRACOTTA)
                                                                )
                                                                        ;
                                                            }
                                                        }
                                                )
                                        )
                                )
                );

    }

    public static class PlacedFeatureRegistry {
        public static final DeferredRegister<PlacedFeature> PLACED_FEATURES =
                DeferredRegister.create(Thaumcraft.MOD_ID,Registries.PLACED_FEATURE);
        public static final ResourceKey<PlacedFeature> CINDER_PEARL_PLACED_KEY =
                ResourceKey.create(
                        Registries.PLACED_FEATURE,
                        new ResourceLocation(Thaumcraft.MOD_ID, "cinder_pearl_placed")
                );

    }

    public static class BiomeModifiers {
        public static void init(){
            BiomeModifications.addProperties(
                    context -> {
                        var key = context.getKey();
                        return key.isPresent() && (
                                key.get().equals(Biomes.DESERT.location()) ||
                                        key.get().equals(Biomes.BADLANDS.location())
                        );
                    },
                    (context, properties) -> properties.getGenerationProperties()
                            .addFeature(
                                    GenerationStep.Decoration.VEGETAL_DECORATION,
                                    PlacedFeatureRegistry.CINDER_PEARL_PLACED_KEY
                            )
            );

            Map<Aspect,String> m = Map.of(
                    Aspects.AIR,"air",
                    Aspects.FIRE,"fire",
                    Aspects.ORDER,"order",
                    Aspects.ENTROPY,"entropy",
                    Aspects.EARTH,"earth",
                    Aspects.WATER,"water"
            );
            //TODO:Add biome gen

            BiomeModifications.addProperties(
                    context -> {
                        var key = context.getKey();
                        return key.isPresent() && (
                                context.hasTag(IS_OVERWORLD)
                        );
                    },
                    (context, properties) -> {
                        var resLoc = context.getKey().orElse(new ResourceLocation("idk","what"));
                        Set<Aspect> met = new HashSet<>();
                        for (var t:getBiomeTypes(ResourceKey.create(Registries.BIOME,resLoc))){
                            var info = biomeInfo.get(t);
                            if (t != null) {
                                var aspect = info.getAspect();
                                if (aspect != null && met.add(aspect)){
                                    var s = m.get(aspect);
                                    if (s != null) {
                                        properties.getGenerationProperties()
                                                .addFeature(
                                                        GenerationStep.Decoration.UNDERGROUND_ORES,
                                                        ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID, "infused_stone_" + s + "_small")))
                                                )
                                                .addFeature(
                                                        GenerationStep.Decoration.UNDERGROUND_ORES,
                                                        ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID, "infused_stone_" + s + "_middle")))
                                                )
                                                .addFeature(
                                                        GenerationStep.Decoration.UNDERGROUND_ORES,
                                                        ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID, "infused_stone_" + s + "_upper")))
                                                );
                                    }
                                }
                            }
                        }
                    }
            );

            BiomeModifications.addProperties(
                    context -> {
                        var key = context.getKey();
                        return key.isPresent() && (
                                context.hasTag(IS_OVERWORLD)
                        );
                    },
                    (context, properties) ->
                            properties.getGenerationProperties()
                                    .addFeature(
                                            GenerationStep.Decoration.UNDERGROUND_ORES,
                                            ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID,"ore_amber")))
                                    )
                                    .addFeature(
                                            GenerationStep.Decoration.UNDERGROUND_ORES,
                                            ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID,"ore_amber_lower")))
                                    )
                                    .addFeature(
                                            GenerationStep.Decoration.UNDERGROUND_ORES,
                                            ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID,"ore_cinnabar")))
                                    )
                                    .addFeature(
                                            GenerationStep.Decoration.UNDERGROUND_ORES,
                                            ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID,"ore_cinnabar_lower")))
                                    )
            );
        }
    }
    public static void init() {
        BiomeModifiers.init();

        FeaturesRegistry.WORLD_GEN_FEATURES.register();
        ConfiguredRegistry.WORLD_GEN_CONFIGURED_FEATURES.register();
        PlacedFeatureRegistry.PLACED_FEATURES.register();
    }
}
