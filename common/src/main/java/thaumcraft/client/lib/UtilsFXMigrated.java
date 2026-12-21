package thaumcraft.client.lib;

import com.linearity.opentc4.OpenTC4;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import thaumcraft.client.fx.migrated.particles.FXSparkle;
import thaumcraft.common.ClientFXUtils;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Environment(EnvType.CLIENT)
public class UtilsFXMigrated {
    public static final String[] colorNames = new String[]{"White", "Orange", "Magenta", "Light Blue", "Yellow", "Lime", "Pink", "Gray", "Light Gray", "Cyan", "Purple", "Blue", "Brown", "Green", "Red", "Black"};

    private static Map<String,ResourceLocation> boundTextures = new ConcurrentHashMap<>();

    public static void bindTexture(String texture) {
        ResourceLocation rl = boundTextures.computeIfAbsent(texture, t -> new ResourceLocation(OpenTC4.MOD_ID, t));
        RenderSystem.setShaderTexture(0, rl);
    }
    public static ResourceLocation getParticleTexture() {
        return new ResourceLocation(OpenTC4.MOD_ID, "particle/particles.png");
    }
    public static void bindTexture(String mod, String texture) {
        String key = mod + ":" + texture;
        ResourceLocation rl = boundTextures.computeIfAbsent(key, t -> new ResourceLocation(mod, t));

        RenderSystem.setShaderTexture(0, rl);
    }

    public static void bindTexture(ResourceLocation resource) {
        RenderSystem.setShaderTexture(0, resource);
    }
    public static void infusedStoneSparkle(Level world, int x, int y, int z, int colorValue) {
        if (Platform.getEnvironment() != Env.CLIENT) {
            return;
        }
        if (world instanceof ClientLevel clientLevel) {
            int color = switch (colorValue) {
                case 1 -> 1;
                case 2 -> 4;
                case 3 -> 2;
                case 4 -> 3;
                case 5 -> 6;
                case 6 -> 5;
                default -> -1;
            };//wtf why azanor want this?

            for (int a = 0; a < ClientFXUtils.particleCount(3); ++a) {
                FXSparkle fx = new FXSparkle(clientLevel,
                        (float) x + world.getRandom().nextFloat(),
                        (float) y + world.getRandom().nextFloat(),
                        (float) z + world.getRandom().nextFloat(),
                        1.75F,
                        color == -1 ? world.getRandom().nextInt(5) : color,
                        3 + world.getRandom().nextInt(3));
                fx.setGravity(0.1F);
                Minecraft.getInstance().particleEngine.add(fx);
            }
        }
    }

    public static void vertexConsumerDrawSimple(VertexConsumer buffer, Vec3[] quadCoords,float u1,float u2,float v1,float v2,float rCol,float gCol,float bCol,float alpha) {
        vertexSubmitPart(buffer, quadCoords[0], u2, v2, rCol, gCol, bCol, alpha);
        vertexSubmitPart(buffer, quadCoords[1], u2, v1, rCol, gCol, bCol, alpha);
        vertexSubmitPart(buffer, quadCoords[2], u1, v1, rCol, gCol, bCol, alpha);
        vertexSubmitPart(buffer, quadCoords[3], u1, v2, rCol, gCol, bCol, alpha);
    }
    public static void vertexConsumerDrawSimple(VertexConsumer buffer, double[/*4*/][/*3*/] quadCoords,float u1,float u2,float v1,float v2,float rCol,float gCol,float bCol,float alpha) {
        vertexSubmitPart(buffer, quadCoords[0], u2, v2, rCol, gCol, bCol, alpha);
        vertexSubmitPart(buffer, quadCoords[1], u2, v1, rCol, gCol, bCol, alpha);
        vertexSubmitPart(buffer, quadCoords[2], u1, v1, rCol, gCol, bCol, alpha);
        vertexSubmitPart(buffer, quadCoords[3], u1, v2, rCol, gCol, bCol, alpha);
    }

