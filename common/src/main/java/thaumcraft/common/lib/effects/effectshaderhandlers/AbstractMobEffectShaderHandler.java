package thaumcraft.common.lib.effects.effectshaderhandlers;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffect;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractMobEffectShaderHandler {
    public final ResourceLocation shaderLocation;
    public final MobEffect effect;
    public AbstractMobEffectShaderHandler(ResourceLocation shaderLocation, MobEffect effect) {
        this.shaderLocation = shaderLocation;
        this.effect = effect;
    }

    protected PostChain effectPostChain;

    public void tick(@NotNull LocalPlayer player) {
        boolean has = player.hasEffect(effect);

        if (has) {
            enable();
        } else {
            disable();
        }
    }

    private boolean logged = false;
    private void enable() {
        var mc = Minecraft.getInstance();
        if (effectPostChain != null) return;

        try {
            effectPostChain = new PostChain(
                    mc.getTextureManager(),
                    mc.getResourceManager(),
                    mc.getMainRenderTarget(),
                    shaderLocation
            );
            effectPostChain.resize(mc.getWindow().getWidth(), mc.getWindow().getHeight());
        } catch (Exception e) {
            if (!logged){
                logged = true;
                OpenTC4.LOGGER.error("Failed to enable Mob Effects Shader!",e);
            }
            effectPostChain = null;
        }
    }

    private void disable() {
        if (effectPostChain != null) {
            effectPostChain.close();
            effectPostChain = null;
        }
    }

    public int lastRenderWidth = 0;
    public int lastRenderHeight = 0;
    public void render(float tickDelta) {
        if (effectPostChain != null) {
            var window = Minecraft.getInstance().getWindow();
            var currentWidth = window.getWidth();
            var currentHeight = window.getHeight();
            if (lastRenderWidth != currentWidth || lastRenderHeight != currentHeight) {
                lastRenderWidth = currentWidth;
                lastRenderHeight = currentHeight;
                if (currentWidth >0 && currentHeight > 0){
                    effectPostChain.resize(currentWidth, currentHeight);
                }
            }
            effectPostChain.process(tickDelta);
        }
    }
}
