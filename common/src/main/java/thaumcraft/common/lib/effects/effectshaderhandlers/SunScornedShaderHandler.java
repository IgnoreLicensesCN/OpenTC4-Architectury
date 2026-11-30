package thaumcraft.common.lib.effects.effectshaderhandlers;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.common.lib.effects.ThaumcraftEffects;

public class SunScornedShaderHandler extends AbstractShaderHandler {
    public static final SunScornedShaderHandler INSTANCE = new SunScornedShaderHandler();
    public SunScornedShaderHandler() {
        super(new ResourceLocation(OpenTC4.MOD_ID,"shaders/post/sunscorned.json"), ThaumcraftEffects.ThaumcraftEffectTypeInstances.SUN_SCORNED());
    }
}
