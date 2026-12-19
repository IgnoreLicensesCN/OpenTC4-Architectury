package thaumcraft.common.lib.effects.effectshaderhandlers;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.resources.ResourceLocation;

import static thaumcraft.common.lib.effects.ThaumcraftEffects.ThaumcraftEffectTypeInstances.BLURRED_VISION;

public class BlurredVisionMobEffectShaderHandler extends AbstractMobEffectShaderHandler {
    public static final BlurredVisionMobEffectShaderHandler INSTANCE = new BlurredVisionMobEffectShaderHandler();
    public BlurredVisionMobEffectShaderHandler() {
        super(new ResourceLocation(OpenTC4.MOD_ID,"shaders/post/blurtc.json"), BLURRED_VISION());
    }
}
