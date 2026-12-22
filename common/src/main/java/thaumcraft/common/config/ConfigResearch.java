package thaumcraft.common.config;

//import net.minecraft.world.level.block.Blocks;
//import net.minecraft.world.item.Items;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.crafting.IRecipe;
//import net.minecraft.nbt.NBTTagByte;
//import net.minecraft.nbt.NBTTagCompound;
//import net.minecraft.resources.ResourceLocation;
//import thaumcraft.api.ThaumcraftApi;
//import thaumcraft.api.aspects.Aspect;
//import thaumcraft.api.aspects.aspectlists.AspectList;
//import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;
//import thaumcraft.api.aspects.Aspects;
//import thaumcraft.api.crafting.arcane.ShapedArcaneRecipe;
//import thaumcraft.api.crafting.crucible.CrucibleRecipe;
//import thaumcraft.api.crafting.infusion.InfusionRecipe;
//import thaumcraft.api.crafting.infusion.SimpleInfusionEnchantmentRecipe;
//import thaumcraft.api.crafting.arcane.AbstractArcaneRecipe;
//import thaumcraft.api.nodes.types.NodeType;
//import thaumcraft.api.research.client.ResearchCategory;
//import thaumcraft.api.research.ResearchItem;
//import thaumcraft.api.research.client.ResearchPage;
//import thaumcraft.common.blocks.junkbox.ItemJarNode;
//import thaumcraft.common.items.ThaumcraftItemInstances;
//import thaumcraft.common.items.wands.wandtypes.WandCastingItem;
//import thaumcraft.common.lib.crafting.InfusionRunicAugmentRecipe;
//
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.List;
@Deprecated(forRemoval = true)
public class ConfigResearch {
//   public static ItemStack wand = null;
//   public static HashMap<String,Object> recipes = new HashMap<>();

   public static void init() {
//      wand = new ItemStack(ConfigItems.WandCastingItem, 1, 0);
//      ((WandCastingItem)wand.getItem()).setCap(wand, ConfigItems.IRON_WAND_CAP);
//      ((WandCastingItem)wand.getItem()).setRod(wand, ConfigItems.WOOD_WAND_ROD);
//      initCategories();
//      initBasicResearch();
//      initThaumaturgyResearch();
//      initAlchemyResearch();
//      initArtificeResearch();
//      initGolemancyResearch();
//      initEldritchResearch();
   }

   private static void initCategories() {
//      ResearchCategory.registerCategory("BASICS", new ResourceLocation("thaumcraft", "textures/item/thaumonomiconcheat.png"), new ResourceLocation("thaumcraft", "textures/gui/gui_researchback.png"));
//      ResearchCategory.registerCategory("THAUMATURGY", new ResourceLocation("thaumcraft", "textures/misc/r_thaumaturgy.png"), new ResourceLocation("thaumcraft", "textures/gui/gui_researchback.png"));
//      ResearchCategory.registerCategory("ALCHEMY", new ResourceLocation("thaumcraft", "textures/misc/r_crucible.png"), new ResourceLocation("thaumcraft", "textures/gui/gui_researchback.png"));
//      ResearchCategory.registerCategory("ARTIFICE", new ResourceLocation("thaumcraft", "textures/misc/r_artifice.png"), new ResourceLocation("thaumcraft", "textures/gui/gui_researchback.png"));
//      ResearchCategory.registerCategory("GOLEMANCY", new ResourceLocation("thaumcraft", "textures/misc/r_golemancy.png"), new ResourceLocation("thaumcraft", "textures/gui/gui_researchback.png"));
//      ResearchCategory.registerCategory("ELDRITCH", new ResourceLocation("thaumcraft", "textures/misc/r_eldritch.png"), new ResourceLocation("thaumcraft", "textures/gui/gui_researchbackeldritch.png"));
   }

