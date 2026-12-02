package thaumcraft.api.research;

import org.jetbrains.annotations.NotNull;
import thaumcraft.api.research.impl.alchemy.BathSaltsResearch;
import thaumcraft.api.research.impl.basics.*;
import thaumcraft.api.research.impl.basics.introduction.*;
import thaumcraft.api.research.impl.eldritch.EldritchMajorResearch;
import thaumcraft.api.research.impl.eldritch.EldritchMinorResearch;
import thaumcraft.api.research.impl.eldritch.FocusPrimalResearch;
import thaumcraft.api.research.impl.eldritch.PrimePearlResearch;
import thaumcraft.api.research.impl.thaumaturgy.focus.*;
import thaumcraft.api.research.impl.thaumaturgy.introduction.ThaumaturgyIntroducingResearch;
import thaumcraft.api.research.impl.thaumaturgy.wandcap.CopperWandCapResearch;
import thaumcraft.api.research.impl.thaumaturgy.wandcap.GoldWandCapResearch;
import thaumcraft.api.research.impl.thaumaturgy.wandcap.SilverWandCapResearch;
import thaumcraft.api.research.impl.thaumaturgy.wandcap.ThaumiumWandCapResearch;
import thaumcraft.api.research.impl.thaumaturgy.wandrod.*;


public class ThaumcraftResearches {
    public static @NotNull AspectIntroducingResearch ASPECTS = new AspectIntroducingResearch();
    public static @NotNull PechIntroducingResearch PECH = new PechIntroducingResearch();
    public static @NotNull NodesIntroducingResearch NODES = new NodesIntroducingResearch();
    public static @NotNull WarpIntroducingResearch WARP = new WarpIntroducingResearch();
    public static @NotNull KnowledgeFragmentIntroducingResearch KNOWFRAG = new KnowledgeFragmentIntroducingResearch();
    public static @NotNull ThaumonomiconIntroducingResearch THAUMONOMICON = new ThaumonomiconIntroducingResearch();
    public static @NotNull OreIntroducingResearch ORE = new OreIntroducingResearch();
    public static @NotNull PlantIntroducingResearch PLANT = new PlantIntroducingResearch();
    public static @NotNull EnchantIntroducingResearch ENCHANT = new EnchantIntroducingResearch();
    public static @NotNull ResearchIntroducingResearch RESEARCH_BASIC = new ResearchIntroducingResearch();

    public static @NotNull ResearchExpertiseResearch RESEARCH_EXPERTISE = new ResearchExpertiseResearch();//RESEARCHER1
    public static @NotNull DeconstructorResearch DECONSTRUCTOR = new DeconstructorResearch();
    public static @NotNull ResearchMasteryResearch RESEARCH_MASTERY = new ResearchMasteryResearch();//RESEARCHER2
    public static @NotNull ResearchDupeResearch RESEARCH_DUPE = new ResearchDupeResearch();

    public static @NotNull NodePreserveResearch NODE_PRESERVE = new NodePreserveResearch();
    public static @NotNull NodeTakeItAllResearch NODE_TAKE_IT_ALL = new NodeTakeItAllResearch();//NODETAPPER1
    public static @NotNull NodeJarResearch NODE_JAR = new NodeJarResearch();
    public static @NotNull MasterNodeTrappingResearch MASTER_NODE_TRAPPING = new MasterNodeTrappingResearch();//NODETAPPER2

    public static @NotNull CrimsonResearch CRIMSON = new CrimsonResearch();
    //=========end basics=========
    public static @NotNull ThaumaturgyIntroducingResearch BASIC_THAUMATURGY = new ThaumaturgyIntroducingResearch() ;
    public static @NotNull FireFocusResearch FIRE_FOCUS = new FireFocusResearch() ;
    public static @NotNull FrostFocusResearch FROST_FOCUS = new FrostFocusResearch();
    public static @NotNull HellBatFocusResearch HELL_BAT_FOCUS = new HellBatFocusResearch();
    public static @NotNull ExcavationFocusResearch EXCAVATION_FOCUS = new ExcavationFocusResearch();
    public static @NotNull ShockFocusResearch SHOCK_FOCUS = new ShockFocusResearch();
    public static @NotNull PortableHoleFocusResearch PORTABLE_HOLE_FOCUS = new PortableHoleFocusResearch();
    public static @NotNull FocusPouchResearch FOCUS_POUCH = new FocusPouchResearch();

