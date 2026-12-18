package thaumcraft.client.renderers.item;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.mixin.client.accessors.ItemRendererAccessor;
import com.linearity.opentc4.mixin.client.accessors.ModelManagerAccessor;
import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.lwjgl.opengl.GL11;
import thaumcraft.client.lib.UtilsFXMigrated;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusItem;
import thaumcraft.common.items.wands.wandtypes.WandCastingItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

import static net.minecraft.world.item.ItemDisplayContext.GUI;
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
            Item item, Map<Item, ResourceLocation> computeMap, Function<String, String> itemPathToModelPath
    ) {
        if (item == null) {
            return null;
        }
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
        return modelmanagerMap.get(modelID);
    }

    private BakedModel missing = null;

    @Override
    public boolean render(Context context) {
        var stack = context.itemStack;
        if (stack.getItem() instanceof WandCastingItem wandCastingItem) {
            var components = wandCastingItem.getWandComponents(stack);
            Item cap = null, rod = null, focus = null;
            for (var component : components) {
                if (component.is(WAND_ROD) || component.is(STAFF_ROD)) {
                    rod = component.getItem();
                }
                if (component.is(WAND_CAP)) {
                    cap = component.getItem();
                }
                if (component.getItem() instanceof IWandFocusItem<?>) {
                    focus = component.getItem();
                }
            }
            var rodModel = computeModel(rod, rodModelIDs, this::getRodPathFromItemPath);
            var capTopModel = computeModel(cap, capTopModelIDs, this::getCapTopPathFromItemPath);
            var capBottomModel = computeModel(cap, capBottomModelIDs, this::getCapBottomPathFromItemPath);
            var focusModel = computeModel(focus, capBottomModelIDs, this::getFocusPathFromItemPath);


            var light = context.light;
            var overlay = context.overlay;
            var poseStack = context.poseStack;
            var consumer = context.multiBufferSource.getBuffer(RENDER_TYPE);
            var renderer = this.getItemRenderer();
            if (missing == null) {
                missing = Minecraft.getInstance().getModelManager().getMissingModel();
            }

            preRenderComponents(context);
            renderRod(rodModel, renderer, stack, light, overlay, poseStack, consumer, context);
            renderCapTop(capTopModel, renderer, stack, light, overlay, poseStack, consumer, context);
            renderCapBottom(capBottomModel, renderer, stack, light, overlay, poseStack, consumer, context);
            renderFocus(focusModel, renderer, stack, light, overlay, poseStack, consumer, context);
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
            BakedModel model, ItemRendererAccessor renderer, ItemStack stack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, Context context) {
        if (model != null && model != missing) {
            renderer.opentc4$renderModelLists(model, stack, light, overlay, poseStack, consumer);
        }
        if (shouldRenderRuneForRod(context) && Minecraft.getInstance().player != null) {
            poseStack.pushPose();
            for(int rot = 0; rot < 4; ++rot) {
                float tickCount = Minecraft.getInstance().getFrameTime() + Minecraft.getInstance().player.tickCount +  (System.identityHashCode(stack)%16);
                poseStack.mulPose(Axis.YP.rotationDegrees(90));

                for(int a = 0; a < 14; ++a) {
                    int rune = (a + rot * 3) % 16;
                    this.drawRune(context,0.36F + a * 0.14F, -0.01F, -0.08, rune, tickCount*1.5F);
                }
            }
            poseStack.popPose();
        }
    }

    //maybe...you can get your idea?
    protected boolean shouldRenderRuneForRod(Context context){
        return false;
    }

    protected void renderCapTop(
            BakedModel model, ItemRendererAccessor renderer, ItemStack stack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, Context context) {
        if (model != null && model != missing) {
            renderer.opentc4$renderModelLists(model, stack, light, overlay, poseStack, consumer);
        }
//        else {
//            var modelmanagerMap = ((ModelManagerAccessor)Minecraft.getInstance().getModelManager()).opentc4$bakedRegistry();
//            if (doLog/* && modelmanagerMap.get(modelID) == null*/){
//                doLog = false;
//                System.out.println("current:"/* + modelID.toString()*/ + stack);
//                System.out.println(modelmanagerMap.keySet().stream().filter(r -> r.getPath().contains("sceptre")).toList());
//            }
//        }
    }

    protected void renderCapBottom(
            BakedModel model, ItemRendererAccessor renderer, ItemStack stack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, Context context) {
        if (model != null && model != missing) {
            renderer.opentc4$renderModelLists(model, stack, light, overlay, poseStack, consumer);
        }
    }

    protected void renderFocus(
            BakedModel model, ItemRendererAccessor renderer, ItemStack stack, int light, int overlay, PoseStack poseStack, VertexConsumer consumer, Context context) {
        if (model != null && model != missing) {
            renderer.opentc4$renderModelLists(model, stack, light, overlay, poseStack, consumer);
        }
    }

    public static final List<RenderType> RUNE_RENDER_TYPES = new ArrayList<>(16);
    static {
        for (int i=0;i<16;i+=1){
            RUNE_RENDER_TYPES.add(RenderType.entityTranslucent(new ResourceLocation(OpenTC4.MOD_ID,"textures/particle/wandrune/script_"+i+".png")));
        }
    }


    protected void drawRune(Context context, double x, double y, double z, int rotIndex, float tickCount) {
        var poseStack = context.poseStack;
        poseStack.pushPose();

//        UtilsFXMigrated.bindTexture("textures/misc/script.png");
        float r = MathHelper.sin( (tickCount + rotIndex * 5) / 5.0F) * 0.1F + 0.88F;
        float g = MathHelper.sin( (tickCount + rotIndex * 5) / 7.0F) * 0.1F + 0.63F;
        float alpha = MathHelper.sin( (tickCount + rotIndex * 5) / 10.0F) * 0.2F;

        poseStack.mulPose(Axis.ZP.rotationDegrees(90));
        poseStack.translate(x, y, z);
        var consumer = context.multiBufferSource.getBuffer(RUNE_RENDER_TYPES.get(rotIndex % RUNE_RENDER_TYPES.size()));
        float u0 = 0;
        float u1 = 1;
        float v0 = 0.0F;
        float v1 = 1.0F;
        float x1 = 0.06F + (alpha / 40.0F);
        float y1 = 0.06F + (alpha / 40.0F);
        var m4f = poseStack.last().pose();
        vertexSubmitPartNewEntity(
                consumer,m4f,
                -x1,-y1, 0.0F,
                u0, v0,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );
        vertexSubmitPartNewEntity(
                consumer,m4f,
                -x1,y1, 0.0F,
                u0, v1,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );
        vertexSubmitPartNewEntity(
                consumer,m4f,
                x1,y1, 0.0F,
                u1, v1,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );
        vertexSubmitPartNewEntity(
                consumer,m4f,
                x1,-y1, 0.0F,
                u1, v0,
                r, g, 0.2F, alpha + 0.6F,
                0, 0, 1
        );

        context.multiBufferSource.getBuffer(RENDER_TYPE);
        poseStack.popPose();
    }
}
