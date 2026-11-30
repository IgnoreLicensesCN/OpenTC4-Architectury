package thaumcraft.common.lib.world.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

//TODO:[maybe wont finished]more configurable
@AllArgsConstructor
@Builder
public class SilverwoodTreeConfiguration implements FeatureConfiguration {
    public static final Codec<SilverwoodTreeConfiguration> CODEC = RecordCodecBuilder.create(
            instance ->
                    instance.group(
//                                    BlockStateProvider.CODEC.fieldOf("trunk_provider").forGetter(treeConfiguration -> treeConfiguration.trunkProvider),
//                                    TrunkPlacer.CODEC.fieldOf("trunk_placer").forGetter(treeConfiguration -> treeConfiguration.trunkPlacer),
//                                    BlockStateProvider.CODEC.fieldOf("dirt_provider").forGetter(treeConfiguration -> treeConfiguration.dirtProvider),
//                                    BlockStateProvider.CODEC.fieldOf("foliage_provider").forGetter(treeConfiguration -> treeConfiguration.foliageProvider),
//                                    FoliagePlacer.CODEC.fieldOf("foliage_placer").forGetter(treeConfiguration -> treeConfiguration.foliagePlacer),
//                                    RootPlacer.CODEC.optionalFieldOf("root_placer").forGetter(treeConfiguration -> treeConfiguration.rootPlacer),
//                                    FeatureSize.CODEC.fieldOf("minimum_size").forGetter(treeConfiguration -> treeConfiguration.minimumSize),
//                                    TreeDecorator.CODEC.listOf().fieldOf("decorators").forGetter(treeConfiguration -> treeConfiguration.decorators),
//                                    Codec.BOOL.fieldOf("ignore_vines").orElse(false).forGetter(treeConfiguration -> treeConfiguration.ignoreVines),
//                                    Codec.BOOL.fieldOf("force_dirt").orElse(false).forGetter(treeConfiguration -> treeConfiguration.forceDirt),

                                    Codec.BOOL.fieldOf("world_generated").orElse(false).forGetter(treeConfiguration -> treeConfiguration.worldGenerated),
                                    Codec.INT.fieldOf("min_height").orElse(10).forGetter(treeConfiguration -> treeConfiguration.minHeight),
                                    Codec.INT.fieldOf("random_height").orElse(10).forGetter(treeConfiguration -> treeConfiguration.randomHeight)
                            )
                            .apply(
                                    instance,
                                    SilverwoodTreeConfiguration::new
                            )
    );

//    public final BlockStateProvider trunkProvider;
//    public final TrunkPlacer trunkPlacer;
//    public final BlockStateProvider dirtProvider;
//    public final BlockStateProvider foliageProvider;
//    public final FoliagePlacer foliagePlacer;
//    public final Optional<RootPlacer> rootPlacer;
//    public final FeatureSize minimumSize;
//    @Builder.Default
//    public final List<TreeDecorator> decorators = ImmutableList.of();
//    public final boolean ignoreVines;
//    public final boolean forceDirt;
    public final boolean worldGenerated;
    public final int minHeight;
    public final int randomHeight;


//    public static class BigMagicTreeConfigurationBuilder {
//        public final BlockStateProvider trunkProvider;
//        private final TrunkPlacer trunkPlacer;
//        public final BlockStateProvider foliageProvider;
//        private final FoliagePlacer foliagePlacer;
//        private final Optional<RootPlacer> rootPlacer;
//        private BlockStateProvider dirtProvider;
//        private final FeatureSize minimumSize;
//        private List<TreeDecorator> decorators = ImmutableList.of();
//        private boolean ignoreVines;
//        private boolean forceDirt;
//
//        public BigMagicTreeConfigurationBuilder(
//                BlockStateProvider blockStateProvider,
//                TrunkPlacer trunkPlacer,
//                BlockStateProvider blockStateProvider2,
//                FoliagePlacer foliagePlacer,
//                Optional<RootPlacer> optional,
//                FeatureSize featureSize
//        ) {
//            this.trunkProvider = blockStateProvider;
//            this.trunkPlacer = trunkPlacer;
//            this.foliageProvider = blockStateProvider2;
//            this.dirtProvider = BlockStateProvider.simple(Blocks.DIRT);
//            this.foliagePlacer = foliagePlacer;
//            this.rootPlacer = optional;
//            this.minimumSize = featureSize;
//        }
//
//        public BigMagicTreeConfigurationBuilder(
//                BlockStateProvider blockStateProvider, TrunkPlacer trunkPlacer, BlockStateProvider blockStateProvider2, FoliagePlacer foliagePlacer, FeatureSize featureSize
//        ) {
//            this(blockStateProvider, trunkPlacer, blockStateProvider2, foliagePlacer, Optional.empty(), featureSize);
//        }
//
//        public BigMagicTreeConfigurationBuilder dirt(BlockStateProvider blockStateProvider) {
//            this.dirtProvider = blockStateProvider;
//            return this;
//        }
//
//        public BigMagicTreeConfigurationBuilder decorators(List<TreeDecorator> list) {
//            this.decorators = list;
//            return this;
//        }
//
//        public BigMagicTreeConfigurationBuilder ignoreVines() {
//            this.ignoreVines = true;
//            return this;
//        }
//
//        public BigMagicTreeConfigurationBuilder forceDirt() {
//            this.forceDirt = true;
//            return this;
//        }
//
//        public BigMagicTreeConfiguration build() {
//            return new BigMagicTreeConfiguration(
//                    this.trunkProvider,
//                    this.trunkPlacer,
//                    this.foliageProvider,
//                    this.foliagePlacer,
//                    this.rootPlacer,
//                    this.dirtProvider,
//                    this.minimumSize,
//                    this.decorators,
//                    this.ignoreVines,
//                    this.forceDirt
//            );
//        }
//    }
}
