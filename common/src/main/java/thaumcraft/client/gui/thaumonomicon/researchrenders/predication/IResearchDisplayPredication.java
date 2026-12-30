package thaumcraft.client.gui.thaumonomicon.researchrenders.predication;

import com.linearity.opentc4.utils.jsonparse.GsonDispatcher;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.completeness.AlwaysSamePredication;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.completeness.ResearchDisplayPredicationAnd;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.completeness.ResearchDisplayPredicationNot;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.completeness.ResearchDisplayPredicationOr;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.researchandscanned.ResearchUnlockedPredication;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.researchandscanned.ScannedPredication;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.researchandscanned.UnlockedAspectPredication;
import thaumcraft.client.gui.thaumonomicon.researchrenders.predication.world.*;

public interface IResearchDisplayPredication extends GsonDispatcher.ResourceLocationTypeOwner {
    GsonDispatcher<IResearchDisplayPredication> DISPATCHER =
            new GsonDispatcher<>(IResearchDisplayPredication.class);

    static void initPageDebug() {
        ReferredPredication.initPageDebug();
    }

    @Override
    ResourceLocation opentc4$type();

    boolean entityPassesPredication(LivingEntity livingEntity);

    static void init() {
        {
            DISPATCHER.register(
                    AlwaysSamePredication.TYPE,
                    AlwaysSamePredication.class
            );
            DISPATCHER.register(
                    ResearchDisplayPredicationOr.TYPE,
                    ResearchDisplayPredicationOr.class
            );
            DISPATCHER.register(
                    ResearchDisplayPredicationAnd.TYPE,
                    ResearchDisplayPredicationAnd.class
            );
            DISPATCHER.register(
                    ResearchDisplayPredicationNot.TYPE,
                    ResearchDisplayPredicationNot.class
            );
        }
        {
            DISPATCHER.register(
                    ResearchUnlockedPredication.TYPE,
                    ResearchUnlockedPredication.class
            );
            DISPATCHER.register(
                    ScannedPredication.TYPE,
                    ScannedPredication.class
            );
            DISPATCHER.register(
                    UnlockedAspectPredication.TYPE,
                    UnlockedAspectPredication.class
            );
        }
        {
            DISPATCHER.register(
                    AtWorldPredication.TYPE,
                    AtWorldPredication.class
            );
            DISPATCHER.register(
                    BedWorksPredication.TYPE,
                    BedWorksPredication.class
            );
            DISPATCHER.register(
                    DayPredication.TYPE,
                    DayPredication.class
            );
            DISPATCHER.register(
                    HaveFixedTimePredication.TYPE,
                    HaveFixedTimePredication.class
            );
            DISPATCHER.register(
                    MoonIndexPredication.TYPE,
                    MoonIndexPredication.class
            );
            DISPATCHER.register(
                    RespawnAnchorWorksPredication.TYPE,
                    RespawnAnchorWorksPredication.class
            );
        }
        DISPATCHER.register(
                ReferredPredication.TYPE,
                ReferredPredication.class
        );
        ReferredPredication.init();
    }
}
