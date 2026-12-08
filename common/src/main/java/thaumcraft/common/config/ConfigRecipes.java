package thaumcraft.common.config;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingManager;
import net.minecraft.world.item.crafting.FurnaceRecipes;
import net.minecraft.world.item.crafting.IRecipe;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagInt;
import net.minecraftforge.oredict.ShapedOreRecipe;
import net.minecraftforge.oredict.ShapelessOreRecipe;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.crafting.arcane.AbstractArcaneRecipe;
import thaumcraft.api.crafting.infusion.InfusionRecipe;
import thaumcraft.api.wands.WandCap;
import thaumcraft.api.wands.WandRod;
import thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceLavaBlock;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.lib.crafting.ArcaneSceptreRecipe;
import thaumcraft.common.lib.crafting.ArcaneWandRecipe;
import thaumcraft.common.lib.crafting.InfusionRunicAugmentRecipe;
import thaumcraft.common.lib.crafting.ShapelessNBTOreRecipe;

public class ConfigRecipes {
   static ItemStack basicWand;

   public static void init() {
      initializeArcaneRecipes();
      initializeInfusionRecipes();
      initializeInfusionEnchantmentRecipes();
   }


//   private static void initializeArcaneRecipes() {
//
//      ConfigResearch.recipes.put("PrimalCharm", AbstractArcaneRecipe.addArcaneCraftingRecipe("BASICARTIFACE", new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 25).addAll(Aspects.FIRE, 25).addAll(Aspects.AIR, 25).addAll(Aspects.WATER, 25).addAll(
//              Aspects.ORDER, 25).addAll(Aspects.ENTROPY, 25), "123", "ISI", "456", 'S', new ItemStack(ConfigItems.itemShard, 1, 6), 'I', Items.gold_ingot, '1', new ItemStack(ConfigItems.itemShard, 1, 0), '2', new ItemStack(ConfigItems.itemShard, 1, 1), '3', new ItemStack(ConfigItems.itemShard, 1, 2), '4', new ItemStack(ConfigItems.itemShard, 1, 3), '5', new ItemStack(ConfigItems.itemShard, 1, 4), '6', new ItemStack(ConfigItems.itemShard, 1, 5)));
//      ConfigResearch.recipes.put("ArcaneDoor", AbstractArcaneRecipe.addArcaneCraftingRecipe("WARDEDARCANA", new ItemStack(ConfigItems.itemArcaneDoor), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 20).addAll(Aspects.ORDER, 10).addAll(Aspects.EARTH, 10).addAll(Aspects.FIRE, 5), "TDT", "DBD", "TDT", 'T', "ingotThaumium", 'B', new ItemStack(ConfigItems.itemZombieBrain), 'D', new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6)));
//      ConfigResearch.recipes.put("WardedGlass", AbstractArcaneRecipe.addArcaneCraftingRecipe("WARDEDARCANA", new ItemStack(ConfigBlocks.blockCosmeticOpaque, 8, 2), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.ORDER, 10).addAll(Aspects.EARTH, 5).addAll(Aspects.FIRE, 5), "GGG", "WBW", "GGG", 'B', new ItemStack(ConfigItems.itemZombieBrain), 'G', new ItemStack(Blocks.glass), 'W', new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6)));
//      ConfigResearch.recipes.put("IronKey", AbstractArcaneRecipe.addArcaneCraftingRecipe("WARDEDARCANA", new ItemStack(ConfigItems.itemKey, 2, 0), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.ORDER, 5), "NNI", "N  ", 'I', Items.iron_ingot, 'N', "nuggetIron"));
//      ConfigResearch.recipes.put("FluxScrubber", AbstractArcaneRecipe.addArcaneCraftingRecipe("FLUXSCRUB", new ItemStack(ConfigBlocks.blockStoneDevice, 1, 14), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 16).addAll(Aspects.ORDER, 16).addAll(Aspects.AIR, 8), " B ", "GOG", "STS", 'B', new ItemStack(ConfigBlocks.blockWoodenDevice), 'G', new ItemStack(Blocks.iron_bars), 'T', new ItemStack(ConfigBlocks.blockTube), 'O', new ItemStack(ThaumcraftItemInstances.ESSENTIA_FILTER()), 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 7)));
//      if (Config.wardedStone) {
//         ConfigResearch.recipes.put("GoldKey", AbstractArcaneRecipe.addArcaneCraftingRecipe("WARDEDARCANA", new ItemStack(ConfigItems.itemKey, 2, 1), (new LinkedHashAspectList<>()).addAll(
//                 Aspects.WATER, 5).addAll(Aspects.ORDER, 5), "NNI", "N  ", 'I', Items.gold_ingot, 'N', Items.gold_nugget));
//         ConfigResearch.recipes.put("ArcanePressurePlate", AbstractArcaneRecipe.addArcaneCraftingRecipe("WARDEDARCANA", new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 2), (new LinkedHashAspectList<>()).addAll(
//                 Aspects.WATER, 20).addAll(Aspects.ORDER, 10).addAll(Aspects.FIRE, 5).addAll(Aspects.EARTH, 10), " B ", "TDT", 'T', new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), 'B', new ItemStack(ConfigItems.itemZombieBrain), 'D', new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6)));
//      }
//
//      ConfigResearch.recipes.put("NodeStabilizerBlock", AbstractArcaneRecipe.addArcaneCraftingRecipe("NODESTABILIZER", new ItemStack(ConfigBlocks.blockStoneDevice, 1, 9), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 32).addAll(Aspects.EARTH, 32).addAll(Aspects.ORDER, 32), " G ", "QPQ", "SNS", 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 7), 'G', new ItemStack(Items.gold_ingot), 'P', new ItemStack(Blocks.piston), 'Q', new ItemStack(Blocks.quartz_block), 'N', new ItemStack(ThaumcraftItemInstances.NITOR())));
//      ConfigResearch.recipes.put("NodeTransducer", AbstractArcaneRecipe.addArcaneCraftingRecipe("VISPOWER", new ItemStack(ConfigBlocks.blockStoneDevice, 1, 11), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 32).addAll(Aspects.AIR, 32).addAll(Aspects.ENTROPY, 32), "RCR", "ISI", "RAR", 'S', new ItemStack(ConfigBlocks.blockStoneDevice, 1, 9), 'C', new ItemStack(Items.comparator), 'I', new ItemStack(Items.iron_ingot), 'R', new ItemStack(Blocks.redstone_block), 'A', new ItemStack(ThaumcraftItemInstances.NITOR())));
//      ConfigResearch.recipes.put("NodeRelay", AbstractArcaneRecipe.addArcaneCraftingRecipe("VISPOWER", new ItemStack(ConfigBlocks.blockMetalDevice, 2, 14), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 8).addAll(Aspects.ORDER, 8), " I ", "ISI", " I ", 'I', new ItemStack(Items.iron_ingot), 'S', new ItemStack(ConfigItems.itemShard, 1, 6)));
//      ConfigResearch.recipes.put("NodeChargeRelay", AbstractArcaneRecipe.addArcaneCraftingRecipe("VISCHARGERELAY", new ItemStack(ConfigBlocks.blockMetalDevice, 1, 2), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 16).addAll(Aspects.ORDER, 16).addAll(Aspects.AIR, 16), " R ", "W W", "I I", 'I', new ItemStack(Items.iron_ingot), 'R', new ItemStack(ConfigBlocks.blockMetalDevice, 1, 14), 'W', new ItemStack(ConfigItems.itemWandRod, 1, 0)));
//      ConfigResearch.recipes.put("FocalManipulator", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCALMANIPULATION", new ItemStack(ConfigBlocks.blockStoneDevice, 1, 13), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 32).addAll(Aspects.AIR, 32).addAll(Aspects.ENTROPY, 32).addAll(Aspects.EARTH, 32).addAll(
//              Aspects.WATER, 32).addAll(Aspects.ORDER, 32), "IQI", "SPS", "GTG", 'Q', new ItemStack(ConfigBlocks.blockSlabStone, 1, 0), 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 6), 'T', new ItemStack(ConfigBlocks.blockTable), 'I', new ItemStack(Items.iron_ingot), 'G', new ItemStack(Items.gold_ingot), 'P', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1)));
//      ConfigResearch.recipes.put("GolemFetter", AbstractArcaneRecipe.addArcaneCraftingRecipe("GOLEMFETTER", new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 9), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 5).addAll(Aspects.ORDER, 5), "SSS", "IRI", "BBB", 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 6), 'I', new ItemStack(Items.iron_ingot), 'B', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 7), 'R', new ItemStack(Blocks.redstone_block)));
//      ConfigResearch.recipes.put("ArcaneStone1", AbstractArcaneRecipe.addArcaneCraftingRecipe("ARCANESTONE", new ItemStack(ConfigBlocks.blockCosmeticSolid, 9, 6), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 1).addAll(Aspects.FIRE, 1), "SSS", "SCS", "SSS", 'S', "stone", 'C', new ItemStack(ConfigItems.itemShard, 1, 32767)));
//      ConfigResearch.recipes.put("ArcaneStone2", GameRegistry.addShapedRecipe(new ItemStack(ConfigBlocks.blockCosmeticSolid, 4, 7), "SS", "SS", 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 6)));
//      ConfigResearch.recipes.put("ArcaneStone3", GameRegistry.addShapedRecipe(new ItemStack(ConfigBlocks.blockStairsArcaneStone, 4, 0), "K  ", "KK ", "KKK", 'K', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 7)));
//      ConfigResearch.recipes.put("ArcaneStone4", GameRegistry.addShapedRecipe(new ItemStack(ConfigBlocks.blockSlabStone, 6, 0), "KKK", 'K', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 7)));
//      ConfigResearch.recipes.put("PaveTravel", AbstractArcaneRecipe.addArcaneCraftingRecipe("PAVETRAVEL", new ItemStack(ConfigBlocks.blockCosmeticSolid, 4, 2), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 10).addAll(Aspects.AIR, 10), "SAS", "SBS", 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 7), 'A', new ItemStack(ConfigItems.itemShard, 1, 0), 'B', new ItemStack(ConfigItems.itemShard, 1, 3)));
//      ConfigResearch.recipes.put("ArcaneLamp", AbstractArcaneRecipe.addArcaneCraftingRecipe("ARCANELAMP", new ItemStack(ConfigBlocks.blockMetalDevice, 1, 7), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 8).addAll(Aspects.AIR, 8).addAll(Aspects.WATER, 4).addAll(Aspects.ENTROPY, 4), " S ", "IAI", " N ", 'A', new ItemStack(ConfigBlocks.blockCosmeticOpaque, 1, 0), 'S', new ItemStack(Blocks.daylight_detector), 'N', new ItemStack(ThaumcraftItemInstances.NITOR()), 'I', new ItemStack(Items.iron_ingot)));
//      ConfigResearch.recipes.put("ArcaneSpa", AbstractArcaneRecipe.addArcaneCraftingRecipe("ARCANESPA", new ItemStack(ConfigBlocks.blockStoneDevice, 1, 12), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 16).addAll(Aspects.ORDER, 8).addAll(Aspects.EARTH, 4), "QIQ", "SJS", "SPS", 'P', new ItemStack(Blocks.piston), 'J', new ItemStack(ConfigBlocks.blockJar), 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 6), 'Q', new ItemStack(Blocks.quartz_block), 'I', new ItemStack(Blocks.iron_bars)));
//      ConfigResearch.recipes.put("PaveWard", AbstractArcaneRecipe.addArcaneCraftingRecipe("PAVEWARD", new ItemStack(ConfigBlocks.blockCosmeticSolid, 4, 3), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 10).addAll(Aspects.ORDER, 10), "SAS", "SBS", 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 7), 'A', new ItemStack(ConfigItems.itemShard, 1, 1), 'B', new ItemStack(ConfigItems.itemShard, 1, 4)));
//      ConfigResearch.recipes.put("Levitator", AbstractArcaneRecipe.addArcaneCraftingRecipe("LEVITATOR", new ItemStack(ConfigBlocks.blockLifter), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 10).addAll(Aspects.EARTH, 5), "WEW", "BNB", "WAW", 'W', new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6), 'E', new ItemStack(ConfigItems.itemShard, 1, 3), 'A', new ItemStack(ConfigItems.itemShard, 1, 0), 'N', new ItemStack(ThaumcraftItemInstances.NITOR()), 'B', Items.iron_ingot));
//      ConfigResearch.recipes.put("ArcaneEar", AbstractArcaneRecipe.addArcaneCraftingRecipe("ARCANEEAR", new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 10).addAll(Aspects.ORDER, 10), "GIG", "GBG", "WRW", 'W', new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6), 'R', Items.redstone, 'I', Items.iron_ingot, 'G', Items.gold_ingot, 'B', new ItemStack(ConfigItems.itemZombieBrain)));
//      ConfigResearch.recipes.put("MirrorGlass", AbstractArcaneRecipe.addShapelessArcaneCraftingRecipe("BASICARTIFACE", new ItemStack(ThaumcraftItemInstances.MIRRORED_GLASS(), 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 10).addAll(Aspects.EARTH, 10), new ItemStack(QUICK_SILVER), Blocks.glass_pane));
//      ConfigResearch.recipes.put("BoneBow",
//              AbstractArcaneRecipe.addArcaneCraftingRecipe(
//                      "BONEBOW",
//                      new ItemStack(ConfigItems.itemBowBone), (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 16).addAll(Aspects.ENTROPY, 32), "SB ", "SEB", "SB ", 'E', new ItemStack(ConfigItems.itemShard, 1, 5), 'B', Items.bone, 'S', Items.string));
//      Aspect[] pa = new Aspect[]{Aspects.AIR, Aspects.FIRE, Aspects.WATER, Aspects.EARTH, Aspects.ORDER, Aspects.ENTROPY};
//
//      for(int a = 0; a < 6; ++a) {
//         ConfigResearch.recipes.put("PrimalArrow_" + a, AbstractArcaneRecipe.addArcaneCraftingRecipe("PRIMALARROW", new ItemStack(ConfigItems.itemPrimalArrow, 8, a), (new LinkedHashAspectList<>()).addAll(pa[a], 8), "AAA", "ASA", "AAA", 'A', Items.arrow, 'S', new ItemStack(ConfigItems.itemShard, 1, a)));
//      }
//
//      ConfigResearch.recipes.put("InfusionMatrix", AbstractArcaneRecipe.addArcaneCraftingRecipe("INFUSION", new ItemStack(ConfigBlocks.blockStoneDevice, 1, 2), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, 40), "SBS", "BEB", "SBS", 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 6), 'E', Items.ender_pearl, 'B', new ItemStack(ConfigItems.itemShard, 1, 32767)));
//      ConfigResearch.recipes.put("ArcanePedestal", AbstractArcaneRecipe.addArcaneCraftingRecipe("INFUSION", new ItemStack(ConfigBlocks.blockStoneDevice, 2, 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 5), "SSS", " S ", "SSS", 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 6)));
//      ConfigResearch.recipes.put("WardedJar", AbstractArcaneRecipe.addArcaneCraftingRecipe("DISTILESSENTIA", new ItemStack(ConfigBlocks.blockJar, 1, 0), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 1), "GWG", "G G", "GGG", 'W', "slabWood", 'G', Blocks.glass_pane));
//      ConfigResearch.recipes.put("JarVoid", AbstractArcaneRecipe.addArcaneCraftingRecipe("JARVOID", new ItemStack(ConfigBlocks.blockJar, 1, 3), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.ENTROPY, 15), "O", "J", "P", 'O', Blocks.obsidian, 'P', Items.blaze_powder, 'J', new ItemStack(ConfigBlocks.blockJar, 1, 0)));
//      ArcaneWandRecipe wr = new ArcaneWandRecipe();
//      ThaumcraftApi.getCraftingRecipes().add(wr);
//      ArcaneSceptreRecipe sr = new ArcaneSceptreRecipe();
//      ThaumcraftApi.getCraftingRecipes().add(sr);
//      ConfigResearch.recipes.put("gold_wand_cap", AbstractArcaneRecipe.addArcaneCraftingRecipe("gold_wand_cap", new ItemStack(ConfigItems.itemWandCap, 1, 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, WandCap.caps.get("gold").getCraftCost()).addAll(Aspects.FIRE, WandCap.caps.get("gold").getCraftCost()).addAll(
//              Aspects.AIR, WandCap.caps.get("gold").getCraftCost()), "NNN", "N N", 'N', Items.gold_nugget));
//      if (Config.foundCopperIngot) {
//         ConfigResearch.recipes.put("copper_wand_cap", AbstractArcaneRecipe.addArcaneCraftingRecipe("copper_wand_cap", new ItemStack(ConfigItems.itemWandCap, 1, 3), (new LinkedHashAspectList<>()).addAll(
//                 Aspects.ORDER, WandCap.caps.get("copper").getCraftCost()).addAll(Aspects.FIRE, WandCap.caps.get("copper").getCraftCost()).addAll(
//                 Aspects.AIR, WandCap.caps.get("copper").getCraftCost()), "NNN", "N N", 'N', "nuggetCopper"));
//      }
//
//      if (Config.foundSilverIngot) {
//         ConfigResearch.recipes.put("silverinert_wand_cap", AbstractArcaneRecipe.addArcaneCraftingRecipe("silver_wand_cap", new ItemStack(ConfigItems.itemWandCap, 1, 5), (new LinkedHashAspectList<>()).addAll(
//                 Aspects.ORDER, WandCap.caps.get("silver").getCraftCost()).addAll(Aspects.FIRE, WandCap.caps.get("silver").getCraftCost()).addAll(
//                 Aspects.AIR, WandCap.caps.get("silver").getCraftCost()), "NNN", "N N", 'N', "nuggetSilver"));
//      }
//
//      ConfigResearch.recipes.put("thaumiuminert_wand_cap", AbstractArcaneRecipe.addArcaneCraftingRecipe("thaumium_wand_cap", new ItemStack(ConfigItems.itemWandCap, 1, 6), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, WandCap.caps.get("thaumium").getCraftCost()).addAll(Aspects.FIRE, WandCap.caps.get("thaumium").getCraftCost()).addAll(
//              Aspects.AIR, WandCap.caps.get("thaumium").getCraftCost()), "NNN", "N N", 'N', "nuggetThaumium"));
//      ConfigResearch.recipes.put("voidinert_wand_cap", AbstractArcaneRecipe.addArcaneCraftingRecipe("void_wand_cap", new ItemStack(ConfigItems.itemWandCap, 1, 8), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ENTROPY, WandCap.caps.get("void").getCraftCost() * 3).addAll(Aspects.ORDER, WandCap.caps.get("void").getCraftCost() * 3).addAll(
//              Aspects.FIRE, WandCap.caps.get("void").getCraftCost() * 2).addAll(Aspects.AIR, WandCap.caps.get("void").getCraftCost() * 2), "NNN", "N N", 'N', "nuggetVoid"));
//      ConfigResearch.recipes.put("greatwood_wand_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("greatwood_wand_rod", new ItemStack(ConfigItems.itemWandRod, 1, 0), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ENTROPY, WandRod.rods.get("greatwood").getCraftCost()), " G", "G ", 'G', new ItemStack(ConfigBlocks.blockMagicalLog, 1, 0)));
//      ConfigResearch.recipes.put("greatwood_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("greatwood_staff_rod", new ItemStack(ConfigItems.itemWandRod, 1, 50), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, WandRod.rods.get("greatwood_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), 'G', new ItemStack(ConfigItems.itemWandRod, 1, 0)));
//      ConfigResearch.recipes.put("obsidian_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("obsidian_staff_rod", new ItemStack(ConfigItems.itemWandRod, 1, 51), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, WandRod.rods.get("obsidian_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), 'G', new ItemStack(ConfigItems.itemWandRod, 1, 1)));
//      ConfigResearch.recipes.put("silverwood_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("silverwood_staff_rod", new ItemStack(ConfigItems.itemWandRod, 1, 52), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, WandRod.rods.get("silverwood_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), 'G', new ItemStack(ConfigItems.itemWandRod, 1, 2)));
//      ConfigResearch.recipes.put("ice_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("ice_staff_rod", new ItemStack(ConfigItems.itemWandRod, 1, 53), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, WandRod.rods.get("ice_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), 'G', new ItemStack(ConfigItems.itemWandRod, 1, 3)));
//      ConfigResearch.recipes.put("quartz_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("quartz_staff_rod", new ItemStack(ConfigItems.itemWandRod, 1, 54), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, WandRod.rods.get("quartz_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), 'G', new ItemStack(ConfigItems.itemWandRod, 1, 4)));
//      ConfigResearch.recipes.put("reed_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("reed_staff_rod", new ItemStack(ConfigItems.itemWandRod, 1, 55), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, WandRod.rods.get("reed_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), 'G', new ItemStack(ConfigItems.itemWandRod, 1, 5)));
//      ConfigResearch.recipes.put("blaze_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("blaze_staff_rod", new ItemStack(ConfigItems.itemWandRod, 1, 56), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, WandRod.rods.get("blaze_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), 'G', new ItemStack(ConfigItems.itemWandRod, 1, 6)));
//      ConfigResearch.recipes.put("bone_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("bone_staff_rod", new ItemStack(ConfigItems.itemWandRod, 1, 57), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, WandRod.rods.get("bone_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), 'G', new ItemStack(ConfigItems.itemWandRod, 1, 7)));
//      ConfigResearch.recipes.put("FocusFire", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSFIRE", new ItemStack(ConfigItems.itemFocusFire), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 20).addAll(Aspects.ENTROPY, 10), "CQC", "Q#Q", "CQC", '#', Items.fire_charge, 'Q', Items.quartz, 'C', new ItemStack(ConfigItems.itemShard, 1, 1)));
//      ConfigResearch.recipes.put("FocusFrost", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSFROST", new ItemStack(ConfigItems.itemFocusFrost), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 10).addAll(Aspects.ORDER, 10).addAll(Aspects.ENTROPY, 10), "CQC", "Q#Q", "CQC", '#', Items.diamond, 'Q', Items.quartz, 'C', new ItemStack(ConfigItems.itemShard, 1, 2)));
//      ConfigResearch.recipes.put("FocusShock", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSSHOCK", new ItemStack(ConfigItems.itemFocusShock), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 10).addAll(Aspects.ORDER, 10).addAll(Aspects.ENTROPY, 10), "CQC", "Q#Q", "CQC", '#', Items.potato, 'Q', Items.quartz, 'C', new ItemStack(ConfigItems.itemShard, 1, 0)));
//      ConfigResearch.recipes.put("FocusTrade", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSTRADE", new ItemStack(ConfigItems.itemFocusTrade), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, 15).addAll(Aspects.ENTROPY, 15).addAll(Aspects.EARTH, 10), "CQE", "Q#Q", "CQE", '#', new ItemStack(QUICK_SILVER), 'Q', Items.quartz, 'C', new ItemStack(ConfigItems.itemShard, 1, 6), 'E', new ItemStack(ConfigItems.itemShard, 1, 6)));
//      ConfigResearch.recipes.put("FocusExcavation", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSEXCAVATION", new ItemStack(ConfigItems.itemFocusExcavation), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 20).addAll(Aspects.ENTROPY, 5).addAll(Aspects.ORDER, 5), "CQC", "Q#Q", "CQC", '#', "gemEmerald", 'Q', Items.quartz, 'C', new ItemStack(ConfigItems.itemShard, 1, 3)));
//      ConfigResearch.recipes.put("FocusPrimal", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSPRIMAL", new ItemStack(ConfigItems.itemFocusPrimal), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 25).addAll(Aspects.ENTROPY, 25).addAll(Aspects.ORDER, 25).addAll(Aspects.AIR, 25).addAll(
//              Aspects.FIRE, 25).addAll(Aspects.WATER, 25), "CQC", "Q#Q", "CQC", '#', new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), 'Q', Items.quartz, 'C', Items.diamond));
//      ConfigResearch.recipes.put("FocusPouch", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSPOUCH", new ItemStack(ConfigItems.itemFocusPouch), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 10).addAll(Aspects.ORDER, 10).addAll(Aspects.ENTROPY, 10), "LGL", "LBL", "LLL", 'B', new ItemStack(ConfigItems.itemBaubleBlanks, 1, 2), 'L', Items.leather, 'G', Items.gold_ingot));
//      ConfigResearch.recipes.put("Deconstructor", AbstractArcaneRecipe.addArcaneCraftingRecipe("DECONSTRUCTOR", new ItemStack(ConfigBlocks.blockTable, 1, 14), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ENTROPY, 20), " S ", "ATP", 'T', new ItemStack(ConfigBlocks.blockTable, 1, 0), 'S', new ItemStack(ThaumcraftItemInstances.THAUMOMETER()), 'P', new ItemStack(Items.golden_pickaxe), 'A', new ItemStack(Items.golden_axe)));
//      ConfigResearch.recipes.put("ArcaneBoreBase", AbstractArcaneRecipe.addArcaneCraftingRecipe("ARCANEBORE", new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 4), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 10).addAll(Aspects.ORDER, 10), "WIW", "IDI", "WIW", 'W', new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6), 'I', Items.iron_ingot, 'D', Blocks.dispenser));
//      ConfigResearch.recipes.put("EnchantedFabric", AbstractArcaneRecipe.addArcaneCraftingRecipe("ENCHFABRIC", new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 1).addAll(Aspects.EARTH, 1).addAll(Aspects.FIRE, 1).addAll(Aspects.WATER, 1).addAll(Aspects.ORDER, 1).addAll(
//              Aspects.ENTROPY, 1), " S ", "SCS", " S ", 'S', new ItemStack(Items.string, 1, 32767), 'C', new ItemStack(Blocks.wool, 1, 32767)));
//      ConfigResearch.recipes.put("RobeChest", AbstractArcaneRecipe.addArcaneCraftingRecipe("ENCHFABRIC", new ItemStack(ConfigItems.itemChestRobe, 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 5), "I I", "III", "III", 'I', new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC())));
//      ConfigResearch.recipes.put("RobeLegs", AbstractArcaneRecipe.addArcaneCraftingRecipe("ENCHFABRIC", new ItemStack(ConfigItems.itemLegsRobe, 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5), "III", "I I", "I I", 'I', new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC())));
//      ConfigResearch.recipes.put("RobeBoots", AbstractArcaneRecipe.addArcaneCraftingRecipe("ENCHFABRIC", new ItemStack(ConfigItems.itemBootsRobe, 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 3), "I I", "I I", 'I', new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC())));
//      GameRegistry.addRecipe(new RecipesRobeArmorDyes());
//      ConfigResearch.recipes.put("Goggles", AbstractArcaneRecipe.addArcaneCraftingRecipe("GOGGLES", new ItemStack(ConfigItems.itemGoggles), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 5).addAll(Aspects.FIRE, 5).addAll(Aspects.WATER, 5).addAll(Aspects.EARTH, 5).addAll(Aspects.ENTROPY, 3).addAll(
//              Aspects.ORDER, 3), "LGL", "L L", "TGT", 'T', ThaumcraftItemInstances.THAUMOMETER(), 'G', Items.gold_ingot, 'L', Items.leather));
//      ConfigResearch.recipes.put("HungryChest", AbstractArcaneRecipe.addArcaneCraftingRecipe("HUNGRYCHEST", new ItemStack(ConfigBlocks.blockChestHungry), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 5).addAll(Aspects.ORDER, 3).addAll(Aspects.ENTROPY, 3), "WTW", "W W", "WWW", 'W', "plankWood", 'T', Blocks.trapdoor));
//      ConfigResearch.recipes.put("GolemBell", AbstractArcaneRecipe.addArcaneCraftingRecipe("GOLEMBELL", new ItemStack(ConfigItems.itemGolemBell), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, 5), " QQ", " QQ", "S  ", 'S', "stickWood", 'Q', Items.quartz));
//      ConfigResearch.recipes.put("CoreBlank", AbstractArcaneRecipe.addArcaneCraftingRecipe("COREGATHER", new ItemStack(ConfigItems.itemGolemCore, 1, 100), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, 5).addAll(Aspects.FIRE, 5), " C ", "CNC", " C ", 'C', Items.brick, 'N', new ItemStack(ThaumcraftItemInstances.NITOR())));
//      ConfigResearch.recipes.put("UpgradeAir", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEAIR", new ItemStack(ConfigItems.itemGolemUpgrade, 1, 0), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 10), "NNN", "NCN", "NNN", 'N', Items.gold_nugget, 'C', new ItemStack(ConfigItems.itemShard, 1, 0)));
//      ConfigResearch.recipes.put("UpgradeEarth", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEEARTH", new ItemStack(ConfigItems.itemGolemUpgrade, 1, 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 10), "NNN", "NCN", "NNN", 'N', Items.gold_nugget, 'C', new ItemStack(ConfigItems.itemShard, 1, 3)));
//      ConfigResearch.recipes.put("UpgradeFire", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEFIRE", new ItemStack(ConfigItems.itemGolemUpgrade, 1, 2), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 10), "NNN", "NCN", "NNN", 'N', Items.gold_nugget, 'C', new ItemStack(ConfigItems.itemShard, 1, 1)));
//      ConfigResearch.recipes.put("UpgradeWater", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEWATER", new ItemStack(ConfigItems.itemGolemUpgrade, 1, 3), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 10), "NNN", "NCN", "NNN", 'N', Items.gold_nugget, 'C', new ItemStack(ConfigItems.itemShard, 1, 2)));
//      ConfigResearch.recipes.put("UpgradeOrder", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEORDER", new ItemStack(ConfigItems.itemGolemUpgrade, 1, 4), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, 10), "NNN", "NCN", "NNN", 'N', Items.gold_nugget, 'C', new ItemStack(ConfigItems.itemShard, 1, 4)));
//      ConfigResearch.recipes.put("UpgradeEntropy", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEENTROPY", new ItemStack(ConfigItems.itemGolemUpgrade, 1, 5), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ENTROPY, 10), "NNN", "NCN", "NNN", 'N', Items.gold_nugget, 'C', new ItemStack(ConfigItems.itemShard, 1, 5)));
//      ConfigResearch.recipes.put("TinyHat", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYHAT", new ItemStack(ConfigItems.itemGolemDecoration, 1, 0), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, 8).addAll(Aspects.FIRE, 8), " C ", " G ", "CCC", 'C', new ItemStack(Blocks.wool, 1, 15), 'G', Items.gold_ingot));
//      ConfigResearch.recipes.put("TinyFez", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYFEZ", new ItemStack(ConfigItems.itemGolemDecoration, 1, 3), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 4).addAll(Aspects.EARTH, 4), "CCS", "CCS", "  S", 'C', new ItemStack(Blocks.wool, 1, 14), 'S', Items.string));
//      ConfigResearch.recipes.put("TinyBowtie", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYBOWTIE", new ItemStack(ConfigItems.itemGolemDecoration, 1, 2), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 4).addAll(Aspects.ORDER, 4), "CSC", "C C", 'C', new ItemStack(Blocks.wool, 1, 15), 'S', Items.string));
//      ConfigResearch.recipes.put("TinyGlasses", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYGLASSES", new ItemStack(ConfigItems.itemGolemDecoration, 1, 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 4).addAll(Aspects.WATER, 4), "GIG", 'G', Blocks.glass, 'I', Items.iron_ingot));
//      ConfigResearch.recipes.put("TinyDart", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYDART", new ItemStack(ConfigItems.itemGolemDecoration, 1, 4), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 4).addAll(Aspects.FIRE, 4), "AIA", "ADA", "AIA", 'I', Items.iron_ingot, 'D', Blocks.dispenser, 'A', Items.arrow));
//      ConfigResearch.recipes.put("TinyVisor", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYVISOR", new ItemStack(ConfigItems.itemGolemDecoration, 1, 5), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 4).addAll(Aspects.WATER, 4), "IHI", 'I', Items.iron_ingot, 'H', new ItemStack(Items.iron_helmet, 1, 32767)));
//      ConfigResearch.recipes.put("TinyArmor", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYARMOR", new ItemStack(ConfigItems.itemGolemDecoration, 1, 6), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 8), "I I", "IAI", 'I', Items.iron_ingot, 'A', new ItemStack(Items.iron_chestplate, 1, 32767)));
//      ConfigResearch.recipes.put("TinyHammer", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYHAMMER", new ItemStack(ConfigItems.itemGolemDecoration, 1, 7), (new LinkedHashAspectList<>()).addAll(
//              Aspects.EARTH, 4).addAll(Aspects.FIRE, 4), "III", "III", " I ", 'I', Items.iron_ingot));
//      ConfigResearch.recipes.put("Filter", AbstractArcaneRecipe.addArcaneCraftingRecipe("DISTILESSENTIA", new ItemStack(ThaumcraftItemInstances.ESSENTIA_FILTER(), 2), (new LinkedHashAspectList<>()).addAll(
//              Aspects.ORDER, 5).addAll(Aspects.WATER, 5), "GWG", 'G', Items.gold_ingot, 'W', new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 7)));
//      ConfigResearch.recipes.put("AlchemyFurnace", AbstractArcaneRecipe.addArcaneCraftingRecipe("DISTILESSENTIA", new ItemStack(ConfigBlocks.blockStoneDevice, 1, 0), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 5).addAll(Aspects.WATER, 5), "SCS", "SFS", "SSS", 'C', new ItemStack(ConfigBlocks.blockMetalDevice, 1, 0), 'F', Blocks.furnace, 'S', new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 6)));
//      ConfigResearch.recipes.put("Alembic", AbstractArcaneRecipe.addArcaneCraftingRecipe("DISTILESSENTIA", new ItemStack(ConfigBlocks.blockMetalDevice, 1, 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 5).addAll(Aspects.WATER, 5), "FIG", "IBI", "I I", 'I', Items.iron_ingot, 'B', Items.bucket, 'G', Items.gold_ingot, 'F', new ItemStack(ThaumcraftItemInstances.ESSENTIA_FILTER()), 'L', new ItemStack(ConfigBlocks.blockMagicalLeaves, 1, 1)));
//      ConfigResearch.recipes.put("Bellows", AbstractArcaneRecipe.addArcaneCraftingRecipe("BELLOWS", new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 0), (new LinkedHashAspectList<>()).addAll(
//              Aspects.AIR, 10).addAll(Aspects.ORDER, 5), "WW ", "LCI", "WW ", 'W', "plankWood", 'C', new ItemStack(ConfigItems.itemShard, 1, 0), 'I', Items.iron_ingot, 'L', Items.leather));
//      ConfigResearch.recipes.put("Tube", AbstractArcaneRecipe.addArcaneCraftingRecipe("TUBES", new ItemStack(ConfigBlocks.blockTube, 8, 0), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.ORDER, 5), " Q ", "IGI", " B ", 'I', Items.iron_ingot, 'B', Items.gold_nugget, 'G', Blocks.glass, 'Q', new ItemStack(ConfigItems.itemNugget, 1, 5)));
//      ConfigResearch.recipes.put("Resonator", AbstractArcaneRecipe.addArcaneCraftingRecipe("TUBES", new ItemStack(ConfigItems.itemResonator), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.AIR, 5), "I I", "INI", " S ", 'I', Items.iron_ingot, 'N', Items.quartz, 'S', "stickWood"));
//      ConfigResearch.recipes.put("TubeValve", AbstractArcaneRecipe.addShapelessArcaneCraftingRecipe("TUBES", new ItemStack(ConfigBlocks.blockTube, 1, 1), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.ORDER, 5), new ItemStack(ConfigBlocks.blockTube, 1, 0), new ItemStack(Blocks.lever)));
//      ConfigResearch.recipes.put("TubeFilter", AbstractArcaneRecipe.addShapelessArcaneCraftingRecipe("TUBEFILTER", new ItemStack(ConfigBlocks.blockTube, 1, 3), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.ORDER, 16), new ItemStack(ConfigBlocks.blockTube, 1, 0), new ItemStack(ThaumcraftItemInstances.ESSENTIA_FILTER())));
//      ConfigResearch.recipes.put("TubeRestrict", AbstractArcaneRecipe.addShapelessArcaneCraftingRecipe("TUBEFILTER", new ItemStack(ConfigBlocks.blockTube, 1, 5), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.EARTH, 16), new ItemStack(ConfigBlocks.blockTube, 1, 0), "stone"));
//      ConfigResearch.recipes.put("TubeOneway", AbstractArcaneRecipe.addShapelessArcaneCraftingRecipe("TUBEFILTER", new ItemStack(ConfigBlocks.blockTube, 1, 6), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.ORDER, 8).addAll(Aspects.ENTROPY, 8), new ItemStack(ConfigBlocks.blockTube, 1, 0), "dyeBlue"));
//      ConfigResearch.recipes.put("TubeBuffer", AbstractArcaneRecipe.addArcaneCraftingRecipe("CENTRIFUGE", new ItemStack(ConfigBlocks.blockTube, 1, 4), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.ORDER, 5), "PVP", "T T", "PRP", 'T', new ItemStack(ConfigBlocks.blockTube, 1, 0), 'V', new ItemStack(ConfigBlocks.blockTube, 1, 1), 'R', new ItemStack(ConfigBlocks.blockTube, 1, 5), 'P', new ItemStack(ConfigItems.itemEssence, 1, 0)));
//      ConfigResearch.recipes.put("AlchemicalConstruct", AbstractArcaneRecipe.addArcaneCraftingRecipe("DISTILESSENTIA", new ItemStack(ConfigBlocks.blockMetalDevice, 1, 9), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.ORDER, 5), "VTF", "TWT", "FTV", 'W', new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6), 'V', new ItemStack(ConfigBlocks.blockTube, 1, 1), 'T', new ItemStack(ConfigBlocks.blockTube, 1, 0), 'F', new ItemStack(ThaumcraftItemInstances.ESSENTIA_FILTER())));
//      ConfigResearch.recipes.put("AdvAlchemyConstruct", AbstractArcaneRecipe.addArcaneCraftingRecipe("ADVALCHEMYFURNACE", new ItemStack(ConfigBlocks.blockMetalDevice, 4, 3), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 10).addAll(Aspects.ORDER, 30).addAll(Aspects.EARTH, 10), "VAV", "APA", "VAV", 'A', new ItemStack(ConfigBlocks.blockMetalDevice, 1, 9), 'V', new ItemStack(ThaumcraftItemInstances.VOID_INGOT(),1), 'P', new ItemStack(ThaumcraftItemInstances.PRIME_PEARL())));
//      ConfigResearch.recipes.put("Centrifuge", AbstractArcaneRecipe.addArcaneCraftingRecipe("CENTRIFUGE", new ItemStack(ConfigBlocks.blockTube, 1, 2), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.ORDER, 5).addAll(Aspects.ENTROPY, 5), " T ", "ACP", " T ", 'T', new ItemStack(ConfigBlocks.blockTube, 1, 0), 'P', new ItemStack(Blocks.piston), 'A', new ItemStack(ConfigBlocks.blockMetalDevice, 1, 1), 'C', new ItemStack(ConfigBlocks.blockMetalDevice, 1, 9)));
//      ConfigResearch.recipes.put("EssentiaCrystalizer", AbstractArcaneRecipe.addArcaneCraftingRecipe("ESSENTIACRYSTAL", new ItemStack(ConfigBlocks.blockTube, 1, 7), (new LinkedHashAspectList<>()).addAll(
//              Aspects.WATER, 5).addAll(Aspects.EARTH, 15).addAll(Aspects.ORDER, 5), "IDI", "QCQ", "WTW", 'T', new ItemStack(ConfigBlocks.blockTube, 1, 0), 'D', new ItemStack(Blocks.dispenser), 'Q', new ItemStack(ConfigItems.itemShard, 1, 6), 'I', "ingotIron", 'W', "plankWood", 'C', new ItemStack(ConfigBlocks.blockMetalDevice, 1, 9)));
//      ConfigResearch.recipes.put("MnemonicMatrix", AbstractArcaneRecipe.addArcaneCraftingRecipe("THAUMATORIUM", new ItemStack(ConfigBlocks.blockMetalDevice, 1, 12), (new LinkedHashAspectList<>()).addAll(
//              Aspects.FIRE, 5).addAll(Aspects.WATER, 5).addAll(Aspects.ORDER, 5), "IAI", "ABA", "IAI", 'B', new ItemStack(ConfigItems.itemZombieBrain), 'A', new ItemStack(ThaumcraftItemInstances.AMBER_GEM()), 'I', new ItemStack(Items.iron_ingot)));
//   }

