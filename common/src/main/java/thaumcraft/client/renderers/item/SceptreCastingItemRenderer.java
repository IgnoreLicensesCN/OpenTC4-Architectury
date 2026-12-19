package thaumcraft.client.renderers.item;

import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix4f;

public class SceptreCastingItemRenderer extends AbstractWandCastingItemRenderer{
    public static final SceptreCastingItemRenderer INSTANCE = new SceptreCastingItemRenderer();
    protected SceptreCastingItemRenderer() {
        super(100);
    }

    @Override
    public ResourceLocation getCapTopType() {
        return TYPE_SCEPTRE_CAP_TOP;
    }

    @Override
    public ResourceLocation getCapBottomType() {
        return TYPE_SCEPTRE_CAP_BOTTOM;
    }
}
