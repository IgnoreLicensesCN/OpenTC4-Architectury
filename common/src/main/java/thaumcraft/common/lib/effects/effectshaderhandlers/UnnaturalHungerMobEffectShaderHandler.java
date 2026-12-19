package thaumcraft.common.lib.effects.effectshaderhandlers;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.common.lib.effects.ThaumcraftEffects;

public class UnnaturalHungerMobEffectShaderHandler extends AbstractMobEffectShaderHandler {
    public static final UnnaturalHungerMobEffectShaderHandler INSTANCE = new UnnaturalHungerMobEffectShaderHandler();

    public UnnaturalHungerMobEffectShaderHandler() {
        super(new ResourceLocation(OpenTC4.MOD_ID,"shaders/post/hunger.json"),
                ThaumcraftEffects.ThaumcraftEffectTypeInstances.UNNATURAL_HUNGER());
    }
}
