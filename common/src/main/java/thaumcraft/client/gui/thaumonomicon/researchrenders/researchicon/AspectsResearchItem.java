package thaumcraft.client.gui.thaumonomicon.researchrenders.researchicon;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.AspectRenderableResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.IRenderableResearchPage;
import thaumcraft.client.gui.thaumonomicon.researchrenders.pages.LeftRightPairedPage;

import java.util.ArrayList;
import java.util.List;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;

public class AspectsResearchItem extends ThaumcraftRenderableResearchItem {

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "aspect_research_item");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }

    public static class RenderableAspectPagesFakeField implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<LivingEntity> {
        public int aspectNumberJoined = 0;
        public List<LeftRightPairedPage> pagesResult = new ArrayList<>();
        public List<IRenderableResearchPage> parent = List.of();
        public List<IRenderableResearchPage> out = List.of();

        public List<IRenderableResearchPage> refreshAndRebuildFor(
                LivingEntity living,
                List<IRenderableResearchPage> parentPages
        ) {
            var info = ResearchAndScannedInfo.getFromLiving(living);
            if (info == null) {
                return parentPages;
            }
            boolean shouldRebuild = false;
            if (info.owningResearchAspect.size() != aspectNumberJoined) {
                pagesResult.clear();
                int i = 0;
                LeftRightPairedPage paired = null;
                AspectRenderableResearchPage pageL = null;
                AspectRenderableResearchPage pageR = null;
                for (var aspectPair : info.owningResearchAspect) {
                    int tempIndex = i % 6;
                    if (tempIndex == 0) {
                        paired = null;
                    }
                    if (paired == null) {
                        paired = new LeftRightPairedPage();
                        pageL = new AspectRenderableResearchPage();
                        pageR = new AspectRenderableResearchPage();
                        paired.setLeftPage(pageL);
                        paired.setRightPage(pageR);
                        pagesResult.add(paired);
                    }
                    if (tempIndex == 0 || tempIndex == 1 || tempIndex == 2) {
                        pageL.aspects.add(aspectPair.left());
                    } else {
                        pageR.aspects.add(aspectPair.left());
                    }
                    i += 1;
                }
                shouldRebuild = true;
            }
            if (parentPages != parent) {
                parent = parentPages;
                shouldRebuild = true;
            }
            if (shouldRebuild) {
                out = ImmutableList.copyOf(Iterables.concat(parent, pagesResult));
            }
            return out;
        }
    }

    @Override
    public @NotNull List<IRenderableResearchPage> getPagesRemapped() {
        var player = Minecraft.getInstance().player;
        if (player == null) {
            return super.getPagesRemapped();
        }
        return opentc4$getOrCreateCachedObjectFrom(
                player,
                RenderableAspectPagesFakeField.class,
                RenderableAspectPagesFakeField::new
        )
                .refreshAndRebuildFor(
                        player,
                        super.getPagesRemapped()
                );//TODO:Modify(add discovered aspects inside)
    }
}
