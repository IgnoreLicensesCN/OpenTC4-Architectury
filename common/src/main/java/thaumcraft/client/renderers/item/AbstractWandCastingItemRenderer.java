package thaumcraft.client.renderers.item;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.mixin.client.accessors.ParticleEngineAccessor;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.client.renderers.waveanimation.IRenderableWandWaveAnimation;
import thaumcraft.common.items.abstracts.IRenderableComponentItem;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandComponentsOwnerItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;
import thaumcraft.common.items.wands.render.waveanimations.AbstractWandWaveAnimation;
import thaumcraft.common.items.wands.render.waveanimations.IDefaultWandWaveAnimationOwnerItem;
import thaumcraft.common.items.wands.render.waveanimations.ThaumcraftWandWaveAnimations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getCachedObjectFrom;
import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static net.minecraft.world.item.ItemDisplayContext.GUI;
import static thaumcraft.client.fx.migrated.Particles.WAND_RUNE_R90;
import static thaumcraft.client.lib.UtilsFXMigrated.vertexSubmitPartNewEntity;
import static thaumcraft.client.renderers.ThaumcraftRenderers.LAST_RELOAD_MODEL_TIMESTAMP;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.*;

public abstract class AbstractWandCastingItemRenderer extends ItemRenderListener {

    public AbstractWandCastingItemRenderer(int weight) {
        super(weight);
    }

    public static final ResourceLocation TYPE_WAND_FOCUS =
            new ResourceLocation(OpenTC4.MOD_ID, "wand_focus");
    public static final ResourceLocation TYPE_STAFF_FOCUS =
            new ResourceLocation(OpenTC4.MOD_ID, "staff_focus");
    public static final ResourceLocation TYPE_WAND_CAP_TOP =
            new ResourceLocation(OpenTC4.MOD_ID, "wand_cap_top");
    public static final ResourceLocation TYPE_WAND_CAP_BOTTOM =
            new ResourceLocation(OpenTC4.MOD_ID, "wand_cap_bottom");
    public static final ResourceLocation TYPE_STAFF_CAP_TOP =
            new ResourceLocation(OpenTC4.MOD_ID, "staff_cap_top");
    public static final ResourceLocation TYPE_STAFF_CAP_BOTTOM =
            new ResourceLocation(OpenTC4.MOD_ID, "staff_cap_bottom");
    public static final ResourceLocation TYPE_SCEPTRE_CAP_TOP =
            new ResourceLocation(OpenTC4.MOD_ID, "sceptre_cap_top");
    public static final ResourceLocation TYPE_SCEPTRE_CAP_BOTTOM =
            new ResourceLocation(OpenTC4.MOD_ID, "sceptre_cap_bottom");
    public static final ResourceLocation TYPE_WAND_ROD =
            new ResourceLocation(OpenTC4.MOD_ID, "wand_rod");
//staff rods are unique items so didnt here

    public static final RenderType WAND_COMPONENT_RENDER_TYPE = RenderType.translucent();
    private final boolean doLog = true;

    private BakedModel missing = null;

    public ResourceLocation getRodType() {
        return TYPE_WAND_ROD;
    }

    public ResourceLocation getCapTopType() {
        return TYPE_WAND_CAP_TOP;
    }

    public ResourceLocation getCapBottomType() {
        return TYPE_WAND_CAP_BOTTOM;
    }

    public ResourceLocation getWandFocusType() {
        return TYPE_WAND_FOCUS;
    }

    private static class WandComponentsFakeFields implements IExtendableFakeField<ItemStack> {
        public boolean initedRodAndCap = false;
        private int refreshTimes = 0;
        public List<RenderableComponentInfo> ensuredRenderable = new ArrayList<>(4);
        protected long lastReloadTimestamp = Integer.MIN_VALUE;

        @Override
        public boolean canExtendTo(ItemStack from, ItemStack to) {
            Item fromItem = from.getItem();
            Item toItem = to.getItem();
            if (fromItem != toItem) {
                return false;
            }
            if (!(fromItem instanceof IWandComponentsOwnerItem componentsOwnerItem)) return false;
            return Objects.equals(
                    componentsOwnerItem.getWandComponents(from).stream().map(ItemStack::getItem).collect(
                            Collectors.toSet()),
                    componentsOwnerItem.getWandComponents(to).stream().map(ItemStack::getItem).collect(
                            Collectors.toSet())
            );
        }

