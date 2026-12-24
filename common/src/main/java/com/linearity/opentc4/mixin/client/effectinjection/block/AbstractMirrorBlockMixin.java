package com.linearity.opentc4.mixin.client.effectinjection.block;

import com.linearity.opentc4.client.IRenderTypeProvidedBlock;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import thaumcraft.common.blocks.crafted.mirror.AbstractMirrorBlock;

@Environment(EnvType.CLIENT)
@Mixin(AbstractMirrorBlock.class)
public class AbstractMirrorBlockMixin implements IRenderTypeProvidedBlock {
    @Override
    public RenderType opentc4$getRenderTypeForRendering() {
        return RenderType.cutout();
    }
//    @Unique
//    private static final RenderType TRANSLUCENT = RenderType.create(
//            "complex_obj_model_translucent", DefaultVertexFormat.BLOCK, VertexFormat.Mode.QUADS, 2097152, true, true, opentc4$translucentState(RENDERTYPE_TRANSLUCENT_SHADER)
//    );
//    @Unique
//    private static RenderType.CompositeState opentc4$translucentState(RenderStateShard.ShaderStateShard shaderStateShard) {
//        return RenderType.CompositeState.builder()
//                .setLightmapState(LIGHTMAP)
//                .setShaderState(shaderStateShard)
//                .setTextureState(BLOCK_SHEET_MIPPED)
//                .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
//                .setOutputState(TRANSLUCENT_TARGET)
//                .setCullState(NO_CULL)
////                .setDepthTestState(NO_DEPTH_TEST)
//                .createCompositeState(true);
//    }
}
