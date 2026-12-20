package thaumcraft.client.renderers.block;

import com.linearity.opentc4.client.BakedQuadCachedBakedModel;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import com.linearity.opentc4.mixinattachments.client.clientbe.InfusionMatrixBlockEntityClientAccessor;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ParticleStatus;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.BlockModelShaper;
import net.minecraft.client.renderer.block.ModelBlockRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.PositionalRandomFactory;
import org.apache.commons.lang3.ArrayUtils;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.blocks.crafted.infusion.InfusionMatrixBlock;
import thaumcraft.common.blocks.crafted.infusion.InfusionMatrixSmallCubeBlock;
import thaumcraft.common.tiles.crafted.infusion.InfusionMatrixBlockEntity;

import java.util.ArrayList;
import java.util.List;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static net.minecraft.util.Mth.TWO_PI;
import static thaumcraft.client.renderers.RenderConsts.DEG_35_RAD;
import static thaumcraft.client.renderers.RenderConsts.DEG_45_RAD;
import static thaumcraft.common.blocks.ThaumcraftBlocks.Registry.SUPPLIER_INFUSION_MATRIX_CUBE;

public class InfusionMatrixRenderer implements BlockEntityRenderer<InfusionMatrixBlockEntity> {

    public InfusionMatrixRenderer(BlockEntityRendererProvider.Context context) {
    }

    public static class PeriodicFakeRandomSource implements RandomSource {
        private final RandomSource[] forks;
        private int forkIndex = 0;
        private final PositionalRandomFactory[] positionals;
        private int positionalIndex = 0;
        int elementNumberIndex = 0;
        private final int[] elements;
        public void refreshWith(RandomSource source){
            for (int i = 0; i < forks.length; i++) {
                forks[i] = source.fork();
            }
            for (int i = 0; i < positionals.length; i++) {
                positionals[i] = source.forkPositional();
            }
            for (int i = 0; i < elements.length; i++) {
                elements[i] = i;
            }
            ArrayUtils.shuffle(elements);
        }
        public PeriodicFakeRandomSource(RandomSource preGenData){
            this(preGenData,8,8,64);
        }
        public PeriodicFakeRandomSource(RandomSource preGenData,int forkNums,int forkPositionalNums,int elementNums){
            forks = new RandomSource[forkNums];
            positionals = new PositionalRandomFactory[forkPositionalNums];
            elements = new int[elementNums];
            refreshWith(preGenData);
        }
        @Override
        public RandomSource fork() {
            var result = forks[forkIndex];
            forkIndex++;
            forkIndex %= forks.length;
            return result;
        }

        @Override
        public PositionalRandomFactory forkPositional() {
            var result = positionals[positionalIndex];
            positionalIndex++;
            positionalIndex %= positionals.length;
            return result;
        }

        @Override
        public void setSeed(long l) {
        }

        @Override
        public int nextInt() {
            var result = elements[elementNumberIndex];
            elementNumberIndex += 1;
            elementNumberIndex %= elements.length;
            result %= elements.length;
            return result;
        }

        @Override
        public int nextInt(int i) {
            if (i == 0){
                return nextInt();
            }
            return nextInt() % i;
        }

        @Override
        public long nextLong() {
            return nextInt();
        }

        @Override
        public boolean nextBoolean() {
            return nextInt() % 2 == 0;
        }

        @Override
        public float nextFloat() {
            return nextInt()/(float)elements.length;
        }

        @Override
        public double nextDouble() {
            return nextFloat();
        }

        @Override
        public double nextGaussian() {
            return nextDouble();
        }
    }

    public static class InfusionMatrixRenderInfoFakeField implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<InfusionMatrixBlockEntity> {
        private @Nullable BakedModel cubeModelLit = null;
        private @Nullable BakedModel cubeModelNotLit = null;

        public final List<BakedModel> litCache = new ArrayList<>(8);
        public final List<BakedModel> notLitCache = new ArrayList<>(8);
        public final float[][] randomFloatsUsed = new float[FULL_PARTICLE_COUNT][];
        public final boolean shouldChangeRotation;

