package com.linearity.opentc4.utils.vanilla1710;

import dev.architectury.hooks.level.biome.*;
import dev.architectury.registry.level.biome.BiomeModifications;
import lombok.Getter;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.Music;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.carver.ConfiguredWorldCarver;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.*;
import java.util.function.Predicate;

import static com.linearity.opentc4.utils.vanilla1710.BiomeTypeUtils.hasTreeType;

/**
 * BiomeType class replacement for BiomeDictionary.Type in 1.20.1
 */
public class BiomeType {

    private static final Map<String, BiomeType> REGISTRY = new LinkedHashMap<>();

    // ----------------------- Getter -----------------------
    // ----------------------- Instance fields -----------------------
    @Getter
    private final String name;
    private final Predicate<BiomeModifications.BiomeContext> predicate; // 判断一个 Biome 是否符合这个类型
    private final Set<BiomeType> children = new HashSet<>(); // 支持复合类型，如 WATER = OCEAN + RIVER

    // ----------------------- Constructor -----------------------
    private BiomeType(String name, Predicate<BiomeModifications.BiomeContext> predicate,BiomeType... subtypes) {
        this.name = name;
        this.predicate = predicate;
        if (subtypes != null) {
            children.addAll(Arrays.asList(subtypes));
        }
        REGISTRY.put(name, this);
    }

    public boolean includes(BiomeType other) {
        if (this == other) return true;
        return children.contains(other);
    }