   private static void initializeInfusionEnchantmentRecipes() {
      ConfigResearch.recipes.put("InfEnchRepair", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.enchantmentsList[ThaumcraftApi.enchantRepair], 4, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 8).addAll(Aspects.CRAFT, 10).addAll(Aspects.ORDER, 10), new ItemStack[]{new ItemStack(Blocks.anvil), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnchHaste", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.enchantmentsList[ThaumcraftApi.enchantHaste], 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.TRAVEL, 8).addAll(Aspects.FLIGHT, 8), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.NITOR()), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch0", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.protection, 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.ARMOR, 8), new ItemStack[]{new ItemStack(Items.iron_ingot), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch1", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.fireProtection, 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.ARMOR, 4).addAll(Aspects.FIRE, 4), new ItemStack[]{new ItemStack(Items.iron_ingot), new ItemStack(Items.magma_cream), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch2", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.blastProtection, 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.ARMOR, 4).addAll(Aspects.ENTROPY, 4), new ItemStack[]{new ItemStack(Items.iron_ingot), new ItemStack(Items.gunpowder), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch3", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.projectileProtection, 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.ARMOR, 4).addAll(Aspects.FLIGHT, 4), new ItemStack[]{new ItemStack(Items.iron_ingot), new ItemStack(Items.arrow), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch4", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.featherFalling, 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.AIR, 4).addAll(Aspects.FLIGHT, 4), new ItemStack[]{new ItemStack(Items.feather), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch5", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.respiration, 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.AIR, 8).addAll(Aspects.WATER, 8), new ItemStack[]{new ItemStack(Items.reeds), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch6", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.aquaAffinity, 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.MOTION, 8).addAll(Aspects.WATER, 8), new ItemStack[]{new ItemStack(Items.reeds), new ItemStack(Items.slime_ball), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch7", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.thorns, 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 8).addAll(Aspects.PLANT, 8), new ItemStack[]{new ItemStack(Blocks.deadbush), new ItemStack(Items.quartz), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch8", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.sharpness, 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 8), new ItemStack[]{new ItemStack(Items.iron_sword), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch9", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.smite, 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 4).addAll(Aspects.UNDEAD, 4), new ItemStack[]{new ItemStack(Items.iron_sword), new ItemStack(Items.glowstone_dust), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch10", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.baneOfArthropods, 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 4).addAll(Aspects.BEAST, 4), new ItemStack[]{new ItemStack(Items.iron_sword), new ItemStack(ThaumcraftItemInstances.AMBER_GEM()), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch11", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.knockback, 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 3).addAll(Aspects.MOTION, 3), new ItemStack[]{new ItemStack(Blocks.piston), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch12", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.fireAspect, 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 4).addAll(Aspects.FIRE, 8), new ItemStack[]{new ItemStack(Items.iron_sword), new ItemStack(Items.blaze_powder), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch13", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.looting, 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 4).addAll(Aspects.GREED, 8), new ItemStack[]{new ItemStack(Items.iron_sword), new ItemStack(Items.diamond), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch14", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.efficiency, 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.TOOL, 4).addAll(Aspects.ORDER, 4), new ItemStack[]{new ItemStack(Items.iron_pickaxe), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch15", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.silkTouch, 5, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 16).addAll(Aspects.TOOL, 16).addAll(Aspects.ORDER, 16).addAll(Aspects.HARVEST, 16).addAll(
              Aspects.MINE, 16), new ItemStack[]{new ItemStack(Items.iron_pickaxe), new ItemStack(Blocks.web), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch16", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.unbreaking, 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.TOOL, 4).addAll(Aspects.ORDER, 8), new ItemStack[]{new ItemStack(Items.iron_pickaxe), new ItemStack(Blocks.obsidian), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch17", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.fortune, 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.TOOL, 4).addAll(Aspects.GREED, 8), new ItemStack[]{new ItemStack(Items.iron_pickaxe), new ItemStack(Items.diamond), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch18", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.power, 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 8), new ItemStack[]{new ItemStack(Items.bow), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch19", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.punch, 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 3).addAll(Aspects.MOTION, 3), new ItemStack[]{new ItemStack(Blocks.piston), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch20", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.flame, 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 4).addAll(Aspects.FIRE, 8), new ItemStack[]{new ItemStack(Items.bow), new ItemStack(Items.blaze_powder), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("InfEnch21", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", Enchantment.infinity, 5, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 8).addAll(Aspects.WEAPON, 16).addAll(Aspects.VOID, 16).addAll(Aspects.EXCHANGE, 16), new ItemStack[]{new ItemStack(Items.bow), new ItemStack(Items.arrow), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
   }

   private static void initializeInfusionRecipes() {
      if (Config.foundSilverIngot) {
         ConfigResearch.recipes.put("silver_wand_cap", InfusionRecipe.addInfusionCraftingRecipe("silver_wand_cap", new ItemStack(ConfigItems.itemWandCap, 1, 4), 4, (new LinkedHashAspectList<>()).addAll(
                 Aspects.ENERGY, WandCap.caps.get("silver").getCraftCost() * 2).addAll(Aspects.AURA, WandCap.caps.get("silver").getCraftCost()), new ItemStack(ConfigItems.itemWandCap, 1, 5), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      }

      ConfigResearch.recipes.put("thaumium_wand_cap", InfusionRecipe.addInfusionCraftingRecipe("thaumium_wand_cap", new ItemStack(ConfigItems.itemWandCap, 1, 2), 5, (new LinkedHashAspectList<>()).addAll(
              Aspects.ENERGY, WandCap.caps.get("thaumium").getCraftCost() * 2).addAll(Aspects.AURA, WandCap.caps.get("thaumium").getCraftCost()), new ItemStack(ConfigItems.itemWandCap, 1, 6), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("void_wand_cap", InfusionRecipe.addInfusionCraftingRecipe("void_wand_cap", new ItemStack(ConfigItems.itemWandCap, 1, 7), 8, (new LinkedHashAspectList<>()).addAll(
              Aspects.ENERGY, WandCap.caps.get("void").getCraftCost() * 2).addAll(Aspects.VOID, WandCap.caps.get("void").getCraftCost() * 2).addAll(
              Aspects.ELDRITCH, WandCap.caps.get("void").getCraftCost() * 2).addAll(Aspects.AURA, WandCap.caps.get("void").getCraftCost() * 2), new ItemStack(ConfigItems.itemWandCap, 1, 8), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1)}));
      ConfigResearch.recipes.put("obsidian_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("obsidian_wand_rod", new ItemStack(ConfigItems.itemWandRod, 1, 1), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.EARTH, WandRod.rods.get("obsidian").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("obsidian").getCraftCost()).addAll(
              Aspects.DARKNESS, WandRod.rods.get("blaze").getCraftCost()), new ItemStack(Blocks.obsidian), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 3)}));
      ConfigResearch.recipes.put("ice_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("ice_wand_rod", new ItemStack(ConfigItems.itemWandRod, 1, 3), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.WATER, WandRod.rods.get("ice").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("ice").getCraftCost()).addAll(
              Aspects.COLD, WandRod.rods.get("blaze").getCraftCost()), new ItemStack(Blocks.ice), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 2)}));
      ConfigResearch.recipes.put("quartz_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("quartz_wand_rod", new ItemStack(ConfigItems.itemWandRod, 1, 4), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.ORDER, WandRod.rods.get("quartz").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("quartz").getCraftCost()).addAll(
              Aspects.CRYSTAL, WandRod.rods.get("blaze").getCraftCost()), new ItemStack(Blocks.quartz_block), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 4)}));
      ConfigResearch.recipes.put("reed_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("reed_wand_rod", new ItemStack(ConfigItems.itemWandRod, 1, 5), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.AIR, WandRod.rods.get("reed").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("reed").getCraftCost()).addAll(
              Aspects.MOTION, WandRod.rods.get("blaze").getCraftCost()), new ItemStack(Items.reeds), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 0)}));
      ConfigResearch.recipes.put("blaze_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("blaze_wand_rod", new ItemStack(ConfigItems.itemWandRod, 1, 6), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.FIRE, WandRod.rods.get("blaze").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("blaze").getCraftCost()).addAll(
              Aspects.BEAST, WandRod.rods.get("blaze").getCraftCost()), new ItemStack(Items.blaze_rod), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 1)}));
      ConfigResearch.recipes.put("bone_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("bone_wand_rod", new ItemStack(ConfigItems.itemWandRod, 1, 7), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.ENTROPY, WandRod.rods.get("bone").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("bone").getCraftCost()).addAll(
              Aspects.UNDEAD, WandRod.rods.get("blaze").getCraftCost()), new ItemStack(Items.bone), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 5)}));
      ConfigResearch.recipes.put("silverwood_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("silverwood_wand_rod", new ItemStack(ConfigItems.itemWandRod, 1, 2), 5, (new LinkedHashAspectList<>()).addAll(
              Aspects.AIR, WandRod.rods.get("silverwood").getCraftCost()).addAll(Aspects.FIRE, WandRod.rods.get("silverwood").getCraftCost()).addAll(
              Aspects.WATER, WandRod.rods.get("silverwood").getCraftCost()).addAll(Aspects.EARTH, WandRod.rods.get("silverwood").getCraftCost()).addAll(
              Aspects.ORDER, WandRod.rods.get("silverwood").getCraftCost()).addAll(Aspects.ENTROPY, WandRod.rods.get("silverwood").getCraftCost()).addAll(
              Aspects.MAGIC, WandRod.rods.get("silverwood").getCraftCost()), new ItemStack(ConfigBlocks.blockMagicalLog, 1, 1), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ConfigItems.itemShard, 1, 1), new ItemStack(ConfigItems.itemShard, 1, 2), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(ConfigItems.itemShard, 1, 4), new ItemStack(ConfigItems.itemShard, 1, 5)}));
      ConfigResearch.recipes.put("primal_staff_rod", InfusionRecipe.addInfusionCraftingRecipe("primal_staff_rod", new ItemStack(ConfigItems.itemWandRod, 1, 100), 8, (new LinkedHashAspectList<>()).addAll(
              Aspects.AIR, WandRod.rods.get("primal_staff").getCraftCost()).addAll(Aspects.FIRE, WandRod.rods.get("primal_staff").getCraftCost()).addAll(
              Aspects.WATER, WandRod.rods.get("primal_staff").getCraftCost()).addAll(Aspects.EARTH, WandRod.rods.get("primal_staff").getCraftCost()).addAll(
              Aspects.ORDER, WandRod.rods.get("primal_staff").getCraftCost()).addAll(Aspects.ENTROPY, WandRod.rods.get("primal_staff").getCraftCost()).addAll(
              Aspects.MAGIC, WandRod.rods.get("primal_staff").getCraftCost() * 2), new ItemStack(ConfigItems.itemWandRod, 1, 2), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), new ItemStack(ConfigItems.itemWandRod, 1, 1), new ItemStack(ConfigItems.itemWandRod, 1, 3), new ItemStack(ConfigItems.itemWandRod, 1, 4), new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), new ItemStack(ConfigItems.itemWandRod, 1, 5), new ItemStack(ConfigItems.itemWandRod, 1, 6), new ItemStack(ConfigItems.itemWandRod, 1, 7)}));
      ConfigResearch.recipes.put("FocusHellbat", InfusionRecipe.addInfusionCraftingRecipe("FOCUSHELLBAT", new ItemStack(ConfigItems.itemFocusHellbat), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.FIRE, 25).addAll(Aspects.AIR, 15).addAll(Aspects.BEAST, 15).addAll(Aspects.ENTROPY, 25), new ItemStack(Items.magma_cream), new ItemStack[]{new ItemStack(Items.quartz), new ItemStack(ConfigItems.itemShard, 1, 1), new ItemStack(Items.quartz), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(Items.quartz), new ItemStack(ConfigItems.itemShard, 1, 5)}));
      ConfigResearch.recipes.put("FocusPortableHole", InfusionRecipe.addInfusionCraftingRecipe("FOCUSPORTABLEHOLE", new ItemStack(ConfigItems.itemFocusPortableHole), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.TRAVEL, 25).addAll(Aspects.ELDRITCH, 10).addAll(Aspects.EXCHANGE, 10).addAll(Aspects.ENTROPY, 25), new ItemStack(Items.ender_pearl), new ItemStack[]{new ItemStack(Items.quartz), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(Items.quartz), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(Items.quartz), new ItemStack(ConfigItems.itemShard, 1, 5)}));
      ConfigResearch.recipes.put("FocusWarding", InfusionRecipe.addInfusionCraftingRecipe("FOCUSWARDING", new ItemStack(ConfigItems.itemFocusWarding), 4, (new LinkedHashAspectList<>()).addAll(
              Aspects.EARTH, 25).addAll(Aspects.ARMOR, 25).addAll(Aspects.ORDER, 25).addAll(Aspects.MIND, 10), new ItemStack(Items.nether_star), new ItemStack[]{new ItemStack(QUICK_SILVER), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(Items.quartz), new ItemStack(ConfigItems.itemShard, 1, 4), new ItemStack(QUICK_SILVER), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(Items.quartz), new ItemStack(ConfigItems.itemShard, 1, 4)}));
      ConfigResearch.recipes.put("WandPed", InfusionRecipe.addInfusionCraftingRecipe("WANDPED", new ItemStack(ConfigBlocks.blockStoneDevice, 1, 5), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.AURA, 10).addAll(
              Aspects.MAGIC, 15).addAll(Aspects.EXCHANGE, 15), new ItemStack(ConfigBlocks.blockStoneDevice, 1, 1), new ItemStack[]{new ItemStack(Items.gold_ingot), new ItemStack(Items.diamond), new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), new ItemStack(Items.diamond)}));
      ConfigResearch.recipes.put("WandPedFocus", InfusionRecipe.addInfusionCraftingRecipe("WANDPEDFOC", new ItemStack(ConfigBlocks.blockStoneDevice, 1, 8), 4, (new LinkedHashAspectList<>()).addAll(
              Aspects.ORDER, 10).addAll(Aspects.MAGIC, 15).addAll(Aspects.EXCHANGE, 10), new ItemStack(Items.comparator), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(ThaumcraftItemInstances.ESSENTIA_FILTER()), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(ThaumcraftItemInstances.ESSENTIA_FILTER()), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(ThaumcraftItemInstances.ESSENTIA_FILTER()), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(ThaumcraftItemInstances.ESSENTIA_FILTER())}));
      ConfigResearch.recipes.put("NodeStabilizerAdv", InfusionRecipe.addInfusionCraftingRecipe("NODESTABILIZERADV", new ItemStack(ConfigBlocks.blockStoneDevice, 1, 10), 10, (new LinkedHashAspectList<>()).addAll(
              Aspects.AURA, 32).addAll(Aspects.MAGIC, 16).addAll(
              Aspects.ORDER, 16).addAll(Aspects.ENERGY, 16), new ItemStack(ConfigBlocks.blockStoneDevice, 1, 9), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.NITOR()), new ItemStack(Blocks.redstone_block), new ItemStack(ThaumcraftItemInstances.ALUMENTUM()), new ItemStack(Blocks.redstone_block), new ItemStack(ThaumcraftItemInstances.NITOR()), new ItemStack(Blocks.redstone_block), new ItemStack(ThaumcraftItemInstances.ALUMENTUM()), new ItemStack(Blocks.redstone_block)}));
      ConfigResearch.recipes.put("JarBrain", InfusionRecipe.addInfusionCraftingRecipe("JARBRAIN", new ItemStack(ConfigBlocks.blockJar, 1, 1), 4, (new LinkedHashAspectList<>()).addAll(
              Aspects.MIND, 10).addAll(Aspects.SENSES, 10).addAll(Aspects.UNDEAD, 20), new ItemStack(ConfigBlocks.blockJar, 1, 0), new ItemStack[]{new ItemStack(ConfigItems.itemZombieBrain), new ItemStack(Items.spider_eye), new ItemStack(Items.water_bucket), new ItemStack(Items.spider_eye)}));
      ConfigResearch.recipes.put("AdvancedGolem", InfusionRecipe.addInfusionCraftingRecipe("ADVANCEDGOLEM", new Object[]{"advanced", new NBTTagByte((byte)1)}, 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.MIND, 8).addAll(Aspects.SENSES, 8).addAll(
              Aspects.LIFE, 8), new ItemStack(ConfigItems.itemGolemPlacer, 1, 32767), new ItemStack[]{new ItemStack(Items.redstone), new ItemStack(Items.glowstone_dust), new ItemStack(Items.gunpowder), new ItemStack(ConfigBlocks.blockJar, 1, 0), new ItemStack(ConfigItems.itemZombieBrain)}));
      ConfigResearch.recipes.put("HoverHarness", InfusionRecipe.addInfusionCraftingRecipe("HOVERHARNESS", new ItemStack(ConfigItems.itemHoverHarness), 6, (new LinkedHashAspectList<>()).addAll(
              Aspects.FLIGHT, 32).addAll(Aspects.ENERGY, 32).addAll(Aspects.MECHANISM, 32).addAll(Aspects.TRAVEL, 16), new ItemStack(Items.leather_chestplate), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6), new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6), new ItemStack(Items.comparator), new ItemStack(Items.gold_ingot), new ItemStack(Items.gold_ingot), new ItemStack(Items.iron_ingot), new ItemStack(Items.iron_ingot)}));
      ConfigResearch.recipes.put("HoverGirdle", InfusionRecipe.addInfusionCraftingRecipe("HOVERGIRDLE", new ItemStack(ConfigItems.itemGirdleHover), 8, (new LinkedHashAspectList<>()).addAll(
              Aspects.FLIGHT, 16).addAll(Aspects.ENERGY, 32).addAll(Aspects.AIR, 32).addAll(Aspects.TRAVEL, 16), new ItemStack(ConfigItems.itemBaubleBlanks, 1, 2), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(Items.feather), new ItemStack(Items.gold_ingot), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(Items.feather), new ItemStack(Items.gold_ingot)}));
      ConfigResearch.recipes.put("VisAmulet", InfusionRecipe.addInfusionCraftingRecipe("VISAMULET", new ItemStack(ConfigItems.itemAmuletVis, 1, 1), 6, (new LinkedHashAspectList<>()).addAll(
              Aspects.AURA, 24).addAll(
              Aspects.ENERGY, 64).addAll(Aspects.MAGIC, 64).addAll(Aspects.VOID, 24), new ItemStack(ConfigItems.itemBaubleBlanks, 1, 0), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), new ItemStack(ConfigBlocks.blockCrystal, 1, 6), new ItemStack(ConfigBlocks.blockCrystal, 1, 6), new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), new ItemStack(ConfigBlocks.blockCrystal, 1, 6), new ItemStack(ConfigBlocks.blockCrystal, 1, 6)}));
      ConfigResearch.recipes.put("RunicAmulet", InfusionRecipe.addInfusionCraftingRecipe("RUNICARMOR", new ItemStack(ConfigItems.itemAmuletRunic, 1, 0), 4, (new LinkedHashAspectList<>()).addAll(
              Aspects.ARMOR, 20).addAll(Aspects.MAGIC, 35).addAll(
              Aspects.ENERGY, 35), new ItemStack(ConfigItems.itemBaubleBlanks, 1, 0), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), new ItemStack(ThaumcraftItemInstances.AMBER_GEM()), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), new ItemStack(ThaumcraftItemInstances.NITOR()), new ItemStack(ThaumcraftItemInstances.NITOR()), new ItemStack(ConfigItems.itemInkwell)}));
      ConfigResearch.recipes.put("RunicAmuletEmergency", InfusionRecipe.addInfusionCraftingRecipe("RUNICEMERGENCY", new ItemStack(ConfigItems.itemAmuletRunic, 1, 1), 7, (new LinkedHashAspectList<>()).addAll(
              Aspects.ARMOR, 20).addAll(Aspects.MAGIC, 35).addAll(
              Aspects.EARTH, 32).addAll(Aspects.VOID, 32), new ItemStack(ConfigItems.itemAmuletRunic, 1, 0), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(Items.potionitem, 1, 8233), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(ConfigItems.itemShard, 1, 3)}));
      ConfigResearch.recipes.put("RunicRing", InfusionRecipe.addInfusionCraftingRecipe("RUNICARMOR", new ItemStack(ConfigItems.itemRingRunic, 1, 1), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.ARMOR, 10).addAll(Aspects.MAGIC, 25).addAll(
              Aspects.ENERGY, 25), new ItemStack(ConfigItems.itemBaubleBlanks, 1, 1), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), new ItemStack(ThaumcraftItemInstances.AMBER_GEM()), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), new ItemStack(ThaumcraftItemInstances.NITOR()), new ItemStack(ConfigItems.itemInkwell)}));
      ConfigResearch.recipes.put("RunicRingCharged", InfusionRecipe.addInfusionCraftingRecipe("RUNICCHARGED", new ItemStack(ConfigItems.itemRingRunic, 1, 2), 6, (new LinkedHashAspectList<>()).addAll(
              Aspects.ARMOR, 16).addAll(Aspects.MAGIC, 16).addAll(
              Aspects.ENERGY, 64), new ItemStack(ConfigItems.itemRingRunic, 1, 1), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 1), new ItemStack(ConfigItems.itemShard, 1, 1), new ItemStack(Items.potionitem, 1, 8226), new ItemStack(ConfigItems.itemShard, 1, 1), new ItemStack(ConfigItems.itemShard, 1, 1)}));
      ConfigResearch.recipes.put("RunicRingHealing", InfusionRecipe.addInfusionCraftingRecipe("RUNICHEALING", new ItemStack(ConfigItems.itemRingRunic, 1, 3), 6, (new LinkedHashAspectList<>()).addAll(
              Aspects.ARMOR, 16).addAll(Aspects.MAGIC, 16).addAll(
              Aspects.WATER, 32).addAll(Aspects.HEAL, 32), new ItemStack(ConfigItems.itemRingRunic, 1, 1), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 2), new ItemStack(ConfigItems.itemShard, 1, 2), new ItemStack(Items.potionitem, 1, 8257), new ItemStack(ConfigItems.itemShard, 1, 2), new ItemStack(ConfigItems.itemShard, 1, 2)}));
      ConfigResearch.recipes.put("RunicGirdle", InfusionRecipe.addInfusionCraftingRecipe("RUNICARMOR", new ItemStack(ConfigItems.itemGirdleRunic, 1, 0), 4, (new LinkedHashAspectList<>()).addAll(
              Aspects.ARMOR, 30).addAll(Aspects.MAGIC, 50).addAll(
              Aspects.ENERGY, 50), new ItemStack(ConfigItems.itemBaubleBlanks, 1, 2), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), new ItemStack(ThaumcraftItemInstances.AMBER_GEM()), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), new ItemStack(ThaumcraftItemInstances.NITOR()), new ItemStack(ThaumcraftItemInstances.NITOR()), new ItemStack(ThaumcraftItemInstances.NITOR()), new ItemStack(ConfigItems.itemInkwell)}));
      ConfigResearch.recipes.put("RunicGirdleKinetic", InfusionRecipe.addInfusionCraftingRecipe("RUNICKINETIC", new ItemStack(ConfigItems.itemGirdleRunic, 1, 1), 7, (new LinkedHashAspectList<>()).addAll(
              Aspects.ARMOR, 33).addAll(Aspects.MAGIC, 55).addAll(
              Aspects.AIR, 64), new ItemStack(ConfigItems.itemGirdleRunic, 1, 0), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(Items.potionitem, 1, 16428), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ConfigItems.itemShard, 1, 0)}));
      ConfigResearch.recipes.put("RunicGirdleKinetic_2", InfusionRecipe.addInfusionCraftingRecipe("RUNICKINETIC", new ItemStack(ConfigItems.itemGirdleRunic, 1, 1), 7, (new LinkedHashAspectList<>()).addAll(
              Aspects.ARMOR, 33).addAll(Aspects.MAGIC, 55).addAll(
              Aspects.AIR, 64), new ItemStack(ConfigItems.itemGirdleRunic, 1, 0), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 6), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(Items.potionitem, 1, 24620), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ConfigItems.itemShard, 1, 0)}));
      InfusionRunicAugmentRecipe ra = new InfusionRunicAugmentRecipe();
      ThaumcraftApi.getCraftingRecipes().add(ra);
      if (Config.allowMirrors) {
         ConfigResearch.recipes.put("Mirror", InfusionRecipe.addInfusionCraftingRecipe("MIRROR", new ItemStack(ConfigBlocks.blockMirror, 1, 0), 1, (new LinkedHashAspectList<>()).addAll(
                 Aspects.TRAVEL, 8).addAll(Aspects.DARKNESS, 8).addAll(Aspects.EXCHANGE, 8), new ItemStack(ThaumcraftItemInstances.MIRRORED_GLASS(), 1), new ItemStack[]{new ItemStack(Items.gold_ingot), new ItemStack(Items.gold_ingot), new ItemStack(Items.gold_ingot), new ItemStack(Items.ender_pearl)}));
         ConfigResearch.recipes.put("MirrorHand", InfusionRecipe.addInfusionCraftingRecipe("MIRRORHAND", new ItemStack(ConfigItems.itemHandMirror), 5, (new LinkedHashAspectList<>()).addAll(
                 Aspects.TOOL, 16).addAll(
                 Aspects.TRAVEL, 16), new ItemStack(ConfigBlocks.blockMirror, 1, 0), new ItemStack[]{new ItemStack(Items.stick), new ItemStack(Items.compass), new ItemStack(Items.map)}));
         ConfigResearch.recipes.put("MirrorEssentia", InfusionRecipe.addInfusionCraftingRecipe("MIRRORESSENTIA", new ItemStack(ConfigBlocks.blockMirror, 1, 6), 2, (new LinkedHashAspectList<>()).addAll(
                 Aspects.TRAVEL, 8).addAll(Aspects.WATER, 8).addAll(Aspects.EXCHANGE, 8), new ItemStack(ThaumcraftItemInstances.MIRRORED_GLASS(), 1), new ItemStack[]{new ItemStack(Items.iron_ingot), new ItemStack(Items.iron_ingot), new ItemStack(Items.iron_ingot), new ItemStack(Items.ender_pearl)}));
      }

      ConfigResearch.recipes.put("ElementalAxe", InfusionRecipe.addInfusionCraftingRecipe("ELEMENTALAXE", new ItemStack(ConfigItems.itemAxeElemental), 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.WATER, 16).addAll(Aspects.TREE, 8), new ItemStack(ConfigItems.itemAxeThaumium), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 2), new ItemStack(ConfigItems.itemShard, 1, 2), new ItemStack(Items.diamond), new ItemStack(ConfigBlocks.blockMagicalLog, 1, 0)}));
      ConfigResearch.recipes.put("ElementalPick", InfusionRecipe.addInfusionCraftingRecipe("ELEMENTALPICK", new ItemStack(ConfigItems.itemPickElemental), 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.FIRE, 8).addAll(Aspects.MINE, 8).addAll(Aspects.SENSES, 8), new ItemStack(ConfigItems.itemPickThaumium), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 1), new ItemStack(ConfigItems.itemShard, 1, 1), new ItemStack(Items.diamond), new ItemStack(ConfigBlocks.blockMagicalLog, 1, 0)}));
      ConfigResearch.recipes.put("ElementalSword", InfusionRecipe.addInfusionCraftingRecipe("ELEMENTALSWORD", new ItemStack(ConfigItems.itemSwordElemental), 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.AIR, 8).addAll(Aspects.MOTION, 8).addAll(Aspects.ENERGY, 8), new ItemStack(ConfigItems.itemSwordThaumium), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(Items.diamond), new ItemStack(ConfigBlocks.blockMagicalLog, 1, 0)}));
      ConfigResearch.recipes.put("ElementalShovel", InfusionRecipe.addInfusionCraftingRecipe("ELEMENTALSHOVEL", new ItemStack(ConfigItems.itemShovelElemental), 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.EARTH, 16).addAll(Aspects.CRAFT, 8), new ItemStack(ConfigItems.itemShovelThaumium), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(Items.diamond), new ItemStack(ConfigBlocks.blockMagicalLog, 1, 0)}));
      ConfigResearch.recipes.put("ElementalHoe", InfusionRecipe.addInfusionCraftingRecipe("ELEMENTALHOE", new ItemStack(ConfigItems.itemHoeElemental), 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.HARVEST, 8).addAll(Aspects.PLANT, 8).addAll(
              Aspects.EARTH, 8), new ItemStack(ConfigItems.itemHoeThaumium), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 4), new ItemStack(ConfigItems.itemShard, 1, 5), new ItemStack(Items.diamond), new ItemStack(ConfigBlocks.blockMagicalLog, 1, 0)}));
      ConfigResearch.recipes.put("BootsTraveller", InfusionRecipe.addInfusionCraftingRecipe("BOOTSTRAVELLER", new ItemStack(ConfigItems.itemBootsTraveller), 1, (new LinkedHashAspectList<>()).addAll(
              Aspects.FLIGHT, 25).addAll(Aspects.TRAVEL, 25), new ItemStack(Items.leather_boots), new ItemStack[]{new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), new ItemStack(Items.feather), new ItemStack(Items.fish, 1, 32767)}));
      ConfigResearch.recipes.put("CoreAlchemy", InfusionRecipe.addInfusionCraftingRecipe("COREALCHEMY", new ItemStack(ConfigItems.itemGolemCore, 1, 6), 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.MAGIC, 15).addAll(
              Aspects.WATER, 15).addAll(Aspects.MOTION, 15), new ItemStack(ConfigItems.itemGolemCore, 1, 5), new ItemStack[]{new ItemStack(ConfigBlocks.blockJar, 1, 0), new ItemStack(Items.potionitem), new ItemStack(Items.potionitem), new ItemStack(Items.potionitem)}));
      ConfigResearch.recipes.put("CoreSorting", InfusionRecipe.addInfusionCraftingRecipe("CORESORTING", new ItemStack(ConfigItems.itemGolemCore, 1, 10), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.VOID, 16).addAll(Aspects.EXCHANGE, 16).addAll(Aspects.HUNGER, 16).addAll(Aspects.GREED, 16), new ItemStack(ConfigItems.itemZombieBrain), new ItemStack[]{new ItemStack(ConfigItems.itemGolemCore, 1, 0), new ItemStack(Items.comparator), new ItemStack(ConfigItems.itemGolemCore, 1, 1), new ItemStack(Items.paper)}));
      ConfigResearch.recipes.put("CoreLumber", InfusionRecipe.addInfusionCraftingRecipe("CORELUMBER", new ItemStack(ConfigItems.itemGolemCore, 1, 7), 2, (new LinkedHashAspectList<>()).addAll(
              Aspects.TOOL, 16).addAll(Aspects.TREE, 16).addAll(Aspects.HARVEST, 16), new ItemStack(ConfigItems.itemGolemCore, 1, 3), new ItemStack[]{new ItemStack(ConfigItems.itemAxeElemental), new ItemStack(Items.iron_axe), new ItemStack(Items.iron_axe), new ItemStack(Items.iron_axe)}));
      ConfigResearch.recipes.put("CoreFishing", InfusionRecipe.addInfusionCraftingRecipe("COREFISHING", new ItemStack(ConfigItems.itemGolemCore, 1, 11), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.WATER, 16).addAll(Aspects.HARVEST, 16).addAll(Aspects.BEAST, 16), new ItemStack(ConfigItems.itemGolemCore, 1, 3), new ItemStack[]{new ItemStack(Items.fishing_rod), new ItemStack(Items.fish, 1, 0), new ItemStack(Items.fish, 1, 3), new ItemStack(Items.fish, 1, 1)}));
      ConfigResearch.recipes.put("CoreUse", InfusionRecipe.addInfusionCraftingRecipe("COREUSE", new ItemStack(ConfigItems.itemGolemCore, 1, 8), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.TOOL, 20).addAll(Aspects.MECHANISM, 20).addAll(Aspects.MAN, 20), new ItemStack(ConfigItems.itemGolemCore, 1, 1), new ItemStack[]{new ItemStack(Items.comparator), new ItemStack(Items.flint_and_steel), new ItemStack(Items.shears), new ItemStack(Blocks.lever)}));
      ConfigResearch.recipes.put("ArcaneBore", InfusionRecipe.addInfusionCraftingRecipe("ARCANEBORE", new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 5), 4, (new LinkedHashAspectList<>()).addAll(
              Aspects.ENERGY, 16).addAll(Aspects.MINE, 32).addAll(Aspects.MECHANISM, 32).addAll(Aspects.VOID, 16).addAll(
              Aspects.MOTION, 16), new ItemStack(Blocks.piston), new ItemStack[]{new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6), new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6), new ItemStack(Items.gold_ingot), new ItemStack(Items.gold_ingot), new ItemStack(Items.diamond_pickaxe), new ItemStack(Items.diamond_shovel), new ItemStack(ConfigItems.itemShard, 1, 0), new ItemStack(ConfigItems.itemShard, 1, 3)}));
      ConfigResearch.recipes.put("TravelTrunk", InfusionRecipe.addInfusionCraftingRecipe("TRAVELTRUNK", new ItemStack(ConfigItems.itemTrunkSpawner), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.MOTION, 4).addAll(Aspects.SOUL, 4).addAll(Aspects.TRAVEL, 4).addAll(Aspects.VOID, 16), new ItemStack(ConfigBlocks.blockChestHungry), new ItemStack[]{new ItemStack(Items.iron_ingot), new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6), new ItemStack(ConfigItems.itemGolemPlacer, 1, 1), new ItemStack(ConfigBlocks.blockWoodenDevice, 1, 6)}));
      ConfigResearch.recipes.put("LampGrowth", InfusionRecipe.addInfusionCraftingRecipe("LAMPGROWTH", new ItemStack(ConfigBlocks.blockMetalDevice, 1, 8), 4, (new LinkedHashAspectList<>()).addAll(
              Aspects.PLANT, 16).addAll(
              Aspects.LIGHT, 8).addAll(Aspects.LIFE, 16), new ItemStack(ConfigBlocks.blockMetalDevice, 1, 7), new ItemStack[]{new ItemStack(Items.gold_ingot), new ItemStack(Items.dye, 1, 15), new ItemStack(ConfigItems.itemShard, 1, 3), new ItemStack(Items.gold_ingot), new ItemStack(Items.dye, 1, 15), new ItemStack(ConfigItems.itemShard, 1, 3)}));
      ConfigResearch.recipes.put("LampFertility", InfusionRecipe.addInfusionCraftingRecipe("LAMPFERTILITY", new ItemStack(ConfigBlocks.blockMetalDevice, 1, 13), 4, (new LinkedHashAspectList<>()).addAll(
              Aspects.BEAST, 16).addAll(
              Aspects.LIFE, 16).addAll(Aspects.LIGHT, 8), new ItemStack(ConfigBlocks.blockMetalDevice, 1, 7), new ItemStack[]{new ItemStack(Items.gold_ingot), new ItemStack(Items.wheat), new ItemStack(ConfigItems.itemShard, 1, 1), new ItemStack(Items.gold_ingot), new ItemStack(Items.carrot), new ItemStack(ConfigItems.itemShard, 1, 1)}));
      ConfigResearch.recipes.put("ThaumiumFortressHelm", InfusionRecipe.addInfusionCraftingRecipe("ARMORFORTRESS", new ItemStack(ConfigItems.itemHelmetFortress), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.METAL, 24).addAll(Aspects.ARMOR, 16).addAll(Aspects.MAGIC, 16), new ItemStack(ConfigItems.itemHelmetThaumium), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(Items.gold_ingot), new ItemStack(Items.gold_ingot), new ItemStack(Items.emerald)}));
      ConfigResearch.recipes.put("ThaumiumFortressChest", InfusionRecipe.addInfusionCraftingRecipe("ARMORFORTRESS", new ItemStack(ConfigItems.itemChestFortress), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.METAL, 24).addAll(Aspects.ARMOR, 24).addAll(Aspects.MAGIC, 16), new ItemStack(ConfigItems.itemChestThaumium), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(Items.gold_ingot), new ItemStack(Items.leather)}));
      ConfigResearch.recipes.put("ThaumiumFortressLegs", InfusionRecipe.addInfusionCraftingRecipe("ARMORFORTRESS", new ItemStack(ConfigItems.itemLegsFortress), 3, (new LinkedHashAspectList<>()).addAll(
              Aspects.METAL, 24).addAll(Aspects.ARMOR, 20).addAll(Aspects.MAGIC, 16), new ItemStack(ConfigItems.itemLegsThaumium), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(Items.gold_ingot), new ItemStack(Items.leather)}));
      ConfigResearch.recipes.put("VoidRobeHelm", InfusionRecipe.addInfusionCraftingRecipe("ARMORVOIDFORTRESS", new ItemStack(ConfigItems.itemHelmetVoidRobe), 6, (new LinkedHashAspectList<>()).addAll(
              Aspects.METAL, 16).addAll(Aspects.SENSES, 16).addAll(Aspects.ARMOR, 16).addAll(Aspects.CLOTH, 16).addAll(
              Aspects.MAGIC, 16).addAll(
              Aspects.ELDRITCH, 16).addAll(Aspects.VOID, 16), new ItemStack(ConfigItems.itemHelmetVoid), new ItemStack[]{new ItemStack(ConfigItems.itemGoggles), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC())}));
      ConfigResearch.recipes.put("VoidRobeChest", InfusionRecipe.addInfusionCraftingRecipe("ARMORVOIDFORTRESS", new ItemStack(ConfigItems.itemChestVoidRobe), 6, (new LinkedHashAspectList<>()).addAll(
              Aspects.METAL, 24).addAll(Aspects.ARMOR, 24).addAll(Aspects.CLOTH, 24).addAll(Aspects.MAGIC, 16).addAll(
              Aspects.ELDRITCH, 16).addAll(Aspects.VOID, 24), new ItemStack(ConfigItems.itemChestVoid), new ItemStack[]{new ItemStack(ConfigItems.itemChestRobe), new ItemStack(ThaumcraftItemInstances.VOID_INGOT(),1), new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), new ItemStack(Items.leather)}));
      ConfigResearch.recipes.put("VoidRobeLegs", InfusionRecipe.addInfusionCraftingRecipe("ARMORVOIDFORTRESS", new ItemStack(ConfigItems.itemLegsVoidRobe), 6, (new LinkedHashAspectList<>()).addAll(
              Aspects.METAL, 20).addAll(Aspects.ARMOR, 20).addAll(Aspects.CLOTH, 20).addAll(Aspects.MAGIC, 16).addAll(
              Aspects.ELDRITCH, 16).addAll(Aspects.VOID, 20), new ItemStack(ConfigItems.itemLegsVoid), new ItemStack[]{new ItemStack(ConfigItems.itemLegsRobe), new ItemStack(ThaumcraftItemInstances.VOID_INGOT(),1), new ItemStack(ThaumcraftItemInstances.THAUMIUM_INGOT()), new ItemStack(ThaumcraftItemInstances.SALIS_MUNDUS(), 1), new ItemStack(ThaumcraftItemInstances.ENCHANTED_FABRIC()), new ItemStack(Items.leather)}));
      GameRegistry.addRecipe(new RecipesVoidRobeArmorDyes());
      ConfigResearch.recipes.put("HelmGoggles", InfusionRecipe.addInfusionCraftingRecipe("HELMGOGGLES", new Object[]{"goggles", new NBTTagByte((byte)1)}, 5, (new LinkedHashAspectList<>()).addAll(
              Aspects.SENSES, 32).addAll(Aspects.AURA, 16).addAll(Aspects.ARMOR, 16), new ItemStack(ConfigItems.itemHelmetFortress, 1, 32767), new ItemStack[]{new ItemStack(Items.slime_ball), new ItemStack(ConfigItems.itemGoggles, 1, 32767)}));
      ConfigResearch.recipes.put("MaskGrinningDevil", InfusionRecipe.addInfusionCraftingRecipe("MASKGRINNINGDEVIL", new Object[]{"mask", new NBTTagInt(0)}, 8, (new LinkedHashAspectList<>()).addAll(
              Aspects.MIND, 64).addAll(
              Aspects.HEAL, 64).addAll(Aspects.ARMOR, 16), new ItemStack(ConfigItems.itemHelmetFortress, 1, 32767), new ItemStack[]{new ItemStack(Items.dye, 1, 0), new ItemStack(Items.iron_ingot), new ItemStack(Items.leather), new ItemStack(ConfigBlocks.blockCustomPlant, 1, 2), new ItemStack(ConfigItems.itemZombieBrain), new ItemStack(Items.iron_ingot)}));
      ConfigResearch.recipes.put("MaskAngryGhost", InfusionRecipe.addInfusionCraftingRecipe("MASKANGRYGHOST", new Object[]{"mask", new NBTTagInt(1)}, 8, (new LinkedHashAspectList<>()).addAll(
              Aspects.ENTROPY, 64).addAll(Aspects.DEATH, 64).addAll(Aspects.ARMOR, 16), new ItemStack(ConfigItems.itemHelmetFortress, 1, 32767), new ItemStack[]{new ItemStack(Items.dye, 1, 15), new ItemStack(Items.iron_ingot), new ItemStack(Items.leather), new ItemStack(Items.poisonous_potato), new ItemStack(Items.skull, 1, 1), new ItemStack(Items.iron_ingot)}));
      ConfigResearch.recipes.put("MaskSippingFiend", InfusionRecipe.addInfusionCraftingRecipe("MASKSIPPINGFIEND", new Object[]{"mask", new NBTTagInt(2)}, 8, (new LinkedHashAspectList<>()).addAll(
              Aspects.UNDEAD, 64).addAll(
              Aspects.LIFE, 64).addAll(Aspects.ARMOR, 16), new ItemStack(ConfigItems.itemHelmetFortress, 1, 32767), new ItemStack[]{new ItemStack(Items.dye, 1, 1), new ItemStack(Items.iron_ingot), new ItemStack(Items.leather), new ItemStack(Items.ghast_tear), new ItemStack(Items.milk_bucket), new ItemStack(Items.iron_ingot)}));
      ConfigResearch.recipes.put("SanityCheck", InfusionRecipe.addInfusionCraftingRecipe("SANITYCHECK", new ItemStack(ConfigItems.itemSanityChecker), 4, (new LinkedHashAspectList<>()).addAll(
              Aspects.MIND, 24).addAll(Aspects.SENSES, 24).addAll(
              Aspects.ELDRITCH, 8), new ItemStack(ThaumcraftItemInstances.THAUMOMETER()), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.MIRRORED_GLASS(), 1), new ItemStack(ConfigItems.itemZombieBrain), new ItemStack(Items.diamond)}));
      ConfigResearch.recipes.put("EssentiaReservoir", InfusionRecipe.addInfusionCraftingRecipe("ESSENTIARESERVOIR", new ItemStack(ConfigBlocks.blockEssentiaReservoir), 6, (new LinkedHashAspectList<>()).addAll(
              Aspects.WATER, 8).addAll(Aspects.VOID, 8).addAll(Aspects.MAGIC, 8).addAll(Aspects.EXCHANGE, 8), new ItemStack(ConfigBlocks.blockTube, 1, 4), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.VOID_INGOT(),1), new ItemStack(ConfigBlocks.blockJar, 1, 0), new ItemStack(ConfigBlocks.blockJar, 1, 0), new ItemStack(ThaumcraftItemInstances.VOID_INGOT(),1), new ItemStack(ConfigBlocks.blockJar, 1, 0), new ItemStack(ConfigBlocks.blockJar, 1, 0)}));
      ConfigResearch.recipes.put("SinStone", InfusionRecipe.addInfusionCraftingRecipe("SINSTONE", new ItemStack(ConfigItems.itemCompassStone), 5, (new LinkedHashAspectList<>()).addAll(
              Aspects.SENSES, 8).addAll(
              Aspects.DARKNESS, 8).addAll(Aspects.ELDRITCH, 8).addAll(Aspects.AURA, 8), new ItemStack(Items.flint), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.NITOR()), new ItemStack(ConfigItems.itemShard, 1, 4), new ItemStack(ThaumcraftItemInstances.KNOWLEDGE_FRAGMENT()), new ItemStack(ConfigItems.itemShard, 1, 5)}));
      ConfigResearch.recipes.put("PrimalCrusher", InfusionRecipe.addInfusionCraftingRecipe("PRIMALCRUSHER", new ItemStack(ConfigItems.itemPrimalCrusher), 6, (new LinkedHashAspectList<>()).addAll(
              Aspects.MINE, 24).addAll(Aspects.TOOL, 24).addAll(
              Aspects.ENTROPY, 16).addAll(Aspects.VOID, 16).addAll(Aspects.WEAPON, 16).addAll(Aspects.ELDRITCH, 16).addAll(
              Aspects.GREED, 16), new ItemStack(ThaumcraftItemInstances.PRIME_PEARL()), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), new ItemStack(ConfigItems.itemPickVoid, 1, 32767), new ItemStack(ConfigItems.itemShovelVoid, 1, 32767), new ItemStack(ThaumcraftItemInstances.PRIMAL_CHARM(), 1), new ItemStack(ConfigItems.itemPickElemental, 1, 32767), new ItemStack(ConfigItems.itemShovelElemental, 1, 32767)}));
      ConfigResearch.recipes.put("EldritchEye", InfusionRecipe.addInfusionCraftingRecipe("OCULUS", new ItemStack(ThaumcraftItemInstances.ELDRITCH_EYE()), 5, (new LinkedHashAspectList<>()).addAll(
              Aspects.ELDRITCH, 64).addAll(Aspects.VOID, 16).addAll(Aspects.DARKNESS, 16).addAll(Aspects.TRAVEL, 16), new ItemStack(Items.ender_eye), new ItemStack[]{new ItemStack(ThaumcraftItemInstances.VOID_SEED(), 1), new ItemStack(Items.gold_ingot)}));
   }


   static {
      basicWand = new ItemStack(ConfigItems.WandCastingItem);
   }
}