    public static void vertexSubmitPart(VertexConsumer buffer, Vec3 coords, float u, float v, float rCol, float gCol, float bCol, float alpha) {
        vertexSubmitPart(buffer,coords.x,coords.y,coords.z,u,v,rCol,gCol,bCol,alpha);
    }
    public static void vertexSubmitPart(VertexConsumer buffer, double[/*3*/] coords, float u, float v, float rCol, float gCol, float bCol, float alpha) {
        vertexSubmitPart(buffer,coords[0],coords[1],coords[2],u,v,rCol,gCol,bCol,alpha);
    }
    public static void vertexSubmitPart(
            VertexConsumer buffer,
            double x,double y,double z,
            float u, float v,
            float rCol, float gCol, float bCol, float alpha
    ) {
        buffer.vertex(x,y,z)
                .uv(u, v)
                .color(rCol, gCol, bCol, alpha)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(LightTexture.FULL_BRIGHT)
//                .normal(0,0,0)
                .endVertex();
    }
    public static void vertexSubmitPart(
            VertexConsumer buffer,Matrix4f m4f,
            float x,float y,float z,
            float u, float v,
            float rCol, float gCol, float bCol, float alpha
    ) {
        vertexSubmitPart(buffer,m4f,x,y,z,u,v,rCol,gCol,bCol,alpha,LightTexture.FULL_BRIGHT,OverlayTexture.NO_OVERLAY);
    }
    public static void vertexSubmitPart(
            VertexConsumer buffer,Matrix4f m4f,
            float x,float y,float z,
            float u, float v,
            float rCol, float gCol, float bCol, float alpha,
            int light,int overlay
    ) {
        buffer.vertex(m4f,x,y,z)
                .uv(u, v)
                .color(rCol, gCol, bCol, alpha)
                .overlayCoords(overlay)
                .uv2(light)
//                .normal(0,0,0)
                .endVertex();
    }
    public static void vertexSubmitPartBlock(VertexConsumer buffer,
                                             double x,double y,double z,
                                             float u, float v,
                                             float rCol, float gCol, float bCol,
                                             float alpha,
                                             float normalX,float normalY,float normalZ
    ) {
        buffer.vertex(x,y,z)
                .color(rCol, gCol, bCol, alpha)
                .uv(u, v)
                .uv2(LightTexture.FULL_BRIGHT)
                .normal(normalX,normalY,normalZ)
                .endVertex();
    }
    public static void vertexSubmitPartBlock(VertexConsumer buffer,
                                             Matrix4f m4f,
                                             double x,double y,double z,
                                             float u, float v,
                                             float rCol, float gCol, float bCol,
                                             float alpha,
                                             float normalX,float normalY,float normalZ
    ) {
        buffer.vertex(m4f, (float) x, (float) y, (float) z)
                .color(rCol, gCol, bCol, alpha)
                .uv(u, v)
                .uv2(LightTexture.FULL_BRIGHT)
                .normal(normalX,normalY,normalZ)
                .endVertex();
    }
    public static void vertexSubmitPartNewEntity(VertexConsumer buffer,
                                                 Matrix4f matrix,
                                                 float x,float y,float z,
                                                 float u, float v,
                                                 float rCol, float gCol, float bCol,
                                                 float alpha,
                                                 float normalX,float normalY,float normalZ
    ){
        vertexSubmitPartNewEntity(buffer,matrix, x, y, z, u, v, rCol, gCol, bCol, alpha, normalX, normalY, normalZ,
                OverlayTexture.NO_OVERLAY,
                LightTexture.FULL_BRIGHT);
    }
    public static void vertexSubmitPartNewEntity(VertexConsumer buffer,
                                                 Matrix4f matrix,
                                             float x,float y,float z,
                                             float u, float v,
                                             float rCol, float gCol, float bCol,
                                             float alpha,
                                             float normalX,float normalY,float normalZ,
                                             int overlayTexture, int lightTexture
    ) {
        buffer.vertex(matrix,x,y,z)
                .color(rCol, gCol, bCol, alpha)
                .uv(u, v)
                .overlayCoords(overlayTexture)
                .uv2(lightTexture)
                .normal(normalX,normalY,normalZ)
                .endVertex();
    }



//    public static void renderQuadCentered(
//            float scale,
//            float red, float green, float blue,
//            int brightness, int blend, float alpha,
//            VertexConsumer vc, PoseStack stack,
//            TextureAtlasSprite sprite
//    ) {
//        stack.pushPose();
//        stack.scale(scale, scale, scale);
//        vertexSubmitPart(
//                vc,-0.5F, 0.5F, 0.0F,
//                sprite.getU0(),sprite.getV1(),
//                red, green, blue, alpha
//        );
//        vertexSubmitPart(
//                vc,0.5F, 0.5F, 0.0F,
//                sprite.getU1(),sprite.getV1(),
//                red, green, blue, alpha,
//                brightness,OverlayTexture.NO_OVERLAY
//        );
//        vertexSubmitPart(
//                vc,0.5F, -0.5F, 0.0F,
//                sprite.getU1(),sprite.getV0(),
//                red, green, blue, alpha,
//                brightness,OverlayTexture.NO_OVERLAY
//        );
//        vertexSubmitPart(
//                vc,-0.5F, -0.5F, 0.0F,
//                sprite.getU0(),sprite.getV0(),
//                red, green, blue, alpha
//        );
//        stack.popPose();
//    }
}
