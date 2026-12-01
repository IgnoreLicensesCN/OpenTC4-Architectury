package thaumcraft.api.research.impl.basics;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedResearchWithParentsAndWarp;
import thaumcraft.api.research.interfaces.IResearchNoteCopyable;
import thaumcraft.api.research.interfaces.IThemedAspectOwnerResearch;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.RESEARCH_MASTERY;

public class ResearchDupeResearch
        extends ResearchNoteUnlockedResearchWithParentsAndWarp
    implements IThemedAspectOwnerResearch, IResearchNoteCopyable
{
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID, "research_mastery");

    public ResearchDupeResearch() {
        super(ID,
                3,
                List.of(RESEARCH_MASTERY.key),
                1);
    }
    private final AspectList<Aspect> aspects =
            UnmodifiableAspectList.of(
                    Aspects.MIND, 6,
                    Aspects.EXCHANGE, 3,
                    Aspects.SENSES, 3,
                    Aspects.GREED, 3,
                    Aspects.CRAFT, 3
            );
    private final Aspect themedAspect = Aspects.MIND;

    @Override
    public @NotNull("null->empty") Aspect getResearchThemedAspect() {
        return themedAspect;
    }

    @Override
    public AspectList<Aspect> getResearchGivenAspects() {
        return aspects;
    }

    @Override
    public boolean canPlayerCopyResearch(Player player) {
        return canPlayerResearch(player);
    }

    @Override
    public @UnmodifiableView AspectList<Aspect> getCopyResearchBaseAspects() {
        return aspects;
    }

}
