package thaumcraft.common.lib.effects.effectshaderhandlers;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.common.lib.effects.ThaumcraftEffects;

public class SunScornedMobEffectShaderHandler extends AbstractMobEffectShaderHandler {
    public static final SunScornedMobEffectShaderHandler INSTANCE = new SunScornedMobEffectShaderHandler();
    public SunScornedMobEffectShaderHandler() {
        super(
                new ResourceLocation(OpenTC4.MOD_ID,"shaders/post/sunscorned.json"),
                ThaumcraftEffects.ThaumcraftEffectTypeInstances.SUN_SCORNED()
        );
    }
}
