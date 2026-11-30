package thaumcraft.common.lib.world.feature.configuration;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import net.minecraft.util.ExtraCodecs;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

@AllArgsConstructor
@Builder
@Getter
public class TotemConfiguration implements FeatureConfiguration {
    public static final Codec<TotemConfiguration> CODEC = RecordCodecBuilder.create(
            instance -> instance.group(
                            ExtraCodecs.POSITIVE_INT.fieldOf("tries").orElse(128).forGetter(TotemConfiguration::getTries),
                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("xz_spread").orElse(7).forGetter(TotemConfiguration::getXzSpread),
                            ExtraCodecs.NON_NEGATIVE_INT.fieldOf("y_spread").orElse(3).forGetter(TotemConfiguration::getYSpread)
                    )
                    .apply(instance, TotemConfiguration::new)
    );

    public final int tries;
    public final int xzSpread;
    public final int ySpread;


}