   private static void initThaumaturgyResearch() {
//      (new ResearchItem("BASICTHAUMATURGY", "THAUMATURGY",
//              new LinkedHashAspectList<>(), 0, 0, 0, wand))
//              .setPages(new ResearchPage("tc.research_page.BASICTHAUMATURGY.1"),
//                      new ResearchPage("tc.research_page.BASICTHAUMATURGY.2"),
//                      new ResearchPage((IRecipe)recipes.get("WandCapIron")),
//                      new ResearchPage((IRecipe)recipes.get("WandBasic")))
//              .setAutoUnlock().setStub().setRound().registerResearchItem();

//      (new ResearchItem("FOCUSFIRE", "THAUMATURGY",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.FIRE, 3)
//                      .addAll(Aspects.MAGIC, 3)
//              , 2, -2, 1, new ItemStack(ConfigItems.itemFocusFire)))
//              .setPages(new ResearchPage("tc.research_page.FOCUSFIRE.1"),
//                      new ResearchPage("tc.research_page.FOCUSFIRE.2"),
//                      new ResearchPage((AbstractArcaneRecipe)recipes.get("FocusFire")))
//              .setParents("BASICTHAUMATURGY")
//              .registerResearchItem();
//      (new ResearchItem("FOCUSFROST", "THAUMATURGY",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.WATER, 3)
//                      .addAll(Aspects.MAGIC, 3)
//                      .addAll(Aspects.COLD, 6)
//              , 1, -5, 1,
//              new ItemStack(ConfigItems.itemFocusFrost)))
//              .setPages(new ResearchPage("tc.research_page.FOCUSFROST.1"),
//                      new ResearchPage((AbstractArcaneRecipe)recipes.get("FocusFrost")))
//              .setConcealed().setSecondary().setParents("FOCUSFIRE")
//              .registerResearchItem();
//      (new ResearchItem("FOCUSHELLBAT", "THAUMATURGY",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.TRAVEL, 3)
//                      .addAll(Aspects.BEAST, 6)
//                      .addAll(Aspects.FIRE, 3)
//                      .addAll(Aspects.MAGIC, 3),
//              3, -7, 2, new ItemStack(ConfigItems.itemFocusHellbat)))
//              .setPages(new ResearchPage("tc.research_page.FOCUSHELLBAT.1"),
//                      new ResearchPage((InfusionRecipe)recipes.get("FocusHellbat")))
//              .setHidden().setEntityTriggers("Thaumcraft.Firebat")
//              .setAspectTriggers(Aspects.FIRE)
//              .setParentsHidden("FOCUSFIRE", "INFUSION")
//              .registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("FOCUSHELLBAT", 2);
//      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigItems.itemFocusHellbat), 1);
//      (new ResearchItem("FOCUSEXCAVATION", "THAUMATURGY", (new LinkedHashAspectList<>())
//              .addAll(Aspects.EARTH, 3)
//              .addAll(Aspects.ENTROPY, 3)
//              .addAll(Aspects.MAGIC, 3),
//              0, -3, 2,
//              new ItemStack(ConfigItems.itemFocusExcavation)))
//              .setPages(new ResearchPage("tc.research_page.FOCUSEXCAVATION.1"),
//                      new ResearchPage((AbstractArcaneRecipe)recipes.get("FocusExcavation")))
//              .setConcealed().setParents("FOCUSFIRE").registerResearchItem();

//      if (Config.wardedStone) {
//         (new ResearchItem("FOCUSWARDING", "THAUMATURGY", (new LinkedHashAspectList<>())
//                 .addAll(Aspects.EARTH, 6)
//                 .addAll(Aspects.ARMOR, 3).addAll(Aspects.ORDER, 3)
//                 .addAll(Aspects.MIND, 3),
//                 -2, -4, 3,
//                 new ItemStack(ConfigItems.itemFocusWarding)))
//                 .setPages(new ResearchPage("tc.research_page.FOCUSWARDING.1"),
//                         new ResearchPage((InfusionRecipe)recipes.get("FocusWarding")))
//                 .setConcealed().setParents("FOCUSEXCAVATION", "INFUSION").registerResearchItem();
//      }

//      (new ResearchItem("FOCUSSHOCK", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 3).addAll(Aspects.ENERGY, 6).addAll(
//              Aspects.MAGIC, 3), 3, -5, 1, new ItemStack(ConfigItems.itemFocusShock))).setPages(
//                      new ResearchPage("tc.research_page.FOCUSSHOCK.1"),
//                      new ResearchPage((AbstractArcaneRecipe)recipes.get("FocusShock")))
//              .setConcealed().setSecondary().setParents("FOCUSFIRE").registerResearchItem();
//      (new ResearchItem("FOCUSTRADE", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.EARTH, 3).addAll(Aspects.EXCHANGE, 6).addAll(
//              Aspects.MAGIC, 3), 4, -3, 2, new ItemStack(ConfigItems.itemFocusTrade))).setPages(new ResearchPage("tc.research_page.FOCUSTRADE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("FocusTrade"))).setConcealed().setParents("FOCUSFIRE").registerResearchItem();

//      (new ResearchItem("FOCUSPORTABLEHOLE", "THAUMATURGY", (new LinkedHashAspectList<>())
//              .addAll(Aspects.TRAVEL, 3)
//              .addAll(Aspects.ENTROPY, 3)
//              .addAll(Aspects.ELDRITCH, 6)
//              .addAll(Aspects.AIR, 3), 7, -2, 2,
//              new ItemStack(ConfigItems.itemFocusPortableHole)))
//              .setPages(new ResearchPage("tc.research_page.FOCUSPORTABLEHOLE.1"),
//                      new ResearchPage((InfusionRecipe)recipes.get("FocusPortableHole")))
//              .setConcealed().setParents("FOCUSTRADE", "INFUSION").registerResearchItem();
//      (new ResearchItem("FOCUSPOUCH", "THAUMATURGY", (new LinkedHashAspectList<>())
//              .addAll(Aspects.VOID, 6)
//              .addAll(Aspects.MAGIC, 3)
//              .addAll(Aspects.TOOL, 3),
//              4, -1, 1,
//              new ItemStack(ConfigItems.itemFocusPouch)))
//              .setPages(new ResearchPage("tc.research_page.FOCUSPOUCH.1"),
//                      new ResearchPage((AbstractArcaneRecipe)recipes.get("FocusPouch")))
//              .setParents("FOCUSFIRE").setSecondary().registerResearchItem();
//      (new ResearchItem("CAP_iron")).setAutoUnlock().registerResearchItem();
//      (new ResearchItem("CAP_gold", "THAUMATURGY",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.METAL, 3)
//                      .addAll(Aspects.GREED, 3)
//                      .addAll(Aspects.TOOL, 3),
//              3, 2, 1,
//              new ItemStack(ConfigItems.itemWandCap, 1, 1)))
//              .setPages(new ResearchPage("tc.research_page.CAP_gold.1"),
//                      new ResearchPage((AbstractArcaneRecipe)recipes.get("WandCapGold")))
//              .setParents("BASICTHAUMATURGY").registerResearchItem();
//      (new ResearchItem("CAP_thaumium", "THAUMATURGY",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.METAL, 6)
//                      .addAll(Aspects.MAGIC, 6)
//                      .addAll(Aspects.TOOL, 3)
//                      .addAll(Aspects.AURA, 3),
//              5, 4, 2,
//              new ItemStack(ConfigItems.itemWandCap, 1, 2)))
//              .setPages(
//                      new ResearchPage("tc.research_page.CAP_thaumium.1"),
//                      new ResearchPage((AbstractArcaneRecipe)recipes.get("WandCapThaumiumInert")),
//                      new ResearchPage((InfusionRecipe)recipes.get("WandCapThaumium")))
//              .setParents("CAP_gold", "THAUMIUM", "INFUSION")
//              .registerResearchItem();

//      if (Config.foundCopperIngot) {
//         (new ResearchItem("CAP_copper", "THAUMATURGY", (new LinkedHashAspectList<>())
//                 .addAll(Aspects.METAL, 3)
//                 .addAll(Aspects.EXCHANGE, 3)
//                 .addAll(Aspects.TOOL, 3), 2, 0, 1,
//                 new ItemStack(ConfigItems.itemWandCap, 1, 3)))
//                 .setPages(new ResearchPage("tc.research_page.CAP_copper.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandCapCopper"))
//         ).setParents("BASICTHAUMATURGY").registerResearchItem();
//      }

//      if (Config.foundSilverIngot) {
//         (new ResearchItem("CAP_silver", "THAUMATURGY",
//                 (new LinkedHashAspectList<>())
//                         .addAll(Aspects.METAL, 3)
//                         .addAll(Aspects.GREED, 3)
//                         .addAll(Aspects.TOOL, 3)
//                         .addAll(Aspects.AURA, 3),
//                 5, 1, 1, new ItemStack(ConfigItems.itemWandCap, 1, 4)))
//                 .setPages(new ResearchPage("tc.research_page.CAP_silver.1"),
//                         new ResearchPage((AbstractArcaneRecipe)recipes.get("WandCapSilverInert")),
//                         new ResearchPage((InfusionRecipe)recipes.get("WandCapSilver")))
//                 .setConcealed().setParents("CAP_gold", "INFUSION").registerResearchItem();
//      }

//      (new ResearchItem("ROD_wood"))
//              .setAutoUnlock().registerResearchItem();
//      (new ResearchItem("ROD_greatwood", "THAUMATURGY",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.TOOL, 3)
//                      .addAll(Aspects.TREE, 6)
//                      .addAll(Aspects.MAGIC, 3),
//              -5, 2, 1,
//              new ItemStack(ConfigItems.itemWandRod, 1, 0)))
//              .setPages(new ResearchPage("tc.research_page.ROD_greatwood.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandRodGreatwood")))
//              .setParents("BASICTHAUMATURGY").registerResearchItem();
//      (new ResearchItem("ROD_reed", "THAUMATURGY",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.TOOL, 3)
//                      .addAll(Aspects.AIR, 6)
//                      .addAll(Aspects.PLANT, 3)
//                      .addAll(Aspects.MAGIC, 3),
//              -5, -1, 2, new ItemStack(ConfigItems.itemWandRod, 1, 5)))
//              .setPages(new ResearchPage("tc.research_page.ROD_reed.1"), new ResearchPage((InfusionRecipe)recipes.get("WandRodReed")))
//              .setSecondary().setConcealed().setParents("ROD_greatwood", "INFUSION")
//              .registerResearchItem();
//      (new ResearchItem("ROD_blaze", "THAUMATURGY", (new LinkedHashAspectList<>())
//              .addAll(Aspects.TOOL, 3)
//              .addAll(Aspects.FIRE, 6).addAll(Aspects.ENERGY, 3)
//              .addAll(Aspects.MAGIC, 3), -7, 0, 2, new ItemStack(ConfigItems.itemWandRod, 1, 6))).setPages(new ResearchPage("tc.research_page.ROD_blaze.1"), new ResearchPage((InfusionRecipe)recipes.get("WandRodBlaze")))
//              .setSecondary().setConcealed().setParents("ROD_greatwood", "INFUSION").registerResearchItem();
//      (new ResearchItem("ROD_obsidian", "THAUMATURGY", (new LinkedHashAspectList<>())
//              .addAll(Aspects.TOOL, 3)
//              .addAll(Aspects.EARTH, 6)
//              .addAll(Aspects.FIRE, 3)
//              .addAll(Aspects.MAGIC, 3), -8, 2, 2, new ItemStack(ConfigItems.itemWandRod, 1, 1))).setPages(new ResearchPage("tc.research_page.ROD_obsidian.1"), new ResearchPage((InfusionRecipe)recipes.get("WandRodObsidian"))).setSecondary().setConcealed().setParents("ROD_greatwood", "INFUSION").registerResearchItem();
//      (new ResearchItem("ROD_ice", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3)
//              .addAll(Aspects.COLD, 6)
//              .addAll(Aspects.WATER, 3)
//              .addAll(Aspects.MAGIC, 3), -7, 4, 2, new ItemStack(ConfigItems.itemWandRod, 1, 3))).setPages(new ResearchPage("tc.research_page.ROD_ice.1"), new ResearchPage((InfusionRecipe)recipes.get("WandRodIce"))).setSecondary().setConcealed().setParents("ROD_greatwood", "INFUSION").registerResearchItem();
//      (new ResearchItem("ROD_quartz", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3)
//              .addAll(Aspects.ORDER, 6).addAll(
//              Aspects.CRYSTAL, 3).addAll(Aspects.MAGIC, 3), -5, 5, 2, new ItemStack(ConfigItems.itemWandRod, 1, 4))).setPages(new ResearchPage("tc.research_page.ROD_quartz.1"), new ResearchPage((InfusionRecipe)recipes.get("WandRodQuartz"))).setSecondary().setConcealed().setParents("ROD_greatwood", "INFUSION").registerResearchItem();
//      (new ResearchItem("ROD_bone", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3)
//              .addAll(Aspects.ENTROPY, 6).addAll(
//              Aspects.UNDEAD, 3).addAll(
//              Aspects.MAGIC, 3), -3, 0, 2, new ItemStack(ConfigItems.itemWandRod, 1, 7))).setPages(new ResearchPage("tc.research_page.ROD_bone.1"), new ResearchPage((InfusionRecipe)recipes.get("WandRodBone"))).setSecondary().setConcealed().setParents("ROD_greatwood", "INFUSION").registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("ROD_bone", 1);
//      (new ResearchItem("ROD_silverwood", "THAUMATURGY", (new LinkedHashAspectList<>())
//              .addAll(Aspects.TOOL, 6)
//              .addAll(Aspects.TREE, 6)
//              .addAll(Aspects.MAGIC, 9),
//              -2, 5, 3, new ItemStack(ConfigItems.itemWandRod, 1, 2)))
//              .setPages(new ResearchPage("tc.research_page.ROD_silverwood.1"),
//                      new ResearchPage((InfusionRecipe)recipes.get("WandRodSilverwood")))
//              .setParents("ROD_greatwood", "INFUSION").registerResearchItem();
      /*ArrayList<AbstractArcaneRecipe> scer = new ArrayList<>();
      AspectList<Aspect>al1 = new LinkedHashAspectList<>();
      AspectList<Aspect>al2 = new LinkedHashAspectList<>();
      AspectList<Aspect>al3 = new LinkedHashAspectList<>();
      int cost = (int)((float)(ConfigItems.IRON_WAND_CAP.getCraftCost() * ConfigItems.WOOD_WAND_ROD.getCraftCost()) * 1.5F);

      for(Aspect as : Aspects.getPrimalAspects()) {
         al1.addAll(as, cost);
      }

      ItemStack sceptre1 = new ItemStack(ConfigItems.WandCastingItem, 1, cost);
      ((WandCastingItem)sceptre1.getItem()).setCap(sceptre1, ConfigItems.IRON_WAND_CAP);
      ((WandCastingItem)sceptre1.getItem()).setRod(sceptre1, ConfigItems.WOOD_WAND_ROD);
      sceptre1.setTagInfo("sceptre", new NBTTagByte((byte)1));
      ShapedArcaneRecipe r1 = new ShapedArcaneRecipe("SCEPTRE", sceptre1, al1, " TF", " RT", "T  ", 'T', ConfigItems.IRON_WAND_CAP.getItem(), 'R', ConfigItems.WOOD_WAND_ROD.getItem(), 'F', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1));
      scer.add(r1);
      cost = (int)((float)(ConfigItems.GOLD_WAND_CAP.getCraftCost() * ConfigItems.GREATWOOD_WAND_ROD.getCraftCost()) * 1.5F);

      for(Aspect as : Aspects.getPrimalAspects()) {
         al2.addAll(as, cost);
      }

      ItemStack sceptre2 = new ItemStack(ConfigItems.WandCastingItem, 1, cost);
      ((WandCastingItem)sceptre2.getItem()).setCap(sceptre2, ConfigItems.GOLD_WAND_CAP);
      ((WandCastingItem)sceptre2.getItem()).setRod(sceptre2, ConfigItems.GREATWOOD_WAND_ROD);
      sceptre2.setTagInfo("sceptre", new NBTTagByte((byte)1));
      ShapedArcaneRecipe r2 = new ShapedArcaneRecipe("SCEPTRE", sceptre2, al2, " TF", " RT", "T  ", 'T', ConfigItems.GOLD_WAND_CAP.getItem(), 'R', ConfigItems.GREATWOOD_WAND_ROD.getItem(), 'F', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1));
      scer.add(r2);
      cost = (int)((float)(ConfigItems.THAUMIUM_WAND_CAP.getCraftCost() * ConfigItems.SILVERWOOD_WAND_ROD.getCraftCost()) * 1.5F);

      for(Aspect as : Aspects.getPrimalAspects()) {
         al3.addAll(as, cost);
      }

      ItemStack sceptre3 = new ItemStack(ConfigItems.WandCastingItem, 1, cost);
      ((WandCastingItem)sceptre3.getItem()).setCap(sceptre3, ConfigItems.THAUMIUM_WAND_CAP);
      ((WandCastingItem)sceptre3.getItem()).setRod(sceptre3, ConfigItems.SILVERWOOD_WAND_ROD);
      sceptre3.setTagInfo("sceptre", new NBTTagByte((byte)1));
      ShapedArcaneRecipe r3 = new ShapedArcaneRecipe("SCEPTRE", sceptre3, al3, " TF", " RT", "T  ", 'T', ConfigItems.THAUMIUM_WAND_CAP.getItem(), 'R', ConfigItems.SILVERWOOD_WAND_ROD.getItem(), 'F', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1));
      scer.add(r3);*/
//      (new ResearchItem("SCEPTRE", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 6).addAll(Aspects.CRAFT, 6).addAll(
//              Aspects.TREE, 6).addAll(
//              Aspects.MAGIC, 9), 0, 4, 3, sceptre3)).setPages(new ResearchPage("tc.research_page.SCEPTRE.1"), new ResearchPage(scer.toArray(new AbstractArcaneRecipe[0]))).setConcealed().setParents("ROD_silverwood").registerResearchItem();
//      (new ResearchItem("ROD_greatwood_staff", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.TREE, 6).addAll(
//              Aspects.MAGIC, 3), -1, 7, 1, new ItemStack(ConfigItems.itemWandRod, 1, 50))).setPages(new ResearchPage("tc.research_page.ROD_greatwood_staff.1"), new ResearchPage("tc.research_page.ROD_greatwood_staff.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandRodGreatwoodStaff"))).setParents("ROD_silverwood").registerResearchItem();
//      (new ResearchItem("ROD_reed_staff", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.AIR, 6).addAll(
//              Aspects.PLANT, 3).addAll(
//              Aspects.MAGIC, 3), -5, -2, 2, new ItemStack(ConfigItems.itemWandRod, 1, 55))).setPages(new ResearchPage("tc.research_page.ROD_reed_staff.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandRodReedStaff"))).setSecondary().setConcealed().setParents("ROD_reed").setParentsHidden("ROD_greatwood_staff").registerResearchItem();
//      (new ResearchItem("ROD_blaze_staff", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.FIRE, 6).addAll(
//              Aspects.ENERGY, 3).addAll(Aspects.MAGIC, 3), -8, -1, 2, new ItemStack(ConfigItems.itemWandRod, 1, 56))).setPages(new ResearchPage("tc.research_page.ROD_blaze_staff.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandRodBlazeStaff"))).setSecondary().setConcealed().setParents("ROD_blaze").setParentsHidden("ROD_greatwood_staff").registerResearchItem();
//      (new ResearchItem("ROD_obsidian_staff", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.EARTH, 6).addAll(
//              Aspects.FIRE, 3).addAll(Aspects.MAGIC, 3), -9, 2, 2, new ItemStack(ConfigItems.itemWandRod, 1, 51))).setPages(new ResearchPage("tc.research_page.ROD_obsidian_staff.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandRodObsidianStaff"))).setSecondary().setConcealed().setParents("ROD_obsidian").setParentsHidden("ROD_greatwood_staff").registerResearchItem();
//      (new ResearchItem("ROD_ice_staff", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.COLD, 6).addAll(
//              Aspects.WATER, 3).addAll(Aspects.MAGIC, 3), -8, 5, 2, new ItemStack(ConfigItems.itemWandRod, 1, 53))).setPages(new ResearchPage("tc.research_page.ROD_ice_staff.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandRodIceStaff"))).setSecondary().setConcealed().setParents("ROD_ice").setParentsHidden("ROD_greatwood_staff").registerResearchItem();
//      (new ResearchItem("ROD_quartz_staff", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.ORDER, 6).addAll(
//              Aspects.CRYSTAL, 3).addAll(Aspects.MAGIC, 3), -4, 6, 2, new ItemStack(ConfigItems.itemWandRod, 1, 54))).setPages(new ResearchPage("tc.research_page.ROD_quartz_staff.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandRodQuartzStaff"))).setSecondary().setConcealed().setParents("ROD_quartz").setParentsHidden("ROD_greatwood_staff").registerResearchItem();
//      (new ResearchItem("ROD_bone_staff", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.ENTROPY, 6).addAll(
//              Aspects.UNDEAD, 3).addAll(
//              Aspects.MAGIC, 3), -2, -1, 2, new ItemStack(ConfigItems.itemWandRod, 1, 57))).setPages(new ResearchPage("tc.research_page.ROD_bone_staff.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandRodBoneStaff"))).setSecondary().setConcealed().setParents("ROD_bone").setParentsHidden("ROD_greatwood_staff").registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("ROD_bone_staff", 1);
//      (new ResearchItem("ROD_silverwood_staff", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 6).addAll(
//              Aspects.TREE, 6).addAll(
//              Aspects.MAGIC, 9), -1, 5, 3, new ItemStack(ConfigItems.itemWandRod, 1, 52))).setPages(new ResearchPage("tc.research_page.ROD_silverwood_staff.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandRodSilverwoodStaff"))).setSecondary().setConcealed().setParents("ROD_silverwood").setParentsHidden("ROD_greatwood_staff").registerResearchItem();
//      (new ResearchItem("WANDPED", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.AURA, 6).addAll(Aspects.MAGIC, 3).addAll(
//              Aspects.EXCHANGE, 3).addAll(Aspects.ENERGY, 3), -9, -6, 2, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 5))).setPages(new ResearchPage("tc.research_page.WANDPED.1"), new ResearchPage((InfusionRecipe)recipes.get("WandPed"))).setConcealed().setParents("INFUSION", "NODEPRESERVE", "NODESTABILIZER").registerResearchItem();
//      (new ResearchItem("VISAMULET", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.AURA, 3).addAll(Aspects.MAGIC, 6).addAll(
//              Aspects.ENERGY, 3).addAll(Aspects.VOID, 3), -9, -8, 2, new ItemStack(ConfigItems.itemAmuletVis, 1, 1))).setPages(new ResearchPage("tc.research_page.VISAMULET.1"), new ResearchPage((InfusionRecipe)recipes.get("VisAmulet")), new ResearchPage("tc.research_page.VISAMULET.2")).setConcealed().setParents("WANDPED").registerResearchItem();
//      (new ResearchItem("WANDPEDFOC", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.AURA, 6).addAll(Aspects.MAGIC, 6).addAll(
//              Aspects.EXCHANGE, 6).addAll(Aspects.ENERGY, 3).addAll(Aspects.TOOL, 3), -10, -7, 3, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 8))).setPages(new ResearchPage("tc.research_page.WANDPEDFOC.1"), new ResearchPage((InfusionRecipe)recipes.get("WandPedFocus"))).setSecondary().setConcealed().setParents("WANDPED").registerResearchItem();
//      (new ResearchItem("NODESTABILIZER", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.AURA, 4).addAll(Aspects.ORDER, 4).addAll(
//              Aspects.ENERGY, 4), -7, -4, 1, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 9))).setPages(new ResearchPage("tc.research_page.NODESTABILIZER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("NodeStabilizerBlock")), new ResearchPage("tc.research_page.NODESTABILIZER.2")).setParents("NODEPRESERVE").registerResearchItem();
//      (new ResearchItem("NODESTABILIZERADV", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.AURA, 9).addAll(Aspects.MAGIC, 6).addAll(
//              Aspects.ORDER, 6).addAll(Aspects.ENERGY, 6), -8, -3, 2, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 9))).setPages(new ResearchPage("tc.research_page.NODESTABILIZERADV.1"), new ResearchPage((InfusionRecipe)recipes.get("NodeStabilizerAdv"))).setSecondary().setConcealed().setParents("NODESTABILIZER").registerResearchItem();
//      (new ResearchItem("VISPOWER", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.AURA, 3).addAll(Aspects.MECHANISM, 3).addAll(
//              Aspects.ENERGY, 6), -5, -6, 2, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 11))).setPages(new ResearchPage("tc.research_page.VISPOWER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("NodeTransducer")), new ResearchPage("tc.research_page.VISPOWER.2"), new ResearchPage("tc.research_page.VISPOWER.3"), new ResearchPage((AbstractArcaneRecipe)recipes.get("NodeRelay")), new ResearchPage("tc.research_page.VISPOWER.4"), new ResearchPage("tc.research_page.VISPOWER.5")).setParents("NODESTABILIZER").setSpecial().registerResearchItem();
//      (new ResearchItem("VISCHARGERELAY", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.AURA, 3).addAll(
//              Aspects.MECHANISM, 3).addAll(
//              Aspects.ENERGY, 6), -7, -6, 2, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 2))).setPages(new ResearchPage("tc.research_page.VISCHARGERELAY.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("NodeChargeRelay"))).setParents("VISPOWER", "WANDPED").setParentsHidden("ROD_greatwood").setSecondary().setConcealed().registerResearchItem();
//      (new ResearchItem("FOCALMANIPULATION", "THAUMATURGY",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.MAGIC, 8)
//                      .addAll(Aspects.TOOL, 8)
//                      .addAll(Aspects.CRAFT, 5)
//                      .addAll(Aspects.CRYSTAL, 5)
//                      .addAll(Aspects.ENERGY, 5),
//              -3, -8, 2, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 13)))
//              .setPages(new ResearchPage("tc.research_page.FOCALMANIPULATION.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("FocalManipulator")), new ResearchPage("tc.research_page.FOCALMANIPULATION.2"))
//              .setParentsHidden("INFUSION", "FOCUSFIRE").setParents("VISPOWER").registerResearchItem();
//      (new ResearchItem("VAMPBAT", "THAUMATURGY", (new LinkedHashAspectList<>()).addAll(Aspects.HUNGER, 5).addAll(Aspects.LIFE, 5).addAll(
//              Aspects.MAGIC, 5), 4, -8, 1, new ResourceLocation("thaumcraft", "textures/foci/vampirebats.png"))).setPages(new ResearchPage("focus.upgrade.vampirebats.text")).setSecondary().setParents("FOCUSHELLBAT").setParentsHidden("FOCALMANIPULATION").registerResearchItem();
   }

