package thaumcraft.common.lib.world.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

import static com.mojang.serialization.Codec.BOOL;

@AllArgsConstructor
@Getter
public class WildNodeConfiguration implements FeatureConfiguration {
    public static final Codec<WildNodeConfiguration> CODEC = RecordCodecBuilder.create(
            instance ->
                    instance
                    .group(
                            BOOL.fieldOf("aura_gen").orElse(false).forGetter(WildNodeConfiguration::isAuraGen)
//                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("xz_spread").orElse(7).forGetter(TotemConfiguration::getXzSpread),
//                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("y_spread").orElse(3).forGetter(TotemConfiguration::getYSpread)
                    )
                    .apply(instance, WildNodeConfiguration::new)
    );

    public final boolean auraGen;
//    public final int xzSpread;
//    public final int ySpread;
}
