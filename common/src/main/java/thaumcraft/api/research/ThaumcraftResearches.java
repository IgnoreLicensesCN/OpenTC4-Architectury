package thaumcraft.api.research;

import thaumcraft.api.research.impl.alchemy.BathSaltsResearch;
import thaumcraft.api.research.impl.basics.*;
import thaumcraft.api.research.impl.basics.introduction.*;
import thaumcraft.api.research.impl.eldritch.EldritchMajorResearch;
import thaumcraft.api.research.impl.eldritch.EldritchMinorResearch;
import thaumcraft.api.research.impl.eldritch.FocusPrimalResearch;
import thaumcraft.api.research.impl.eldritch.PrimePearlResearch;
import thaumcraft.api.research.impl.thaumaturgy.BasicThaumaturgyResearch;


public class ThaumcraftResearches {
    public static final AspectIntroducingResearch ASPECTS = new AspectIntroducingResearch();
    public static final PechIntroducingResearch PECH = new PechIntroducingResearch();
    public static final NodesIntroducingResearch NODES = new NodesIntroducingResearch();
    public static final WarpIntroducingResearch WARP = new WarpIntroducingResearch();
    public static final KnowledgeFragmentIntroducingResearch KNOWFRAG = new KnowledgeFragmentIntroducingResearch();
    public static final ThaumonomiconIntroducingResearch THAUMONOMICON = new ThaumonomiconIntroducingResearch();
    public static final OreIntroducingResearch ORE = new OreIntroducingResearch();
    public static final PlantIntroducingResearch PLANT = new PlantIntroducingResearch();
    public static final EnchantIntroducingResearch ENCHANT = new EnchantIntroducingResearch();
    public static final ResearchIntroducingResearch RESEARCH_BASIC = new ResearchIntroducingResearch();

    public static final ResearchExpertiseResearch RESEARCH_EXPERTISE = new ResearchExpertiseResearch();//RESEARCHER1
    public static final DeconstructorResearch DECONSTRUCTOR = new DeconstructorResearch();
    public static final ResearchMasteryResearch RESEARCH_MASTERY = new ResearchMasteryResearch();//RESEARCHER2
    public static final ResearchDupeResearch RESEARCH_DUPE = new ResearchDupeResearch();

    public static final NodePreserveResearch NODE_PRESERVE = new NodePreserveResearch();
    public static final NodeTakeItAllResearch NODE_TAKE_IT_ALL = new NodeTakeItAllResearch();//NODETAPPER1
    public static final NodeJarResearch NODE_JAR = new NodeJarResearch();
    public static final MasterNodeTrappingResearch MASTER_NODE_TRAPPING = new MasterNodeTrappingResearch();//NODETAPPER2

    public static final CrimsonResearch CRIMSON = new CrimsonResearch();
    //=========end basics=========
    public static final BathSaltsResearch BATH_SALTS = new BathSaltsResearch();

    public static final FocusPrimalResearch FOCUS_PRIMAL = new FocusPrimalResearch();
    public static final ResearchItem ENTER_OUTER = ;
    public static final ResearchItem PRIME_PEARL_NODE_CONTROL = ;
    public static final EldritchMinorResearch ELDRITCH_MINOR = new EldritchMinorResearch();
    public static final EldritchMajorResearch ELDRITCH_MAJOR = new EldritchMajorResearch();
    public static final PrimePearlResearch PRIME_PEARL = new PrimePearlResearch();

    public static final ResearchItem FOCAL_MANIPULATION = ;
    public static final ResearchItem SCEPTRE_CRAFTING = ;
    public static final BasicThaumaturgyResearch BASIC_THAUMATURGY = new BasicThaumaturgyResearch() ;
    public static final ResearchItem STAFF_CRAFTING = ;
    public static final ResearchItem VAMPIRE_BATS = ;


    public static void init() {


    }
}
