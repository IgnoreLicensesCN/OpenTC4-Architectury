package thaumcraft.client.fx.migrated;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.particle.ParticleRenderType;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureManager;

import java.util.ArrayList;
import java.util.List;

public class ThaumcraftParticleRenderTypes {
    public static final ParticleRenderType PARTICLE_SHEET_TRANSLUCENT = new ThaumcraftParticleRenderType();
    public static final ParticleRenderType PARTICLE_SHEET_TRANSLUCENT_BLOCK_RUNE = new ThaumcraftParticleRenderType();
    public static final ParticleRenderType PARTICLE_SHEET_TRANSLUCENT_RUNE = new ThaumcraftRunicOnAttackParticleRenderType();
    public static final List<ParticleRenderType> PARTICLE_TYPES = new ArrayList<>();

    static {
        ThaumcraftParticleRenderTypes.PARTICLE_TYPES.add(ThaumcraftParticleRenderTypes.PARTICLE_SHEET_TRANSLUCENT);
        ThaumcraftParticleRenderTypes.PARTICLE_TYPES.add(ThaumcraftParticleRenderTypes.PARTICLE_SHEET_TRANSLUCENT_RUNE);
    }

    public static class ThaumcraftParticleRenderType implements ParticleRenderType {
        @Override
        public void begin(BufferBuilder bufferBuilder, TextureManager textureManager) {
            RenderSystem.depthMask(false);
            RenderSystem.disableCull();
            RenderSystem.setShaderTexture(0, TextureAtlas.LOCATION_PARTICLES);
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            bufferBuilder.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.PARTICLE);
        }

        @Override
        public void end(Tesselator tesselator) {
            tesselator.end();
            RenderSystem.enableCull();
            RenderSystem.depthMask(true);
        }

        public String toString() {
            return "THAUMCRAFT_PARTICLE_SHEET_TRANSLUCENT";
        }
    }

    public static class ThaumcraftRunicOnAttackParticleRenderType extends ThaumcraftParticleRenderType {
        @Override
        public void begin(BufferBuilder bufferBuilder, TextureManager textureManager) {
            super.begin(bufferBuilder, textureManager);
            RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        }
        public String toString() {
            return super.toString()+"_RUNE";
        }
    }

}
