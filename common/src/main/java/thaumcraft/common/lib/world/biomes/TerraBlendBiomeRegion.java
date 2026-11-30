package thaumcraft.common.lib.world.biomes;

import com.mojang.datafixers.util.Pair;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Climate;
import terrablender.api.ParameterUtils;
import terrablender.api.Region;
import terrablender.api.RegionType;
import terrablender.api.VanillaParameterOverlayBuilder;

import java.util.function.Consumer;

import static terrablender.api.ParameterUtils.Weirdness.*;

public class TerraBlendBiomeRegion extends Region {
    public TerraBlendBiomeRegion(ResourceLocation name, RegionType type, int weight) {
        super(name, type, weight);
    }

    @Override
    public void addBiomes(Registry<Biome> registry, Consumer<Pair<Climate.ParameterPoint, ResourceKey<Biome>>> mapper) {
        VanillaParameterOverlayBuilder builder = new VanillaParameterOverlayBuilder();
        // Overlap Vanilla's parameters with our own for our COLD_BLUE biome.
        // The parameters for this biome are chosen arbitrarily.
        {
            var points = new ParameterUtils.ParameterPointListBuilder()
                    .temperature(Climate.Parameter.span(0.35F,0.55F))
                    .humidity(Climate.Parameter.span(0.45F,0.55F))
                    .continentalness(ParameterUtils.Continentalness.FAR_INLAND)
                    .erosion(ParameterUtils.Erosion.EROSION_0, ParameterUtils.Erosion.EROSION_1)
                    .depth(ParameterUtils.Depth.SURFACE)
                    .weirdness(HIGH_SLICE_VARIANT_DESCENDING, MID_SLICE_VARIANT_DESCENDING)
                    .build();
            for (var point : points) {
                builder.add(point, ThaumcraftBiomes.TAINT_KEY);
            }
        }
        {
            var points = new ParameterUtils.ParameterPointListBuilder()
                    .temperature(Climate.Parameter.span(0.35F,0.75F))
                    .humidity(Climate.Parameter.span(0.55F,0.65F))
                    .continentalness(ParameterUtils.Continentalness.INLAND,ParameterUtils.Continentalness.NEAR_INLAND,ParameterUtils.Continentalness.FAR_INLAND)
                    .erosion(ParameterUtils.Erosion.EROSION_0, ParameterUtils.Erosion.EROSION_1, ParameterUtils.Erosion.EROSION_2)
                    .depth(ParameterUtils.Depth.SURFACE)
                    .weirdness(MID_SLICE_NORMAL_ASCENDING, MID_SLICE_NORMAL_DESCENDING, HIGH_SLICE_NORMAL_DESCENDING)
                    .build();
            for (var point : points) {
                builder.add(point, ThaumcraftBiomes.MAGICAL_FOREST_KEY);
            }
        }

        // Add our points to the mapper
        builder.build().forEach(mapper);
    }
}
