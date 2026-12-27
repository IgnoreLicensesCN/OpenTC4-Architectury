package thaumcraft.client.gui.thaumonomicon.researchrenders.predication;

import com.mojang.serialization.Codec;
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

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public interface IResearchDisplayPredication {
    Map<ResourceLocation, Codec<? extends IResearchDisplayPredication>>
            REGISTERED_TYPES = new ConcurrentHashMap<>();
    Codec<IResearchDisplayPredication> DISPATCH_CODEC = ResourceLocation.CODEC.dispatch(
            IResearchDisplayPredication::type,
            REGISTERED_TYPES::get
    );

    static void initPageDebug() {
        ReferredPredication.initPageDebug();
    }

    ResourceLocation type();

    boolean entityPassesPredication(LivingEntity livingEntity);

    static void init() {
        {
            REGISTERED_TYPES.put(
                    AlwaysSamePredication.TYPE,
                    AlwaysSamePredication.CODEC
            );
            REGISTERED_TYPES.put(
                    ResearchDisplayPredicationOr.TYPE,
                    ResearchDisplayPredicationOr.CODEC
            );
            REGISTERED_TYPES.put(
                    ResearchDisplayPredicationAnd.TYPE,
                    ResearchDisplayPredicationAnd.CODEC
            );
            REGISTERED_TYPES.put(
                    ResearchDisplayPredicationNot.TYPE,
                    ResearchDisplayPredicationNot.CODEC
            );
        }
        {
            REGISTERED_TYPES.put(
                    ResearchUnlockedPredication.TYPE,
                    ResearchUnlockedPredication.CODEC
            );
            REGISTERED_TYPES.put(
                    ScannedPredication.TYPE,
                    ScannedPredication.CODEC
            );
            REGISTERED_TYPES.put(
                    UnlockedAspectPredication.TYPE,
                    UnlockedAspectPredication.CODEC
            );
        }
        {
            REGISTERED_TYPES.put(
                    AtWorldPredication.TYPE,
                    AtWorldPredication.CODEC
            );
            REGISTERED_TYPES.put(
                    BedWorksPredication.TYPE,
                    BedWorksPredication.CODEC
            );
            REGISTERED_TYPES.put(
                    DayPredication.TYPE,
                    DayPredication.CODEC
            );
            REGISTERED_TYPES.put(
                    HaveFixedTimePredication.TYPE,
                    HaveFixedTimePredication.CODEC
            );
            REGISTERED_TYPES.put(
                    MoonIndexPredication.TYPE,
                    MoonIndexPredication.CODEC
            );
            REGISTERED_TYPES.put(
                    RespawnAnchorWorksPredication.TYPE,
                    RespawnAnchorWorksPredication.CODEC
            );
        }
        REGISTERED_TYPES.put(
                ReferredPredication.TYPE,
                ReferredPredication.CODEC
        );
        ReferredPredication.init();
    }
}
