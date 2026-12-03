package thaumcraft.api.research;

import org.jetbrains.annotations.NotNull;
import thaumcraft.api.research.impl.alchemy.BathSaltsResearch;
import thaumcraft.api.research.impl.artifice.BoneBowResearch;
import thaumcraft.api.research.impl.basics.*;
import thaumcraft.api.research.impl.basics.introduction.*;
import thaumcraft.api.research.impl.eldritch.EldritchMajorResearch;
import thaumcraft.api.research.impl.eldritch.EldritchMinorResearch;
import thaumcraft.api.research.impl.eldritch.FocusPrimalResearch;
import thaumcraft.api.research.impl.eldritch.PrimePearlResearch;
import thaumcraft.api.research.impl.thaumaturgy.*;
import thaumcraft.api.research.impl.thaumaturgy.focus.*;
import thaumcraft.api.research.impl.thaumaturgy.introduction.ThaumaturgyIntroducingResearch;
import thaumcraft.api.research.impl.thaumaturgy.staffrod.*;
import thaumcraft.api.research.impl.thaumaturgy.wandcap.*;
import thaumcraft.api.research.impl.thaumaturgy.wandrod.*;
import thaumcraft.api.research.impl.artifice.*;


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
    public static @NotNull SilverwoodWandRodResearch SILVERWOOD_WAND_ROD = new SilverwoodWandRodResearch();

    public static @NotNull GreatwoodStaffRodResearch GREATWOOD_STAFF_ROD = new GreatwoodStaffRodResearch();
    public static @NotNull ReedStaffRodResearch REED_STAFF_ROD = new ReedStaffRodResearch();
    public static @NotNull BlazeStaffRodResearch BLAZE_STAFF_ROD = new BlazeStaffRodResearch();
    public static @NotNull ObsidianStaffRodResearch OBSIDIAN_STAFF_ROD = new ObsidianStaffRodResearch();
    public static @NotNull IceStaffRodResearch ICE_STAFF_ROD = new IceStaffRodResearch();
    public static @NotNull QuartzStaffRodResearch QUARTZ_STAFF_ROD = new QuartzStaffRodResearch();
    public static @NotNull BoneStaffRodResearch BONE_STAFF_ROD = new BoneStaffRodResearch();
    public static @NotNull SilverwoodStaffRodResearch SILVERWOOD_STAFF_ROD = new SilverwoodStaffRodResearch();

    public static @NotNull SceptreCraftingResearch SCEPTRE_CRAFTING = new SceptreCraftingResearch();
    public static @NotNull WandRechargePedestalResearch WAND_RECHARGE_PEDESTAL = new WandRechargePedestalResearch();
    public static @NotNull VisAmuletResearch VIS_AMULET = new VisAmuletResearch();
    public static @NotNull CompoundRechargeFocusResearch COMPOUND_RECHARGE_FOCUS = new CompoundRechargeFocusResearch();
    public static @NotNull NodeStabilizerResearch NODE_STABILIZER = new NodeStabilizerResearch();
    public static @NotNull AdvancedNodeStabilizerResearch ADVANCED_NODE_STABILIZER = new AdvancedNodeStabilizerResearch();
    public static @NotNull VisPowerResearch VIS_POWER = new VisPowerResearch();
    public static @NotNull VisChargeRelayResearch VIS_CHARGE_RELAY = new VisChargeRelayResearch();
    public static @NotNull FocalManipulationResearch FOCAL_MANIPULATION = new FocalManipulationResearch();
    public static @NotNull VampireBatResearch VAMPIRE_BATS = new VampireBatResearch();
    //=========end thaumaturgy

    public static @NotNull BoneBowResearch BONE_BOW = new BoneBowResearch();
    public static @NotNull PavingStoneOfTravelResearch PAVING_STONE_OF_TRAVEL = new PavingStoneOfTravelResearch();
    public static @NotNull PavingStoneOfWradingResearch PAVING_STONE_OF_WARDING = new PavingStoneOfWradingResearch();
    public static @NotNull GogglesResearch GOGGLES = new GogglesResearch();
    public static @NotNull ArcaneEarResearch ARCANE_EAR = new ArcaneEarResearch();
    public static @NotNull SinisterLodestoneResearch SINISTER_LODESTONE = new SinisterLodestoneResearch();
    public static @NotNull ArcaneLevitatorResearch ARCANE_LEVITATOR = new ArcaneLevitatorResearch();
    public static @NotNull InfernalFurnaceResearch INFERNAL_FURNACE = new InfernalFurnaceResearch();
    public static @NotNull ArcaneBellowsResearch ARCANE_BELLOWS = new ArcaneBellowsResearch();
    public static @NotNull EnchantedFabricResearch ENCHANTED_FABRIC = new EnchantedFabricResearch();
    public static @NotNull InfusionResearch INFUSION = new InfusionResearch();
    public static @NotNull FluxScrubberResearch FLUX_SCRUBBER = new FluxScrubberResearch();
    public static @NotNull RunicArmorResearch RUNIC_ARMOR = new RunicArmorResearch();
    public static @NotNull ChargedRunicShieldResearch CHARGED_RUNIC_SHIELD = new ChargedRunicShieldResearch();
    public static @NotNull HealingRunicShieldResearch HEALING_RUNIC_SHIELD = new HealingRunicShieldResearch();
    public static @NotNull KineticRunicShieldResearch KINETIC_RUNIC_SHIELD = new KineticRunicShieldResearch();
    public static @NotNull EmergencyRunicShieldResearch EMERGENCY_RUNIC_SHIELD = new EmergencyRunicShieldResearch();