   private static void initArtificeResearch() {
//      (new ResearchItem("BASICARTIFACE", "ARTIFICE", new LinkedHashAspectList<>(), 0, 1, 0, new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1))).setPages(new ResearchPage("tc.research_page.BASICARTIFACE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("PrimalCharm")), new ResearchPage((IRecipe)recipes.get("MundaneAmulet")), new ResearchPage((IRecipe)recipes.get("MundaneRing")), new ResearchPage((IRecipe)recipes.get("MundaneBelt")), new ResearchPage((AbstractArcaneRecipe)recipes.get("MirrorGlass"))).setStub().setRound().setAutoUnlock().registerResearchItem();
//      (new ResearchItem("ARCANESTONE", "ARTIFICE", new LinkedHashAspectList<>(), 5, -2, 0, new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 6))).setPages(new ResearchPage("tc.research_page.ARCANESTONE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneStone1")), new ResearchPage((IRecipe)recipes.get("ArcaneStone2")), new ResearchPage((IRecipe)recipes.get("ArcaneStone3")), new ResearchPage((IRecipe)recipes.get("ArcaneStone4"))).setStub().setAutoUnlock().setRound().registerResearchItem();
//      (new ResearchItem("GRATE", "ARTIFICE", new LinkedHashAspectList<>(), 2, -1, 0, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 5))).setPages(new ResearchPage("tc.research_page.GRATE.1"), new ResearchPage((IRecipe)recipes.get("Grate"))).setStub().setAutoUnlock().setRound().registerResearchItem();
//      (new ResearchItem("TABLE", "ARTIFICE", new LinkedHashAspectList<>(), 0, -1, 0, new ItemStack(ConfigBlocks.blockTable))).setPages(new ResearchPage("tc.research_page.TABLE.1"), new ResearchPage((IRecipe)recipes.get("Table"))).setStub().setAutoUnlock().setRound().registerResearchItem();
//      (new ResearchItem("ARCTABLE", "ARTIFICE", new LinkedHashAspectList<>(), -1, -3, 0, new ItemStack(ConfigBlocks.blockTable, 1, 15))).setPages(new ResearchPage("tc.research_page.ARCTABLE.1"), new ResearchPage((List)recipes.get("ArcTable"))).setStub().setAutoUnlock().setRound().setParents("TABLE").registerResearchItem();
//      (new ResearchItem("RESTABLE", "ARTIFICE", new LinkedHashAspectList<>(), 1, -3, 0, new ItemStack(ConfigBlocks.blockTable, 1, 1))).setPages(new ResearchPage("tc.research_page.RESTABLE.1"), new ResearchPage((List)recipes.get("ResTable"))).setStub().setAutoUnlock().setRound().setParents("TABLE").registerResearchItem();
//      (new ResearchItem("THAUMOMETER", "ARTIFICE", new LinkedHashAspectList<>(), 2, 1, 0, new ItemStack(ThaumcraftItemInstances.THAUMOMETER()))).setStub().setAutoUnlock().setRound().setPages(new ResearchPage("tc.research_page.THAUMOMETER.1"), new ResearchPage((IRecipe)recipes.get("Thaumometer"))).registerResearchItem();
//      (new ResearchItem("PAVETRAVEL", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TRAVEL, 3).addAll(Aspects.EARTH, 3).addAll(
//              Aspects.FLIGHT, 3), 4, -4, 1, new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 2))).setPages(new ResearchPage("tc.research_page.PAVETRAVEL.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("PaveTravel"))).setParents("ARCANESTONE").setSecondary().registerResearchItem();
//      (new ResearchItem("PAVEWARD", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MOTION, 3).addAll(Aspects.TRAP, 3).addAll(
//              Aspects.BEAST, 3), 6, -4, 1, new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 3))).setPages(new ResearchPage("tc.research_page.PAVEWARD.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("PaveWard")), new ResearchPage("tc.research_page.PAVEWARD.2")).setParents("ARCANESTONE").setSecondary().registerResearchItem();
//      (new ResearchItem("GOGGLES", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 3).addAll(Aspects.AURA, 3).addAll(
//              Aspects.MAGIC, 3), 4, 1, 1, new ItemStack(ConfigItems.itemGoggles))).setPages(new ResearchPage("tc.research_page.GOGGLES.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("Goggles"))).setParents("THAUMOMETER").setConcealed().registerResearchItem();
//      (new ResearchItem("ARCANEEAR", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 3).addAll(Aspects.ENERGY, 3).addAll(
//              Aspects.AIR, 3), 6, 0, 1, new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 1))).setPages(new ResearchPage("tc.research_page.ARCANEEAR.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneEar"))).setParents("GOGGLES").setConcealed().registerResearchItem();
//      (new ResearchItem("SINSTONE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 3).addAll(Aspects.DARKNESS, 3).addAll(
//              Aspects.ELDRITCH, 3).addAll(Aspects.AURA, 3), 6, 2, 1, new ItemStack(ConfigItems.itemCompassStone, 1, 1))).setPages(new ResearchPage("tc.research_page.SINSTONE.1"), new ResearchPage((InfusionRecipe)recipes.get("SinStone"))).setParents("GOGGLES").setConcealed().registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("SINSTONE", 2);
//      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigItems.itemCompassStone), 1);
//      (new ResearchItem("LEVITATOR", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MOTION, 3).addAll(Aspects.FLIGHT, 3).addAll(
//              Aspects.AIR, 3), -3, -3, 1, new ItemStack(ConfigBlocks.blockLifter))).setPages(new ResearchPage("tc.research_page.LEVITATOR.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("Levitator"))).setConcealed().setParents("NITOR").registerResearchItem();
//      (new ResearchItem("INFERNALFURNACE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.FIRE, 6).addAll(Aspects.METAL, 3).addAll(
//              Aspects.CRAFT, 3).addAll(Aspects.AURA, 3), -4, -1, 2, new ResourceLocation("thaumcraft", "textures/misc/r_infernalfurnace.png"))).setPages(new ResearchPage("tc.research_page.INFERNALFURNACE.1"), new ResearchPage((List)recipes.get("InfernalFurnace")), new ResearchPage("tc.research_page.INFERNALFURNACE.2")).setParents("NITOR", "ALUMENTUM").setConcealed().registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("INFERNALFURNACE", 2);
//      (new ResearchItem("BELLOWS", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 6).addAll(Aspects.MECHANISM, 3).addAll(
//              Aspects.MOTION, 3), -6, -2, 1, new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 0))).setPages(new ResearchPage("tc.research_page.BELLOWS.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("Bellows")), new ResearchPage("tc.research_page.BELLOWS.2")).setParents("INFERNALFURNACE").setSecondary().setConcealed().registerResearchItem();
//      (new ResearchItem("ENCHFABRIC", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.CLOTH, 3).addAll(Aspects.MAGIC, 3), 0, 3, 1, new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()))).setPages(new ResearchPage("tc.research_page.ENCHFABRIC.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("EnchantedFabric")), new ResearchPage("tc.research_page.ENCHFABRIC.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("RobeChest")), new ResearchPage((AbstractArcaneRecipe)recipes.get("RobeLegs")), new ResearchPage((AbstractArcaneRecipe)recipes.get("RobeBoots"))).setSecondary().registerResearchItem();
//      (new ResearchItem("INFUSION", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 6).addAll(Aspects.MECHANISM, 3).addAll(
//              Aspects.CRAFT, 6), -4, 5, 2, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 2))).setPages(new ResearchPage("tc.research_page.INFUSION.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("InfusionMatrix")), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcanePedestal")), new ResearchPage("tc.research_page.INFUSION.2"), new ResearchPage((List)recipes.get("InfusionAltar")), new ResearchPage("tc.research_page.INFUSION.3"), new ResearchPage("tc.research_page.INFUSION.4"), new ResearchPage("tc.research_page.INFUSION.5")).setParents("DISTILESSENTIA").setConcealed().registerResearchItem();
//      (new ResearchItem("FLUXSCRUB", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.TRAP, 3).addAll(
//              Aspects.AIR, 3).addAll(Aspects.WATER, 3), -8, -3, 1, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 14))).setPages(new ResearchPage("tc.research_page.FLUXSCRUB.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("FluxScrubber"))).setParentsHidden("INFUSION").setParents("VISPOWER", "BELLOWS", "TUBES").setSecondary().registerResearchItem();
//      (new ResearchItem("RUNICARMOR", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.ARMOR, 6).addAll(Aspects.AIR, 3).addAll(
//              Aspects.MAGIC, 3).addAll(
//              Aspects.ENERGY, 3).addAll(Aspects.MIND, 3), 3, 4, 3, new ItemStack(ConfigItems.itemRingRunic, 1, 1))).setPages(new ResearchPage("tc.research_page.RUNICARMOR.1"), new ResearchPage("tc.research_page.RUNICARMOR.2"), new ResearchPage((InfusionRecipe)recipes.get("RunicRing")), new ResearchPage((InfusionRecipe)recipes.get("RunicAmulet")), new ResearchPage((InfusionRecipe)recipes.get("RunicGirdle"))).setParentsHidden("INFUSION").setParents("ENCHFABRIC").setConcealed().registerResearchItem();
//      (new ResearchItem("RUNICCHARGED", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.ARMOR, 3).addAll(
//              Aspects.ENERGY, 6), 2, 3, 2, new ItemStack(ConfigItems.itemRingRunic, 1, 2))).setPages(new ResearchPage("tc.research_page.RUNICCHARGED.1"), new ResearchPage((InfusionRecipe)recipes.get("RunicRingCharged"))).setParents("RUNICARMOR").setSecondary().setConcealed().registerResearchItem();
//      (new ResearchItem("RUNICHEALING", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.ARMOR, 3).addAll(
//              Aspects.HEAL, 4).addAll(Aspects.WATER, 4), 4, 3, 2, new ItemStack(ConfigItems.itemRingRunic, 1, 3))).setPages(new ResearchPage("tc.research_page.RUNICHEALING.1"), new ResearchPage((InfusionRecipe)recipes.get("RunicRingHealing"))).setParents("RUNICARMOR").setSecondary().setConcealed().registerResearchItem();
//      (new ResearchItem("RUNICKINETIC", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.ARMOR, 3).addAll(
//              Aspects.AIR, 6), 2, 5, 2, new ItemStack(ConfigItems.itemGirdleRunic, 1, 1))).setPages(new ResearchPage("tc.research_page.RUNICKINETIC.1"), new ResearchPage((InfusionRecipe)recipes.get("RunicGirdleKinetic"))).setParents("RUNICARMOR").setSecondary().setConcealed().registerResearchItem();
//      (new ResearchItem("RUNICEMERGENCY", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.ARMOR, 3).addAll(
//              Aspects.EARTH, 4).addAll(Aspects.VOID, 4), 4, 5, 2, new ItemStack(ConfigItems.itemAmuletRunic, 1, 1))).setPages(new ResearchPage("tc.research_page.RUNICEMERGENCY.1"), new ResearchPage((InfusionRecipe)recipes.get("RunicAmuletEmergency"))).setParents("RUNICARMOR").setSecondary().setConcealed().registerResearchItem();
//      ArrayList<AbstractArcaneRecipe> banners = new ArrayList<>();
//
//      for(int a = 0; a < 16; ++a) {
//         banners.add((AbstractArcaneRecipe)recipes.get("Banner_" + a));
//      }
//
//      ItemStack is = new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 8);
//      is.setTagCompound(new NBTTagCompound());
//      is.stackTagCompound.setByte("color", (byte)10);
//      (new ResearchItem("BANNERS", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 3).addAll(Aspects.CLOTH, 3).addAll(
//              Aspects.MAGIC, 1), 4, 8, 1, is)).setPages(new ResearchPage("tc.research_page.BANNERS.1"), new ResearchPage(banners.toArray(new AbstractArcaneRecipe[0]))).setHidden().setItemTriggers(new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 8)).setSecondary().registerResearchItem();
//      ArrayList<InfusionRecipe> raug = new ArrayList<>();
//
//      for(int a = 0; a <= 4; ++a) {
//         ItemStack in = new ItemStack(ConfigItems.itemChestRobe);
//         if (a > 0) {
//            in.setTagInfo("RS.HARDEN", new NBTTagByte((byte)a));
//         }
//
//         raug.add(new InfusionRunicAugmentRecipe(in));
//      }
//
//      (new ResearchItem("RUNICAUGMENTATION", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.ARMOR, 3).addAll(
//              Aspects.EXCHANGE, 4).addAll(Aspects.GREED, 4), 6, 4, 1, new ResourceLocation("thaumcraft", "textures/misc/r_runicupg.png"))).setPages(new ResearchPage("tc.research_page.RUNICAUGMENTATION.1"), new ResearchPage(raug.toArray(new InfusionRecipe[0])), new ResearchPage("tc.research_page.RUNICAUGMENTATION.2")).setParents("RUNICARMOR").setConcealed().registerResearchItem();
//      (new ResearchItem("BOOTSTRAVELLER", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TRAVEL, 3).addAll(Aspects.EARTH, 3).addAll(
//              Aspects.FLIGHT, 3).addAll(Aspects.WATER, 3), -1, 5, 2, new ItemStack(ConfigItems.itemBootsTraveller))).setPages(new ResearchPage("tc.research_page.BOOTSTRAVELLER.1"), new ResearchPage((InfusionRecipe)recipes.get("BootsTraveller"))).setParents("ENCHFABRIC", "INFUSION").setConcealed().registerResearchItem();
//      (new ResearchItem("HOVERHARNESS", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.FLIGHT, 6).addAll(Aspects.TRAVEL, 6).addAll(
//              Aspects.AIR, 6).addAll(Aspects.MECHANISM, 3), 1, 7, 3, new ItemStack(ConfigItems.itemHoverHarness))).setPages(new ResearchPage("tc.research_page.HOVERHARNESS.1"), new ResearchPage((InfusionRecipe)recipes.get("HoverHarness")), new ResearchPage("tc.research_page.HOVERHARNESS.2")).setParents("BOOTSTRAVELLER").setConcealed().registerResearchItem();
//      (new ResearchItem("HOVERGIRDLE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.FLIGHT, 6).addAll(Aspects.TRAVEL, 3).addAll(
//              Aspects.AIR, 3).addAll(Aspects.MOTION, 6), 2, 7, 3, new ItemStack(ConfigItems.itemGirdleHover))).setPages(new ResearchPage("tc.research_page.HOVERGIRDLE.1"), new ResearchPage((InfusionRecipe)recipes.get("HoverGirdle"))).setHidden().setAspectTriggers(
//              Aspects.FLIGHT).setParents("HOVERHARNESS").setSecondary().registerResearchItem();
//      if (Config.allowMirrors) {
//         (new ResearchItem("MIRROR", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TRAVEL, 6).addAll(Aspects.ELDRITCH, 3).addAll(
//                 Aspects.DARKNESS, 3).addAll(Aspects.CRYSTAL, 3),
//                 -1, 8, 2, new ItemStack(ConfigBlocks.blockMirror, 1, 0)))
//                 .setPages(new ResearchPage("tc.research_page.MIRROR.1"), new ResearchPage("tc.research_page.MIRROR.2"),
//                 new ResearchPage((InfusionRecipe)recipes.get("Mirror")), new ResearchPage("tc.research_page.MIRROR.3"))
//                 .setHidden().setEntityTriggers("Enderman")
//                 .setItemTriggers(new ItemStack(Items.ender_pearl),
//                 new ItemStack(Blocks.portal, 1, 32767),
//                 new ItemStack(Blocks.end_portal, 1, 32767),
//                 new ItemStack(Blocks.end_portal_frame, 1, 32767))
//                 .setParents("INFUSION").registerResearchItem();
//         (new ResearchItem("MIRRORHAND", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 6).addAll(Aspects.ELDRITCH, 3).addAll(
//                 Aspects.CRYSTAL, 3).addAll(Aspects.TRAVEL, 3), 1, 9, 2, new ItemStack(ConfigItems.itemHandMirror))).setPages(new ResearchPage("tc.research_page.MIRRORHAND.1"), new ResearchPage((InfusionRecipe)recipes.get("MirrorHand"))).setConcealed().setSecondary().setParents("MIRROR").registerResearchItem();
//         (new ResearchItem("MIRRORESSENTIA", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TRAVEL, 6).addAll(Aspects.ELDRITCH, 3).addAll(
//                 Aspects.WATER, 3).addAll(Aspects.MAGIC, 3), -1, 10, 2, new ItemStack(ConfigBlocks.blockMirror, 1, 6))).setPages(new ResearchPage("tc.research_page.MIRRORESSENTIA.1"), new ResearchPage((InfusionRecipe)recipes.get("MirrorEssentia")), new ResearchPage("tc.research_page.MIRRORESSENTIA.2")).setSecondary().setConcealed().setParents("MIRROR").registerResearchItem();
//      }
//
//      (new ResearchItem("ARCANEBORE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MINE, 6).addAll(Aspects.MOTION, 3).addAll(
//              Aspects.MECHANISM, 3).addAll(Aspects.TOOL, 3), -3, 8, 2, new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 5))).setPages(new ResearchPage("tc.research_page.ARCANEBORE.1"), new ResearchPage((InfusionRecipe)recipes.get("ArcaneBore")), new ResearchPage("tc.research_page.ARCANEBORE.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneBoreBase")), new ResearchPage("tc.research_page.ARCANEBORE.3")).setConcealed().setParents("FOCUSEXCAVATION", "INFUSION").registerResearchItem();
//      (new ResearchItem("ARCANELAMP", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.LIGHT, 3).addAll(Aspects.SENSES, 3).addAll(
//              Aspects.DARKNESS, 3), -3, 1, 1, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 7))).setPages(new ResearchPage("tc.research_page.ARCANELAMP.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneLamp")), new ResearchPage("ARCANEBORE", "tc.research_page.ARCANELAMP.2")).setSecondary().setParents("NITOR").registerResearchItem();
//      (new ResearchItem("LAMPGROWTH", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.LIGHT, 3).addAll(Aspects.PLANT, 6).addAll(
//              Aspects.LIFE, 3).addAll(Aspects.CROP, 3), -4, 3, 2, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 8))).setPages(new ResearchPage("tc.research_page.LAMPGROWTH.1"), new ResearchPage((InfusionRecipe)recipes.get("LampGrowth"))).setHidden().setAspectTriggers(
//              Aspects.LIGHT, Aspects.CROP).setParents("ARCANELAMP", "INFUSION").registerResearchItem();
//      (new ResearchItem("LAMPFERTILITY", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.BEAST, 6).addAll(Aspects.LIFE, 6).addAll(
//              Aspects.LIGHT, 3), -2, 3, 2, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 13))).setPages(new ResearchPage("tc.research_page.LAMPFERTILITY.1"), new ResearchPage((InfusionRecipe)recipes.get("LampFertility"))).setHidden().setAspectTriggers(
//              Aspects.LIGHT, Aspects.LIFE).setParents("ARCANELAMP", "INFUSION").registerResearchItem();
//      (new ResearchItem("BONEBOW",
//              "ARTIFICE",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.WEAPON, 3)
//                      .addAll(Aspects.AIR, 3)
//                      .addAll(Aspects.MOTION, 3),
//              -7, 1, 1,
//              new ItemStack(ConfigItems.itemBowBone)))
//              .setPages(new ResearchPage("tc.research_page.BONEBOW.1"),
//                      new ResearchPage((AbstractArcaneRecipe)recipes.get("BoneBow")))
//              .setHidden()
//              .setItemTriggers(
//                      new ItemStack(Items.bow, 1, 32767),
//                      new ItemStack(Items.bone)
//              )
//              .registerResearchItem();
//      ArrayList<AbstractArcaneRecipe> rcbb = new ArrayList<>();
//
//      for(int a = 0; a < 6; ++a) {
//         rcbb.add((AbstractArcaneRecipe)recipes.get("PrimalArrow_" + a));
//      }
//
//      (new ResearchItem("PRIMALARROW", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.WEAPON, 3).addAll(Aspects.AIR, 3).addAll(
//              Aspects.FIRE, 3).addAll(Aspects.WATER, 3).addAll(Aspects.EARTH, 3).addAll(Aspects.ORDER, 3).addAll(
//              Aspects.ENTROPY, 3), -9, 0, 2, new ItemStack(ConfigItems.itemPrimalArrow, 1, 32767))).setPages(new ResearchPage("tc.research_page.PRIMALARROW.1"), new ResearchPage(rcbb.toArray(new AbstractArcaneRecipe[0])), new ResearchPage("tc.research_page.PRIMALARROW.2"), new ResearchPage("tc.research_page.PRIMALARROW.3")).setConcealed().setParents("BONEBOW").registerResearchItem();
//      (new ResearchItem("ELEMENTALAXE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.WATER, 3).addAll(
//              Aspects.MOTION, 3), -7, 4, 2, new ItemStack(ConfigItems.itemAxeElemental))).setPages(new ResearchPage("tc.research_page.ELEMENTALAXE.1"), new ResearchPage((InfusionRecipe)recipes.get("ElementalAxe")), new ResearchPage("tc.research_page.ELEMENTALAXE.2")).setParents("THAUMIUM", "INFUSION").setConcealed().registerResearchItem();
//      (new ResearchItem("ELEMENTALPICK", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.FIRE, 3).addAll(
//              Aspects.SENSES, 3), -7, 3, 2, new ItemStack(ConfigItems.itemPickElemental))).setPages(new ResearchPage("tc.research_page.ELEMENTALPICK.1"), new ResearchPage((InfusionRecipe)recipes.get("ElementalPick")), new ResearchPage("tc.research_page.ELEMENTALPICK.2")).setParents("THAUMIUM", "INFUSION").setConcealed().registerResearchItem();
//      (new ResearchItem("ELEMENTALSWORD", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.WEAPON, 3).addAll(Aspects.AIR, 3).addAll(
//              Aspects.ENERGY, 3), -7, 5, 2, new ItemStack(ConfigItems.itemSwordElemental))).setPages(new ResearchPage("tc.research_page.ELEMENTALSWORD.1"), new ResearchPage((InfusionRecipe)recipes.get("ElementalSword"))).setParents("THAUMIUM", "INFUSION").setConcealed().registerResearchItem();
//      (new ResearchItem("ELEMENTALSHOVEL", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.EARTH, 3).addAll(
//              Aspects.CRAFT, 3), -7, 6, 2, new ItemStack(ConfigItems.itemShovelElemental))).setPages(new ResearchPage("tc.research_page.ELEMENTALSHOVEL.1"), new ResearchPage((InfusionRecipe)recipes.get("ElementalShovel")), new ResearchPage("tc.research_page.ELEMENTALSHOVEL.2")).setParents("THAUMIUM", "INFUSION").setConcealed().registerResearchItem();
//      (new ResearchItem("ELEMENTALHOE", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.LIFE, 3).addAll(
//              Aspects.CROP, 3), -7, 7, 2, new ItemStack(ConfigItems.itemHoeElemental))).setPages(new ResearchPage("tc.research_page.ELEMENTALHOE.1"), new ResearchPage((InfusionRecipe)recipes.get("ElementalHoe"))).setParents("THAUMIUM", "INFUSION").setConcealed().registerResearchItem();
//      if (Config.wardedStone) {
//         (new ResearchItem("WARDEDARCANA", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 6).addAll(Aspects.MIND, 3).addAll(
//                 Aspects.MECHANISM, 3).addAll(Aspects.ARMOR, 3), -5, -4, 2, new ItemStack(ConfigItems.itemArcaneDoor))).setPages(new ResearchPage("tc.research_page.WARDEDARCANA.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneDoor")), new ResearchPage("tc.research_page.WARDEDARCANA.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("IronKey")), new ResearchPage((AbstractArcaneRecipe)recipes.get("GoldKey")), new ResearchPage("tc.research_page.WARDEDARCANA.3"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcanePressurePlate")), new ResearchPage("tc.research_page.WARDEDARCANA.4"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WardedGlass"))).setParents("THAUMIUM").registerResearchItem();
//      }
//
//      (new ResearchItem("JARBRAIN", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.HUNGER, 3).addAll(Aspects.MIND, 3).addAll(
//              Aspects.UNDEAD, 3).addAll(Aspects.GREED, 3), -5, 9, 2,
//              new ItemStack(ConfigBlocks.blockJar, 1, 1)))
//              .setPages(new ResearchPage("tc.research_page.JARBRAIN.1"),
//                      new ResearchPage((InfusionRecipe)recipes.get("JarBrain")))
//              .setParents("INFUSION").setHidden()
//              .setItemTriggers(new ItemStack(QUICKSILVER))
//              .setEntityTriggers("Thaumcraft.BrainyZombie", "Thaumcraft.GiantBrainyZombie")
//              .registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("JARBRAIN", 3);
//      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigBlocks.blockJar, 1, 1), 1);
//      (new ResearchItem("INFUSIONENCHANTMENT", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 6).addAll(Aspects.MIND, 3).addAll(
//              Aspects.WEAPON, 3).addAll(Aspects.ARMOR, 3).addAll(Aspects.TOOL, 3), -6, 11, 3, new ResourceLocation("thaumcraft", "textures/misc/r_enchant.png"))).setPages(new ResearchPage("tc.research_page.INFUSIONENCHANTMENT.1"), new ResearchPage("tc.research_page.INFUSIONENCHANTMENT.2"), new ResearchPage("tc.research_page.INFUSIONENCHANTMENT.3"), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnchRepair")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnchHaste")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch0")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch1")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch2")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch3")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch4")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch5")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch6")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch7")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch8")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch9")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch10")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch11")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch12")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch13")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch14")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch15")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch16")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch17")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch18")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch19")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch20")), new ResearchPage((SimpleInfusionEnchantmentRecipe)recipes.get("InfEnch21"))).setConcealed().setParents("JARBRAIN").registerResearchItem();
//      (new ResearchItem("ARMORFORTRESS", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.ARMOR, 5).addAll(
//              Aspects.CRAFT, 5), -8, 9, 2, new ItemStack(ConfigItems.itemHelmetFortress))).setPages(new ResearchPage("tc.research_page.ARMORFORTRESS.1"), new ResearchPage("tc.research_page.ARMORFORTRESS.2"), new ResearchPage((InfusionRecipe)recipes.get("ThaumiumFortressHelm")), new ResearchPage((InfusionRecipe)recipes.get("ThaumiumFortressChest")), new ResearchPage((InfusionRecipe)recipes.get("ThaumiumFortressLegs"))).setParents("THAUMIUM", "INFUSIONENCHANTMENT").setHidden().setAspectTriggers(
//              Aspects.ARMOR).registerResearchItem();
//      (new ResearchItem("HELMGOGGLES", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 5).addAll(Aspects.AURA, 3).addAll(
//              Aspects.ARMOR, 3), -9, 7, 2, new ItemStack(ConfigItems.itemGoggles))).setPages(new ResearchPage("tc.research_page.HELMGOGGLES.1"), new ResearchPage((InfusionRecipe)recipes.get("HelmGoggles"))).setParentsHidden("GOGGLES").setParents("ARMORFORTRESS").setConcealed().setSecondary().registerResearchItem();
//      (new ResearchItem("MASKGRINNINGDEVIL", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.HEAL, 5).addAll(Aspects.MIND, 5).addAll(
//              Aspects.ARMOR, 3), -10, 8, 2, new ResourceLocation("thaumcraft", "textures/misc/r_mask0.png"))).setPages(new ResearchPage("tc.research_page.MASKGRINNINGDEVIL.1"), new ResearchPage((InfusionRecipe)recipes.get("MaskGrinningDevil"))).setParents("ARMORFORTRESS").setConcealed().setSecondary().registerResearchItem();
//      (new ResearchItem("MASKANGRYGHOST", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.ENTROPY, 5).addAll(Aspects.DEATH, 5).addAll(
//              Aspects.ARMOR, 3), -10, 9, 2, new ResourceLocation("thaumcraft", "textures/misc/r_mask1.png"))).setPages(new ResearchPage("tc.research_page.MASKANGRYGHOST.1"), new ResearchPage((InfusionRecipe)recipes.get("MaskAngryGhost"))).setParents("ARMORFORTRESS").setConcealed().setSecondary().registerResearchItem();
//      (new ResearchItem("MASKSIPPINGFIEND", "ARTIFICE", (new LinkedHashAspectList<>()).addAll(Aspects.UNDEAD, 5).addAll(Aspects.LIFE, 5).addAll(
//              Aspects.ARMOR, 3), -10, 10, 2, new ResourceLocation("thaumcraft", "textures/misc/r_mask2.png"))).setPages(new ResearchPage("tc.research_page.MASKSIPPINGFIEND.1"), new ResearchPage((InfusionRecipe)recipes.get("MaskSippingFiend"))).setParents("ARMORFORTRESS").setConcealed().setSecondary().registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("MASKANGRYGHOST", 1);
//      ThaumcraftApi.addWarpToResearch("MASKSIPPINGFIEND", 1);
   }

