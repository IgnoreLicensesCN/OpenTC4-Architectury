package thaumcraft.client.renderers.item;

import com.linearity.opentc4.client.BakedQuadCachedBakedModel;
import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
import com.linearity.opentc4.mixin.client.accessors.ModelManagerAccessor;
import com.linearity.opentc4.mixin.client.accessors.ParticleEngineAccessor;
import com.linearity.opentc4.mixinattachments.BakedQuadCachedItem;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandComponentsOwnerItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static net.minecraft.world.item.ItemDisplayContext.GUI;
import static thaumcraft.client.fx.migrated.Particles.WAND_RUNE;
import static thaumcraft.client.lib.UtilsFXMigrated.vertexSubmitPartBlock;
import static thaumcraft.client.lib.UtilsFXMigrated.vertexSubmitPartNewEntity;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.*;

//TODO:fix
public abstract class AbstractWandCastingItemRenderer extends ItemRenderListener {

    public AbstractWandCastingItemRenderer(int weight) {
        super(weight);
    }


    private final Map<Item, ResourceLocation> rodModelIDs = new ConcurrentHashMap<>();
    private final Map<Item, ResourceLocation> capTopModelIDs = new ConcurrentHashMap<>();
    private final Map<Item, ResourceLocation> capBottomModelIDs = new ConcurrentHashMap<>();
    private final Map<Item, ResourceLocation> focusModelIDs = new ConcurrentHashMap<>();

    protected String getRodPathFromItemPath(String itemPath) {
        return "models/misc/wand_rods/" + itemPath + "/wand_rod.json";
    }

    protected String getCapTopPathFromItemPath(String itemPath) {
        return "models/misc/wand_caps/" + itemPath + "/wand_cap_top.json";
    }

    protected String getCapBottomPathFromItemPath(String itemPath) {
        return "models/misc/wand_caps/" + itemPath + "/wand_cap_bottom.json";
    }

    protected String getFocusPathFromItemPath(String itemPath) {
        return "models/misc/wand_focus/" + itemPath + "/wand_focus.json";
    }

    protected static final RenderType RENDER_TYPE = RenderType.translucent();
    private final boolean doLog = true;

    private static String pathIfNotPresent(ResourceLocation itemID, Function<String, String> pathMapping) {
        return pathMapping.apply(itemID.toString());
    }

    private BakedModel computeModel(
            ItemStack stack, Map<Item, ResourceLocation> computeMap, Function<String, String> itemPathToModelPath
    ) {
        if (stack == null || stack.isEmpty()) {
            return null;
        }
        var item = stack.getItem();
        var modelID = computeMap.get(item);
        if (modelID == null) {
            ResourceLocation itemID = item.arch$registryName();
            modelID = new ResourceLocation(
                    itemID.getNamespace(),
                    itemPathToModelPath.apply(itemID.getPath())
            );
            computeMap.put(item, modelID);
        }
        var modelmanagerMap = ((ModelManagerAccessor) Minecraft.getInstance().getModelManager()).opentc4$bakedRegistry();
        var got = modelmanagerMap.get(modelID);

        if (got != null && stack.getItem() instanceof BakedQuadCachedItem cached && cached.shouldCacheBakedQuad()
                && !(got instanceof BakedQuadCachedBakedModel)) {
            got = new BakedQuadCachedBakedModel(got);
            modelmanagerMap.put(modelID, got);
        }

        return got;
    }

    private BakedModel missing = null;