        public void refresh(ItemStack stack, AbstractWandCastingItemRenderer renderer) {
            var gotLastReloadTimestampFromOuter = LAST_RELOAD_MODEL_TIMESTAMP.get();
            if (initedRodAndCap) {
                if (lastReloadTimestamp != gotLastReloadTimestampFromOuter) {
                    initedRodAndCap = false;
                }
            }
            if (!initedRodAndCap) {
                lastReloadTimestamp = gotLastReloadTimestampFromOuter;
                if (stack.getItem() instanceof IWandComponentsOwnerItem componentsOwnerItem) {
                    ItemStack rodStack = ItemStack.EMPTY;
                    ItemStack capStack = ItemStack.EMPTY;
                    var components = componentsOwnerItem.getWandComponents(stack);
                    for (var component : components) {
                        if (component.is(WAND_ROD) || component.is(STAFF_ROD)) {
                            rodStack = component;
                        }
                        if (component.is(WAND_CAP)) {
                            capStack = component;
                        }
                    }
                    if (rodStack.getItem() instanceof IRenderableComponentItem renderable) {
                        ensuredRenderable.add(new RenderableComponentInfo(
                                renderable,
                                rodStack,
                                stack,
                                renderer.getRodType()
                        ));
                    }
                    if (capStack.getItem() instanceof IRenderableComponentItem renderable) {
                        ensuredRenderable.add(new RenderableComponentInfo(
                                renderable,
                                capStack,
                                stack,
                                renderer.getCapTopType()
                        ));
                        ensuredRenderable.add(new RenderableComponentInfo(
                                renderable,
                                capStack,
                                stack,
                                renderer.getCapBottomType()
                        ));
                    }
                }
                initedRodAndCap = true;
            }
            if ((refreshTimes %= 10) == 0) {
                if (stack.getItem() instanceof IWandFocusEngineItem engine && engine.canApplyFocus(stack)) {
                    focus = engine.getFocusItemStack(stack);
                    if (focus.getItem() instanceof IRenderableComponentItem renderable) {
                        focusBaked =
                                renderable.opentc4$getBakedModel(focus, stack, TYPE_WAND_FOCUS);
                    } else {
                        focusBaked = null;
                    }
                }
            }
            refreshTimes++;
        }

        public ItemStack focus = ItemStack.EMPTY;
        public BakedModel focusBaked = null;
    }

    @Override
    public boolean render(Context context) {
        var stack = context.itemStack;
        if (!stack.isEmpty()/*stack.getItem() instanceof WandCastingItem*/) {
            var fakeField = opentc4$getOrCreateCachedObjectFrom(
                    stack,
                    WandComponentsFakeFields.class,
                    WandComponentsFakeFields::new
            );
            fakeField.refresh(stack, this);

            var light = context.light;
            var overlay = context.overlay;
            var poseStack = context.poseStack;
            var consumer = context.multiBufferSource.getBuffer(WAND_COMPONENT_RENDER_TYPE);
            var renderer = this.getItemRenderer();
            if (missing == null) {
                missing = Minecraft.getInstance().getModelManager().getMissingModel();
            }

            preRenderComponents(context);
            for (var renderInfo : fakeField.ensuredRenderable) {
                var model = renderInfo.model();
                if (model != null && model != missing) {
                    renderInfo.componentItem().opentc4$renderAsComponent(
                            model,
                            renderer,
                            renderInfo.componentStack(),
                            light,
                            overlay,
                            poseStack,
                            consumer,
                            renderInfo.renderType(),
                            context
                    );
                }
            }
            if (fakeField.focus.getItem() instanceof IRenderableComponentItem renderable) {
                renderable.opentc4$renderAsComponent(
                        fakeField.focusBaked,
                        renderer,
                        fakeField.focus,
                        light, overlay, poseStack, consumer, getWandFocusType(),
                        context
                );
            }
            afterRenderComponents(context);
        }
        return true;
    }

    protected boolean renderAsLongWand() {
        return false;
    }

    //default components fits well so you dont have to translate to make them in a line
    private static final float BASIC_SCALE = 0.7F;

    protected void preRenderComponents(Context context) {
        var poseStack = context.poseStack;
        poseStack.pushPose();
        if (context.itemDisplayContext != ItemDisplayContext.GUI){
            LivingEntity livingUsingWand = tryGetLivingUsingWand(context);
            AbstractWandWaveAnimation animation = tryGetWandWaveAnimationFrom(context,livingUsingWand);
            if (animation instanceof IRenderableWandWaveAnimation renderableAnimation && livingUsingWand != null) {
                renderableAnimation.opentc4$preRenderWaveAnimation(context,livingUsingWand);
            }
        }

        var type = context.itemDisplayContext;
        poseStack.translate(0.0F, .625F, 0.0F);
        if (type == GUI) {
            poseStack.mulPose(Axis.ZP.rotationDegrees(45));
        }
        if (renderAsLongWand()) {
            poseStack.translate(0.0F, 0.5F, 0.0F);
        }
        poseStack.mulPose(Axis.ZP.rotationDegrees(180.0F));
        if (type == GUI) {
            poseStack.translate(0.45F, 0, 0.0F);
        }
        poseStack.mulPose(Axis.YP.rotationDegrees(30));
        poseStack.scale(BASIC_SCALE, BASIC_SCALE, BASIC_SCALE);
    }