        {
            RandomSource randomSource = RandomSource.create(System.identityHashCode(this));
            for (int i = 0; i < FULL_PARTICLE_COUNT; i++) {
                randomFloatsUsed[i] = new float[]{
                        (float) (randomSource.nextFloat() * 4 * Math.PI),
                        (float) (randomSource.nextFloat() * 4 * Math.PI),
                        (float) (randomSource.nextFloat() * 4 * Math.PI),
                        (float) (randomSource.nextFloat() * 2 * Math.PI),
                        randomSource.nextFloat() * 20.0F + 5.0F,
                        randomSource.nextFloat() * 2.0F + 1,
                };
            }
            shouldChangeRotation = randomSource.nextBoolean();
        }

        public final BlockState smallCubeLitState = SUPPLIER_INFUSION_MATRIX_CUBE.get().defaultBlockState().setValue(
                InfusionMatrixSmallCubeBlock.LIT,
                true
        );
        public final BlockState smallCubeNotLitState = SUPPLIER_INFUSION_MATRIX_CUBE.get().defaultBlockState().setValue(
                InfusionMatrixSmallCubeBlock.LIT,
                false
        );

        public void checkAndResetModel() {
            BlockModelShaper modelShaper = Minecraft.getInstance().getModelManager().getBlockModelShaper();
            var cubeModelLit = modelShaper.getBlockModel(
                    smallCubeLitState
            );
            var cubeModelNotLit = modelShaper.getBlockModel(
                    smallCubeNotLitState
            );
            if (cubeModelLit != this.cubeModelLit || cubeModelNotLit != this.cubeModelNotLit) {
                this.cubeModelLit = cubeModelLit;
                this.cubeModelNotLit = cubeModelNotLit;
                litCache.clear();
                notLitCache.clear();
                RandomSource randomSourceLit = RandomSource.create(System.identityHashCode(this));//maybe we should change into arg create instantly?
                RandomSource randomSourceNotLit = RandomSource.create(System.identityHashCode(this));
                var currentRandomLit = new PeriodicFakeRandomSource(randomSourceLit);
                var currentRandomNotLit = new PeriodicFakeRandomSource(randomSourceNotLit);
                for (int i = 0; i < 8; i++) {
                    var cachedLit = new BakedQuadCachedBakedModel(cubeModelLit);
                    var cachedNotLit = new BakedQuadCachedBakedModel(cubeModelNotLit);
                    for (var dir : Direction.values()) {
                        cachedLit.getQuads(smallCubeLitState, dir, currentRandomLit);
                        cachedLit.getQuads(null, dir, currentRandomLit);
                        cachedNotLit.getQuads(smallCubeNotLitState, dir, currentRandomNotLit);
                        cachedNotLit.getQuads(null, dir, currentRandomNotLit);
                    }
                    cachedLit.getQuads(smallCubeLitState, null, currentRandomLit);
                    cachedLit.getQuads(null, null, currentRandomLit);
                    cachedNotLit.getQuads(smallCubeNotLitState, null, currentRandomNotLit);
                    cachedNotLit.getQuads(null, null, currentRandomNotLit);
                    litCache.add(cachedLit);
                    notLitCache.add(cachedNotLit);
                    currentRandomLit.refreshWith(randomSourceLit);
                    currentRandomNotLit.refreshWith(randomSourceNotLit);
                }
            }
        }
    }

