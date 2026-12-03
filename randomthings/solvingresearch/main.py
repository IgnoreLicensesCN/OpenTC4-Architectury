import pathlib

import javalang
from javalang.tree import StatementExpression, MethodDeclaration

text = '''
public class ConfigResearch {
private static void initArtificeResearch() {
//      (new ResearchItem("BASICARTIFACE", "ARTIFICE", new LinkedHashAspectList<>(), 0, 1, 0, new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1))).setPages(new ResearchPage("tc.research_page.BASICARTIFACE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("PrimalCharm")), new ResearchPage((IRecipe)recipes.get("MundaneAmulet")), new ResearchPage((IRecipe)recipes.get("MundaneRing")), new ResearchPage((IRecipe)recipes.get("MundaneBelt")), new ResearchPage((AbstractArcaneRecipe)recipes.get("MirrorGlass"))).setStub().setRound().setAutoUnlock().registerResearchItem();
//      (new ResearchItem("ARCANESTONE", "ARTIFICE", new LinkedHashAspectList<>(), 5, -2, 0, new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 6))).setPages(new ResearchPage("tc.research_page.ARCANESTONE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneStone1")), new ResearchPage((IRecipe)recipes.get("ArcaneStone2")), new ResearchPage((IRecipe)recipes.get("ArcaneStone3")), new ResearchPage((IRecipe)recipes.get("ArcaneStone4"))).setStub().setAutoUnlock().setRound().registerResearchItem();
//      (new ResearchItem("GRATE", "ARTIFICE", new LinkedHashAspectList<>(), 2, -1, 0, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 5))).setPages(new ResearchPage("tc.research_page.GRATE.1"), new ResearchPage((IRecipe)recipes.get("Grate"))).setStub().setAutoUnlock().setRound().registerResearchItem();
//      (new ResearchItem("TABLE", "ARTIFICE", new LinkedHashAspectList<>(), 0, -1, 0, new ItemStack(ConfigBlocks.blockTable))).setPages(new ResearchPage("tc.research_page.TABLE.1"), new ResearchPage((IRecipe)recipes.get("Table"))).setStub().setAutoUnlock().setRound().registerResearchItem();
//      (new ResearchItem("ARCTABLE", "ARTIFICE", new LinkedHashAspectList<>(), -1, -3, 0, new ItemStack(ConfigBlocks.blockTable, 1, 15))).setPages(new ResearchPage("tc.research_page.ARCTABLE.1"), new ResearchPage((List)recipes.get("ArcTable"))).setStub().setAutoUnlock().setRound().setParents("TABLE").registerResearchItem();
//      (new ResearchItem("RESTABLE", "ARTIFICE", new LinkedHashAspectList<>(), 1, -3, 0, new ItemStack(ConfigBlocks.blockTable, 1, 1))).setPages(new ResearchPage("tc.research_page.RESTABLE.1"), new ResearchPage((List)recipes.get("ResTable"))).setStub().setAutoUnlock().setRound().setParents("TABLE").registerResearchItem();
//      (new ResearchItem("THAUMOMETER", "ARTIFICE", new LinkedHashAspectList<>(), 2, 1, 0, new ItemStack(ThaumcraftItemInstances.THAUMOMETER()))).setStub().setAutoUnlock().setRound().setPages(new ResearchPage("tc.research_page.THAUMOMETER.1"), new ResearchPage((IRecipe)recipes.get("Thaumometer"))).registerResearchItem();
      (new ResearchItem("PAVETRAVEL", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TRAVEL, 3).addAll(Aspects.EARTH, 3).addAll(
              Aspects.FLIGHT, 3), 4, -4, 1, new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 2))).setPages(new ResearchPage("tc.research_page.PAVETRAVEL.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("PaveTravel"))).setParents("ARCANESTONE").setSecondary().registerResearchItem();
      (new ResearchItem("PAVEWARD", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MOTION, 3).addAll(Aspects.TRAP, 3).addAll(
              Aspects.BEAST, 3), 6, -4, 1, new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 3))).setPages(new ResearchPage("tc.research_page.PAVEWARD.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("PaveWard")), new ResearchPage("tc.research_page.PAVEWARD.2")).setParents("ARCANESTONE").setSecondary().registerResearchItem();
      (new ResearchItem("GOGGLES", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 3).addAll(Aspects.AURA, 3).addAll(
              Aspects.MAGIC, 3), 4, 1, 1, new ItemStack(ConfigItems.itemGoggles))).setPages(new ResearchPage("tc.research_page.GOGGLES.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("Goggles"))).setParents("THAUMOMETER").setConcealed().registerResearchItem();
      (new ResearchItem("ARCANEEAR", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 3).addAll(Aspects.ENERGY, 3).addAll(
              Aspects.AIR, 3), 6, 0, 1, new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 1))).setPages(new ResearchPage("tc.research_page.ARCANEEAR.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneEar"))).setParents("GOGGLES").setConcealed().registerResearchItem();
      (new ResearchItem("SINSTONE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 3).addAll(Aspects.DARKNESS, 3).addAll(
              Aspects.ELDRITCH, 3).addAll(Aspects.AURA, 3), 6, 2, 1, new ItemStack(ConfigItems.itemCompassStone, 1, 1))).setPages(new ResearchPage("tc.research_page.SINSTONE.1"), new ResearchPage((InfusionRecipe)recipes.get("SinStone"))).setParents("GOGGLES").setConcealed().registerResearchItem();
      ThaumcraftApi.addWarpToResearch("SINSTONE", 2);
      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigItems.itemCompassStone), 1);
      (new ResearchItem("LEVITATOR", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MOTION, 3).addAll(Aspects.FLIGHT, 3).addAll(
              Aspects.AIR, 3), -3, -3, 1, new ItemStack(ConfigBlocks.blockLifter))).setPages(new ResearchPage("tc.research_page.LEVITATOR.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("Levitator"))).setConcealed().setParents("NITOR").registerResearchItem();
      (new ResearchItem("INFERNALFURNACE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.FIRE, 6).addAll(Aspects.METAL, 3).addAll(
              Aspects.CRAFT, 3).addAll(Aspects.AURA, 3), -4, -1, 2, new ResourceLocation("thaumcraft", "textures/misc/r_infernalfurnace.png"))).setPages(new ResearchPage("tc.research_page.INFERNALFURNACE.1"), new ResearchPage((List)recipes.get("InfernalFurnace")), new ResearchPage("tc.research_page.INFERNALFURNACE.2")).setParents("NITOR", "ALUMENTUM").setConcealed().registerResearchItem();
      ThaumcraftApi.addWarpToResearch("INFERNALFURNACE", 2);
      (new ResearchItem("BELLOWS", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 6).addAll(Aspects.MECHANISM, 3).addAll(
              Aspects.MOTION, 3), -6, -2, 1, new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 0))).setPages(new ResearchPage("tc.research_page.BELLOWS.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("Bellows")), new ResearchPage("tc.research_page.BELLOWS.2")).setParents("INFERNALFURNACE").setSecondary().setConcealed().registerResearchItem();
      (new ResearchItem("ENCHFABRIC", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.CLOTH, 3).addAll(Aspects.MAGIC, 3), 0, 3, 1, new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()))).setPages(new ResearchPage("tc.research_page.ENCHFABRIC.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("EnchantedFabric")), new ResearchPage("tc.research_page.ENCHFABRIC.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("RobeChest")), new ResearchPage((AbstractArcaneRecipe)recipes.get("RobeLegs")), new ResearchPage((AbstractArcaneRecipe)recipes.get("RobeBoots"))).setSecondary().registerResearchItem();
      (new ResearchItem("INFUSION", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 6).addAll(Aspects.MECHANISM, 3).addAll(
              Aspects.CRAFT, 6), -4, 5, 2, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 2))).setPages(new ResearchPage("tc.research_page.INFUSION.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("InfusionMatrix")), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcanePedestal")), new ResearchPage("tc.research_page.INFUSION.2"), new ResearchPage((List)recipes.get("InfusionAltar")), new ResearchPage("tc.research_page.INFUSION.3"), new ResearchPage("tc.research_page.INFUSION.4"), new ResearchPage("tc.research_page.INFUSION.5")).setParents("DISTILESSENTIA").setConcealed().registerResearchItem();
      (new ResearchItem("FLUXSCRUB", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.TRAP, 3).addAll(
              Aspects.AIR, 3).addAll(Aspects.WATER, 3), -8, -3, 1, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 14))).setPages(new ResearchPage("tc.research_page.FLUXSCRUB.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("FluxScrubber"))).setParentsHidden("INFUSION").setParents("VISPOWER", "BELLOWS", "TUBES").setSecondary().registerResearchItem();
      (new ResearchItem("RUNICARMOR", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.ARMOR, 6).addAll(Aspects.AIR, 3).addAll(
              Aspects.MAGIC, 3).addAll(
              Aspects.ENERGY, 3).addAll(Aspects.MIND, 3), 3, 4, 3, new ItemStack(ConfigItems.itemRingRunic, 1, 1))).setPages(new ResearchPage("tc.research_page.RUNICARMOR.1"), new ResearchPage("tc.research_page.RUNICARMOR.2"), new ResearchPage((InfusionRecipe)recipes.get("RunicRing")), new ResearchPage((InfusionRecipe)recipes.get("RunicAmulet")), new ResearchPage((InfusionRecipe)recipes.get("RunicGirdle"))).setParentsHidden("INFUSION").setParents("ENCHFABRIC").setConcealed().registerResearchItem();
      (new ResearchItem("RUNICCHARGED", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.ARMOR, 3).addAll(
              Aspects.ENERGY, 6), 2, 3, 2, new ItemStack(ConfigItems.itemRingRunic, 1, 2))).setPages(new ResearchPage("tc.research_page.RUNICCHARGED.1"), new ResearchPage((InfusionRecipe)recipes.get("RunicRingCharged"))).setParents("RUNICARMOR").setSecondary().setConcealed().registerResearchItem();
      (new ResearchItem("RUNICHEALING", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.ARMOR, 3).addAll(
              Aspects.HEAL, 4).addAll(Aspects.WATER, 4), 4, 3, 2, new ItemStack(ConfigItems.itemRingRunic, 1, 3))).setPages(new ResearchPage("tc.research_page.RUNICHEALING.1"), new ResearchPage((InfusionRecipe)recipes.get("RunicRingHealing"))).setParents("RUNICARMOR").setSecondary().setConcealed().registerResearchItem();
      (new ResearchItem("RUNICKINETIC", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.ARMOR, 3).addAll(
              Aspects.AIR, 6), 2, 5, 2, new ItemStack(ConfigItems.itemGirdleRunic, 1, 1))).setPages(new ResearchPage("tc.research_page.RUNICKINETIC.1"), new ResearchPage((InfusionRecipe)recipes.get("RunicGirdleKinetic"))).setParents("RUNICARMOR").setSecondary().setConcealed().registerResearchItem();
      (new ResearchItem("RUNICEMERGENCY", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.ARMOR, 3).addAll(
              Aspects.EARTH, 4).addAll(Aspects.VOID, 4), 4, 5, 2, new ItemStack(ConfigItems.itemAmuletRunic, 1, 1))).setPages(new ResearchPage("tc.research_page.RUNICEMERGENCY.1"), new ResearchPage((InfusionRecipe)recipes.get("RunicAmuletEmergency"))).setParents("RUNICARMOR").setSecondary().setConcealed().registerResearchItem();
      ArrayList<AbstractArcaneRecipe> banners = new ArrayList<>();

      for(int a = 0; a < 16; ++a) {
         banners.add((AbstractArcaneRecipe)recipes.get("Banner_" + a));
      }

      ItemStack is = new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 8);
      is.setTagCompound(new NBTTagCompound());
      is.stackTagCompound.setByte("color", (byte)10);
      (new ResearchItem("BANNERS", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 3).addAll(Aspects.CLOTH, 3).addAll(
              Aspects.MAGIC, 1), 4, 8, 1, is)).setPages(new ResearchPage("tc.research_page.BANNERS.1"), new ResearchPage(banners.toArray(new AbstractArcaneRecipe[0]))).setHidden().setItemTriggers(new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 8)).setSecondary().registerResearchItem();
      ArrayList<InfusionRecipe> raug = new ArrayList<>();

      for(int a = 0; a <= 4; ++a) {
         ItemStack in = new ItemStack(ConfigItems.itemChestRobe);
         if (a > 0) {
            in.setTagInfo("RS.HARDEN", new NBTTagByte((byte)a));
         }

         raug.add(new InfusionRunicAugmentRecipe(in));
      }

      (new ResearchItem("RUNICAUGMENTATION", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.ARMOR, 3).addAll(
              Aspects.EXCHANGE, 4).addAll(Aspects.GREED, 4), 6, 4, 1, new ResourceLocation("thaumcraft", "textures/misc/r_runicupg.png"))).setPages(new ResearchPage("tc.research_page.RUNICAUGMENTATION.1"), new ResearchPage(raug.toArray(new InfusionRecipe[0])), new ResearchPage("tc.research_page.RUNICAUGMENTATION.2")).setParents("RUNICARMOR").setConcealed().registerResearchItem();
      (new ResearchItem("BOOTSTRAVELLER", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TRAVEL, 3).addAll(Aspects.EARTH, 3).addAll(
              Aspects.FLIGHT, 3).addAll(Aspects.WATER, 3), -1, 5, 2, new ItemStack(ConfigItems.itemBootsTraveller))).setPages(new ResearchPage("tc.research_page.BOOTSTRAVELLER.1"), new ResearchPage((InfusionRecipe)recipes.get("BootsTraveller"))).setParents("ENCHFABRIC", "INFUSION").setConcealed().registerResearchItem();
      (new ResearchItem("HOVERHARNESS", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.FLIGHT, 6).addAll(Aspects.TRAVEL, 6).addAll(
              Aspects.AIR, 6).addAll(Aspects.MECHANISM, 3), 1, 7, 3, new ItemStack(ConfigItems.itemHoverHarness))).setPages(new ResearchPage("tc.research_page.HOVERHARNESS.1"), new ResearchPage((InfusionRecipe)recipes.get("HoverHarness")), new ResearchPage("tc.research_page.HOVERHARNESS.2")).setParents("BOOTSTRAVELLER").setConcealed().registerResearchItem();
      (new ResearchItem("HOVERGIRDLE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.FLIGHT, 6).addAll(Aspects.TRAVEL, 3).addAll(
              Aspects.AIR, 3).addAll(Aspects.MOTION, 6), 2, 7, 3, new ItemStack(ConfigItems.itemGirdleHover))).setPages(new ResearchPage("tc.research_page.HOVERGIRDLE.1"), new ResearchPage((InfusionRecipe)recipes.get("HoverGirdle"))).setHidden().setAspectTriggers(
              Aspects.FLIGHT).setParents("HOVERHARNESS").setSecondary().registerResearchItem();
      if (Config.allowMirrors) {
         (new ResearchItem("MIRROR", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TRAVEL, 6).addAll(Aspects.ELDRITCH, 3).addAll(
                 Aspects.DARKNESS, 3).addAll(Aspects.CRYSTAL, 3), -1, 8, 2, new ItemStack(ConfigBlocks.blockMirror, 1, 0))).setPages(new ResearchPage("tc.research_page.MIRROR.1"), new ResearchPage("tc.research_page.MIRROR.2"), new ResearchPage((InfusionRecipe)recipes.get("Mirror")), new ResearchPage("tc.research_page.MIRROR.3")).setHidden().setEntityTriggers("Enderman").setItemTriggers(new ItemStack(Items.ender_pearl), new ItemStack(Blocks.portal, 1, 32767), new ItemStack(Blocks.end_portal, 1, 32767), new ItemStack(Blocks.end_portal_frame, 1, 32767)).setParents("INFUSION").registerResearchItem();
         (new ResearchItem("MIRRORHAND", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 6).addAll(Aspects.ELDRITCH, 3).addAll(
                 Aspects.CRYSTAL, 3).addAll(Aspects.TRAVEL, 3), 1, 9, 2, new ItemStack(ConfigItems.itemHandMirror))).setPages(new ResearchPage("tc.research_page.MIRRORHAND.1"), new ResearchPage((InfusionRecipe)recipes.get("MirrorHand"))).setConcealed().setSecondary().setParents("MIRROR").registerResearchItem();
         (new ResearchItem("MIRRORESSENTIA", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TRAVEL, 6).addAll(Aspects.ELDRITCH, 3).addAll(
                 Aspects.WATER, 3).addAll(Aspects.MAGIC, 3), -1, 10, 2, new ItemStack(ConfigBlocks.blockMirror, 1, 6))).setPages(new ResearchPage("tc.research_page.MIRRORESSENTIA.1"), new ResearchPage((InfusionRecipe)recipes.get("MirrorEssentia")), new ResearchPage("tc.research_page.MIRRORESSENTIA.2")).setSecondary().setConcealed().setParents("MIRROR").registerResearchItem();
      }

      (new ResearchItem("ARCANEBORE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MINE, 6).addAll(Aspects.MOTION, 3).addAll(
              Aspects.MECHANISM, 3).addAll(Aspects.TOOL, 3), -3, 8, 2, new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 5))).setPages(new ResearchPage("tc.research_page.ARCANEBORE.1"), new ResearchPage((InfusionRecipe)recipes.get("ArcaneBore")), new ResearchPage("tc.research_page.ARCANEBORE.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneBoreBase")), new ResearchPage("tc.research_page.ARCANEBORE.3")).setConcealed().setParents("FOCUSEXCAVATION", "INFUSION").registerResearchItem();
      (new ResearchItem("ARCANELAMP", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.LIGHT, 3).addAll(Aspects.SENSES, 3).addAll(
              Aspects.DARKNESS, 3), -3, 1, 1, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 7))).setPages(new ResearchPage("tc.research_page.ARCANELAMP.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneLamp")), new ResearchPage("ARCANEBORE", "tc.research_page.ARCANELAMP.2")).setSecondary().setParents("NITOR").registerResearchItem();
      (new ResearchItem("LAMPGROWTH", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.LIGHT, 3).addAll(Aspects.PLANT, 6).addAll(
              Aspects.LIFE, 3).addAll(Aspects.CROP, 3), -4, 3, 2, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 8))).setPages(new ResearchPage("tc.research_page.LAMPGROWTH.1"), new ResearchPage((InfusionRecipe)recipes.get("LampGrowth"))).setHidden().setAspectTriggers(
              Aspects.LIGHT, Aspects.CROP).setParents("ARCANELAMP", "INFUSION").registerResearchItem();
      (new ResearchItem("LAMPFERTILITY", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.BEAST, 6).addAll(Aspects.LIFE, 6).addAll(
              Aspects.LIGHT, 3), -2, 3, 2, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 13))).setPages(new ResearchPage("tc.research_page.LAMPFERTILITY.1"), new ResearchPage((InfusionRecipe)recipes.get("LampFertility"))).setHidden().setAspectTriggers(
              Aspects.LIGHT, Aspects.LIFE).setParents("ARCANELAMP", "INFUSION").registerResearchItem();
      (new ResearchItem("BONEBOW",
              "ARTIFICE",
              (new LinkedHashAspectList<>())
                      .addAll(Aspects.WEAPON, 3)
                      .addAll(Aspects.AIR, 3)
                      .addAll(Aspects.MOTION, 3),
              -7, 1, 1,
              new ItemStack(ConfigItems.itemBowBone)))
              .setPages(new ResearchPage("tc.research_page.BONEBOW.1"),
                      new ResearchPage((AbstractArcaneRecipe)recipes.get("BoneBow")))
              .setHidden()
              .setItemTriggers(
                      new ItemStack(Items.bow, 1, 32767),
                      new ItemStack(Items.bone)
              )
              .registerResearchItem();
      ArrayList<AbstractArcaneRecipe> rcbb = new ArrayList<>();

      for(int a = 0; a < 6; ++a) {
         rcbb.add((AbstractArcaneRecipe)recipes.get("PrimalArrow_" + a));
      }

      (new ResearchItem("PRIMALARROW", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.WEAPON, 3).addAll(Aspects.AIR, 3).addAll(
              Aspects.FIRE, 3).addAll(Aspects.WATER, 3).addAll(Aspects.EARTH, 3).addAll(Aspects.ORDER, 3).addAll(
              Aspects.ENTROPY, 3), -9, 0, 2, new ItemStack(ConfigItems.itemPrimalArrow, 1, 32767))).setPages(new ResearchPage("tc.research_page.PRIMALARROW.1"), new ResearchPage(rcbb.toArray(new AbstractArcaneRecipe[0])), new ResearchPage("tc.research_page.PRIMALARROW.2"), new ResearchPage("tc.research_page.PRIMALARROW.3")).setConcealed().setParents("BONEBOW").registerResearchItem();
      (new ResearchItem("ELEMENTALAXE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.WATER, 3).addAll(
              Aspects.MOTION, 3), -7, 4, 2, new ItemStack(ConfigItems.itemAxeElemental))).setPages(new ResearchPage("tc.research_page.ELEMENTALAXE.1"), new ResearchPage((InfusionRecipe)recipes.get("ElementalAxe")), new ResearchPage("tc.research_page.ELEMENTALAXE.2")).setParents("THAUMIUM", "INFUSION").setConcealed().registerResearchItem();
      (new ResearchItem("ELEMENTALPICK", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.FIRE, 3).addAll(
              Aspects.SENSES, 3), -7, 3, 2, new ItemStack(ConfigItems.itemPickElemental))).setPages(new ResearchPage("tc.research_page.ELEMENTALPICK.1"), new ResearchPage((InfusionRecipe)recipes.get("ElementalPick")), new ResearchPage("tc.research_page.ELEMENTALPICK.2")).setParents("THAUMIUM", "INFUSION").setConcealed().registerResearchItem();
      (new ResearchItem("ELEMENTALSWORD", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.WEAPON, 3).addAll(Aspects.AIR, 3).addAll(
              Aspects.ENERGY, 3), -7, 5, 2, new ItemStack(ConfigItems.itemSwordElemental))).setPages(new ResearchPage("tc.research_page.ELEMENTALSWORD.1"), new ResearchPage((InfusionRecipe)recipes.get("ElementalSword"))).setParents("THAUMIUM", "INFUSION").setConcealed().registerResearchItem();
      (new ResearchItem("ELEMENTALSHOVEL", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.EARTH, 3).addAll(
              Aspects.CRAFT, 3), -7, 6, 2, new ItemStack(ConfigItems.itemShovelElemental))).setPages(new ResearchPage("tc.research_page.ELEMENTALSHOVEL.1"), new ResearchPage((InfusionRecipe)recipes.get("ElementalShovel")), new ResearchPage("tc.research_page.ELEMENTALSHOVEL.2")).setParents("THAUMIUM", "INFUSION").setConcealed().registerResearchItem();
      (new ResearchItem("ELEMENTALHOE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.LIFE, 3).addAll(
              Aspects.CROP, 3), -7, 7, 2, new ItemStack(ConfigItems.itemHoeElemental))).setPages(new ResearchPage("tc.research_page.ELEMENTALHOE.1"), new ResearchPage((InfusionRecipe)recipes.get("ElementalHoe"))).setParents("THAUMIUM", "INFUSION").setConcealed().registerResearchItem();
      if (Config.wardedStone) {
         (new ResearchItem("WARDEDARCANA", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 6).addAll(Aspects.MIND, 3).addAll(
                 Aspects.MECHANISM, 3).addAll(Aspects.ARMOR, 3), -5, -4, 2, new ItemStack(ConfigItems.itemArcaneDoor))).setPages(new ResearchPage("tc.research_page.WARDEDARCANA.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneDoor")), new ResearchPage("tc.research_page.WARDEDARCANA.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("IronKey")), new ResearchPage((AbstractArcaneRecipe)recipes.get("GoldKey")), new ResearchPage("tc.research_page.WARDEDARCANA.3"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcanePressurePlate")), new ResearchPage("tc.research_page.WARDEDARCANA.4"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WardedGlass"))).setParents("THAUMIUM").registerResearchItem();
      }

      (new ResearchItem("JARBRAIN", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.HUNGER, 3).addAll(Aspects.MIND, 3).addAll(
              Aspects.UNDEAD, 3).addAll(Aspects.GREED, 3), -5, 9, 2, new ItemStack(ConfigBlocks.blockJar, 1, 1))).setPages(new ResearchPage("tc.research_page.JARBRAIN.1"), new ResearchPage((InfusionRecipe)recipes.get("JarBrain"))).setParents("INFUSION").setHidden().setItemTriggers(new ItemStack(QUICK_SILVER)).setEntityTriggers("Thaumcraft.BrainyZombie", "Thaumcraft.GiantBrainyZombie").registerResearchItem();
      ThaumcraftApi.addWarpToResearch("JARBRAIN", 3);
      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigBlocks.blockJar, 1, 1), 1);
      (new ResearchItem("INFUSIONENCHANTMENT", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 6).addAll(Aspects.MIND, 3).addAll(
              Aspects.WEAPON, 3).addAll(Aspects.ARMOR, 3).addAll(Aspects.TOOL, 3), -6, 11, 3, new ResourceLocation("thaumcraft", "textures/misc/r_enchant.png"))).setPages(new ResearchPage("tc.research_page.INFUSIONENCHANTMENT.1"), new ResearchPage("tc.research_page.INFUSIONENCHANTMENT.2"), new ResearchPage("tc.research_page.INFUSIONENCHANTMENT.3"), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnchRepair")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnchHaste")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch0")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch1")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch2")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch3")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch4")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch5")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch6")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch7")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch8")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch9")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch10")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch11")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch12")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch13")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch14")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch15")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch16")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch17")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch18")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch19")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch20")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch21"))).setConcealed().setParents("JARBRAIN").registerResearchItem();
      (new ResearchItem("ARMORFORTRESS", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.ARMOR, 5).addAll(
              Aspects.CRAFT, 5), -8, 9, 2, new ItemStack(ConfigItems.itemHelmetFortress))).setPages(new ResearchPage("tc.research_page.ARMORFORTRESS.1"), new ResearchPage("tc.research_page.ARMORFORTRESS.2"), new ResearchPage((InfusionRecipe)recipes.get("ThaumiumFortressHelm")), new ResearchPage((InfusionRecipe)recipes.get("ThaumiumFortressChest")), new ResearchPage((InfusionRecipe)recipes.get("ThaumiumFortressLegs"))).setParents("THAUMIUM", "INFUSIONENCHANTMENT").setHidden().setAspectTriggers(
              Aspects.ARMOR).registerResearchItem();
      (new ResearchItem("HELMGOGGLES", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 5).addAll(Aspects.AURA, 3).addAll(
              Aspects.ARMOR, 3), -9, 7, 2, new ItemStack(ConfigItems.itemGoggles))).setPages(new ResearchPage("tc.research_page.HELMGOGGLES.1"), new ResearchPage((InfusionRecipe)recipes.get("HelmGoggles"))).setParentsHidden("GOGGLES").setParents("ARMORFORTRESS").setConcealed().setSecondary().registerResearchItem();
      (new ResearchItem("MASKGRINNINGDEVIL", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.HEAL, 5).addAll(Aspects.MIND, 5).addAll(
              Aspects.ARMOR, 3), -10, 8, 2, new ResourceLocation("thaumcraft", "textures/misc/r_mask0.png"))).setPages(new ResearchPage("tc.research_page.MASKGRINNINGDEVIL.1"), new ResearchPage((InfusionRecipe)recipes.get("MaskGrinningDevil"))).setParents("ARMORFORTRESS").setConcealed().setSecondary().registerResearchItem();
      (new ResearchItem("MASKANGRYGHOST", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.ENTROPY, 5).addAll(Aspects.DEATH, 5).addAll(
              Aspects.ARMOR, 3), -10, 9, 2, new ResourceLocation("thaumcraft", "textures/misc/r_mask1.png"))).setPages(new ResearchPage("tc.research_page.MASKANGRYGHOST.1"), new ResearchPage((InfusionRecipe)recipes.get("MaskAngryGhost"))).setParents("ARMORFORTRESS").setConcealed().setSecondary().registerResearchItem();
      (new ResearchItem("MASKSIPPINGFIEND", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.UNDEAD, 5).addAll(Aspects.LIFE, 5).addAll(
              Aspects.ARMOR, 3), -10, 10, 2, new ResourceLocation("thaumcraft", "textures/misc/r_mask2.png"))).setPages(new ResearchPage("tc.research_page.MASKSIPPINGFIEND.1"), new ResearchPage((InfusionRecipe)recipes.get("MaskSippingFiend"))).setParents("ARMORFORTRESS").setConcealed().setSecondary().registerResearchItem();
      ThaumcraftApi.addWarpToResearch("MASKANGRYGHOST", 1);
      ThaumcraftApi.addWarpToResearch("MASKSIPPINGFIEND", 1);
   }
}
'''
categoryName = 'artifice'
ignoreMethods = {"setPages","registerResearchItem","setConcealed","setSpecial","setRound","setAutoUnlock","setStub","setHidden"}