    public static BiomeModifications.BiomeContext convertIntoContext(Holder<Biome> biomeHolder) {
        var biome = biomeHolder.value();
        return new BiomeModifications.BiomeContext(){
            @Override
            public Optional<ResourceLocation> getKey() {
                return biomeHolder.unwrapKey().map(ResourceKey::location);
            }

            @Override
            public BiomeProperties getProperties() {
                return new BiomeProperties() {
                    @Override
                    public ClimateProperties getClimateProperties() {
                        return new ClimateProperties() {
                            @Override
                            public boolean hasPrecipitation() {
                                return biome.climateSettings.hasPrecipitation();
                            }

                            @Override
                            public float getTemperature() {
                                return biome.climateSettings.temperature();
                            }

                            @Override
                            public Biome.TemperatureModifier getTemperatureModifier() {
                                return biome.climateSettings.temperatureModifier();
                            }

                            @Override
                            public float getDownfall() {
                                return biome.climateSettings.downfall();
                            }
                        };
                    }

                    @Override
                    public EffectsProperties getEffectsProperties() {
                        return new EffectsProperties() {
                            @Override
                            public int getFogColor() {
                                return biome.getFogColor();
                            }

                            @Override
                            public int getWaterColor() {
                                return biome.getWaterColor();
                            }

                            @Override
                            public int getWaterFogColor() {
                                return biome.getWaterFogColor();
                            }

                            @Override
                            public int getSkyColor() {
                                return biome.getSkyColor();
                            }

                            @Override
                            public OptionalInt getFoliageColorOverride() {
                                var r = biome.getSpecialEffects().getFoliageColorOverride();
                                return r.map(OptionalInt::of).orElseGet(OptionalInt::empty);
                            }

                            @Override
                            public OptionalInt getGrassColorOverride() {
                                var r = biome.getSpecialEffects().getGrassColorOverride();
                                return r.map(OptionalInt::of).orElseGet(OptionalInt::empty);
                            }

                            @Override
                            public BiomeSpecialEffects.GrassColorModifier getGrassColorModifier() {
                                return biome.getSpecialEffects().getGrassColorModifier();
                            }

                            @Override
                            public Optional<AmbientParticleSettings> getAmbientParticle() {
                                return biome.getSpecialEffects().getAmbientParticleSettings();
                            }

                            @Override
                            public Optional<Holder<SoundEvent>> getAmbientLoopSound() {
                                return biome.getSpecialEffects().getAmbientLoopSoundEvent();
                            }

                            @Override
                            public Optional<AmbientMoodSettings> getAmbientMoodSound() {
                                return biome.getSpecialEffects().getAmbientMoodSettings();
                            }

                            @Override
                            public Optional<AmbientAdditionsSettings> getAmbientAdditionsSound() {
                                return biome.getSpecialEffects().getAmbientAdditionsSettings();
                            }

                            @Override
                            public Optional<Music> getBackgroundMusic() {
                                return biome.getBackgroundMusic();
                            }
                        };
                    }

                    @Override
                    public GenerationProperties getGenerationProperties() {
                        return new GenerationProperties() {
                            @Override
                            public Iterable<Holder<ConfiguredWorldCarver<?>>> getCarvers(GenerationStep.Carving carving) {
                                return biome.getGenerationSettings().getCarvers(carving);
                            }

                            @Override
                            public Iterable<Holder<PlacedFeature>> getFeatures(GenerationStep.Decoration decoration) {
                                return biome.getGenerationSettings().features().get(decoration.ordinal());
                            }

                            @Override
                            public List<Iterable<Holder<PlacedFeature>>> getFeatures() {
                                return biome.getGenerationSettings().features().stream()
                                        .map(hSet -> (Iterable<Holder<PlacedFeature>>)hSet).toList();
                            }
                        };
                    }

                    @Override
                    public SpawnProperties getSpawnProperties() {
                        return new SpawnProperties() {
                            @Override
                            public float getCreatureProbability() {
                                return biome.getMobSettings().getCreatureProbability();
                            }

                            @Override
                            public Map<MobCategory, List<MobSpawnSettings.SpawnerData>> getSpawners() {
                                var mapWithMap = biome.getMobSettings().spawners;
                                var result = new HashMap<MobCategory, List<MobSpawnSettings.SpawnerData>>();
                                mapWithMap.forEach((key, value) -> result.put(key,value.unwrap()));

                                return result;
                            }

                            @Override
                            public Map<EntityType<?>, MobSpawnSettings.MobSpawnCost> getMobSpawnCosts() {
                                return biome.getMobSettings().mobSpawnCosts;
                            }
                        };
                    }
                };
            }

            @Override
            public boolean hasTag(TagKey<Biome> tag) {
                return biomeHolder.is(tag);
            }
        };
//        if (predicate != null && predicate.matches(biome,key)) return true;
//        for (BiomeType child : children) {
//            if (child.matches(biome,key)) return true;
//        }
//        return false;
    }
    public boolean matches(Holder<Biome> h){
        return matches(convertIntoContext(h));
    }
    public boolean matches(BiomeModifications.BiomeContext ctx) {
        if (predicate != null && predicate.test(ctx)) return true;
        for (BiomeType child : children) {
            if (child.matches(ctx)) return true;
        }
        return false;
    }

    
    public interface BiomeTypeMatcher {
        boolean matches(BiomeModifications.BiomeContext ctx);
    }
    

    public static BiomeType register(String name, Predicate<BiomeModifications.BiomeContext> propsMatcher, BiomeType... subTypes) {
        return new BiomeType(name,propsMatcher, subTypes);
    }

    public static BiomeType get(String name) {
        return REGISTRY.get(name);
    }

    public static Collection<BiomeType> values() {
        return Collections.unmodifiableCollection(REGISTRY.values());
    }

    
    public static final BiomeType HOT = register("HOT",p -> p.getProperties().getClimateProperties().getTemperature() > 1);
    public static final BiomeType COLD = register("COLD",p -> p.getProperties().getClimateProperties().getTemperature() <0.3F);

    public static final BiomeType SPARSE = register("SPARSE",p -> p.getProperties().getGenerationProperties().getFeatures().isEmpty());
    public static final BiomeType DENSE = register("DENSE",p -> !p.getProperties().getGenerationProperties().getFeatures().isEmpty());

    public static final BiomeType WET = register("WET",
            p -> p.getProperties().getClimateProperties().getDownfall() > 0.7F
    );
    public static final BiomeType DRY = register("DRY",
            p -> p.getProperties().getClimateProperties().getDownfall() <0.3F
    );