    @Override
    public void render(
            InfusionMatrixBlockEntity be,
            float pTicks,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int i, int j) {
        var fakeField = opentc4$getOrCreateCachedObjectFrom(
                be,
                InfusionMatrixRenderInfoFakeField.class,
                InfusionMatrixRenderInfoFakeField::new
        );

        fakeField.checkAndResetModel();
        var selfLit = false;
        var tickCtx = ((InfusionMatrixBlockEntityClientAccessor) be).opentc4$getClientTickContext();
        if (be.getLevel() != null) {
            selfLit = be.getBlockState().getValue(InfusionMatrixBlock.LIT);
        }

        poseStack.pushPose();
        var player = Minecraft.getInstance().player;
        float ticks = pTicks + (player == null ? 0 : player.tickCount) + (System.identityHashCode(be) % 16);

        poseStack.translate(0.5,0.5,0.5);
        float startUp = tickCtx.getStartUp();
        if (selfLit) {
            var pose = poseStack.last().pose();
//            final var toCenterConst = 0.25F;
//            poseStack.translate(toCenterConst * startUp, toCenterConst * startUp, toCenterConst * startUp);//to center
            pose.rotateY((ticks % 360.0F) * Mth.DEG_TO_RAD * startUp);
            pose.rotateX(DEG_35_RAD * startUp);
            pose.rotateZ(DEG_45_RAD * startUp);
//            poseStack.translate(-toCenterConst * startUp, -toCenterConst * startUp, -toCenterConst * startUp);//to center
        }

        float instabilityForCalc = Math.min(
                6.0F, 1.0F + (float) be.getInstability() * 0.66F
                        * ((float) Math.min(tickCtx.getCraftCount(), 50) / 50.0F)
        );
        ModelBlockRenderer modelRenderer = Minecraft.getInstance().getBlockRenderer().getModelRenderer();
        var vc = multiBufferSource.getBuffer(RenderType.translucent());

        for (int cubeIndexX = 0; cubeIndexX < 2; cubeIndexX++) {
            for (int cubeIndexY = 0; cubeIndexY < 2; cubeIndexY++) {
                for (int cubeIndexZ = 0; cubeIndexZ < 2; cubeIndexZ++) {
                    float litOffsetX, litOffsetY, litOffsetZ;
                    if (selfLit) {
                        litOffsetX = (float) (Math.sin((ticks + (float) ((cubeIndexX) * 10)) /
                                ((fakeField.shouldChangeRotation ? 13F : 15F) - instabilityForCalc / 2.0F)
                        )
                                * 0.01F * startUp * instabilityForCalc
                        );
                        litOffsetY = (float) (Math.sin((ticks + (float) ((cubeIndexY) * 10)) /
                                (14.0F - instabilityForCalc / 2.0F)) * 0.01F * startUp * instabilityForCalc);
                        litOffsetZ = (float) (Math.sin(
                                (ticks + (float) ((cubeIndexZ) * 10)) / (
                                        (fakeField.shouldChangeRotation ? 15F : 13F) - instabilityForCalc / 2.0F)
                        ) * 0.01F * startUp * instabilityForCalc
                        );//so it's not so triple?
                    } else {
                        litOffsetX = litOffsetY = litOffsetZ = 0;
                    }
                    int cubeOffsetByIndexX, cubeOffsetByIndexY, cubeOffsetByIndexZ;

                    cubeOffsetByIndexX = cubeIndexX == 0 ? -1 : 1;
                    cubeOffsetByIndexY = cubeIndexY == 0 ? -1 : 1;
                    cubeOffsetByIndexZ = cubeIndexZ == 0 ? -1 : 1;
                    {
                        poseStack.pushPose();
                        poseStack.translate(
                                litOffsetX + cubeOffsetByIndexX * 0.25F,
                                litOffsetY + cubeOffsetByIndexY * 0.25F,
                                litOffsetZ + cubeOffsetByIndexZ * 0.25F
                        );

                        poseStack.scale(0.45F, 0.45F, 0.45F);
                        final var offsetBackConst = -0.5;
                        poseStack.translate(offsetBackConst,offsetBackConst,offsetBackConst);//put it back
                        int modelIndex = cubeIndexZ * 4 + cubeIndexY * 2 + cubeIndexX;
                        modelRenderer.renderModel(
                                poseStack.last(),
                                vc,
                                selfLit ? fakeField.smallCubeLitState : fakeField.smallCubeNotLitState,
                                selfLit ? fakeField.litCache.get(modelIndex) : fakeField.notLitCache.get(modelIndex),
                                1, 1, 1, i, j
                        );

                        poseStack.popPose();
                    }
                }
            }
        }

        poseStack.popPose();
        if (be.isCrafting()) {
            drawHalo(
                    be, pTicks, poseStack, multiBufferSource, i, j);
        }
    }

    public static final int FULL_PARTICLE_COUNT = 20;