    private static class WandComponentsFakeFields implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<ItemStack>{
        public ItemStack rodStack = ItemStack.EMPTY;
        public ItemStack capStack = ItemStack.EMPTY;
        public BakedModel capTopBaked = null;
        public BakedModel capBottomBaked = null;
        public BakedModel rodBaked = null;
        public boolean initedRodAndCap = false;
        public void refresh(ItemStack stack,AbstractWandCastingItemRenderer renderer) {
            if (!initedRodAndCap){
                if (stack.getItem() instanceof IWandComponentsOwnerItem componentsOwnerItem){
                    var components = componentsOwnerItem.getWandComponents(stack);
                    for (var component : components) {
                        if (component.is(WAND_ROD) || component.is(STAFF_ROD)) {
                            rodStack = component;
                        }
                        if (component.is(WAND_CAP)) {
                            capStack = component;
                        }
                    }
                    rodBaked = renderer.computeModel(rodStack, renderer.rodModelIDs, renderer::getRodPathFromItemPath);
                    capTopBaked = renderer.computeModel(capStack, renderer.capTopModelIDs, renderer::getCapTopPathFromItemPath);
                    capBottomBaked = renderer.computeModel(capStack, renderer.capBottomModelIDs, renderer::getCapBottomPathFromItemPath);
                }
                initedRodAndCap = true;
            }
            if (stack.getItem() instanceof IWandFocusEngineItem engine && engine.canApplyFocus()){
                focus = engine.getFocusItemStack(stack);
                focusBaked = renderer.computeModel(focus, renderer.capBottomModelIDs, renderer::getFocusPathFromItemPath);
            }
        }
        public ItemStack focus = ItemStack.EMPTY;
        public BakedModel focusBaked = null;
    }
    @Override
    public boolean render(Context context) {
        var stack = context.itemStack;
        if (!stack.isEmpty()/*stack.getItem() instanceof WandCastingItem*/) {
            var fakeField = opentc4$getOrCreateCachedObjectFrom(stack,WandComponentsFakeFields.class,WandComponentsFakeFields::new);
            fakeField.refresh(stack,this);



            var light = context.light;
            var overlay = context.overlay;
            var poseStack = context.poseStack;
            var consumer = context.multiBufferSource.getBuffer(RENDER_TYPE);
            var renderer = this.getItemRenderer();
            if (missing == null) {
                missing = Minecraft.getInstance().getModelManager().getMissingModel();
            }

            preRenderComponents(context);
            renderRod(fakeField.rodBaked, renderer, fakeField.rodStack, light, overlay, poseStack, consumer, context);
            renderCapTop(fakeField.capTopBaked, renderer, fakeField.capStack, light, overlay, poseStack, consumer, context);
            renderCapBottom(fakeField.capBottomBaked, renderer, fakeField.capStack, light, overlay, poseStack, consumer, context);
            renderFocus(fakeField.focusBaked, renderer, fakeField.focus, light, overlay, poseStack, consumer, context);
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
        var type = context.itemDisplayContext;
        var firstPerson = type.firstPerson();
        var inInventory = type == GUI;
        poseStack.translate(0.0F, .625F, 0.0F);
        if (type == GUI) {
            poseStack.mulPose(Axis.ZP.rotationDegrees(45));
//            poseStack.translate(0.0F, -0.6F, 0.0F);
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
//        poseStack.translate(-0.5F, .0, 0.0F);
        //         if (wielder instanceof EntityPlayer && ((EntityPlayer) wielder).getItemInUse() != null) {
        //            float t = (float)((EntityPlayer)wielder).getItemInUseDuration() + pt;
        //            if (t > 3.0F) {
        //               t = 3.0F;
        //            }
        //
        //            GL11.glTranslated(0.0F, 1.0F, 0.0F);
        //            if (type != ItemRenderType.EQUIPPED_FIRST_PERSON) {
        //               GL11.glRotatef(33.0F, 0.0F, 0.0F, 1.0F);
        //            } else {
        //               GL11.glRotatef(10.0F, 1.0F, 0.0F, 0.0F);
        //               GL11.glRotatef(10.0F, 0.0F, 0.0F, 1.0F);
        //            }
        //
        //            GL11.glRotatef(60.0F * (t / 3.0F), -1.0F, 0.0F, 0.0F);
        //            if (wand.animation != ItemFocusBasic.WandFocusAnimation.WAVE && (wand.getFocus(item) == null
        //                    || wand.getFocus(item).getAnimation(focusStack) != ItemFocusBasic.WandFocusAnimation.WAVE)
        //            ) {
        //               if (wand.getFocus(item) != null && wand.getFocus(item).getAnimation(focusStack) == ItemFocusBasic.WandFocusAnimation.CHARGE) {
        //                  float wave = MathHelper.sin(((float) ((EntityPlayer) wielder).getItemInUseDuration() + pt) / 0.8F);
        //                  GL11.glRotatef(wave, 0.0F, 0.0F, 1.0F);
        //                  wave = MathHelper.sin(((float) ((EntityPlayer) wielder).getItemInUseDuration() + pt) / 0.7F);
        //                  GL11.glRotatef(wave, 1.0F, 0.0F, 0.0F);
        //               }
        //            } else {
        //               float wave = MathHelper.sin(((float)((EntityPlayer)wielder).getItemInUseDuration() + pt) / 10.0F) * 10.0F;
        //               GL11.glRotatef(wave, 0.0F, 0.0F, 1.0F);
        //               wave = MathHelper.sin(((float)((EntityPlayer)wielder).getItemInUseDuration() + pt) / 15.0F) * 10.0F;
        //               GL11.glRotatef(wave, 1.0F, 0.0F, 0.0F);
        //            }
        //
        //            GL11.glTranslated(0.0F, -1.0F, 0.0F);
        //         }
        //
        //         GL11.glEnable(GL11.GL_BLEND);
        //         GL11.glBlendFunc(770, 771);
    }

    protected void afterRenderComponents(Context context) {

        context.poseStack.popPose();
    }

    protected void renderRod(
            BakedModel model, ItemRendererAccessor renderer, ItemStack rodStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, Context context) {
        if (model != null && model != missing) {
            renderer.opentc4$renderModelLists(model, rodStack, light, overlay, poseStack, consumer);
        }
        if (shouldRenderRuneForRod(context) && Minecraft.getInstance().player != null) {
            var particleVC = context.multiBufferSource.getBuffer(RenderType.entityTranslucent(TextureAtlas.LOCATION_PARTICLES));
            poseStack.pushPose();
            var m4f = poseStack.last().pose();
            for(int rot = 0; rot < 4; ++rot) {
                float tickCount = Minecraft.getInstance().getFrameTime() + Minecraft.getInstance().player.tickCount +  (System.identityHashCode(rodStack)%16);
                m4f.rotateY(DEG_90_RAD);
                for(int a = 0; a < 14; ++a) {
                    int rune = (a + rot * 3) % 16;
                    this.drawRune(particleVC,context,0.36F + a * 0.14F, -0.01F, -0.08, rune, tickCount*1.5F);
                }
            }
            poseStack.popPose();
            context.multiBufferSource.getBuffer(RENDER_TYPE);
        }
    }

    //maybe...you can get your idea?
    protected boolean shouldRenderRuneForRod(Context context){
        return false;
    }

    protected void renderCapTop(
            BakedModel model, ItemRendererAccessor renderer, ItemStack capStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, Context context) {
        if (model != null && model != missing) {
            renderer.opentc4$renderModelLists(model, capStack, light, overlay, poseStack, consumer);
        }
//        else {
//            var modelmanagerMap = ((ModelManagerAccessor)Minecraft.getInstance().getModelManager()).opentc4$bakedRegistry();
//            if (doLog/* && modelmanagerMap.get(modelID) == null*/){
//                doLog = false;
//                System.out.println("current:"/* + modelID.toString()*/ + capStack);
//                System.out.println(modelmanagerMap.keySet().stream().filter(r -> r.getPath().contains("sceptre")).toList());
//            }
//        }
    }

    protected void renderCapBottom(
            BakedModel model, ItemRendererAccessor renderer, ItemStack capStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, Context context) {
        if (model != null && model != missing) {
            renderer.opentc4$renderModelLists(model, capStack, light, overlay, poseStack, consumer);
        }
    }

    protected void renderFocus(
            BakedModel model, ItemRendererAccessor renderer, ItemStack focusStack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, Context context) {
        if (model != null && model != missing) {
            renderer.opentc4$renderModelLists(model, focusStack, light, overlay, poseStack, consumer);
        }
    }

    private static final float DEG_90_RAD = (float)Math.toRadians(90);
    //call RenderType.entityTranslucent() first
    protected void drawRune(VertexConsumer particleVC,Context context, double x, double y, double z, int rotIndex, float tickCount) {
        var got = (ParticleEngine.MutableSpriteSet)((ParticleEngineAccessor)Minecraft.getInstance().particleEngine).opentc4$getSpriteSets().get(WAND_RUNE);
        if (got == null || got.sprites.isEmpty()){
            return;
        }
        var currentSprite = got.sprites.get(rotIndex %got.sprites.size());
        var u0 = currentSprite.getU0();
        var u1 = currentSprite.getU1();
        var v0 = currentSprite.getV0();
        var v1 = currentSprite.getV1();

        var poseStack = context.poseStack;
        poseStack.pushPose();


//        UtilsFXMigrated.bindTexture("textures/misc/script.png");
        float r = MathHelper.sin( (tickCount + rotIndex * 5) / 5.0F) * 0.1F + 0.88F;
        float g = MathHelper.sin( (tickCount + rotIndex * 5) / 7.0F) * 0.1F + 0.63F;
        float alpha = MathHelper.sin( (tickCount + rotIndex * 5) / 10.0F) * 0.2F;

        var m4f = poseStack.last().pose();
        m4f.rotateZ(DEG_90_RAD).translate((float)x, (float)y, (float)z);
        float x1 = 0.06F + (alpha / 40.0F);
        float y1 = 0.06F + (alpha / 40.0F);
        vertexSubmitPartNewEntity(
                particleVC,m4f,
                -x1,-y1, 0.0F,
                u0, v0,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );
        vertexSubmitPartNewEntity(
                particleVC,m4f,
                -x1,y1, 0.0F,
                u0, v1,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );
        vertexSubmitPartNewEntity(
                particleVC,m4f,
                x1,y1, 0.0F,
                u1, v1,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );
        vertexSubmitPartNewEntity(
                particleVC,m4f,
                x1,-y1, 0.0F,
                u1, v0,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );

        poseStack.popPose();
    }
}