    private static @Nullable LivingEntity tryGetLivingUsingWand(Context context) {
        var fakeField = opentc4$getCachedObjectFrom(context.itemStack, ItemStackHeldByEntityFakeField.class);
        if (fakeField != null){
            return fakeField.holderRef.get();
        }
        return null;
    }
    private static @Nullable AbstractWandWaveAnimation tryGetWandWaveAnimationFrom(Context context,@Nullable LivingEntity livingUsingWand) {
        AbstractWandWaveAnimation animation = null;
        var stack = context.itemStack;
        if (livingUsingWand != null) {
            if (livingUsingWand.isUsingItem() && livingUsingWand.getUseItem() == stack) {
                var item = stack.getItem();
                animation = ThaumcraftWandWaveAnimations.CHARGE;
                if (stack.getItem() instanceof IDefaultWandWaveAnimationOwnerItem defaultWandWaveAnimationOwnerItem) {
                    animation = defaultWandWaveAnimationOwnerItem.getDefaultWandWaveAnimation(stack);
                }
                if (item instanceof IWandFocusEngineItem engineItem) {
                    if (engineItem.canApplyFocus(stack)) {
                        var focusStack = engineItem.getFocusItemStack(stack);
                        if (!focusStack.isEmpty() && focusStack.getItem() instanceof IWandFocusItem<?> focusItem) {
                            var overrideAnimation = focusItem.getWaveAnimation(focusStack,stack);
                            if (overrideAnimation != null){
                                animation = overrideAnimation;
                            }
                        }
                    }
                }
            }
        }
        return animation;
    }

    protected void afterRenderComponents(Context context) {
        context.poseStack.popPose();
        if (context.itemDisplayContext != ItemDisplayContext.GUI){
            LivingEntity livingUsingWand = tryGetLivingUsingWand(context);
            AbstractWandWaveAnimation animation =
                    tryGetWandWaveAnimationFrom(context, livingUsingWand);
            if (animation instanceof IRenderableWandWaveAnimation renderableAnimation && livingUsingWand != null) {
                renderableAnimation.opentc4$postRenderWaveAnimation(context, livingUsingWand);
            }
        }
    }

    public static final float DEG_90_RAD = (float) Math.toRadians(90);

    //call RenderType.entityTranslucent() first
    public static void drawWandRune(
            VertexConsumer particleVC,
            Context context,
            double x,
            double y,
            double z,
            int rotIndex,
            float tickCount
    ) {
        var got =
                (ParticleEngine.MutableSpriteSet) ((ParticleEngineAccessor) Minecraft.getInstance().particleEngine).opentc4$getSpriteSets().get(
                        WAND_RUNE_R90);
        if (got == null || got.sprites.isEmpty()) {
            return;
        }
        var currentSprite = got.sprites.get(rotIndex % got.sprites.size());
        var u0 = currentSprite.getU0();
        var u1 = currentSprite.getU1();
        var v0 = currentSprite.getV0();
        var v1 = currentSprite.getV1();

        var poseStack = context.poseStack;
        poseStack.pushPose();


//        UtilsFXMigrated.bindTexture("textures/misc/script.png");
        float r = MathHelper.sin((tickCount + rotIndex * 5) / 5.0F) * 0.1F + 0.88F;
        float g = MathHelper.sin((tickCount + rotIndex * 5) / 7.0F) * 0.1F + 0.63F;
        float alpha = MathHelper.sin((tickCount + rotIndex * 5) / 10.0F) * 0.2F;

        var m4f = poseStack.last().pose();
        m4f.rotateZ(DEG_90_RAD).translate((float) x, (float) y, (float) z);
        float x1 = 0.06F + (alpha / 40.0F);
        float y1 = 0.06F + (alpha / 40.0F);
        vertexSubmitPartNewEntity(
                particleVC, m4f,
                -x1, -y1, 0.0F,
                u0, v0,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );
        vertexSubmitPartNewEntity(
                particleVC, m4f,
                -x1, y1, 0.0F,
                u0, v1,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );
        vertexSubmitPartNewEntity(
                particleVC, m4f,
                x1, y1, 0.0F,
                u1, v1,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );
        vertexSubmitPartNewEntity(
                particleVC, m4f,
                x1, -y1, 0.0F,
                u1, v0,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );

        poseStack.popPose();
    }
}
