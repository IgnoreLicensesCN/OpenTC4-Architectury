package com.linearity.opentc4.mixininjections.client.item;

import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.Color;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import com.linearity.opentc4.utils.blocksearch.BlockPosListWithWeight;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.VertexFormat;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import lombok.NoArgsConstructor;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import org.joml.Matrix4f;
import thaumcraft.api.listeners.aspects.item.basic.getters.ItemBasicAspectGetter;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.BiFunction;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static net.minecraft.client.renderer.RenderStateShard.*;
import static thaumcraft.client.fx.migrated.Particles.NODE_BURST;
import static thaumcraft.client.fx.migrated.ThaumcraftParticle.getSpriteWithPercent;

@Environment(EnvType.CLIENT)
public class ElementalPickaxeItemInjection {

    //both time are ticks
    public static final float FADE_IN_TIME = 75;
    public static final float FADE_OUT_TIME = 237.5f;

    @NoArgsConstructor
    public static class RenderOreFakeFields implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<Player> {
        public final BlockPosListWithWeight positions = new BlockPosListWithWeight();
        public int scanAtTick = 0;
        public ResourceLocation scanAtLevel = null;
    }

    public static final List<TagKey<Block>> TAGS_SCAN_AS_ORE = new ArrayList<>();

    static {
        TAGS_SCAN_AS_ORE.add(TagKey.create(Registries.BLOCK, new ResourceLocation("forge", "ores")));
        TAGS_SCAN_AS_ORE.add(TagKey.create(Registries.BLOCK, new ResourceLocation("c", "ores")));
        TAGS_SCAN_AS_ORE.add(BlockTags.COAL_ORES);
        TAGS_SCAN_AS_ORE.add(BlockTags.COPPER_ORES);
        TAGS_SCAN_AS_ORE.add(BlockTags.DIAMOND_ORES);
        TAGS_SCAN_AS_ORE.add(BlockTags.EMERALD_ORES);
        TAGS_SCAN_AS_ORE.add(BlockTags.GOLD_ORES);
        TAGS_SCAN_AS_ORE.add(BlockTags.IRON_ORES);
        TAGS_SCAN_AS_ORE.add(BlockTags.LAPIS_ORES);
        TAGS_SCAN_AS_ORE.add(BlockTags.REDSTONE_ORES);
    }

    public static final int HARMFUL_FLUID_WEIGHT = -10;
    public static final int COMMON_FLUID_WEIGHT = -5;
    public static final Object2IntMap<Fluid> FLUID_WEIGHTS = new Object2IntOpenHashMap<>();

    static {
        FLUID_WEIGHTS.put(Fluids.LAVA, HARMFUL_FLUID_WEIGHT);
        FLUID_WEIGHTS.put(Fluids.FLOWING_LAVA, HARMFUL_FLUID_WEIGHT);
        FLUID_WEIGHTS.put(Fluids.WATER, COMMON_FLUID_WEIGHT);
        FLUID_WEIGHTS.put(Fluids.FLOWING_WATER, COMMON_FLUID_WEIGHT);
    }

    public static void startRenderOresAround(Player player, BlockPos pos, int range) {
        var fakeField = opentc4$getOrCreateCachedObjectFrom(player, RenderOreFakeFields.class, RenderOreFakeFields::new);
        var positions = fakeField.positions;
        positions.clear();
        var mutablePos = pos.mutable();
        var level = player.level();
        fakeField.scanAtTick = player.tickCount;
        fakeField.scanAtLevel = level.dimension().location();
        for (int xOffset = -range; xOffset <= range; xOffset++) {
            for (int zOffset = -range; zOffset <= range; zOffset++) {
                for (int yOffset = -range; yOffset <= range; yOffset++) {
                    mutablePos.setWithOffset(pos, xOffset, yOffset, zOffset);
                    var state = level.getBlockState(mutablePos);
                    var fluidState = state.getFluidState();
                    if (!fluidState.isEmpty()) {
                        int fluidWeight = FLUID_WEIGHTS.getInt(fluidState.getType());
                        if (fluidWeight != 0) {
                            positions.add(mutablePos, fluidWeight);
                        }
                    }
                    for (var tag : TAGS_SCAN_AS_ORE) {
                        if (state.is(tag)) {
                            var i = state.getBlock().asItem();
                            if (i == Items.AIR) {
                                positions.add(mutablePos, 0);
                            } else {
                                positions.add(mutablePos, ItemBasicAspectGetter.getBasicAspects(i, level.isClientSide).visSize());
                            }
                            break;
                        }
                    }
                }
            }
        }
//        System.out.println(positions);
        positions.sortByWeight();
    }