    public static final BiomeType SAVANNA = register("SAVANNA", p -> p.hasTag(BiomeTags.IS_SAVANNA));
    public static final BiomeType CONIFEROUS = register("CONIFEROUS",p -> hasTreeType(p.getProperties().getGenerationProperties().getFeatures(),"spruce"));
    public static final BiomeType JUNGLE = register("JUNGLE", p -> p.hasTag(BiomeTags.IS_JUNGLE));

    public static final BiomeType SPOOKY = register("SPOOKY",(p) -> false); // 自定义判定
    public static final BiomeType DEAD = register("DEAD",p -> false);
    public static final BiomeType LUSH = register("LUSH",
            p -> {
                boolean temp = p.getProperties().getClimateProperties().getTemperature() > 0.5f;
                boolean downfall = p.getProperties().getClimateProperties().getDownfall() > 0.5f;
                return temp && downfall;
            }
    );
    public static final BiomeType NETHER = register("NETHER", p -> p.hasTag(BiomeTags.IS_NETHER));
    public static final BiomeType END = register("END", p -> p.hasTag(BiomeTags.IS_END)
    );
    public static final BiomeType MUSHROOM = register("MUSHROOM", (p) -> false);
    public static final BiomeType MAGICAL = register("MAGICAL", (p) -> false);

    public static final BiomeType OCEAN = register("OCEAN", p -> p.hasTag(BiomeTags.IS_OCEAN) || p.hasTag(BiomeTags.IS_DEEP_OCEAN));
    public static final BiomeType RIVER = register("RIVER", (p) -> false);

    public static final BiomeType WATER = register("WATER", p -> p.hasTag(BiomeTags.IS_OCEAN) || p.hasTag(BiomeTags.IS_DEEP_OCEAN) || p.hasTag(BiomeTags.IS_RIVER));

    public static final BiomeType MESA = register("MESA", (p) -> false);
    public static final BiomeType FOREST = register("FOREST", (p) -> p.hasTag(BiomeTags.IS_FOREST));
    public static final BiomeType PLAINS = register("PLAINS", (p) -> p.hasTag(BiomeTags.HAS_VILLAGE_PLAINS));
    public static final BiomeType MOUNTAIN = register("MOUNTAIN",p -> p.hasTag(BiomeTags.IS_MOUNTAIN));
    public static final BiomeType HILLS = register("HILLS", (p) -> false);
    public static final BiomeType SWAMP = register("SWAMP", p -> p.hasTag(BiomeTags.HAS_RUINED_PORTAL_SWAMP) || p.hasTag(BiomeTags.HAS_SWAMP_HUT));
    public static final BiomeType SANDY = register("SANDY", p -> p.hasTag(BiomeTags.HAS_DESERT_PYRAMID) || p.hasTag(BiomeTags.HAS_RUINED_PORTAL_DESERT) || p.hasTag(BiomeTags.HAS_VILLAGE_DESERT) || p.hasTag(BiomeTags.IS_BEACH));
    public static final BiomeType SNOWY = register("SNOWY", p -> p.hasTag(BiomeTags.HAS_VILLAGE_SNOWY) || p.hasTag(BiomeTags.SPAWNS_SNOW_FOXES));
    public static final BiomeType WASTELAND = register("WASTELAND", (p) -> false);
    public static final BiomeType BEACH = register("BEACH", p -> p.hasTag(BiomeTags.IS_BEACH));
    public static final BiomeType DESERT = register("DESERT", p -> p.hasTag(BiomeTags.HAS_DESERT_PYRAMID) || p.hasTag(BiomeTags.HAS_RUINED_PORTAL_DESERT) || p.hasTag(BiomeTags.HAS_VILLAGE_DESERT));
    public static final BiomeType FROZEN = register("FROZEN", p -> p.getProperties().getClimateProperties().getTemperature() < 0.1F);

    @Override
    public String toString() {
        return "BiomeType{" + name + "}";
    }
}