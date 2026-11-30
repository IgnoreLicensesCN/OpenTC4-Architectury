package thaumcraft.common.lib.effects.effectshaderhandlers;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.common.lib.effects.ThaumcraftEffects;

public class UnnaturalHungerShaderHandler extends AbstractShaderHandler{
    public static final UnnaturalHungerShaderHandler INSTANCE = new UnnaturalHungerShaderHandler();

    public UnnaturalHungerShaderHandler() {
        super(new ResourceLocation(OpenTC4.MOD_ID,"shaders/post/hunger.json"), ThaumcraftEffects.ThaumcraftEffectTypeInstances.UNNATURAL_HUNGER());
    }
}