   private static void initAlchemyResearch() {
//      (new ResearchItem("PHIAL", "ALCHEMY", new LinkedHashAspectList<>(), 0, -2, 0, new ItemStack(ConfigItems.itemEssence, 1, 0))).setPages(new ResearchPage("tc.research_page.PHIAL.1"), new ResearchPage((IRecipe)recipes.get("Phial"))).setStub().setRound().setAutoUnlock().registerResearchItem();
//      ArrayList<CrucibleRecipe> cruc = new ArrayList<>();
//
//      for(int a = 0; a < 6; ++a) {
//         cruc.add((CrucibleRecipe)recipes.get("BalancedShard_" + a));
//      }
//
////      (new ResearchItem("CRUCIBLE", "ALCHEMY", new LinkedHashAspectList<>(), 0, 0, 0, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 0))).setPages(new ResearchPage("tc.research_page.CRUCIBLE.1"), new ResearchPage("tc.research_page.CRUCIBLE.2"), new ResearchPage("tc.research_page.CRUCIBLE.3"), new ResearchPage((List)recipes.get("Crucible")), new ResearchPage("tc.research_page.CRUCIBLE.4"), new ResearchPage(cruc.toArray(new CrucibleRecipe[0])), new ResearchPage("tc.research_page.CRUCIBLE.5"), new ResearchPage(new ItemStack(ConfigItems.itemShard, 1, 6))).setStub().setAutoUnlock().registerResearchItem();
//      (new ResearchItem("NITOR", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.LIGHT, 3).addAll(Aspects.FIRE, 1), 2, -1, 1, new ItemStack(ThaumcraftItemInstances.NITOR()))).setPages(new ResearchPage("tc.research_page.NITOR.1"), new ResearchPage((CrucibleRecipe)recipes.get("Nitor"))).setParents("CRUCIBLE").registerResearchItem();
//      (new ResearchItem("ALUMENTUM", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.ENERGY, 3).addAll(Aspects.FIRE, 1), 2, 1, 1, new ItemStack(ThaumcraftItemInstances.ALUMENTUM()))).setPages(new ResearchPage("tc.research_page.ALUMENTUM.1"), new ResearchPage((CrucibleRecipe)recipes.get("Alumentum"))).setParents("CRUCIBLE").registerResearchItem();
//      (new ResearchItem("ALCHEMICALDUPLICATION", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.GREED, 3).addAll(
//              Aspects.CRAFT, 3), -4, 0, 1, new ResourceLocation("thaumcraft", "textures/misc/r_alchmult.png"))).setPages(new ResearchPage("tc.research_page.ALCHEMICALDUPLICATION.1"), new ResearchPage((CrucibleRecipe)recipes.get("AltGunpowder")), new ResearchPage((CrucibleRecipe)recipes.get("AltSlime")), new ResearchPage((CrucibleRecipe)recipes.get("AltClay")), new ResearchPage((CrucibleRecipe)recipes.get("AltGlowstone")), new ResearchPage((CrucibleRecipe)recipes.get("AltInk"))).setConcealed().setSecondary().setParents("TALLOW").registerResearchItem();
//      (new ResearchItem("ALCHEMICALMANUFACTURE", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.EXCHANGE, 3).addAll(
//              Aspects.CRAFT, 3), -5, -2, 1, new ResourceLocation("thaumcraft", "textures/misc/r_alchman.png"))).setPages(new ResearchPage("tc.research_page.ALCHEMICALMANUFACTURE.1"), new ResearchPage((CrucibleRecipe)recipes.get("AltWeb")), new ResearchPage((CrucibleRecipe)recipes.get("AltMossyCobble")), new ResearchPage((CrucibleRecipe)recipes.get("AltIce"))).setConcealed().setSecondary().setParents("ALCHEMICALDUPLICATION").registerResearchItem();
//      (new ResearchItem("ENTROPICPROCESSING", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 1).addAll(Aspects.ENTROPY, 3).addAll(
//              Aspects.CRAFT, 1), -6, 1, 1, new ResourceLocation("thaumcraft", "textures/misc/r_alchent.png"))).setPages(new ResearchPage("tc.research_page.ENTROPICPROCESSING.1"), new ResearchPage((CrucibleRecipe)recipes.get("AltCrackedBrick")), new ResearchPage((CrucibleRecipe)recipes.get("AltBonemeal"))).setConcealed().setSecondary().setParents("ALCHEMICALDUPLICATION").registerResearchItem();
//      (new ResearchItem("LIQUIDDEATH", "ALCHEMY", (new LinkedHashAspectList<>())
//              .addAll(Aspects.DEATH, 3)
//              .addAll(Aspects.POISON, 3)
//              .addAll(Aspects.ENTROPY, 1)
//              .addAll(Aspects.WATER, 1), -7, 3, 2, new ItemStack(ConfigItems.itemBucketDeath))).setPages(new ResearchPage("tc.research_page.LIQUIDDEATH.1"), new ResearchPage((CrucibleRecipe)recipes.get("LiquidDeath"))).setHidden().setAspectTriggers(
//              Aspects.DEATH, Aspects.POISON).setParents("ENTROPICPROCESSING").registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("LIQUIDDEATH", 3);
//      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigItems.itemBucketDeath), 1);
//      (new ResearchItem("BOTTLETAINT", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.TAINT, 5).addAll(Aspects.MAGIC, 3).addAll(
//              Aspects.ENTROPY, 1).addAll(Aspects.WATER, 1), -8, 1, 2, new ItemStack(ConfigItems.itemBottleTaint))).setPages(new ResearchPage("tc.research_page.BOTTLETAINT.1"), new ResearchPage((CrucibleRecipe)recipes.get("BottleTaint"))).setHidden().setAspectTriggers(
//              Aspects.TAINT).setParents("ENTROPICPROCESSING").registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("BOTTLETAINT", 2);
//      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigItems.itemBottleTaint), 1);
//      (new ResearchItem("THAUMIUM", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.MAGIC, 3), -1, 3, 1, new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()))).setPages(new ResearchPage("tc.research_page.THAUMIUM.1"), new ResearchPage((CrucibleRecipe)recipes.get("Thaumium")), new ResearchPage((IRecipe)recipes.get("ThaumiumAxe")), new ResearchPage((IRecipe)recipes.get("ThaumiumSword")), new ResearchPage((IRecipe)recipes.get("ThaumiumPick")), new ResearchPage((IRecipe)recipes.get("ThaumiumShovel")), new ResearchPage((IRecipe)recipes.get("ThaumiumHoe")), new ResearchPage((IRecipe)recipes.get("ThaumiumHelm")), new ResearchPage((IRecipe)recipes.get("ThaumiumChest")), new ResearchPage((IRecipe)recipes.get("ThaumiumLegs")), new ResearchPage((IRecipe)recipes.get("ThaumiumBoots"))).setHidden().setAspectTriggers(
//              Aspects.METAL).setParents("CRUCIBLE").registerResearchItem();
//      (new ResearchItem("PUREIRON", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.ORDER, 3), -2, 5, 1, new ItemStack(ConfigItems.itemNugget, 1, 16))).setPages(new ResearchPage("tc.research_page.PUREIRON.1"), new ResearchPage((CrucibleRecipe)recipes.get("PureIron"))).setConcealed().setParents("THAUMIUM").registerResearchItem();
//      (new ResearchItem("PUREGOLD", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.ORDER, 2).addAll(
//              Aspects.GREED, 1), -4, 3, 1, new ItemStack(ConfigItems.itemNugget, 1, 31))).setPages(new ResearchPage("tc.research_page.PUREGOLD.1"), new ResearchPage((CrucibleRecipe)recipes.get("PureGold"))).setConcealed().setSecondary().setParents("PUREIRON").registerResearchItem();
//      if (Config.foundCopperOre && Config.foundCopperIngot) {
//         (new ResearchItem("PURECOPPER", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.ORDER, 2).addAll(
//                 Aspects.EXCHANGE, 1), -4, 5, 1, new ItemStack(ConfigItems.itemNugget, 1, 17))).setPages(new ResearchPage("tc.research_page.PURECOPPER.1"), new ResearchPage((CrucibleRecipe)recipes.get("PureCopper"))).setConcealed().setSecondary().setParents("PUREIRON").registerResearchItem();
//      }
//
//      if (Config.foundTinOre && Config.foundTinIngot) {
//         (new ResearchItem("PURETIN", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.ORDER, 2).addAll(
//                 Aspects.CRYSTAL, 1), -4, 7, 1, new ItemStack(ConfigItems.itemNugget, 1, 18))).setPages(new ResearchPage("tc.research_page.PURETIN.1"), new ResearchPage((CrucibleRecipe)recipes.get("PureTin"))).setConcealed().setSecondary().setParents("PUREIRON").registerResearchItem();
//      }
//
//      if (Config.foundSilverOre && Config.foundSilverIngot) {
//         (new ResearchItem("PURESILVER", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.ORDER, 2).addAll(
//                 Aspects.GREED, 1), -3, 8, 1, new ItemStack(ConfigItems.itemNugget, 1, 19))).setPages(new ResearchPage("tc.research_page.PURESILVER.1"), new ResearchPage((CrucibleRecipe)recipes.get("PureSilver"))).setConcealed().setSecondary().setParents("PUREIRON").registerResearchItem();
//      }
//
//      if (Config.foundLeadOre && Config.foundLeadIngot) {
//         (new ResearchItem("PURELEAD", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.ORDER, 3), -2, 9, 1, new ItemStack(ConfigItems.itemNugget, 1, 20))).setPages(new ResearchPage("tc.research_page.PURELEAD.1"), new ResearchPage((CrucibleRecipe)recipes.get("PureLead"))).setConcealed().setSecondary().setParents("PUREIRON").registerResearchItem();
//      }
//
//      (new ResearchItem("TRANSIRON", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.EXCHANGE, 3), 0, 5, 1, new ItemStack(ConfigItems.itemNugget, 1, 0))).setPages(new ResearchPage("tc.research_page.TRANSIRON.1"), new ResearchPage((CrucibleRecipe)recipes.get("TransIron"))).setConcealed().setParents("THAUMIUM").registerResearchItem();
//      (new ResearchItem("TRANSGOLD", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.EXCHANGE, 3), 2, 3, 1, new ItemStack(Items.gold_nugget))).setPages(new ResearchPage("tc.research_page.TRANSGOLD.1"), new ResearchPage((CrucibleRecipe)recipes.get("TransGold"))).setConcealed().setSecondary().setParents("TRANSIRON").registerResearchItem();
//      if (Config.foundCopperIngot) {
//         (new ResearchItem("TRANSCOPPER", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.EXCHANGE, 3), 2, 5, 1, new ItemStack(ConfigItems.itemNugget, 1, 1))).setPages(new ResearchPage("tc.research_page.TRANSCOPPER.1"), new ResearchPage((CrucibleRecipe)recipes.get("TransCopper"))).setConcealed().setSecondary().setParents("TRANSIRON").registerResearchItem();
//      }
//
//      if (Config.foundTinIngot) {
//         (new ResearchItem("TRANSTIN", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.EXCHANGE, 2).addAll(
//                 Aspects.CRYSTAL, 1), 2, 7, 1, new ItemStack(ConfigItems.itemNugget, 1, 2))).setPages(new ResearchPage("tc.research_page.TRANSTIN.1"), new ResearchPage((CrucibleRecipe)recipes.get("TransTin"))).setConcealed().setSecondary().setParents("TRANSIRON").registerResearchItem();
//      }
//
//      if (Config.foundSilverIngot) {
//         (new ResearchItem("TRANSSILVER", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.EXCHANGE, 2).addAll(
//                 Aspects.GREED, 1), 1, 8, 1, new ItemStack(ConfigItems.itemNugget, 1, 3))).setPages(new ResearchPage("tc.research_page.TRANSSILVER.1"), new ResearchPage((CrucibleRecipe)recipes.get("TransSilver"))).setConcealed().setSecondary().setParents("TRANSIRON").registerResearchItem();
//      }
//
//      if (Config.foundLeadIngot) {
//         (new ResearchItem("TRANSLEAD", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.EXCHANGE, 2).addAll(
//                 Aspects.ORDER, 1), 0, 9, 1, new ItemStack(ConfigItems.itemNugget, 1, 4))).setPages(new ResearchPage("tc.research_page.TRANSLEAD.1"), new ResearchPage((CrucibleRecipe)recipes.get("TransLead"))).setConcealed().setSecondary().setParents("TRANSIRON").registerResearchItem();
//      }
//
//      (new ResearchItem("TALLOW", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.FLESH, 3).addAll(Aspects.MAGIC, 1), -2, 0, 1, new ItemStack(ThaumcraftItemInstances.MAGIC_TALLOW()))).setPages(new ResearchPage("tc.research_page.TALLOW.1"), new ResearchPage((CrucibleRecipe)recipes.get("Tallow")), new ResearchPage((IRecipe)recipes.get("TallowCandle"))).setParents("CRUCIBLE").registerResearchItem();
//      (new ResearchItem("ETHEREALBLOOM", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 1).addAll(Aspects.PLANT, 6).addAll(
//              Aspects.HEAL, 3).addAll(Aspects.TAINT, 6), -2, -3, 2, new ItemStack(ConfigBlocks.blockCustomPlant, 1, 4))).setPages(new ResearchPage("tc.research_page.ETHEREALBLOOM.1"), new ResearchPage((CrucibleRecipe)recipes.get("EtherealBloom")), new ResearchPage("tc.research_page.ETHEREALBLOOM.2")).setHidden().setAspectTriggers(
//              Aspects.TAINT).setConcealed().setParents("CRUCIBLE").registerResearchItem();
//      (new ResearchItem("BATHSALTS", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.MIND, 3).addAll(Aspects.AURA, 3).addAll(
//              Aspects.ORDER, 3).addAll(Aspects.HEAL, 3), -4, -4, 2, new ItemStack(ConfigItems.itemBathSalts))).setPages(new ResearchPage("tc.research_page.BATHSALTS.1"), new ResearchPage((CrucibleRecipe)recipes.get("BathSalts"))).setHidden().registerResearchItem();
//      (new ResearchItem("SANESOAP", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.MIND, 5).addAll(Aspects.ORDER, 5).addAll(
//              Aspects.HEAL, 5).addAll(Aspects.ELDRITCH, 5), -3, -6, 1, new ItemStack(ConfigItems.itemSanitySoap))).setPages(new ResearchPage("tc.research_page.SANESOAP.1"), new ResearchPage((CrucibleRecipe)recipes.get("SaneSoap"))).setParents("BATHSALTS").registerResearchItem();
//      (new ResearchItem("ARCANESPA", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.MECHANISM, 3).addAll(
//              Aspects.ORDER, 3), -6, -5, 1, new ItemStack(ConfigBlocks.blockStoneDevice, 1, 12))).setPages(new ResearchPage("tc.research_page.ARCANESPA.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("ArcaneSpa"))).setSecondary().setParents("BATHSALTS").registerResearchItem();
//      (new ResearchItem("DISTILESSENTIA", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.MAGIC, 3).addAll(Aspects.WATER, 3).addAll(
//              Aspects.SLIME, 3), 5, -1, 1, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 1))).setPages(new ResearchPage("tc.research_page.DISTILESSENTIA.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("AlchemyFurnace")), new ResearchPage("tc.research_page.DISTILESSENTIA.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("Filter")), new ResearchPage((AbstractArcaneRecipe)recipes.get("Alembic")), new ResearchPage((AbstractArcaneRecipe)recipes.get("AlchemicalConstruct"))).setSiblings("JARLABEL").setParents("NITOR", "ALUMENTUM").registerResearchItem();
//      ArrayList<IRecipe> rc = new ArrayList<>();
//
//      for(int a = 0; a < Aspects.ALL_ASPECTS.size(); ++a) {
//         rc.add((IRecipe)recipes.get("JarLabel" + a));
//      }

//      (new ResearchItem("JARLABEL", "ALCHEMY", new LinkedHashAspectList<>(), 4, -3, 0, new ItemStack(ConfigBlocks.blockJar))).setPages(new ResearchPage("tc.research_page.JARLABEL.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WardedJar")), new ResearchPage("tc.research_page.JARLABEL.2"), new ResearchPage((IRecipe)recipes.get("JarLabel")), new ResearchPage("tc.research_page.JARLABEL.3"), new ResearchPage(rc.toArray(new IRecipe[0])), new ResearchPage((IRecipe)recipes.get("JarLabelNull"))).setParents("DISTILESSENTIA").setStub().setRound().registerResearchItem();
//      (new ResearchItem("JARVOID", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.ENTROPY, 3).addAll(
//              Aspects.VOID, 6), 5, -5, 1, new ItemStack(ConfigBlocks.blockJar, 1, 3))).setPages(new ResearchPage("tc.research_page.JARVOID.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("JarVoid"))).setParents("JARLABEL").setSecondary().setConcealed().registerResearchItem();
//      (new ResearchItem("TUBES", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.MAGIC, 3).addAll(
//              Aspects.EXCHANGE, 3), 7, 0, 1, new ItemStack(ConfigBlocks.blockTube, 1, 0))).setPages(new ResearchPage("tc.research_page.TUBES.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("Tube")), new ResearchPage("tc.research_page.TUBES.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TubeValve")), new ResearchPage("tc.research_page.TUBES.3"), new ResearchPage((AbstractArcaneRecipe)recipes.get("Resonator")), new ResearchPage("tc.research_page.TUBES.4")).setParents("DISTILESSENTIA").setSecondary().setConcealed().registerResearchItem();
//      (new ResearchItem("TUBEFILTER", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.MAGIC, 3).addAll(
//              Aspects.EXCHANGE, 3).addAll(Aspects.ORDER, 3), 9, 1, 2, new ItemStack(ConfigBlocks.blockTube, 1, 3))).setPages(new ResearchPage("tc.research_page.TUBEFILTER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TubeFilter")), new ResearchPage("tc.research_page.TUBEFILTER.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TubeRestrict")), new ResearchPage((AbstractArcaneRecipe)recipes.get("TubeOneway"))).setParents("TUBES").setSecondary().setConcealed().registerResearchItem();
//      (new ResearchItem("ESSENTIACRYSTAL", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 5).addAll(Aspects.CRYSTAL, 5).addAll(
//              Aspects.EXCHANGE, 3).addAll(Aspects.MAGIC, 5), 8, -2, 1, new ItemStack(ConfigBlocks.blockTube, 1, 7))).setPages(new ResearchPage("tc.research_page.ESSENTIACRYSTAL.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("EssentiaCrystalizer"))).setConcealed().setParents("TUBES").registerResearchItem();
//      (new ResearchItem("CENTRIFUGE", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.ENTROPY, 3).addAll(Aspects.MAGIC, 3).addAll(
//              Aspects.EXCHANGE, 3).addAll(Aspects.CRAFT, 3), 10, 0, 2, new ItemStack(ConfigBlocks.blockTube, 1, 2))).setPages(new ResearchPage("tc.research_page.CENTRIFUGE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("Centrifuge")), new ResearchPage("tc.research_page.CENTRIFUGE.2"), new ResearchPage("tc.research_page.CENTRIFUGE.3"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TubeBuffer"))).setParents("TUBEFILTER").setConcealed().registerResearchItem();
//      (new ResearchItem("THAUMATORIUM", "ALCHEMY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.MAGIC, 6).addAll(
//              Aspects.EXCHANGE, 3).addAll(Aspects.CRAFT, 3), 10, -2, 3, new ResourceLocation("thaumcraft", "textures/blocks/alchemyblock.png"))).setPages(new ResearchPage("tc.research_page.THAUMATORIUM.1"), new ResearchPage((List)recipes.get("Thaumatorium")), new ResearchPage("tc.research_page.THAUMATORIUM.2"), new ResearchPage("tc.research_page.THAUMATORIUM.3"), new ResearchPage((AbstractArcaneRecipe)recipes.get("MnemonicMatrix"))).setParents("CENTRIFUGE").setConcealed().registerResearchItem();
   }

