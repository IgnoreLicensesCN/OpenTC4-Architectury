package thaumcraft.common.lib.effects.effectshaderhandlers;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import thaumcraft.common.lib.effects.ThaumcraftEffects;

public class DeathGazeMobEffectShaderHandler extends AbstractMobEffectShaderHandler {
    public static final DeathGazeMobEffectShaderHandler INSTANCE = new DeathGazeMobEffectShaderHandler();
    public DeathGazeMobEffectShaderHandler() {
        super(new ResourceLocation(OpenTC4.MOD_ID, "shaders/post/desaturatetc.json"),
                ThaumcraftEffects.ThaumcraftEffectTypeInstances.DEATH_GAZE()
        );
    }
}