//    public static @NotNull BANNERSResearch BANNERS = new BANNERSResearch();
    public static @NotNull AugmentationRunicShieldResearch AUGMENTATION_RUNIC_SHIELD = new AugmentationRunicShieldResearch();
    public static @NotNull TravellerBootsResearch TRAVELLER_BOOTS = new TravellerBootsResearch();
    public static @NotNull HoverHarnessResearch HOVER_HARNESS = new HoverHarnessResearch();
    public static @NotNull HoverGirdleResearch HOVER_GIRDLE = new HoverGirdleResearch();
    public static @NotNull MirrorResearch MIRROR = new MirrorResearch();
    public static @NotNull HandMirrorResearch HAND_MIRROR = new HandMirrorResearch();
    public static @NotNull EssentiaMirrorResearch ESSENTIA_MIRROR = new EssentiaMirrorResearch();
    public static @NotNull ArcaneBoreResearch ARCANE_BORE = new ArcaneBoreResearch();
    public static @NotNull ArcaneLampResearch ARCANE_LAMP = new ArcaneLampResearch();
    public static @NotNull GrowthLampResearch GROWTH_LAMP = new GrowthLampResearch();
    public static @NotNull FertilityLampResearch FERTILITY_LAMP = new FertilityLampResearch();
    public static @NotNull PrimalArrowResearch PRIMAL_ARROW = new PrimalArrowResearch();
    public static @NotNull ElementalAxeResearch ELEMENTAL_AXE = new ElementalAxeResearch();
    public static @NotNull ElementalPickaxeResearch ELEMENTAL_PICKAXE = new ElementalPickaxeResearch();
    public static @NotNull ElementalSwordResearch ELEMENTAL_SWORD = new ElementalSwordResearch();
    public static @NotNull ElementalShovelResearch ELEMENTAL_SHOVEL = new ElementalShovelResearch();
    public static @NotNull ElementalHoeResearch ELEMENTAL_HOE = new ElementalHoeResearch();
    public static @NotNull WardedArcanaResearch WARDED_ARCANA = new WardedArcanaResearch();
    public static @NotNull BrainJarResearch BRAIN_JAR = new BrainJarResearch();
    public static @NotNull InfusionEnchantmentResearch INFUSION_ENCHANTMENT = new InfusionEnchantmentResearch();
    public static @NotNull ThaumiumFortressArmorResearch THAUMIUM_FORTRESS_ARMOR = new ThaumiumFortressArmorResearch();
    public static @NotNull HelmetOfRevealingResearch HELMET_OF_REVEALING = new HelmetOfRevealingResearch();
    public static @NotNull GrinningDevilFaceplateResearch GRINNING_DEVIL_FACEPLATE = new GrinningDevilFaceplateResearch();
    public static @NotNull AngryGhostFaceplateResearch ANGRY_GHOST_FACEPLATE = new AngryGhostFaceplateResearch();
    public static @NotNull SippingFiendFaceplateResearch SIPPING_FIEND_FACEPLATE = new SippingFiendFaceplateResearch();
    //=========end artifice

    public static @NotNull BathSaltsResearch BATH_SALTS = new BathSaltsResearch();

    public static @NotNull FocusPrimalResearch FOCUS_PRIMAL = new FocusPrimalResearch();
    public static @NotNull ResearchItem ENTER_OUTER = ;
    public static @NotNull ResearchItem PRIME_PEARL_NODE_CONTROL = ;
    public static @NotNull EldritchMinorResearch ELDRITCH_MINOR = new EldritchMinorResearch();
    public static @NotNull EldritchMajorResearch ELDRITCH_MAJOR = new EldritchMajorResearch();
    public static @NotNull PrimePearlResearch PRIME_PEARL = new PrimePearlResearch();

    public static @NotNull ResearchItem THAUMIUM = ;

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
