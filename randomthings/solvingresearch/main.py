import pathlib

import javalang
from javalang.tree import StatementExpression, MethodDeclaration

text = '''
public class ConfigResearch {
private static void initGolemancyResearch() {
      (new ResearchItem("HUNGRYCHEST", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.HUNGER, 3).addAll(Aspects.VOID, 3), -1, 0, 1, new ItemStack(ConfigBlocks.blockChestHungry))).setPages(new ResearchPage("tc.research_page.HUNGRYCHEST.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("HungryChest"))).setSecondary().registerResearchItem();
      (new ResearchItem("GOLEMFETTER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.TRAP, 3).addAll(Aspects.MECHANISM, 3), 4, 8, 1, new ItemStack(ConfigBlocks.blockCosmeticSolid, 1, 9))).setPages(new ResearchPage("tc.research_page.GOLEMFETTER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("GolemFetter"))).setParents("GOLEMSTONE").setSecondary().registerResearchItem();
      (new ResearchItem("TRAVELTRUNK", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 3).addAll(Aspects.TRAVEL, 3).addAll(
              Aspects.TREE, 3).addAll(
              Aspects.VOID, 3), 0, 4, 2, new ItemStack(ConfigItems.itemTrunkSpawner))).setPages(new ResearchPage("tc.research_page.TRAVELTRUNK.1"), new ResearchPage((InfusionRecipe)recipes.get("TravelTrunk")), new ResearchPage("tc.research_page.TRAVELTRUNK.2"), new ResearchPage("UPGRADEAIR", "tc.research_page.TRAVELTRUNK.UAI"), new ResearchPage("UPGRADEEARTH", "tc.research_page.TRAVELTRUNK.UEA"), new ResearchPage("UPGRADEFIRE", "tc.research_page.TRAVELTRUNK.UFI"), new ResearchPage("UPGRADEWATER", "tc.research_page.TRAVELTRUNK.UWA"), new ResearchPage("UPGRADEORDER", "tc.research_page.TRAVELTRUNK.UOR"), new ResearchPage("UPGRADEENTROPY", "tc.research_page.TRAVELTRUNK.UEN")).setConcealed().setParents("INFUSION", "GOLEMWOOD").registerResearchItem();
      (new ResearchItem("GOLEMSTRAW", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 3).addAll(Aspects.MOTION, 3).addAll(
              Aspects.CROP, 3).addAll(
              Aspects.EXCHANGE, 3), 0, 2, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 0))).setPages(new ResearchPage("tc.research_page.GOLEMSTRAW.1"), new ResearchPage("tc.research_page.GOLEMSTRAW.2"), new ResearchPage((CrucibleRecipe)recipes.get("GolemStraw")), new ResearchPage("tc.research_page.GOLEMSTRAW.3")).setParents("HUNGRYCHEST").registerResearchItem()/*.setSiblings("COREGATHER", "GOLEMBELL")*/;
      (new ResearchItem("GOLEMWOOD", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 4).addAll(Aspects.MOTION, 4).addAll(
              Aspects.TREE, 3).addAll(
              Aspects.EXCHANGE, 3), 2, 4, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 1))).setPages(new ResearchPage("tc.research_page.GOLEMWOOD.1"), new ResearchPage((CrucibleRecipe)recipes.get("GolemWood"))).setSecondary().setParents("GOLEMSTRAW").registerResearchItem();
      (new ResearchItem("GOLEMTALLOW", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 3).addAll(Aspects.MOTION, 3).addAll(
              Aspects.FLESH, 3).addAll(Aspects.MAGIC, 3).addAll(
              Aspects.EXCHANGE, 3), 4, 6, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 2))).setPages(new ResearchPage("tc.research_page.GOLEMTALLOW.1"), new ResearchPage((IRecipe)recipes.get("BlockTallow")), new ResearchPage((CrucibleRecipe)recipes.get("GolemTallow"))).setConcealed().setParents("GOLEMCLAY", "TALLOW").registerResearchItem();
      (new ResearchItem("GOLEMCLAY", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 6).addAll(Aspects.MOTION, 6).addAll(
              Aspects.EARTH, 3).addAll(Aspects.EXCHANGE, 3), 2, 6, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 3))).setPages(new ResearchPage("tc.research_page.GOLEMCLAY.1"), new ResearchPage((CrucibleRecipe)recipes.get("GolemClay"))).setSecondary().setConcealed().setParents("GOLEMWOOD").registerResearchItem();
      (new ResearchItem("GOLEMFLESH", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 7).addAll(Aspects.MOTION, 7).addAll(
              Aspects.FLESH, 6).addAll(
              Aspects.EXCHANGE, 3), 4, 4, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 4))).setPages(new ResearchPage("tc.research_page.GOLEMFLESH.1"), new ResearchPage((IRecipe)recipes.get("BlockFlesh")), new ResearchPage((CrucibleRecipe)recipes.get("GolemFlesh"))).setConcealed().setParents("GOLEMWOOD").registerResearchItem();
      ThaumcraftApi.addWarpToResearch("GOLEMFLESH", 3);
      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigItems.itemGolemPlacer, 1, 4), 1);
      (new ResearchItem("GOLEMSTONE", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 6).addAll(Aspects.MOTION, 6).addAll(
              Aspects.EARTH, 3).addAll(Aspects.EXCHANGE, 3), 2, 8, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 5))).setPages(new ResearchPage("tc.research_page.GOLEMSTONE.1"), new ResearchPage((CrucibleRecipe)recipes.get("GolemStone"))).setSecondary().setConcealed().setParents("GOLEMCLAY").registerResearchItem();
      (new ResearchItem("GOLEMIRON", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 9).addAll(Aspects.MOTION, 9).addAll(
              Aspects.METAL, 3).addAll(Aspects.EXCHANGE, 3), 0, 10, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 6))).setPages(new ResearchPage("tc.research_page.GOLEMIRON.1"), new ResearchPage((CrucibleRecipe)recipes.get("GolemIron"))).setSecondary().setConcealed().setParents("GOLEMSTONE").registerResearchItem();
      (new ResearchItem("GOLEMTHAUMIUM", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SOUL, 10).addAll(Aspects.MOTION, 10).addAll(
              Aspects.METAL, 3).addAll(Aspects.MAGIC, 3).addAll(Aspects.EXCHANGE, 3), 2, 10, 2, new ItemStack(ConfigItems.itemGolemPlacer, 1, 7))).setPages(new ResearchPage("tc.research_page.GOLEMTHAUMIUM.1"), new ResearchPage((IRecipe)recipes.get("BlockThaumium")), new ResearchPage((CrucibleRecipe)recipes.get("GolemThaumium"))).setConcealed().setParents("GOLEMIRON", "THAUMIUM").registerResearchItem();
      (new ResearchItem("GOLEMBELL", "GOLEMANCY", new LinkedHashAspectList<>(), 3, 0, 0, new ItemStack(ConfigItems.itemGolemBell))).setPages(new ResearchPage("tc.research_page.GOLEMBELL.1"), new ResearchPage("tc.research_page.GOLEMBELL.2"), new ResearchPage((AbstractArcaneRecipe)recipes.get("GolemBell"))).setParents("GOLEMSTRAW").setStub().registerResearchItem();
      (new ResearchItem("COREGATHER", "GOLEMANCY", new LinkedHashAspectList<>(), -3, 3, 1, new ItemStack(ConfigItems.itemGolemCore, 1, 2))).setPages(new ResearchPage("tc.research_page.COREGATHER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("CoreBlank")), new ResearchPage("tc.research_page.COREGATHER.2"), new ResearchPage((CrucibleRecipe)recipes.get("CoreGather"))).setConcealed().setParents("GOLEMSTRAW").setStub().registerResearchItem();
      (new ResearchItem("COREFILL", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.HUNGER, 3).addAll(Aspects.EXCHANGE, 3).addAll(
              Aspects.VOID, 3), -5, 3, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 0))).setPages(new ResearchPage("tc.research_page.COREFILL.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreFill"))).setConcealed().setSecondary().setParents("COREGATHER").registerResearchItem();
      (new ResearchItem("COREEMPTY", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.VOID, 3).addAll(Aspects.EXCHANGE, 3).addAll(
              Aspects.GREED, 3), -5, 1, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 1))).setPages(new ResearchPage("tc.research_page.COREEMPTY.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreEmpty"))).setConcealed().setSecondary().setParents("COREGATHER").registerResearchItem();
      (new ResearchItem("CORESORTING", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.VOID, 3).addAll(Aspects.EXCHANGE, 3).addAll(
              Aspects.GREED, 3).addAll(Aspects.HUNGER, 3), -7, 2, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 10))).setPages(new ResearchPage("tc.research_page.CORESORTING.1"), new ResearchPage((InfusionRecipe)recipes.get("CoreSorting"))).setConcealed().setSecondary().setParents("COREEMPTY", "COREFILL", "INFUSION").registerResearchItem();
      (new ResearchItem("COREUSE", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.TOOL, 3).addAll(Aspects.EXCHANGE, 3).addAll(
              Aspects.MECHANISM, 3).addAll(Aspects.MAN, 3), -7, 0, 3, new ItemStack(ConfigItems.itemGolemCore, 1, 8))).setPages(new ResearchPage("tc.research_page.COREUSE.1"), new ResearchPage("tc.research_page.COREUSE.2"), new ResearchPage((InfusionRecipe)recipes.get("CoreUse")), new ResearchPage("UPGRADEAIR", "tc.research_page.COREUSE.3")).setConcealed().setParents("COREEMPTY", "INFUSION").registerResearchItem();
      (new ResearchItem("COREHARVEST", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.HARVEST, 6).addAll(Aspects.CROP, 3).addAll(
              Aspects.TRAVEL, 3), -2, 5, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 3))).setPages(new ResearchPage("tc.research_page.COREHARVEST.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreHarvest")), new ResearchPage("UPGRADEORDER", "tc.research_page.COREHARVEST.2")).setConcealed().setParents("COREGATHER").registerResearchItem();
      (new ResearchItem("COREFISHING", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.HARVEST, 3).addAll(
              Aspects.BEAST, 3).addAll(Aspects.HUNGER, 3), -2, 7, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 11))).setPages(new ResearchPage("tc.research_page.COREFISHING.1"), new ResearchPage((InfusionRecipe)recipes.get("CoreFishing")), new ResearchPage("UPGRADEAIR", "tc.research_page.COREFISHING.2"), new ResearchPage("UPGRADEFIRE", "tc.research_page.COREFISHING.3"), new ResearchPage("UPGRADEORDER", "tc.research_page.COREFISHING.4"), new ResearchPage("UPGRADEENTROPY", "tc.research_page.COREFISHING.5")).setConcealed().setSecondary().setParents("COREHARVEST", "INFUSION").registerResearchItem();
      (new ResearchItem("CORELUMBER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.TREE, 6).addAll(Aspects.HARVEST, 3).addAll(
              Aspects.TOOL, 3).addAll(
              Aspects.ENERGY, 3), -1, 7, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 7))).setPages(new ResearchPage("tc.research_page.CORELUMBER.1"), new ResearchPage((InfusionRecipe)recipes.get("CoreLumber"))).setConcealed().setSecondary().setParents("COREHARVEST", "ELEMENTALAXE").registerResearchItem();
      (new ResearchItem("COREGUARD", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WEAPON, 3).addAll(Aspects.TRAP, 3).addAll(
              Aspects.SENSES, 3), -4, 5, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 4))).setPages(new ResearchPage("tc.research_page.COREGUARD.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreGuard")), new ResearchPage("UPGRADEORDER", "tc.research_page.COREGUARD.2")).setConcealed().setParents("COREGATHER").registerResearchItem();
      (new ResearchItem("COREBUTCHER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WEAPON, 3).addAll(Aspects.BEAST, 3).addAll(
              Aspects.SENSES, 3).addAll(Aspects.HARVEST, 3), -3, 7, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 9))).setPages(new ResearchPage("tc.research_page.COREBUTCHER.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreButcher"))).setConcealed().setSecondary().setParents("COREGUARD", "COREHARVEST").registerResearchItem();
      ThaumcraftApi.addWarpToResearch("COREBUTCHER", 1);
      (new ResearchItem("CORELIQUID", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.EXCHANGE, 3).addAll(
              Aspects.TRAVEL, 3), -7, 4, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 5))).setPages(new ResearchPage("tc.research_page.CORELIQUID.1"), new ResearchPage((CrucibleRecipe)recipes.get("CoreLiquid")), new ResearchPage("UPGRADEENTROPY", "tc.research_page.CORELIQUID.2")).setConcealed().setParents("COREFILL").registerResearchItem();
      (new ResearchItem("COREALCHEMY", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 3).addAll(Aspects.TRAVEL, 3).addAll(
              Aspects.MAGIC, 3).addAll(
              Aspects.ENERGY, 3), -9, 3, 2, new ItemStack(ConfigItems.itemGolemCore, 1, 6))).setPages(new ResearchPage("tc.research_page.COREALCHEMY.1"), new ResearchPage((InfusionRecipe)recipes.get("CoreAlchemy")), new ResearchPage("tc.research_page.COREALCHEMY.2")).setConcealed().setSecondary().setParents("CORELIQUID", "INFUSION").registerResearchItem();
      (new ResearchItem("UPGRADEAIR", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 6).addAll(Aspects.MOTION, 3), 7, -3, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 0))).setPages(new ResearchPage("tc.research_page.UPGRADEAIR.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeAir"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
      (new ResearchItem("UPGRADEEARTH", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.EARTH, 6).addAll(Aspects.LIFE, 3), 6, -2, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 1))).setPages(new ResearchPage("tc.research_page.UPGRADEEARTH.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeEarth"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
      (new ResearchItem("UPGRADEFIRE", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.FIRE, 6).addAll(Aspects.ENERGY, 3), 5, -1, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 2))).setPages(new ResearchPage("tc.research_page.UPGRADEFIRE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeFire"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
      (new ResearchItem("UPGRADEWATER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 6).addAll(Aspects.SENSES, 3), 5, 1, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 3))).setPages(new ResearchPage("tc.research_page.UPGRADEWATER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeWater"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
      (new ResearchItem("UPGRADEORDER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.ORDER, 6).addAll(Aspects.MIND, 3), 6, 2, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 4))).setPages(new ResearchPage("tc.research_page.UPGRADEORDER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeOrder"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
      (new ResearchItem("UPGRADEENTROPY", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.ENTROPY, 6).addAll(Aspects.MIND, 3), 7, 3, 1, new ItemStack(ConfigItems.itemGolemUpgrade, 1, 5))).setPages(new ResearchPage("tc.research_page.UPGRADEENTROPY.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("UpgradeEntropy"))).setConcealed().setSecondary().setParents("GOLEMBELL").registerResearchItem();
      ItemStack ag = new ItemStack(ConfigItems.itemGolemPlacer, 1, 32767);
      ag.setTagInfo("advanced", new NBTTagByte((byte)1));
      (new ResearchItem("ADVANCEDGOLEM", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.LIFE, 3).addAll(Aspects.ENERGY, 3).addAll(
              Aspects.MIND, 6).addAll(Aspects.SENSES, 3), 8, 0, 2, ag)).setPages(new ResearchPage("tc.research_page.ADVANCEDGOLEM.1"), new ResearchPage((InfusionRecipe)recipes.get("AdvancedGolem"))).setConcealed().setParents("INFUSION", "UPGRADEAIR", "UPGRADEEARTH", "UPGRADEFIRE", "UPGRADEWATER", "UPGRADEORDER", "UPGRADEENTROPY").registerResearchItem();
      ThaumcraftApi.addWarpToResearch("ADVANCEDGOLEM", 5);
      (new ResearchItem("TINYHAT", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.CLOTH, 2).addAll(Aspects.LIFE, 1).addAll(
              Aspects.GREED, 1), 5, 10, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 0))).setPages(new ResearchPage("tc.research_page.TINYHAT.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyHat"))).setHidden().setSecondary().setItemTriggers(new ItemStack(Blocks.wool, 1, 32767)).setAspectTriggers(
              Aspects.CLOTH).registerResearchItem();
      (new ResearchItem("TINYGLASSES", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.CLOTH, 2).addAll(Aspects.SENSES, 1).addAll(
              Aspects.GREED, 1), 6, 10, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 1))).setPages(new ResearchPage("tc.research_page.TINYGLASSES.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyGlasses"))).setHidden().setSecondary().setItemTriggers(new ItemStack(Blocks.wool, 1, 32767)).setAspectTriggers(
              Aspects.CLOTH).registerResearchItem();
      (new ResearchItem("TINYBOWTIE", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.CLOTH, 2).addAll(Aspects.TRAVEL, 1).addAll(
              Aspects.GREED, 1), 7, 10, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 2))).setPages(new ResearchPage("tc.research_page.TINYBOWTIE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyBowtie"))).setHidden().setSecondary().setItemTriggers(new ItemStack(Blocks.wool, 1, 32767)).setAspectTriggers(
              Aspects.CLOTH).registerResearchItem();
      (new ResearchItem("TINYFEZ", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.CLOTH, 2).addAll(Aspects.ENERGY, 1).addAll(
              Aspects.GREED, 1), 8, 10, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 3))).setPages(new ResearchPage("tc.research_page.TINYFEZ.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyFez"))).setHidden().setSecondary().setItemTriggers(new ItemStack(Blocks.wool, 1, 32767)).setAspectTriggers(
              Aspects.CLOTH).registerResearchItem();
      (new ResearchItem("TINYDART", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.FLIGHT, 1).addAll(Aspects.WEAPON, 2).addAll(
              Aspects.GREED, 1), 5, 11, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 4))).setPages(new ResearchPage("tc.research_page.TINYDART.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyDart"))).setHidden().setSecondary().setAspectTriggers(
              Aspects.WEAPON).registerResearchItem();
      (new ResearchItem("TINYVISOR", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.SENSES, 1).addAll(Aspects.ARMOR, 2).addAll(
              Aspects.GREED, 1), 6, 11, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 5))).setPages(new ResearchPage("tc.research_page.TINYVISOR.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyVisor"))).setHidden().setSecondary().setAspectTriggers(
              Aspects.ARMOR).registerResearchItem();
      (new ResearchItem("TINYARMOR", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 1).addAll(Aspects.ARMOR, 2).addAll(
              Aspects.GREED, 1), 7, 11, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 6))).setPages(new ResearchPage("tc.research_page.TINYARMOR.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyArmor"))).setHidden().setSecondary().setAspectTriggers(
              Aspects.ARMOR).registerResearchItem();
      (new ResearchItem("TINYHAMMER", "GOLEMANCY", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 1).addAll(Aspects.WEAPON, 2).addAll(
              Aspects.GREED, 1), 8, 11, 1, new ItemStack(ConfigItems.itemGolemDecoration, 1, 7))).setPages(new ResearchPage("tc.research_page.TINYHAMMER.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("TinyHammer"))).setHidden().setSecondary().setAspectTriggers(
              Aspects.WEAPON).registerResearchItem();
   }
}
'''
categoryName = 'golemancy'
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
    if isinstance(arg, javalang.tree.ClassCreator):
        # if isinstance(arg, javalang.tree.ReferenceType):
        if (str(arg.type.name) == 'ItemStack'):
            return f'{arg.arguments[0].qualifier}.{arg.arguments[0].member}'
        # print(arg.arguments)
        # print(arg.type.name)
        # print(arg)

        # if len(arg.arguments) >= 1:
        # return f"{arg.qualifier}.{arg.member}" if arg.qualifier else arg.member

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
        print(f'{research_id} has no aspect')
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
        print(itemToScan)

    parentStatement =','.join([f'{id}.id' for id in prereq])
    outFilePath = outPath/ f'{research_id}Research.java'

    if (len(entityToScan) != 0) or (len(itemToScan) != 0) or (len(aspectToScan) != 0):
        print(entityToScan,itemToScan,aspectToScan)


    if 'setSecondary' in considering.keys():
        if (len(entityToScan) != 0) or (len(itemToScan) != 0) or (len(aspectToScan) != 0):
            text = f'''package thaumcraft.api.research.impl.{categoryName};

import com.linearity.opentc4.OpenTC4;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.research.implexample.AspectUnlockableResearchWithParentsWithWarpAndTriggers;
import thaumcraft.common.lib.resourcelocations.ResearchItemResourceLocation;

import java.util.List;
import java.util.Set;

import static thaumcraft.api.research.ThaumcraftResearches.*;

public final class {research_id}Research extends AspectUnlockableResearchWithParentsWithWarpAndTriggers {{
    public static final ResearchItemResourceLocation ID = ResearchItemResourceLocation.of(OpenTC4.MOD_ID,"{research_id}");
    public {research_id}Research() {{
        super(ID,GIVEN_ASPECTS, List.of({parentStatement}),0,
                () -> Set.of({','.join(entityToScan)}),
                () -> Set.of({','.join(aspectToScan)}),
                () -> Set.of({','.join(itemToScan)}));
    }}

    {givenAspectsStatement}
}}
'''
        else:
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
        if (len(entityToScan) != 0) or (len(itemToScan) != 0) or (len(aspectToScan) != 0):
            # print(entityToScan,itemToScan,aspectToScan)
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
                () -> Set.of({','.join(entityToScan)}),
                () -> Set.of({','.join(aspectToScan)}),
                () -> Set.of({','.join(itemToScan)})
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