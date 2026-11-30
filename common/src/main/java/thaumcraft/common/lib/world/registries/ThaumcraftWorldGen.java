package thaumcraft.common.lib.world.registries;

import dev.architectury.registry.level.biome.BiomeModifications;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.common.Thaumcraft;
import thaumcraft.common.lib.world.feature.*;

import java.util.*;

import static com.linearity.opentc4.utils.vanilla1710.BiomeWithTypes.getBiomeTypes;
import static net.minecraft.tags.BiomeTags.IS_NETHER;
import static net.minecraft.tags.BiomeTags.IS_OVERWORLD;
import static thaumcraft.common.lib.world.biomes.BiomeHandler.biomeInfo;

public class ThaumcraftWorldGen {

    public static class FeaturesRegistry {

        public static final DeferredRegister<Feature<?>> WORLD_GEN_FEATURES = DeferredRegister.create(
                Thaumcraft.MOD_ID, Registries.FEATURE
        );
        public static final RegistrySupplier<SilverwoodTreeFeature> SUPPLIER_SILVERWOOD_TREE_FEATURE
                = WORLD_GEN_FEATURES.register("silverwood_tree_feature", SilverwoodTreeFeature::new);
        public static final RegistrySupplier<GreatwoodTreeFeature> SUPPLIER_GREATWOOD_FEATURE
                = WORLD_GEN_FEATURES.register("greatwood_tree_feature", GreatwoodTreeFeature::new);
        public static final RegistrySupplier<BigMagicTreeFeature> SUPPLIER_BIG_OAK_FEATURE
                = WORLD_GEN_FEATURES.register("big_magic_tree_feature", BigMagicTreeFeature::new);
        public static final RegistrySupplier<TotemFeature> SUPPLIER_TOTEM_FEATURE
                = WORLD_GEN_FEATURES.register("totem_feature", TotemFeature::new);
        public static final RegistrySupplier<WildNodeFeature> SUPPLIER_WILD_NODE_FEATURE
                = WORLD_GEN_FEATURES.register("wild_node_feature", WildNodeFeature::new);

    }
    public static final ResourceKey<PlacedFeature> PATCH_SHIMMER_LEAF_KEY = ResourceKey.create(Registries.PLACED_FEATURE,
            new ResourceLocation(Thaumcraft.MOD_ID,"patch_shimmer_leaf")
    );
    public static final ResourceKey<PlacedFeature> PATCH_OBSIDIAN_TOTEM = ResourceKey.create(Registries.PLACED_FEATURE,
            new ResourceLocation(Thaumcraft.MOD_ID,"patch_obsidian_totem")
    );
    public static final ResourceKey<PlacedFeature> PATCH_WILD_NODE = ResourceKey.create(Registries.PLACED_FEATURE,
            new ResourceLocation(Thaumcraft.MOD_ID,"patch_wild_node")
    );
    public static final ResourceKey<PlacedFeature> PATCH_CINDER_PEARL = ResourceKey.create(Registries.PLACED_FEATURE,
            new ResourceLocation(Thaumcraft.MOD_ID, "patch_cinder_pearl")
    );
    public static class BiomeModifiers {
        public static void init() {
            addCinderPearl();
            addInfusedStoneModification();
            addOresModification();
            addTotem();
            addWildNode();
        }

        private static final List<ResourceKey<PlacedFeature>> OVERWORLD_ORE_PLACED_FEATURES = new ArrayList<>();

        static {
            OVERWORLD_ORE_PLACED_FEATURES.add(ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID, "ore_amber"))));
            OVERWORLD_ORE_PLACED_FEATURES.add(ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID, "ore_amber_lower"))));
            OVERWORLD_ORE_PLACED_FEATURES.add(ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID, "ore_cinnabar"))));
            OVERWORLD_ORE_PLACED_FEATURES.add(ResourceKey.create(Registries.PLACED_FEATURE, Objects.requireNonNull(ResourceLocation.tryBuild(Thaumcraft.MOD_ID, "ore_cinnabar_lower"))));
        }


        private static void addCinderPearl() {
            BiomeModifications.addProperties(
                    context -> {
                        var key = context.getKey();
                        return key.isPresent() && (
                                key.get().equals(Biomes.DESERT.location()) ||
                                        key.get().equals(Biomes.BADLANDS.location())
                        );
                    },
                    (context, properties) ->
                            properties.getGenerationProperties()
                                    .addFeature(
                                            GenerationStep.Decoration.VEGETAL_DECORATION,
                                            PATCH_CINDER_PEARL
                                    )
            );
        }
        private static void addTotem() {
            BiomeModifications.addProperties(
                    context -> {
                        var key = context.getKey();
                        return key.isPresent() && (
                                context.hasTag(IS_OVERWORLD) || context.hasTag(IS_NETHER)
                        );
                    },
                    (context, properties) -> {
                        var genProp = properties.getGenerationProperties();

                        genProp.addFeature(
                                GenerationStep.Decoration.VEGETAL_DECORATION,
                                PATCH_OBSIDIAN_TOTEM
                        );
                    }
            );
        }
        private static void addWildNode() {
            BiomeModifications.addProperties(
                    context -> {
                        var key = context.getKey();
                        return key.isPresent() && (
                                context.hasTag(IS_OVERWORLD) || context.hasTag(IS_NETHER)
                        );
                    },
                    (context, properties) -> {
                        var genProp = properties.getGenerationProperties();

                        genProp.addFeature(
                                GenerationStep.Decoration.VEGETAL_DECORATION,
                                PATCH_WILD_NODE
                        );
                    }
            );
        }
        private static void addOresModification() {
            BiomeModifications.addProperties(
                    context -> {
                        var key = context.getKey();
                        return key.isPresent() && (
                                context.hasTag(IS_OVERWORLD)
                        );
                    },
                    (context, properties) -> {
                        var genProp = properties.getGenerationProperties();
                        for (var key : OVERWORLD_ORE_PLACED_FEATURES) {
                            genProp.addFeature(GenerationStep.Decoration.UNDERGROUND_ORES, key);
                        }
                    }
            );
        }
        private static void addInfusedStoneModification() {
            Map<Aspect, String> m = Map.of(
                    Aspects.AIR, "air",
                    Aspects.FIRE, "fire",
                    Aspects.ORDER, "order",
                    Aspects.ENTROPY, "entropy",
                    Aspects.EARTH, "earth",
                    Aspects.WATER, "water"
            );

            BiomeModifications.addProperties(
                    context -> {
                        var key = context.getKey();
                        return key.isPresent() && (
                                context.hasTag(IS_OVERWORLD)
                        );
                    },
                    (context, properties) -> {
                        var resLoc = context.getKey().orElse(new ResourceLocation("idk", "what"));
                        Set<Aspect> met = new HashSet<>();
                        for (var t : getBiomeTypes(ResourceKey.create(Registries.BIOME, resLoc))) {
                            var info = biomeInfo.get(t);
                            if (t != null) {
                                var aspect = info.getAspect();
                                if (aspect != null && met.add(aspect)) {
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
        }
    }

    public static void init() {
        BiomeModifiers.init();
        FeaturesRegistry.WORLD_GEN_FEATURES.register();
    }
}