   private static void initGolemancyResearch() {
//      (new ResearchItem("HUNGRYCHEST", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.HUNGER, 3).addAll(Aspects.VOID, 3), -1, 0, 1, new ItemStack(ConfigBlocks.blockChestHungry))).setPages(new ResearchPage("tc.research_page.HUNGRYCHEST.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("HungryChest"))).setSecondary().registerResearchItem();
//      (new ResearchItem("GOLEMFETTER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.TRAP, 3).addAll(Aspects.MECHANISM, 3), 4, 8, 1, new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 9))).setPages(new ResearchPage("tc.research_page.GOLEMFETTER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("GolemFetter"))).setParents("GOLEMSTONE").setSecondary().registerResearchItem();
//      (new ResearchItem("TRAVELTRUNK", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 3).addAll(Aspects.TRAVEL, 3).addAll(
//              Aspects.TREE, 3).addAll(
//              Aspects.VOID, 3), 0, 4, 2, new ItemStack(ConfigItems.itemTrunkSpawner))).setPages(new ResearchPage("tc.research_page.TRAVELTRUNK.1"), new ResearchPage((InfusionRecipe)recipes.get("TravelTrunk")), new ResearchPage("tc.research_page.TRAVELTRUNK.2"), new ResearchPage("UPGRADEAIR", "tc.research_page.TRAVELTRUNK.UAI"), new ResearchPage("UPGRADEEARTH", "tc.research_page.TRAVELTRUNK.UEA"), new ResearchPage("UPGRADEFIRE", "tc.research_page.TRAVELTRUNK.UFI"), new ResearchPage("UPGRADEWATER", "tc.research_page.TRAVELTRUNK.UWA"), new ResearchPage("UPGRADEORDER", "tc.research_page.TRAVELTRUNK.UOR"), new ResearchPage("UPGRADEENTROPY", "tc.research_page.TRAVELTRUNK.UEN")).setConcealed().setParents("INFUSION", "GOLEMWOOD").registerResearchItem();
//      (new ResearchItem("GOLEMSTRAW", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 3).addAll(Aspects.MOTION, 3).addAll(
//              Aspects.CROP, 3).addAll(
//              Aspects.EXCHANGE, 3), 0, 2, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 0))).setPages(new ResearchPage("tc.research_page.GOLEMSTRAW.1"), new ResearchPage("tc.research_page.GOLEMSTRAW.2"), new ResearchPage((CrucibleRecipe)recipes.get("GolemStraw")), new ResearchPage("tc.research_page.GOLEMSTRAW.3")).setSiblings("COREGATHER", "GOLEMBELL").setParents("HUNGRYCHEST").registerResearchItem();
//      (new ResearchItem("GOLEMWOOD", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 4).addAll(Aspects.MOTION, 4).addAll(
//              Aspects.TREE, 3).addAll(
//              Aspects.EXCHANGE, 3), 2, 4, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 1))).setPages(new ResearchPage("tc.research_page.GOLEMWOOD.1"), new ResearchPage((CrucibleRecipe)recipes.get("GolemWood"))).setSecondary().setParents("GOLEMSTRAW").registerResearchItem();
//      (new ResearchItem("GOLEMTALLOW", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 3).addAll(Aspects.MOTION, 3).addAll(
//              Aspects.FLESH, 3).addAll(Aspects.MAGIC, 3).addAll(
//              Aspects.EXCHANGE, 3), 4, 6, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 2))).setPages(new ResearchPage("tc.research_page.GOLEMTALLOW.1"), new ResearchPage((IRecipe)recipes.get("BlockTallow")), new ResearchPage((CrucibleRecipe)recipes.get("GolemTallow"))).setConcealed().setParents("GOLEMCLAY", "TALLOW").registerResearchItem();
//      (new ResearchItem("GOLEMCLAY", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 6).addAll(Aspects.MOTION, 6).addAll(
//              Aspects.EARTH, 3).addAll(Aspects.EXCHANGE, 3), 2, 6, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 3))).setPages(new ResearchPage("tc.research_page.GOLEMCLAY.1"), new ResearchPage((CrucibleRecipe)recipes.get("GolemClay"))).setSecondary().setConcealed().setParents("GOLEMWOOD").registerResearchItem();
//      (new ResearchItem("GOLEMFLESH", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 7).addAll(Aspects.MOTION, 7).addAll(
//              Aspects.FLESH, 6).addAll(
//              Aspects.EXCHANGE, 3), 4, 4, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 4))).setPages(new ResearchPage("tc.research_page.GOLEMFLESH.1"), new ResearchPage((IRecipe)recipes.get("BlockFlesh")), new ResearchPage((CrucibleRecipe)recipes.get("GolemFlesh"))).setConcealed().setParents("GOLEMWOOD").registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("GOLEMFLESH", 3);
//      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigItems.itemGolemPlacer, 1, 4), 1);
//      (new ResearchItem("GOLEMSTONE", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 6).addAll(Aspects.MOTION, 6).addAll(
//              Aspects.EARTH, 3).addAll(Aspects.EXCHANGE, 3), 2, 8, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 5))).setPages(new ResearchPage("tc.research_page.GOLEMSTONE.1"), new ResearchPage((CrucibleRecipe)recipes.get("GolemStone"))).setSecondary().setConcealed().setParents("GOLEMCLAY").registerResearchItem();
//      (new ResearchItem("GOLEMIRON", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 9).addAll(Aspects.MOTION, 9).addAll(
//              Aspects.METAL, 3).addAll(Aspects.EXCHANGE, 3), 0, 10, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 6))).setPages(new ResearchPage("tc.research_page.GOLEMIRON.1"), new ResearchPage((CrucibleRecipe)recipes.get("GolemIron"))).setSecondary().setConcealed().setParents("GOLEMSTONE").registerResearchItem();
//      (new ResearchItem("GOLEMTHAUMIUM", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 10).addAll(Aspects.MOTION, 10).addAll(
//              Aspects.METAL, 3).addAll(Aspects.MAGIC, 3).addAll(Aspects.EXCHANGE, 3), 2, 10, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 7))).setPages(new ResearchPage("tc.research_page.GOLEMTHAUMIUM.1"), new ResearchPage((IRecipe)recipes.get("BlockThaumium")), new ResearchPage((CrucibleRecipe)recipes.get("GolemThaumium"))).setConcealed().setParents("GOLEMIRON", "THAUMIUM").registerResearchItem();
//      (new ResearchItem("GOLEMBELL", "GOLEMANCY", new LinkedHashAspectList<>(), 3, 0, 0, new ItemStack(ConfigItems.itemGolemBell))).setPages(new ResearchPage("tc.research_page.GOLEMBELL.1"), new ResearchPage("tc.research_page.GOLEMBELL.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("GolemBell"))).setParents("GOLEMSTRAW").setStub().registerResearchItem();
//      (new ResearchItem("COREGATHER", "GOLEMANCY", new LinkedHashAspectList<>(), -3, 3, 1, new ItemStack(ConfigItems.itemGolemCore, 1, 2))).setPages(new ResearchPage("tc.research_page.COREGATHER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("CoreBlank")), new ResearchPage("tc.research_page.COREGATHER.2"), new ResearchPage((CrucibleRecipe)recipes.get("CoreGather"))).setConcealed().setParents("GOLEMSTRAW").setStub().registerResearchItem();
//      (new ResearchItem("COREFILL", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.HUNGER, 3).addAll(Aspects.EXCHANGE, 3).addAll(
//              Aspects.VOID, 3), -5, 3, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 0))).setPages(new ResearchPage("tc.research_page.COREFILL.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreFill"))).setConcealed().setSecondary().setParents("COREGATHER").registerResearchItem();
//      (new ResearchItem("COREEMPTY", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.VOID, 3).addAll(Aspects.EXCHANGE, 3).addAll(
//              Aspects.GREED, 3), -5, 1, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 1))).setPages(new ResearchPage("tc.research_page.COREEMPTY.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreEmpty"))).setConcealed().setSecondary().setParents("COREGATHER").registerResearchItem();
//      (new ResearchItem("CORESORTING", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.VOID, 3).addAll(Aspects.EXCHANGE, 3).addAll(
//              Aspects.GREED, 3).addAll(Aspects.HUNGER, 3), -7, 2, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 10))).setPages(new ResearchPage("tc.research_page.CORESORTING.1"), new ResearchPage((InfusionRecipe)recipes.get("CoreSorting"))).setConcealed().setSecondary().setParents("COREEMPTY", "COREFILL", "INFUSION").registerResearchItem();
//      (new ResearchItem("COREUSE", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.EXCHANGE, 3).addAll(
//              Aspects.MECHANISM, 3).addAll(Aspects.MAN, 3), -7, 0, 3, new ItemStack(ConfigItems.itemGolemCore, 1, 8))).setPages(new ResearchPage("tc.research_page.COREUSE.1"), new ResearchPage("tc.research_page.COREUSE.2"), new ResearchPage((InfusionRecipe)recipes.get("CoreUse")), new ResearchPage("UPGRADEAIR", "tc.research_page.COREUSE.3")).setConcealed().setParents("COREEMPTY", "INFUSION").registerResearchItem();
//      (new ResearchItem("COREHARVEST", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.HARVEST, 6).addAll(Aspects.CROP, 3).addAll(
//              Aspects.TRAVEL, 3), -2, 5, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 3))).setPages(new ResearchPage("tc.research_page.COREHARVEST.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreHarvest")), new ResearchPage("UPGRADEORDER", "tc.research_page.COREHARVEST.2")).setConcealed().setParents("COREGATHER").registerResearchItem();
//      (new ResearchItem("COREFISHING", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.HARVEST, 3).addAll(
//              Aspects.BEAST, 3).addAll(Aspects.HUNGER, 3), -2, 7, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 11))).setPages(new ResearchPage("tc.research_page.COREFISHING.1"), new ResearchPage((InfusionRecipe)recipes.get("CoreFishing")), new ResearchPage("UPGRADEAIR", "tc.research_page.COREFISHING.2"), new ResearchPage("UPGRADEFIRE", "tc.research_page.COREFISHING.3"), new ResearchPage("UPGRADEORDER", "tc.research_page.COREFISHING.4"), new ResearchPage("UPGRADEENTROPY", "tc.research_page.COREFISHING.5")).setConcealed().setSecondary().setParents("COREHARVEST", "INFUSION").registerResearchItem();
//      (new ResearchItem("CORELUMBER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.TREE, 6).addAll(Aspects.HARVEST, 3).addAll(
//              Aspects.TOOL, 3).addAll(
//              Aspects.ENERGY, 3), -1, 7, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 7))).setPages(new ResearchPage("tc.research_page.CORELUMBER.1"), new ResearchPage((InfusionRecipe)recipes.get("CoreLumber"))).setConcealed().setSecondary().setParents("COREHARVEST", "ELEMENTALAXE").registerResearchItem();
//      (new ResearchItem("COREGUARD", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WEAPON, 3).addAll(Aspects.TRAP, 3).addAll(
//              Aspects.SENSES, 3), -4, 5, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 4))).setPages(new ResearchPage("tc.research_page.COREGUARD.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreGuard")), new ResearchPage("UPGRADEORDER", "tc.research_page.COREGUARD.2")).setConcealed().setParents("COREGATHER").registerResearchItem();
//      (new ResearchItem("COREBUTCHER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WEAPON, 3).addAll(Aspects.BEAST, 3).addAll(
//              Aspects.SENSES, 3).addAll(Aspects.HARVEST, 3), -3, 7, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 9))).setPages(new ResearchPage("tc.research_page.COREBUTCHER.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreButcher"))).setConcealed().setSecondary().setParents("COREGUARD", "COREHARVEST").registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("COREBUTCHER", 1);
//      (new ResearchItem("CORELIQUID", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.EXCHANGE, 3).addAll(
//              Aspects.TRAVEL, 3), -7, 4, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 5))).setPages(new ResearchPage("tc.research_page.CORELIQUID.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreLiquid")), new ResearchPage("UPGRADEENTROPY", "tc.research_page.CORELIQUID.2")).setConcealed().setParents("COREFILL").registerResearchItem();
//      (new ResearchItem("COREALCHEMY", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.TRAVEL, 3).addAll(
//              Aspects.MAGIC, 3).addAll(
//              Aspects.ENERGY, 3), -9, 3, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 6))).setPages(new ResearchPage("tc.research_page.COREALCHEMY.1"), new ResearchPage((InfusionRecipe)recipes.get("CoreAlchemy")), new ResearchPage("tc.research_page.COREALCHEMY.2")).setConcealed().setSecondary().setParents("CORELIQUID", "INFUSION").registerResearchItem();
//      (new ResearchItem("UPGRADEAIR", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 6).addAll(Aspects.MOTION, 3), 7, -3, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 0))).setPages(new ResearchPage("tc.research_page.UPGRADEAIR.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeAir"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
//      (new ResearchItem("UPGRADEEARTH", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.EARTH, 6).addAll(Aspects.LIFE, 3), 6, -2, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 1))).setPages(new ResearchPage("tc.research_page.UPGRADEEARTH.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeEarth"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
//      (new ResearchItem("UPGRADEFIRE", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.FIRE, 6).addAll(Aspects.ENERGY, 3), 5, -1, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 2))).setPages(new ResearchPage("tc.research_page.UPGRADEFIRE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeFire"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
//      (new ResearchItem("UPGRADEWATER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 6).addAll(Aspects.SENSES, 3), 5, 1, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 3))).setPages(new ResearchPage("tc.research_page.UPGRADEWATER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeWater"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
//      (new ResearchItem("UPGRADEORDER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.ORDER, 6).addAll(Aspects.MIND, 3), 6, 2, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 4))).setPages(new ResearchPage("tc.research_page.UPGRADEORDER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeOrder"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
//      (new ResearchItem("UPGRADEENTROPY", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.ENTROPY, 6).addAll(Aspects.MIND, 3), 7, 3, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 5))).setPages(new ResearchPage("tc.research_page.UPGRADEENTROPY.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeEntropy"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
//      ItemStack ag = new ItemStack(ConfigItems.itemGolemPlacer, 1, 32767);
//      ag.setTagInfo("advanced", new NBTTagByte((byte)1));
//      (new ResearchItem("ADVANCEDGOLEM", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.LIFE, 3).addAll(Aspects.ENERGY, 3).addAll(
//              Aspects.MIND, 6).addAll(Aspects.SENSES, 3), 8, 0, 2, ag)).setPages(new ResearchPage("tc.research_page.ADVANCEDGOLEM.1"), new ResearchPage((InfusionRecipe)recipes.get("AdvancedGolem"))).setConcealed().setParents("INFUSION", "UPGRADEAIR", "UPGRADEEARTH", "UPGRADEFIRE", "UPGRADEWATER", "UPGRADEORDER", "UPGRADEENTROPY").registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("ADVANCEDGOLEM", 5);
//      (new ResearchItem("TINYHAT", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.CLOTH, 2).addAll(Aspects.LIFE, 1).addAll(
//              Aspects.GREED, 1), 5, 10, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 0))).setPages(new ResearchPage("tc.research_page.TINYHAT.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyHat"))).setHidden().setSecondary().setItemTriggers(new ItemStack(Blocks.wool, 1, 32767)).setAspectTriggers(
//              Aspects.CLOTH).registerResearchItem();
//      (new ResearchItem("TINYGLASSES", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.CLOTH, 2).addAll(Aspects.SENSES, 1).addAll(
//              Aspects.GREED, 1), 6, 10, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 1))).setPages(new ResearchPage("tc.research_page.TINYGLASSES.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyGlasses"))).setHidden().setSecondary().setItemTriggers(new ItemStack(Blocks.wool, 1, 32767)).setAspectTriggers(
//              Aspects.CLOTH).registerResearchItem();
//      (new ResearchItem("TINYBOWTIE", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.CLOTH, 2).addAll(Aspects.TRAVEL, 1).addAll(
//              Aspects.GREED, 1), 7, 10, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 2))).setPages(new ResearchPage("tc.research_page.TINYBOWTIE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyBowtie"))).setHidden().setSecondary().setItemTriggers(new ItemStack(Blocks.wool, 1, 32767)).setAspectTriggers(
//              Aspects.CLOTH).registerResearchItem();
//      (new ResearchItem("TINYFEZ", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.CLOTH, 2).addAll(Aspects.ENERGY, 1).addAll(
//              Aspects.GREED, 1), 8, 10, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 3))).setPages(new ResearchPage("tc.research_page.TINYFEZ.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyFez"))).setHidden().setSecondary().setItemTriggers(new ItemStack(Blocks.wool, 1, 32767)).setAspectTriggers(
//              Aspects.CLOTH).registerResearchItem();
//      (new ResearchItem("TINYDART", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.FLIGHT, 1).addAll(Aspects.WEAPON, 2).addAll(
//              Aspects.GREED, 1), 5, 11, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 4))).setPages(new ResearchPage("tc.research_page.TINYDART.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyDart"))).setHidden().setSecondary().setAspectTriggers(
//              Aspects.WEAPON).registerResearchItem();
//      (new ResearchItem("TINYVISOR", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 1).addAll(Aspects.ARMOR, 2).addAll(
//              Aspects.GREED, 1), 6, 11, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 5))).setPages(new ResearchPage("tc.research_page.TINYVISOR.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyVisor"))).setHidden().setSecondary().setAspectTriggers(
//              Aspects.ARMOR).registerResearchItem();
//      (new ResearchItem("TINYARMOR", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 1).addAll(Aspects.ARMOR, 2).addAll(
//              Aspects.GREED, 1), 7, 11, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 6))).setPages(new ResearchPage("tc.research_page.TINYARMOR.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyArmor"))).setHidden().setSecondary().setAspectTriggers(
//              Aspects.ARMOR).registerResearchItem();
//      (new ResearchItem("TINYHAMMER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 1).addAll(Aspects.WEAPON, 2).addAll(
//              Aspects.GREED, 1), 8, 11, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 7))).setPages(new ResearchPage("tc.research_page.TINYHAMMER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyHammer"))).setHidden().setSecondary().setAspectTriggers(
//              Aspects.WEAPON).registerResearchItem();
   }

