package thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.recipe.multiblock;


import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.blockmatch.IBlockMatcher;
import com.linearity.opentc4.recipeclean.blockmatch.IStateToShowOwner;
import com.linearity.opentc4.recipeclean.blockmatch.SimpleBlockMatcher;
import com.linearity.opentc4.recipeclean.blockmatch.SimpleFluidMatcher;
import com.linearity.opentc4.utils.collectionlike.Class2FunctionInputMap;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import com.linearity.opentc4.utils.jsonparse.annotations.NoJsonSerialization;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.Alignment;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.BlockRenderLikeItemElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ItemStackElement;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.renderelements.ResearchPageRenderableElement;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.function.Supplier;

import static thaumcraft.api.listeners.wand.WandInteractAtBlockPosEvent.DefaultImpl.*;
import static thaumcraft.common.multiparts.constructmatch.MultipartMatcherImpls.*;

@AllArgsConstructor
@NoArgsConstructor
public class MultiblockPageElementByIDNotFull extends MultiblockPageElement {
    @NoJsonSerialization
    private SimplePair<CentiVisList<?>, ResearchPageRenderableElement[][][]> toRender = null;
    private ResourceLocation id = null;
    public static final Map<ResourceLocation, Supplier<SimplePair<CentiVisList<?>, ResearchPageRenderableElement[][][]>>>
            RENDERABLES_REGISTERED = new ConcurrentHashMap<>();

    public static final Class2FunctionInputMap<ResearchPageRenderableElement> RENDERABLE_GETTER =
            new Class2FunctionInputMap<>();

    static {
        RENDERABLE_GETTER.put(
                SimpleBlockMatcher.class,
                m -> new BlockRenderLikeItemElement(
                        List.of(((Block) m).defaultBlockState()),
                        Alignment.NONE,
                        Alignment.NONE,
                        true
                )
        );
        RENDERABLE_GETTER.put(
                IStateToShowOwner.class,
                owner -> new BlockRenderLikeItemElement(
                        owner.statesToShow(),
                        Alignment.NONE,
                        Alignment.NONE,
                        true
                )
        );
    }

    @SuppressWarnings("unchecked")
    public static ResearchPageRenderableElement[][][] parseRenderablesForMatchers(IBlockMatcher[][][] matchers) {
        int maxY = matchers.length;
        int maxX = 0;
        int maxZ = 0;
        for (var matchersInY : matchers) {
            maxX = Math.max(maxX, matchersInY.length);
            for (var matchersInXY : matchersInY) {
                maxZ = Math.max(maxZ, matchersInXY.length);
            }
        }
        ResearchPageRenderableElement[][][] parsed =
                new ResearchPageRenderableElement[maxY][maxX][maxZ];
        for (int y = 0; y < matchers.length; y++) {
            var matcherInY = matchers[y];
            for (int x = 0; x < matcherInY.length; x++) {
                var matcherInXY = matcherInY[x];
                for (int z = 0; z < matcherInXY.length; z++) {
                    var matcher = matcherInXY[z];
                    if (matcher == null) {
                        continue;
                    }
                    if (matcher instanceof SimpleFluidMatcher simpleFluidMatcher
                            && simpleFluidMatcher.getFluid().getBucket() instanceof Item item
                            && item != Items.AIR
                    ) {
                        var e = new ItemStackElement(
                                item.getDefaultInstance(),
                                Alignment.NONE,
                                Alignment.NONE,
                                true
                        );
                        parsed[y][x][z] = e;
                    } else if (RENDERABLE_GETTER.getOrTryCast(matcher.getClass())
                            instanceof Function<? extends IBlockMatcher, ResearchPageRenderableElement> f
                            && ((Function<IBlockMatcher, ResearchPageRenderableElement>) f).apply(
                            matcher)
                            instanceof ResearchPageRenderableElement element
                    ) {
                        parsed[y][x][z] = element;
                    } else {
                        OpenTC4.RESOURCE_MANAGER_LOGGER.warn(
                                "skipped not supported matcher:{}",
                                matcher,
                                new Exception()
                        );
                    }
                }
            }
        }
        return parsed;
    }

    static {
        RENDERABLES_REGISTERED.put(
                new ResourceLocation(OpenTC4.MOD_ID, "infernal_furnace"),
                () -> new SimplePair<>(
                        INFERNAL_FURNACE_COST,
                        parseRenderablesForMatchers(INFERNAL_FURNACE_CONSTRUCT_MATCHER.matchers())
                )
        );
        RENDERABLES_REGISTERED.put(
                new ResourceLocation(OpenTC4.MOD_ID, "infusion_altar"),
                () -> new SimplePair<>(
                        INFUSION_ALTAR_COST,
                        parseRenderablesForMatchers(INFUSION_ALTAR_CONSTRUCT_MATCHER.matchers())
                )
        );
        RENDERABLES_REGISTERED.put(
                new ResourceLocation(OpenTC4.MOD_ID, "advanced_alchemical_furnace"),
                () -> new SimplePair<>(
                        ADVANCED_ALCHEMICAL_FURNACE_COST,
                        parseRenderablesForMatchers(ADVANCED_ALCHEMICAL_FURNACE_CONSTRUCT_MATCHER.matchers())
                )
        );
        RENDERABLES_REGISTERED.put(
                new ResourceLocation(OpenTC4.MOD_ID, "node_jar"),
                () -> new SimplePair<>(
                        NODE_JAR_COST,
                        parseRenderablesForMatchers(NODE_JAR_CONSTRUCT_MATCHER.matchers())
                )
        );
        RENDERABLES_REGISTERED.put(
                new ResourceLocation(OpenTC4.MOD_ID, "thaumatorium"),
                () -> new SimplePair<>(
                        THAUMATORIUM_COST,
                        parseRenderablesForMatchers(THAUMATORIUM_CONSTRUCT_MATCHER.matchers())
                )
        );
    }

    protected @NotNull SimplePair<CentiVisList<?>, ResearchPageRenderableElement[][][]> initAndGetToRender() {
        if (toRender == null) {
            if (id == null) {
                toRender = EMPTY_RENDERABLES;
                return toRender;
            }
            var got = RENDERABLES_REGISTERED.get(id);
            if (got == null) {
                OpenTC4.RESOURCE_MANAGER_LOGGER.warn(
                        "Could not find registered multipart renderables for id {}",
                        id,
                        new Exception()
                );
                toRender = EMPTY_RENDERABLES;
                return toRender;
            }
            toRender = got.get();
        }
        return toRender;
    }

    @Override
    protected ResearchPageRenderableElement[][][] getBlocksToRender() {
        return initAndGetToRender().b();
    }

    @Override
    protected CentiVisList<?> getCentiVisCost() {
        return initAndGetToRender().a();
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "multiblock_by_id");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