consideredMethods = {"setParents","setParentsHidden","setSecondary","setAspectTriggers","setEntityTriggers","setItemTriggers"}

tree = javalang.parse.parse(text)
outPath = pathlib.Path(f'result/{categoryName}')
outPath.mkdir(exist_ok=True)
def parse_arg(arg):
    """把常见的 AST 参数节点转成直观的 Python 值"""
    if isinstance(arg, javalang.tree.Literal):
        return arg.value.strip('"')
    if isinstance(arg, javalang.tree.MemberReference):
        return f"{arg.qualifier}.{arg.member}" if arg.qualifier else arg.member
    return type(arg).__name__


def extract_aspects(arg_node):
    """提取 (new LinkedHashAspectList<>()).addAll(...).addAll(...) 中的要素列表"""
    aspects = []
    if isinstance(arg_node, javalang.tree.ClassCreator):
        for sel in arg_node.selectors or []:
            if (
                isinstance(sel, javalang.tree.MethodInvocation)
                and sel.member == "addAll"
            ):
                aspect_name = parse_arg(sel.arguments[0])
                amount = int(parse_arg(sel.arguments[1]))
                aspects.append((aspect_name, amount))
    return aspects


# with open("YourResearchFile.java", "r", encoding="utf-8") as f:
#     tree = javalang.parse.parse(f.read())
clzNames = []
for _, node in tree.filter(javalang.tree.ClassCreator):
    if node.type.name != "ResearchItem":
        continue

    research_id = parse_arg(node.arguments[0])
    category = parse_arg(node.arguments[1])
    aspects = extract_aspects(node.arguments[2])  # 提取第 3 个参数里的所有 addAll

    researchDifficultyStatement = f'{''.join(node.arguments[5].prefix_operators)}{node.arguments[5].value}'
    # print(f"[{category}] {research_id}")

    aspectListArgs = ", ".join(f"{name}, {val}" for name, val in aspects)
    aspectTuples = [(name,val) for name,val in aspects]
    if len(aspectTuples) != 0:
        max_pair = max(aspectTuples, key=lambda x: x[1])
    else:
        print(research_id)
    givenAspectsStatement = f"private static final @Unmodifiable AspectList<Aspect> GIVEN_ASPECTS = UnmodifiableAspectList.of({aspectListArgs});"
    considering = dict()

    for sel in node.selectors or []:
        if isinstance(sel, javalang.tree.MethodInvocation):
            args = [parse_arg(a) for a in sel.arguments]
            if sel.member in ignoreMethods:
                continue
            if sel.member in consideredMethods:
                considering[sel.member] = args
                continue
            print(f" not considered or ignored -> .{sel.member}({', '.join(args)})")
            raise RuntimeError

    prereq = []
    entityToScan = []
    aspectToScan = []
    itemToScan = []
    if 'setParents' in considering.keys():
        for p in considering['setParents']:
            prereq.append(p)
    if 'setParentsHidden' in considering.keys():
        for p in considering['setParentsHidden']:
            prereq.append(p)
    if 'setEntityTriggers' in considering.keys():
        for p in considering['setEntityTriggers']:
            entityToScan.append(p)
    if 'setAspectTriggers' in considering.keys():
        for p in considering['setAspectTriggers']:
            aspectToScan.append(p)
    if 'setItemTriggers' in considering.keys():
        for p in considering['setItemTriggers']:
            itemToScan.append(p)

    parentStatement =','.join([f'{id}.id' for id in prereq])
    outFilePath = outPath/ f'{research_id}Research.java'
    if 'setSecondary' in considering.keys():
        text = f'''package thaumcraft.api.research.impl.{categoryName};

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class {research_id}Research extends AspectUnlockableResearchWithParents {{
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"{research_id}");
    public {research_id}Research() {{
        super(ID,GIVEN_ASPECTS, List.of({parentStatement}));
    }}

    {givenAspectsStatement}
}}
'''
        clzNames.append((f'{research_id}Research',research_id))
        with open(outFilePath,mode='w+') as f:
            f.write(text)
    else:
        for k in considering.keys():
            if k != 'setParents' and k != 'setParentsHidden' and k != 'setEntityTriggers' and k != 'setItemTriggers' and k != 'setAspectTriggers':
                print(research_id, considering, researchDifficultyStatement)
                raise Exception

        clzNames.append((f'{research_id}Research',research_id))
        if len(entityToScan) != 0 or len(itemToScan) != 0 or len(aspectToScan) != 0:
            text = f'''package thaumcraft.api.research.impl.thaumaturgy.focus;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;
import java.util.Set;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class {research_id}Research extends ResearchNoteUnlockedAndCopyableResearchAndThemedAndOwnedWarpAndTriggersWithParents {{
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"{research_id}");
    public {research_id}Research() {{
        super(ID,
                {researchDifficultyStatement},
                List.of({parentStatement}),
                0,
                Set.of({','.join(entityToScan)}),
                Set.of({','.join(aspectToScan)}),
                Set.of({','.join(itemToScan)})
        );
    }}
    {givenAspectsStatement}

    private static final Aspect THEMED_ASPECT = {max_pair[0]};
    @Override
    public @NotNull Aspect getResearchThemedAspect() {{
        return THEMED_ASPECT;
    }}
    @Override
    public AspectList<Aspect> getResearchGivenAspects() {{
        return GIVEN_ASPECTS;
    }}
    
    @Override
    public @UnmodifiableView AspectList<Aspect> getCopyResearchBaseAspects() {{
        return GIVEN_ASPECTS;
    }}
}}
'''
        else:
            text = f'''package thaumcraft.api.research.impl.thaumaturgy.focus;

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class {research_id}Research extends ResearchNoteUnlockedAndCopyableResearchAndThemedWithParents {{
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"{research_id}");
    public {research_id}Research() {{
        super(ID,{researchDifficultyStatement}, List.of({parentStatement}));
    }}

    {givenAspectsStatement}
    private static final Aspect THEMED_ASPECT = {max_pair[0]};
    @Override
    public @NotNull Aspect getResearchThemedAspect() {{
        return THEMED_ASPECT;
    }}
    @Override
    public AspectList<Aspect> getResearchGivenAspects() {{
        return GIVEN_ASPECTS;
    }}

    @Override
    public @UnmodifiableView AspectList<Aspect> getCopyResearchBaseAspects() {{
        return GIVEN_ASPECTS;
    }}
}}
'''
        with open(outFilePath,mode='w+') as f:
            f.write(text)

for clzName in clzNames:
    print(f'public static @NotNull {clzName[0]} {clzName[1]} = new {clzName[0]}();')