    public static final RenderType ADDITIVE_HALO = RenderType.create(
            "infusion_matrix_halo",
            DefaultVertexFormat.POSITION_COLOR,
            VertexFormat.Mode.TRIANGLES,
            256, // 缓冲区大小
            false, // 是否影响区块/半透明排序
            true,  // 是否做半透明排序
            RenderType.CompositeState.builder()
                    .setShaderState(RenderStateShard.POSITION_COLOR_SHADER)
                    .setTransparencyState(RenderStateShard.LIGHTNING_TRANSPARENCY) // 或自定义 SRC_ALPHA + ONE
                    .setWriteMaskState(RenderStateShard.COLOR_WRITE) // 相当于 glDepthMask(false)
                    .setCullState(RenderStateShard.NO_CULL) // 相当于 glDisable(2884)，想双面可见就用它
                    .createCompositeState(false)
    );

    private void drawHalo(
            InfusionMatrixBlockEntity be,
            float pTicks,
            PoseStack poseStack,
            MultiBufferSource multiBufferSource,
            int i, int j
    ) {

        var fakeField = opentc4$getOrCreateCachedObjectFrom(be, InfusionMatrixRenderInfoFakeField.class, InfusionMatrixRenderInfoFakeField::new);
        var tickCtx = ((InfusionMatrixBlockEntityClientAccessor) be).opentc4$getClientTickContext();
        poseStack.pushPose();
        poseStack.translate(0.5, 0.5, 0.5);
        ParticleStatus status = Minecraft.getInstance().options.particles().get();
        int q = switch (status) {
            case ALL -> FULL_PARTICLE_COUNT;
            case DECREASED -> FULL_PARTICLE_COUNT / 2;
            case MINIMAL -> FULL_PARTICLE_COUNT / 4;
        };
        float count = tickCtx.getCraftCount() + pTicks;
//        Tessellator tessellator = Tessellator.instance;
//        RenderHelper.disableStandardItemLighting();
        float f1 = count / 500.0F;
        float f3 = 0.9F;
//        float f2 = 0.0F;
//        GL11.glDisable(3553);
//        GL11.glShadeModel(7425);
//        GL11.glEnable(GL11.GL_BLEND);
//        GL11.glBlendFunc(770, 1);
//        GL11.glDisable(3008);
//        GL11.glEnable(2884);
//        GL11.glDepthMask(false);
        poseStack.pushPose();
        var p = poseStack.last().pose();
        var vc = multiBufferSource.getBuffer(ADDITIVE_HALO);
        for (int t = 0; t < q; ++t) {
            {
                p.rotateX(fakeField.randomFloatsUsed[t][0]);
                p.rotateY(fakeField.randomFloatsUsed[t][1]);
                p.rotateZ(fakeField.randomFloatsUsed[t][2]);
            }
            {
                p.rotateZ(fakeField.randomFloatsUsed[t][3] * 360.0F + f1 * TWO_PI);
            }
//            tessellator.startDrawing(6);
            float fa = fakeField.randomFloatsUsed[t][4]/* + f2 * 10.0F*/;
            float f4 = fakeField.randomFloatsUsed[t][5]/* + f2 * 2.0F*/;
            fa /= 20.0F / (Math.min(count, 50) / 50.0F);
            f4 /= 20.0F / (Math.min(count, 50) / 50.0F);


            vc.vertex(
                    p, 0, 0, 0
            ).color(1, 1, 1, 1).endVertex();
            vc.vertex(
                    p, -0.866F * f4, fa, -0.5F * f4
            ).color(0.8f, 0, 1, 0.5F).endVertex();
            vc.vertex(
                    p, 0.866F * f4, fa, -0.5F * f4
            ).color(0.8f, 0, 1, 0.5F).endVertex();
            vc.vertex(
                    p, 0, fa, f4
            ).color(0.8f, 0, 1, 0.5F).endVertex();
            vc.vertex(
                    p, -0.866F * f4, fa, -0.5F * f4
            ).color(0.8f, 0, 1, 0.5F).endVertex();
            vc.vertex(
                    p, 0, 0, 0
            ).color(1, 1, 1, 1).endVertex();
        }

        poseStack.popPose();
//        GL11.glDepthMask(true);
//        GL11.glDisable(2884);
//        GL11.glDisable(GL11.GL_BLEND);
//        GL11.glShadeModel(7424);
//        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
//        GL11.glEnable(3553);
//        GL11.glEnable(3008);
//        RenderHelper.enableStandardItemLighting();
//        GL11.glBlendFunc(770, 771);
        poseStack.popPose();
    }
}
