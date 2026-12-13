package thaumcraft.common.lib.world.biomes;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;

import java.util.Objects;

import static terrablender.api.RegionType.OVERWORLD;

public class ThaumcraftBiomes{

    public static class Registry{
        //chatgpt go fuck off,bootstrap couldn't be used!
//        public static final DeferredRegister<Biome> BIOMES = DeferredRegister.create(Thaumcraft.MOD_ID, Registries.BIOME);
//        public static final RegistrySupplier<Biome> SUPPLIER_ELDRITCH = BIOMES.opentc4$register("eldritch", BiomeGenEldritch::createEldritch);
//        public static final RegistrySupplier<Biome> SUPPLIER_TAINT = BIOMES.opentc4$register("taint", BiomeGenTaint::createTaint);
//        public static final RegistrySupplier<Biome> SUPPLIER_MAGICAL_FOREST = BIOMES.opentc4$register("magical_forest", BiomeGenMagicalForest::createMagicalForest);
//        static{
//            Registry.BIOMES.opentc4$register();
//        }
    }
    public static final ResourceLocation EERIE_ID = Objects.requireNonNull(ResourceLocation.tryBuild(OpenTC4.MOD_ID, "eerie"));//done
    public static final ResourceLocation ELDRITCH_ID = Objects.requireNonNull(ResourceLocation.tryBuild(OpenTC4.MOD_ID, "eldritch"));
    public static final ResourceLocation TAINT_ID = Objects.requireNonNull(ResourceLocation.tryBuild(OpenTC4.MOD_ID, "taint"));//TODO:Big tree and taint fibres feature
    public static final ResourceLocation MAGICAL_FOREST_ID = Objects.requireNonNull(ResourceLocation.tryBuild(OpenTC4.MOD_ID, "magical_forest"));

    public static final ResourceKey<Biome> EERIE_KEY = ResourceKey.create(Registries.BIOME, EERIE_ID);
    public static final ResourceKey<Biome> ELDRITCH_KEY = ResourceKey.create(Registries.BIOME, ELDRITCH_ID);
    public static final ResourceKey<Biome> TAINT_KEY = ResourceKey.create(Registries.BIOME, TAINT_ID);
    public static final ResourceKey<Biome> MAGICAL_FOREST_KEY = ResourceKey.create(Registries.BIOME, MAGICAL_FOREST_ID);

    public static void init() {
        Regions.register(new TerraBlendBiomeRegion(new ResourceLocation(OpenTC4.MOD_ID, "taint"),OVERWORLD, 2));
        SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD, OpenTC4.MOD_ID, TaintedSurfaceRuleData.makeRules());
    }
    public static class TaintedSurfaceRuleData
    {
        private static final SurfaceRules.RuleSource DIRT = makeStateRule(Blocks.DIRT);
        private static final SurfaceRules.RuleSource GRASS_BLOCK = makeStateRule(Blocks.GRASS_BLOCK);
//        private static final SurfaceRules.RuleSource RED_TERRACOTTA = makeStateRule(Blocks.RED_TERRACOTTA);
//        private static final SurfaceRules.RuleSource BLUE_TERRACOTTA = makeStateRule(Blocks.BLUE_TERRACOTTA);

        protected static SurfaceRules.RuleSource makeRules()
        {
            SurfaceRules.ConditionSource isAtOrAboveWaterLevel = SurfaceRules.waterBlockCheck(-1, 0);
            SurfaceRules.RuleSource grassSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(isAtOrAboveWaterLevel, GRASS_BLOCK), DIRT);

            return SurfaceRules.sequence(
//                    SurfaceRules.ifTrue(SurfaceRules.isBiome(TestBiomes.HOT_RED), RED_TERRACOTTA),
//                    SurfaceRules.ifTrue(SurfaceRules.isBiome(TestBiomes.COLD_BLUE), BLUE_TERRACOTTA),

                    // Default to a grass and dirt surface
                    SurfaceRules.ifTrue(SurfaceRules.ON_FLOOR, grassSurface)
            );
        }

        private static SurfaceRules.RuleSource makeStateRule(Block block)
        {
            return SurfaceRules.state(block.defaultBlockState());
        }
    }
}