    public static @NotNull GoldWandCapResearch GOLD_WAND_CAP = new GoldWandCapResearch();
    public static @NotNull ThaumiumWandCapResearch THAUMIUM_WAND_CAP = new ThaumiumWandCapResearch();
    public static @NotNull CopperWandCapResearch COPPER_WAND_CAP = new CopperWandCapResearch();
    public static @NotNull SilverWandCapResearch SILVER_WAND_CAP = new SilverWandCapResearch();
    
    public static @NotNull GreatwoodWandRodResearch GREATWOOD_WAND_ROD = new GreatwoodWandRodResearch();
    public static @NotNull ReedWandRodResearch REED_WAND_ROD = new ReedWandRodResearch();
    public static @NotNull BlazeWandRodResearch BLAZE_WAND_ROD = new BlazeWandRodResearch();
    public static @NotNull ObsidianWandRodResearch OBSIDIAN_WAND_ROD = new ObsidianWandRodResearch();
    public static @NotNull IceWandRodResearch ICE_WAND_ROD = new IceWandRodResearch();
    public static @NotNull QuartzWandRodResearch QUARTZ_WAND_ROD = new QuartzWandRodResearch();
    public static @NotNull BoneWandRodResearch BONE_WAND_ROD = new BoneWandRodResearch();
    public static @NotNull SilverwoodWandRodResearch SILVER_WAND_ROD = new SilverwoodWandRodResearch();
    //=========end thaumaturgy

    public static @NotNull BathSaltsResearch BATH_SALTS = new BathSaltsResearch();

    public static @NotNull FocusPrimalResearch FOCUS_PRIMAL = new FocusPrimalResearch();
    public static @NotNull ResearchItem ENTER_OUTER = ;
    public static @NotNull ResearchItem PRIME_PEARL_NODE_CONTROL = ;
    public static @NotNull EldritchMinorResearch ELDRITCH_MINOR = new EldritchMinorResearch();
    public static @NotNull EldritchMajorResearch ELDRITCH_MAJOR = new EldritchMajorResearch();
    public static @NotNull PrimePearlResearch PRIME_PEARL = new PrimePearlResearch();

    public static @NotNull ResearchItem FOCAL_MANIPULATION = ;
    public static @NotNull ResearchItem SCEPTRE_CRAFTING = ;
    public static @NotNull ResearchItem STAFF_CRAFTING = ;
    public static @NotNull ResearchItem VAMPIRE_BATS = ;

    public static @NotNull ResearchItem THAUMIUM = ;
    public static @NotNull ResearchItem INFUSION = ;

    public static void init() {
    }
    //TODO:[maybe wont finished]warding focus:
    //(new ResearchItem("FOCUSWARDING", "THAUMATURGY", (new LinkedHashAspectList<>())
    //                 .addAll(Aspects.EARTH, 6)
    //                 .addAll(Aspects.ARMOR, 3).addAll(Aspects.ORDER, 3)
    //                 .addAll(Aspects.MIND, 3),
    //                 -2, -4, 3,
    //                 new ItemStack(ConfigItems.itemFocusWarding)))
    //                 .setPages(new ResearchPage("tc.research_page.FOCUSWARDING.1"),
    //                         new ResearchPage((InfusionRecipe)recipes.get("FocusWarding")))
    //                 .setConcealed().setParents("FOCUSEXCAVATION", "INFUSION").registerResearchItem();
    //TODO:[maybe wont finished]trade focus:
    //(new ResearchItem("FOCUSTRADE", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.EARTH, 3).addAll(Aspects.EXCHANGE, 6).addAll(
    //              Aspects.MAGIC, 3), 4, -3, 2, new ItemStack(ConfigItems.itemFocusTrade))).setPages(new ResearchPage("tc.research_page.FOCUSTRADE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("FocusTrade"))).setConcealed().setParents("FOCUSFIRE").registerResearchItem();

}
