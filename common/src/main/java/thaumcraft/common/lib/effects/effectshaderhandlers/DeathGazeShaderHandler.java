package thaumcraft.common.lib.effects.effectshaderhandlers;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.common.lib.effects.ThaumcraftEffects;

public class DeathGazeShaderHandler extends AbstractShaderHandler {
    public static final DeathGazeShaderHandler INSTANCE = new DeathGazeShaderHandler();
    public DeathGazeShaderHandler() {
        super(new ResourceLocation(OpenTC4.MOD_ID, "shaders/post/desaturatetc.json"), ThaumcraftEffects.ThaumcraftEffectTypeInstances.DEATH_GAZE());
    }
}