   private static void initBasicResearch() {
//      (new ResearchItem("ASPECTS", "BASICS",
//              new LinkedHashAspectList<>(),
//              0, 0, 0,
//              new ResourceLocation("thaumcraft", "textures/misc/r_aspects.png")))
//              .setPages(new ResearchPage("tc.research_page.ASPECTS.1"),
//                      new ResearchPage("tc.research_page.ASPECTS.2"),
//                      new ResearchPage("tc.research_page.ASPECTS.3"))
//              .setStub().setRound().setAutoUnlock().registerResearchItem();
//      (new ResearchItem("PECH", "BASICS",
//              new LinkedHashAspectList<>(), -4, -4, 0,
//              new ResourceLocation("thaumcraft", "textures/misc/r_pech.png")))
//              .setPages(new ResearchPage("tc.research_page.PECH.1"),
//                      new ResearchPage("tc.research_page.PECH.2"))
//              .setStub().setRound().setAutoUnlock().registerResearchItem();
//      (new ResearchItem("NODES", "BASICS",
//              new LinkedHashAspectList<>(), -2, 0, 0,
//              new ResourceLocation("thaumcraft", "textures/misc/r_nodes.png")))
//              .setPages(new ResearchPage("tc.research_page.NODES.1"),
//                      new ResearchPage("tc.research_page.NODES.2"),
//                      new ResearchPage("tc.research_page.NODES.3"))
//              .setStub().setRound().setAutoUnlock().registerResearchItem();
//      (new ResearchItem(
//              "WARP", "BASICS",
//              new LinkedHashAspectList<>(), 0, 2, 0,
//              new ResourceLocation("thaumcraft", "textures/misc/r_warp.png")))
//              .setPages(new ResearchPage("tc.research_page.WARP.1"),
//                      new ResearchPage("tc.research_page.WARP.2"),
//                      new ResearchPage("tc.research_page.WARP.3"))
//              .setStub().setRound().setAutoUnlock().registerResearchItem();
//      (new ResearchItem("RESEARCH", "BASICS",
//              new LinkedHashAspectList<>(), 2, 0, 0,
//              new ItemStack(ConfigItems.itemInkwell)))
//              .setPages(new ResearchPage("tc.research_page.RESEARCH.1"),
//                      new ResearchPage("tc.research_page.RESEARCH.2"),
//                      new ResearchPage((IRecipe)recipes.get("Thaumometer")),
//                      new ResearchPage("tc.research_page.RESEARCH.3"),
//                      new ResearchPage("tc.research_page.RESEARCH.4"),
//                      new ResearchPage((IRecipe)recipes.get("Scribe1")),
//                      new ResearchPage((IRecipe)recipes.get("Scribe2")),
//                      new ResearchPage((IRecipe)recipes.get("Scribe3")),
//                      new ResearchPage("tc.research_page.RESEARCH.5"),
//                      new ResearchPage("tc.research_page.RESEARCH.6"),
//                      new ResearchPage("tc.research_page.RESEARCH.7"), new ResearchPage("tc.research_page.RESEARCH.8"), new ResearchPage("tc.research_page.RESEARCH.9"), new ResearchPage("tc.research_page.RESEARCH.10"), new ResearchPage("tc.research_page.RESEARCH.11"), new ResearchPage("tc.research_page.RESEARCH.12"))
//              .setAutoUnlock().setStub().setRound().registerResearchItem();
//      (new ResearchItem("KNOWFRAG", "BASICS", new LinkedHashAspectList<>(), 3, -2, 0, new ItemStack(ThaumcraftItemInstances.KNOWLEDGE_FRAGMENT()))).setPages(new ResearchPage("tc.research_page.KNOWFRAG.1"), new ResearchPage((IRecipe)recipes.get("KnowFrag"))).setStub().setRound().setAutoUnlock().setParents("RESEARCH").registerResearchItem();
//      (new ResearchItem("THAUMONOMICON", "BASICS", new LinkedHashAspectList<>(), 1, -2, 0, new ItemStack(ConfigItems.itemThaumonomicon))).setPages(new ResearchPage("tc.research_page.THAUMONOMICON.1"), new ResearchPage((List)recipes.get("Thaumonomicon"))).setAutoUnlock().setStub().setRound().setParents("RESEARCH").registerResearchItem();
//      ArrayList<IRecipe> rc = new ArrayList<>();
//
//      for(int a = 0; a <= 6; ++a) {
//         rc.add((IRecipe)recipes.get("Clusters" + a));
//      }

//      (new ResearchItem("ORE", "BASICS", new LinkedHashAspectList<>(), -2, -2, 0, new ItemStack(ConfigBlocks.blockCustomOre, 1, 32767))).setPages(new ResearchPage("tc.research_page.ORE.1"), new ResearchPage("tc.research_page.ORE.2"), new ResearchPage(rc.toArray(new IRecipe[0])), new ResearchPage("tc.research_page.ORE.3"), new ResearchPage("tc.research_page.ORE.4"))
//              .setStub().setRound().setAutoUnlock().registerResearchItem();
//      (new ResearchItem("PLANTS", "BASICS", new LinkedHashAspectList<>(), -2, -4, 0, new ItemStack(ConfigBlocks.blockCustomPlant, 1, 0))).setPages(new ResearchPage("tc.research_page.PLANTS.1"), new ResearchPage((IRecipe)recipes.get("PlankGreatwood")), new ResearchPage("tc.research_page.PLANTS.2"), new ResearchPage((IRecipe)recipes.get("PlankSilverwood")), new ResearchPage("tc.research_page.PLANTS.3"), new ResearchPage("tc.research_page.PLANTS.4"), new ResearchPage("tc.research_page.PLANTS.5"), new ResearchPage("tc.research_page.PLANTS.6"))
//              .setStub().setRound().setAutoUnlock().registerResearchItem();
//      (new ResearchItem("ENCHANT", "BASICS",
//              new LinkedHashAspectList<>(), -4, -2, 0, new ResourceLocation("thaumcraft", "textures/misc/r_enchant.png"))).setPages(new ResearchPage("tc.research_page.ENCHANT.1"), new ResearchPage("tc.research_page.ENCHANT.2"))
//              .setStub().setRound().setAutoUnlock().registerResearchItem();
//      (new ResearchItem("NODETAPPER1", "BASICS",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.AURA, 3)
//                      .addAll(Aspects.MAGIC, 3)
//                      .addAll(Aspects.MOTION, 3)
//                      .addAll(Aspects.EXCHANGE, 3),
//              -4, 1, 2,
//              new ResourceLocation("thaumcraft", "textures/misc/r_nodetap1.png")))
//              .setPages(new ResearchPage("tc.research_page.NODETAPPER1.1"))
//              .setParents("NODES")
//              .setRound().registerResearchItem();
//      (new ResearchItem("NODEPRESERVE", "BASICS",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.AURA, 3)
//                      .addAll(Aspects.GREED, 3)
//                      .addAll(Aspects.SENSES, 3),
//              -6, 2, 2,
//              new ResourceLocation("thaumcraft", "textures/misc/r_nodepreserve.png")))
//              .setPages(new ResearchPage("tc.research_page.NODEPRESERVE"))
//              .setParents("NODETAPPER1")
//              .setRound().registerResearchItem();
//      ItemStack jarIs = new ItemStack(ConfigItems.itemJarNode);
//      ((ItemJarNode)jarIs.getItem())
//              .setAspects(jarIs, (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 40).addAll(Aspects.FIRE, 40).addAll(
//              Aspects.WATER, 40).addAll(Aspects.EARTH, 40));
//      ((ItemJarNode)jarIs.getItem()).setNodeAttributes(jarIs, NodeType.NORMAL, null, "");
//      (new ResearchItem(
//              "NODEJAR", "BASICS",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.AURA, 6)
//                      .addAll(Aspects.GREED, 3)
//                      .addAll(Aspects.EXCHANGE, 3)
//                      .addAll(Aspects.MOTION, 3),
//              -7, 4, 3, jarIs))
//              .setPages(new ResearchPage("tc.research_page.NODEJAR.1"),
//                      new ResearchPage((List)recipes.get("NodeJar")),
//                      new ResearchPage("tc.research_page.NODEJAR.2"))
//              .setParents("NODEPRESERVE")
//              .setConcealed().registerResearchItem();
//      (new ResearchItem("NODETAPPER2",
//              "BASICS", (new LinkedHashAspectList<>())
//              .addAll(Aspects.AURA, 6)
//              .addAll(Aspects.MAGIC, 3)
//              .addAll(Aspects.MOTION, 3)
//              .addAll(Aspects.EXCHANGE, 3),
//              -3, 3, 2,
//              new ResourceLocation("thaumcraft", "textures/misc/r_nodetap2.png")))
//              .setPages(new ResearchPage("tc.research_page.NODETAPPER2.1"))
//              .setParents("NODETAPPER1")
//              .setSpecial().setRound().registerResearchItem();
//      (new ResearchItem("RESEARCHER1", "BASICS",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.MIND, 3)
//                      .addAll(Aspects.SENSES, 3)
//                      .addAll(Aspects.ORDER, 3),
//              4, 1, 1,
//              new ResourceLocation("thaumcraft", "textures/misc/r_researcher1.png")))
//              .setPages(new ResearchPage("tc.research_page.RESEARCHER1.1"))
//              .setRound()
//              .setParents("RESEARCH")
//              .registerResearchItem();
//      (new ResearchItem("DECONSTRUCTOR", "BASICS",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.MIND, 3)
//                      .addAll(Aspects.CRAFT, 3)
//                      .addAll(Aspects.ENTROPY, 3), 6, 2, 1,
//              new ItemStack(ConfigBlocks.blockTable, 1, 14)))
//              .setPages(
//                      new ResearchPage("tc.research_page.DECONSTRUCTOR.1"),
//                      new ResearchPage((AbstractArcaneRecipe)recipes.get("Deconstructor")),
//                      new ResearchPage("tc.research_page.DECONSTRUCTOR.2"))
//              .setRound().setParents("RESEARCHER1").registerResearchItem();
//      (new ResearchItem("RESEARCHER2", "BASICS", (new LinkedHashAspectList<>()).addAll(Aspects.MIND, 6).addAll(Aspects.ORDER, 3).addAll(
//              Aspects.SENSES, 3).addAll(Aspects.MAGIC, 3), 3, 3, 2, new ResourceLocation("thaumcraft", "textures/misc/r_researcher2.png"))).setPages(new ResearchPage("tc.research_page.RESEARCHER2.1")).setRound().setSpecial().setParents("RESEARCHER1").registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("RESEARCHER2", 1);
//      (new ResearchItem("RESEARCHDUPE", "BASICS",
//              (new LinkedHashAspectList<>())
//                      .addAll(Aspects.MIND, 6)
//                      .addAll(Aspects.EXCHANGE, 3)
//                      .addAll(Aspects.SENSES, 3)
//                      .addAll(Aspects.GREED, 3)
//                      .addAll(Aspects.CRAFT, 3),
//              4, 5, 3,
//              new ResourceLocation("thaumcraft", "textures/misc/r_resdupe.png")))
//              .setPages(new ResearchPage("tc.research_page.RESEARCHDUPE.1"))
//              .setRound().setParents("RESEARCHER2").registerResearchItem();
//      (new ResearchItem("CRIMSON", "BASICS", new LinkedHashAspectList<>(), 0, 4, 0, new ItemStack(ThaumcraftItemInstances.CRIMSON_RITES()))).setPages(new ResearchPage("tc.research_page.CRIMSON.1")).setStub().setHidden().setRound().setSpecial().registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("CRIMSON", 3);
   }

