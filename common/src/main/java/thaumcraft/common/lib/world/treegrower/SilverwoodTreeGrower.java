package thaumcraft.common.lib.world.treegrower;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.AbstractTreeGrower;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import org.jetbrains.annotations.Nullable;

//sapling
public class SilverwoodTreeGrower extends AbstractTreeGrower {
    public SilverwoodTreeGrower() {}

    public static final ResourceKey<ConfiguredFeature<?, ?>> resKey = ResourceKey.create(Registries.CONFIGURED_FEATURE,new ResourceLocation(OpenTC4.MOD_ID,"silverwood_tree_planted"));
    @Override
    protected @Nullable ResourceKey<ConfiguredFeature<?, ?>> getConfiguredFeature(RandomSource randomSource, boolean bl) {
        return resKey;
    }
}