    public static final BiFunction<ResourceLocation, Boolean, RenderType>
            TC_ENTITY_TRANSLUCENT_RENDERTYPE_GEN = Util.memoize(
            ((resourceLocation, boolean_) -> {
                RenderType.CompositeState compositeState = RenderType.CompositeState.builder()
                        .setShaderState(RENDERTYPE_ENTITY_TRANSLUCENT_SHADER)
                        .setTextureState(new RenderStateShard.TextureStateShard(resourceLocation, false, false))
                        .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                        .setCullState(NO_CULL)
                        .setLightmapState(LIGHTMAP)
                        .setOverlayState(OVERLAY)
                        .setDepthTestState(NO_DEPTH_TEST)
                        .createCompositeState(boolean_);
                return RenderType.create("thaumcraft_entity_translucent", DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, true, true, compositeState);
            })
    );
    public static void renderElementalPickaxeInfo(float tickDelta, PoseStack poseStack, MultiBufferSource bufferSource) {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return;
        }
        var fakeField = opentc4$getOrCreateCachedObjectFrom(player, RenderOreFakeFields.class, RenderOreFakeFields::new);
        if (!Objects.equals(fakeField.scanAtLevel, player.level().dimension().location())) {
            return;
        }
        var scannedAtTick = fakeField.scanAtTick;
        var tickPassed = player.tickCount - scannedAtTick + tickDelta;
        var positions = fakeField.positions;
        if (positions.isEmpty()) {
            return;
        }
        float alpha = 0;
        if (tickPassed < FADE_IN_TIME) {
            alpha = tickPassed / FADE_IN_TIME;
        }
        else if (tickPassed >= FADE_IN_TIME && tickPassed <= FADE_OUT_TIME) {
            alpha = 1;
        }
        else if (tickPassed > FADE_OUT_TIME) {
            alpha = 1.0F - (tickPassed - FADE_OUT_TIME) / 5.0F;
        }
        if (alpha <= 0) {
            return;
        }
        var playerPos = player.position();
        var mutable = new BlockPos.MutableBlockPos();
        var firstWeight = positions.get(mutable, 0);
        poseStack.pushPose();
        int lastWeight = firstWeight;
        var vc = bufferSource.getBuffer(
                firstWeight < 0 ? FLUID_RENDER_TYPE : BLOCK_RENDER_TYPE
        );
        for (int i = 0; i < positions.size(); i++) {
            int weight = positions.get(mutable, i);

            if (lastWeight < 0 && weight > 0) {
                vc = bufferSource.getBuffer(
                        BLOCK_RENDER_TYPE
                );
            }
            lastWeight = weight;

            float distMultiplier = (float) (1.0F - (playerPos.distanceToSqr(
                    mutable.getX() + 0.5F, mutable.getY() + 0.5F, mutable.getZ() + 0.5F
            ) / 128/*(8sqrt2)^2*/));
            var currentAlpha = alpha * distMultiplier;
            if (currentAlpha <= 0) {
                continue;
            }
            var scale = weight / 7.0F;

            if (weight < 0) {
                if (weight == HARMFUL_FLUID_WEIGHT) {
                    drawSpecialBlockOverlay(vc, poseStack, mutable, tickDelta, 0xff5a01, currentAlpha);
                } else {
                    drawSpecialBlockOverlay(vc, poseStack, mutable, tickDelta, 0x3cd4fc, currentAlpha);
                }
            } else {
                drawPickScannedObject(vc, poseStack, mutable, tickDelta, currentAlpha, ((tickPassed % 32F) / 32F), scale);
            }

//            if (value == -5) {
//            } else if (value == -10) {
//                this.
//            } else if (value >= 0) {
//                GL11.glPushMatrix();
//                GL11.glEnable(GL11.GL_BLEND);
//                GL11.glBlendFunc(770, 1);
//                GL11.glAlphaFunc(516, 0.003921569F);
//                GL11.glDisable(2884);
//                UtilsFX.bindTexture(TileNodeRenderer.nodetex);
//
//                GL11.glAlphaFunc(516, 0.1F);
//                GL11.glDisable(GL11.GL_BLEND);
//                GL11.glEnable(2884);
//                GL11.glPopMatrix();
//            }
        }
        poseStack.popPose();
    }

    public static final RenderType FLUID_RENDER_TYPE = TC_ENTITY_TRANSLUCENT_RENDERTYPE_GEN.apply(
            new ResourceLocation(OpenTC4.MOD_ID, "textures/block/warded/wardedglass.png"),true
    );
    public static final RenderType BLOCK_RENDER_TYPE = TC_ENTITY_TRANSLUCENT_RENDERTYPE_GEN.apply(TextureAtlas.LOCATION_PARTICLES,true);

    public static void drawSpecialBlockOverlay(
            VertexConsumer vc, PoseStack poseStack, BlockPos mutable,
            float partialTicks, @RGBColor int color, float alpha
    ) {
        var cam = Minecraft.getInstance().gameRenderer.getMainCamera();
        var camPos = cam.getPosition();
        float renderAtX = (float) (mutable.getX() + 0.5F - camPos.x);
        float renderAtY = (float) (mutable.getY() + 0.5F - camPos.y);
        float renderAtZ = (float) (mutable.getZ() + 0.5F - camPos.z);
        var r = Color.getRedFromRGB(color) / 255.0F;
        var g = Color.getGreenFromRGB(color) / 255.0F;
        var b = Color.getBlueFromRGB(color) / 255.0F;

        var m4f = poseStack.last().pose();
        for (var dir : Direction.values()) {
            float currentRenderX = renderAtX + dir.getStepX() * 0.5F;
            float currentRenderY = renderAtY + dir.getStepY() * 0.5F;
            float currentRenderZ = renderAtZ + dir.getStepZ() * 0.5F;
            float v1 = 0, v2 = 0, v3 = 0;
            float vn1 = 0, vn2 = 0, vn3 = 0;
            if (dir.getStepX() != 0) {
                v1 = 0;
                v2 = 0.5F;
                v3 = 0;
                vn1 = 0;
                vn2 = 0.0F;
                vn3 = 0.5F;
            } else if (dir.getStepY() != 0) {
                v1 = 0.5F;
                v2 = 0;
                v3 = 0;
                vn1 = 0;
                vn2 = 0.0F;
                vn3 = 0.5F;
            } else if (dir.getStepZ() != 0) {
                v1 = 0.5F;
                v2 = 0;
                v3 = 0;
                vn1 = 0;
                vn2 = 0.5F;
                vn3 = 0;
            }

            renderAtPositionWithExpanded(
                    vc, m4f,
                    currentRenderX, currentRenderY, currentRenderZ,
                    v1,v2,v3,
                    vn1,vn2,vn3,
                    dir.getStepX(), dir.getStepY(), dir.getStepZ(),
                    0,1,0,1,
                    r, g, b, alpha,
                    LightTexture.FULL_BRIGHT
            );
        }
    }

    public static void drawPickScannedObject(
            VertexConsumer vc, PoseStack poseStack, BlockPos mutable,
            float partialTicks, float alpha, float percent, float size
    ) {
        var texture = getSpriteWithPercent(NODE_BURST, percent);
        if (texture == null) {
            return;
        }
        var cam = Minecraft.getInstance().gameRenderer.getMainCamera();
        var camPos = cam.getPosition();
        float renderAtX = (float) (mutable.getX() + 0.5F - camPos.x);
        float renderAtY = (float) (mutable.getY() + 0.5F - camPos.y);
        float renderAtZ = (float) (mutable.getZ() + 0.5F - camPos.z);
        float expandWithX1, expandWithY1, expandWithZ1;
        float expandWithX2, expandWithY2, expandWithZ2;
        //inlined vector-cross-based expand
        {
            float pickXtoCross = 0;
            float pickYtoCross = 1;
            float pickZtoCross = 0;
            var renderVecLength = Math.sqrt(renderAtX * renderAtX + renderAtY * renderAtY + renderAtZ * renderAtZ);
            var renderPosNormalizedX = renderAtX/renderVecLength;
            var renderPosNormalizedY = renderAtY/renderVecLength;
            var renderPosNormalizedZ = renderAtZ/renderVecLength;
            if (renderPosNormalizedX * renderPosNormalizedX + (renderPosNormalizedY - 1) * (renderPosNormalizedY - 1) + renderPosNormalizedZ * renderPosNormalizedZ < 10E-6) {
                pickXtoCross = 0;
                pickYtoCross = 0;
                pickZtoCross = 1;
            }
            expandWithX1 = renderAtY * pickZtoCross - renderAtZ * pickYtoCross;
            expandWithY1 = -(renderAtX * pickZtoCross - renderAtZ * pickXtoCross);
            expandWithZ1 = renderAtX * pickYtoCross - renderAtY * pickXtoCross;
            expandWithX2 = renderAtY * expandWithZ1 - renderAtZ * expandWithY1;
            expandWithY2 = -(renderAtX * expandWithZ1 - renderAtZ * expandWithX1);
            expandWithZ2 = renderAtX * expandWithY1 - renderAtY * expandWithX1;
            double expandWithLen1 = Math.sqrt(expandWithX1 * expandWithX1 + expandWithY1 * expandWithY1 + expandWithZ1 * expandWithZ1);
            double expandWithLen2 = Math.sqrt(expandWithX2 * expandWithX2 + expandWithY2 * expandWithY2 + expandWithZ2 * expandWithZ2);
            expandWithX1 = (float) (expandWithX1 / expandWithLen1);
            expandWithY1 = (float) (expandWithY1 / expandWithLen1);
            expandWithZ1 = (float) (expandWithZ1 / expandWithLen1);
            expandWithX2 = (float) (expandWithX2 / expandWithLen2);
            expandWithY2 = (float) (expandWithY2 / expandWithLen2);
            expandWithZ2 = (float) (expandWithZ2 / expandWithLen2);
        }
        var pose = poseStack.last().pose();
        float scaleSmall = 0.2F * size;
        float scaleBig = 0.5F * size;
        renderAtPositionWithExpanded(
                vc, pose,
                renderAtX, renderAtY, renderAtZ,
                expandWithX1 * scaleSmall, expandWithY1 * scaleSmall, expandWithZ1 * scaleSmall,
                expandWithX2 * scaleSmall, expandWithY2 * scaleSmall, expandWithZ2 * scaleSmall,
                -renderAtX, -renderAtY, -renderAtZ,
                texture.getU0(), texture.getU1(), texture.getV0(), texture.getV1(),
                0xaa / 255F, 0xaa / 255F, 0x11 / 255F, alpha,
                LightTexture.FULL_BRIGHT
        );
        renderAtPositionWithExpanded(
                vc, pose,
                renderAtX, renderAtY, renderAtZ,
                expandWithX1 * scaleBig, expandWithY1 * scaleBig, expandWithZ1 * scaleBig,
                expandWithX2 * scaleBig, expandWithY2 * scaleBig, expandWithZ2 * scaleBig,
                -renderAtX, -renderAtY, -renderAtZ,
                texture.getU0(), texture.getU1(), texture.getV0(), texture.getV1(),
                0xaa / 255F, 0x11 / 255F, 0x22 / 255F, alpha,
                LightTexture.FULL_BRIGHT
        );
    }

    //format:block
    public static void renderAtPositionWithExpanded(
            VertexConsumer vc,
            Matrix4f pose,
            float renderAtX, float renderAtY, float renderAtZ,
            float expandWithX1, float expandWithY1, float expandWithZ1,
            float expandWithX2, float expandWithY2, float expandWithZ2,
            float normalX, float normalY, float normalZ,
            float u0, float u1, float v0, float v1,
            float r, float g, float b, float a, int light
    ) {

        vc.vertex(
                        pose,
                        renderAtX + (-expandWithX1 - expandWithX2), renderAtY + (-expandWithY1 - expandWithY2), renderAtZ + (-expandWithZ1 - expandWithZ2)
                )
                .color(r, g, b, a)
                .uv(u0, v0)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(normalX, normalY, normalZ)
                .endVertex();

        vc.vertex(
                        pose,
                        renderAtX + (-expandWithX1 + expandWithX2), renderAtY + (-expandWithY1 + expandWithY2), renderAtZ + (-expandWithZ1 + expandWithZ2)
                )
                .color(r, g, b, a)
                .uv(u0, v1)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(normalX, normalY, normalZ)
                .endVertex();

        vc.vertex(
                        pose,
                        renderAtX + (+expandWithX1 + expandWithX2), renderAtY + (+expandWithY1 + expandWithY2), renderAtZ + (+expandWithZ1 + expandWithZ2)
                )
                .color(r, g, b, a)
                .uv(u1, v1)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(normalX, normalY, normalZ)
                .endVertex();

        vc.vertex(
                        pose,
                        renderAtX + (+expandWithX1 - expandWithX2), renderAtY + (+expandWithY1 - expandWithY2), renderAtZ + (+expandWithZ1 - expandWithZ2)
                )
                .color(r, g, b, a)
                .uv(u1, v0)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(light)
                .normal(normalX, normalY, normalZ)
                .endVertex();
    }
}
