package thaumcraft.client.fx.migrated.particles;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.item.Item;
import thaumcraft.client.fx.migrated.ThaumcraftParticle;


public class FXBreaking extends ThaumcraftParticle {

    public FXBreaking(ClientLevel par1World, double par2, double par4, double par6, Item item) {
        super(par1World, par2, par4, par6, 0.0F, 0.0F, 0.0F);
        BakedModel model = Minecraft.getInstance().getItemRenderer().getItemModelShaper().getItemModel(item.getDefaultInstance());
        TextureAtlasSprite sprite = model.getParticleIcon();
        this.setSprite(sprite);
        this.rCol = this.gCol = this.bCol = 1.0F;
        this.gravity = 1.F;//Blocks.SNOW.blockParticleGravity;
        this.quadSize /= 2.0F;
    }

    public FXBreaking(ClientLevel par1World, double par2, double par4, double par6, double par8, double par10, double par12, Item par14Item) {
        this(par1World, par2, par4, par6, par14Item);
        this.xd *= 0.1F;
        this.yd *= 0.1F;
        this.zd *= 0.1F;
        this.xd += par8;
        this.yd += par10;
        this.zd += par12;
    }

    @Override
    public void render(VertexConsumer buffer, Camera camera, float partialTicks) {
        float fade = 1.0f - ((age + partialTicks) / lifetime);
        this.alpha = fade;
        float scale = 0.1f * quadSize * fade;
        uv[0] = sprite.getU(random.nextFloat());
        uv[1] = sprite.getV(random.nextFloat());
        renderAtCurrentPos(buffer, camera, partialTicks, scale);
    }

    private final float[] uv = {0, 0};

    @Override
    protected float getU0() {
        return uv[0];
    }

    @Override
    protected float getU1() {
        return uv[0] + 0.25F;
    }

    @Override
    protected float getV0() {
        return uv[1];
    }

    @Override
    protected float getV1() {
        return uv[1] + 0.25F;
    }
}