   private static void initEldritchResearch() {
//      (new ResearchItem("ELDRITCHMINOR", "ELDRITCH", new LinkedHashAspectList<>(), 1, 0, 0, new ResourceLocation("thaumcraft", "textures/misc/r_eldritchminor.png"))).setPages(new ResearchPage("tc.research_page.ELDRITCHMINOR.1"), new ResearchPage((CrucibleRecipe)recipes.get("VoidSeed"))).setHidden().setRound().setSpecial().registerResearchItem();
//      (new ResearchItem("ELDRITCHMAJOR", "ELDRITCH", new LinkedHashAspectList<>(), -1, 0, 0, new ResourceLocation("thaumcraft", "textures/misc/r_eldritchmajor.png"))).setPages(new ResearchPage("tc.research_page.ELDRITCHMAJOR.1"), new ResearchPage("tc.research_page.ELDRITCHMAJOR.2")).setStub().setHidden().setRound().setSpecial().registerResearchItem();
//      new ResearchItem(
//              "OCULUS",
//              "ELDRITCH",
//              new LinkedHashAspectList<>()
//                      .addAll(Aspects.MIND, 3)
//                      .addAll(Aspects.DARKNESS, 3)
//                      .addAll(Aspects.EXCHANGE, 3)
//                      .addAll(Aspects.TRAVEL, 6)
//                      .addAll(Aspects.ELDRITCH, 6)
//              , -2, 2, 1,
//              new ItemStack(ThaumcraftItemInstances.ELDRITCH_EYE()))
//              .setPages(new ResearchPage("tc.research_page.OCULUS.1")
//                      , new ResearchPage((InfusionRecipe)recipes.get("EldritchEye")),
//                      new ResearchPage("tc.research_page.OCULUS.2"))
//              .setRound().setConcealed().setParents("CRIMSON", "ELDRITCHMAJOR").setSpecial().registerResearchItem();
//
//      ThaumcraftApi.addWarpToResearch("OCULUS", 6);
//      (new ResearchItem("ENTEROUTER", "ELDRITCH", new LinkedHashAspectList<>(), -3, 4, 1, new ResourceLocation("thaumcraft", "textures/misc/r_outer.png"))).setPages(new ResearchPage("tc.research_page.ENTEROUTER.1")).setStub().setHidden().setRound().setParents("OCULUS").registerResearchItem();
//      (new ResearchItem("OUTERREV", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.ELDRITCH, 4).addAll(Aspects.MIND, 4), -5, 3, 1, new ResourceLocation("thaumcraft", "textures/misc/r_outerrev.png"))).setPages(new ResearchPage("tc.research_page.OUTERREV.1")).setItemTriggers(new ItemStack(ConfigBlocks.blockEldritch, 1, 5), new ItemStack(ConfigBlocks.blockEldritch, 1, 10)).setLost().setSecondary().setSpecial().setParents("ENTEROUTER").registerResearchItem();
//      (new ResearchItem("PRIMPEARL", "ELDRITCH",
//              (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 8).addAll(Aspects.EARTH, 8).addAll(Aspects.FIRE, 8).addAll(Aspects.WATER, 8).addAll(
//                      Aspects.ORDER, 8).addAll(Aspects.ENTROPY, 8),
//              0, 4,
//              1,
//              new ItemStack(ThaumcraftItemInstances.PRIME_PEARL()))
//      ).setPages(
//              new ResearchPage("tc.research_page.PRIMPEARL.1"),
//              new ResearchPage("tc.research_page.PRIMPEARL.2")
//      )
//              .setItemTriggers(new ItemStack(ThaumcraftItemInstances.PRIME_PEARL()))
//              .setLost()
//              .setSecondary()
//              .setSpecial()
//              .setParents("ELDRITCHMINOR")
//              .registerResearchItem();
//      (new ResearchItem("PRIMNODE", "ELDRITCH", (new LinkedHashAspectList<>())
//              .addAll(Aspects.AURA, 1)
//              .addAll(Aspects.MAGIC, 1)
//              .addAll(Aspects.ORDER, 1)
//              .addAll(Aspects.ENTROPY, 1),
//              0, 6, 1, new ResourceLocation("thaumcraft", "textures/misc/r_nodes_2.png")))
//              .setPages(new ResearchPage("tc.research_page.PRIMNODE.1"))
//              .setSecondary().setParents("PRIMPEARL")
//              .registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("PRIMNODE", 1);
//      (new ResearchItem("ADVALCHEMYFURNACE", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.AURA, 1).addAll(Aspects.MAGIC, 1).addAll(
//              Aspects.ORDER, 1).addAll(Aspects.ENTROPY, 1), -2, 6, 1, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 3))).setPages(new ResearchPage("tc.research_page.ADVALCHEMYFURNACE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("AdvAlchemyConstruct")), new ResearchPage("tc.research_page.ADVALCHEMYFURNACE.2"), new ResearchPage((List)recipes.get("AdvAlchemyFurnace"))).setSecondary().setParents("PRIMPEARL", "DISTILESSENTIA", "VISPOWER").registerResearchItem();
//      (new ResearchItem("PRIMALCRUSHER", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.MINE, 6).addAll(Aspects.TOOL, 6).addAll(
//              Aspects.ENTROPY, 6).addAll(Aspects.VOID, 6).addAll(Aspects.WEAPON, 6).addAll(Aspects.ELDRITCH, 6).addAll(
//              Aspects.GREED, 6), 2, 5, 2, new ItemStack(ConfigItems.itemPrimalCrusher))).setPages(new ResearchPage("tc.research_page.PRIMALCRUSHER.1"), new ResearchPage((InfusionRecipe)recipes.get("PrimalCrusher")), new ResearchPage("tc.research_page.PRIMALCRUSHER.2")).setConcealed().setParents("PRIMPEARL").setParentsHidden("VOIDMETAL", "ELEMENTALPICK", "ELEMENTALSHOVEL").registerResearchItem();
//      (new ResearchItem("SANITYCHECK", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.MIND, 5).addAll(Aspects.ELDRITCH, 3).addAll(
//              Aspects.SENSES, 5), 2, 2, 1, new ItemStack(ConfigItems.itemSanityChecker))).setPages(new ResearchPage("tc.research_page.SANITYCHECK.1"), new ResearchPage((InfusionRecipe)recipes.get("SanityCheck"))).setParents("ELDRITCHMINOR").registerResearchItem();
//      (new ResearchItem("VOIDMETAL", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.ELDRITCH, 3).addAll(
//              Aspects.DARKNESS, 3).addAll(Aspects.VOID, 5), 2, -2, 2, new ItemStack(ThaumcraftItemInstances.VOID_INGOT(),1))).setPages(new ResearchPage("tc.research_page.VOIDMETAL.1"), new ResearchPage((CrucibleRecipe)recipes.get("VoidMetal")), new ResearchPage("tc.research_page.VOIDMETAL.2"), new ResearchPage((IRecipe)recipes.get("VoidAxe")), new ResearchPage((IRecipe)recipes.get("VoidSword")), new ResearchPage((IRecipe)recipes.get("VoidPick")), new ResearchPage((IRecipe)recipes.get("VoidShovel")), new ResearchPage((IRecipe)recipes.get("VoidHoe")), new ResearchPage((IRecipe)recipes.get("VoidHelm")), new ResearchPage((IRecipe)recipes.get("VoidChest")), new ResearchPage((IRecipe)recipes.get("VoidLegs")), new ResearchPage((IRecipe)recipes.get("VoidBoots"))).setParents("THAUMIUM", "ELDRITCHMINOR").registerResearchItem();
//      (new ResearchItem("ESSENTIARESERVOIR", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 5).addAll(Aspects.VOID, 3).addAll(
//              Aspects.EXCHANGE, 3).addAll(Aspects.MAGIC, 5).addAll(Aspects.VOID, 5), 4, -3, 2, new ItemStack(ConfigBlocks.blockEssentiaReservoir))).setPages(new ResearchPage("tc.research_page.ESSENTIARESERVOIR.1"), new ResearchPage((InfusionRecipe)recipes.get("EssentiaReservoir")), new ResearchPage("tc.research_page.ESSENTIARESERVOIR.2")).setParents("VOIDMETAL", "CENTRIFUGE", "INFUSION").registerResearchItem();
//      (new ResearchItem("CAP_void", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.VOID, 5).addAll(Aspects.ELDRITCH, 5).addAll(
//              Aspects.TOOL, 3).addAll(Aspects.MAGIC, 3).addAll(Aspects.AURA, 3), 5, -1, 3, new ItemStack(ConfigItems.itemWandCap, 1, 7))).setPages(new ResearchPage("tc.research_page.CAP_void.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandCapVoidInert")), new ResearchPage((InfusionRecipe)recipes.get("WandCapVoid"))).setConcealed().setParents("CAP_thaumium", "VOIDMETAL").registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("CAP_void", 1);
//      (new ResearchItem("ARMORVOIDFORTRESS", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.ARMOR, 5).addAll(Aspects.ELDRITCH, 3).addAll(
//              Aspects.CLOTH, 3).addAll(
//              Aspects.DARKNESS, 3).addAll(Aspects.VOID, 5), 0, -3, 3, new ItemStack(ConfigItems.itemHelmetVoidRobe))).setPages(new ResearchPage("tc.research_page.ARMORVOIDFORTRESS.1"), new ResearchPage((InfusionRecipe)recipes.get("VoidRobeHelm")), new ResearchPage((InfusionRecipe)recipes.get("VoidRobeChest")), new ResearchPage((InfusionRecipe)recipes.get("VoidRobeLegs"))).setParents("VOIDMETAL", "ENCHFABRIC", "ELDRITCHMAJOR").setConcealed().setSecondary().registerResearchItem();
//      (new ResearchItem("FOCUSPRIMAL",
//              "ELDRITCH", (new LinkedHashAspectList<>())
//              .addAll(Aspects.AIR, 6)
//              .addAll(Aspects.WATER, 6)
//              .addAll(Aspects.FIRE, 6)
//              .addAll(Aspects.EARTH, 6)
//              .addAll(Aspects.ORDER, 6)
//              .addAll(Aspects.ENTROPY, 6)
//              .addAll(Aspects.MAGIC, 6),
//              4, 1, 2, new ItemStack(ConfigItems.itemFocusPrimal)))
//              .setPages(new ResearchPage("tc.research_page.FOCUSPRIMAL.1"),
//                      new ResearchPage((AbstractArcaneRecipe)recipes.get("FocusPrimal"))).setConcealed().setParents("ELDRITCHMINOR").registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("FOCUSPRIMAL", 2);
//      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigItems.itemFocusPrimal), 1);
//      (new ResearchItem("ROD_primal_staff", "ELDRITCH",
//              (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 9)
//                      .addAll(Aspects.EARTH, 9)
//                      .addAll(Aspects.FIRE, 9)
//                      .addAll(Aspects.WATER, 9)
//                      .addAll(Aspects.ORDER, 9)
//                      .addAll(Aspects.ENTROPY, 9)
//                      .addAll(Aspects.TOOL, 9)
//                      .addAll(Aspects.MAGIC, 12),
//              6, 2, 3,
//              new ItemStack(ConfigItems.itemWandRod, 1, 100)))
//              .setPages(new ResearchPage("tc.research_page.ROD_primal_staff.1"),
//                      new ResearchPage((InfusionRecipe)recipes.get("WandRodPrimalStaff")))
//              .setHidden()
//              .setEntityTriggers("Thaumcraft.PrimalOrb")
//              .setItemTriggers(new ItemStack(ConfigItems.itemFocusPrimal))
//              .setParents("FOCUSPRIMAL")
//              .setParentsHidden("ROD_silverwood_staff",
//                      "ROD_bone_staff",
//                      "ROD_greatwood_staff",
//                      "ROD_blaze_staff",
//                      "ROD_reed_staff",
//                      "ROD_obsidian_staff",
//                      "ROD_quartz_staff",
//                      "ROD_ice_staff")
//              .registerResearchItem();
//      ThaumcraftApi.addWarpToResearch("ROD_primal_staff", 3);
//      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigItems.itemWandRod, 1, 100), 1);
   }
}
