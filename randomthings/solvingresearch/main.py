import pathlib

import javalang
from javalang.tree import StatementExpression, MethodDeclaration

text = '''
public class ConfigResearch {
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
      (new ResearchItem("ADVALCHEMYFURNACE", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.AURA, 1).addAll(Aspects.MAGIC, 1).addAll(
              Aspects.ORDER, 1).addAll(Aspects.ENTROPY, 1), -2, 6, 1, new ItemStack(ConfigBlocks.blockMetalDevice, 1, 3))).setPages(new ResearchPage("tc.research_page.ADVALCHEMYFURNACE.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("AdvAlchemyConstruct")), new ResearchPage("tc.research_page.ADVALCHEMYFURNACE.2"), new ResearchPage((List)recipes.get("AdvAlchemyFurnace"))).setSecondary().setParents("PRIMPEARL", "DISTILESSENTIA", "VISPOWER").registerResearchItem();
      (new ResearchItem("PRIMALCRUSHER", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.MINE, 6).addAll(Aspects.TOOL, 6).addAll(
              Aspects.ENTROPY, 6).addAll(Aspects.VOID, 6).addAll(Aspects.WEAPON, 6).addAll(Aspects.ELDRITCH, 6).addAll(
              Aspects.GREED, 6), 2, 5, 2, new ItemStack(ConfigItems.itemPrimalCrusher))).setPages(new ResearchPage("tc.research_page.PRIMALCRUSHER.1"), new ResearchPage((InfusionRecipe)recipes.get("PrimalCrusher")), new ResearchPage("tc.research_page.PRIMALCRUSHER.2")).setConcealed().setParents("PRIMPEARL").setParentsHidden("VOIDMETAL", "ELEMENTALPICK", "ELEMENTALSHOVEL").registerResearchItem();
      (new ResearchItem("SANITYCHECK", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.MIND, 5).addAll(Aspects.ELDRITCH, 3).addAll(
              Aspects.SENSES, 5), 2, 2, 1, new ItemStack(ConfigItems.itemSanityChecker))).setPages(new ResearchPage("tc.research_page.SANITYCHECK.1"), new ResearchPage((InfusionRecipe)recipes.get("SanityCheck"))).setParents("ELDRITCHMINOR").registerResearchItem();
      (new ResearchItem("VOIDMETAL", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.METAL, 3).addAll(Aspects.ELDRITCH, 3).addAll(
              Aspects.DARKNESS, 3).addAll(Aspects.VOID, 5), 2, -2, 2, new ItemStack(ThaumcraftItemInstances.VOID_INGOT(),1))).setPages(new ResearchPage("tc.research_page.VOIDMETAL.1"), new ResearchPage((CrucibleRecipe)recipes.get("VoidMetal")), new ResearchPage("tc.research_page.VOIDMETAL.2"), new ResearchPage((IRecipe)recipes.get("VoidAxe")), new ResearchPage((IRecipe)recipes.get("VoidSword")), new ResearchPage((IRecipe)recipes.get("VoidPick")), new ResearchPage((IRecipe)recipes.get("VoidShovel")), new ResearchPage((IRecipe)recipes.get("VoidHoe")), new ResearchPage((IRecipe)recipes.get("VoidHelm")), new ResearchPage((IRecipe)recipes.get("VoidChest")), new ResearchPage((IRecipe)recipes.get("VoidLegs")), new ResearchPage((IRecipe)recipes.get("VoidBoots"))).setParents("THAUMIUM", "ELDRITCHMINOR").registerResearchItem();
      (new ResearchItem("ESSENTIARESERVOIR", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.WATER, 5).addAll(Aspects.VOID, 3).addAll(
              Aspects.EXCHANGE, 3).addAll(Aspects.MAGIC, 5).addAll(Aspects.VOID, 5), 4, -3, 2, new ItemStack(ConfigBlocks.blockEssentiaReservoir))).setPages(new ResearchPage("tc.research_page.ESSENTIARESERVOIR.1"), new ResearchPage((InfusionRecipe)recipes.get("EssentiaReservoir")), new ResearchPage("tc.research_page.ESSENTIARESERVOIR.2")).setParents("VOIDMETAL", "CENTRIFUGE", "INFUSION").registerResearchItem();
      (new ResearchItem("CAP_void", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.VOID, 5).addAll(Aspects.ELDRITCH, 5).addAll(
              Aspects.TOOL, 3).addAll(Aspects.MAGIC, 3).addAll(Aspects.AURA, 3), 5, -1, 3, new ItemStack(ConfigItems.itemWandCap, 1, 7))).setPages(new ResearchPage("tc.research_page.CAP_void.1"), new ResearchPage((AbstractArcaneRecipe)recipes.get("WandCapVoidInert")), new ResearchPage((InfusionRecipe)recipes.get("WandCapVoid"))).setConcealed().setParents("CAP_thaumium", "VOIDMETAL").registerResearchItem();
      ThaumcraftApi.addWarpToResearch("CAP_void", 1);
      (new ResearchItem("ARMORVOIDFORTRESS", "ELDRITCH", (new LinkedHashAspectList<>()).addAll(Aspects.ARMOR, 5).addAll(Aspects.ELDRITCH, 3).addAll(
              Aspects.CLOTH, 3).addAll(
              Aspects.DARKNESS, 3).addAll(Aspects.VOID, 5), 0, -3, 3, new ItemStack(ConfigItems.itemHelmetVoidRobe))).setPages(new ResearchPage("tc.research_page.ARMORVOIDFORTRESS.1"), new ResearchPage((InfusionRecipe)recipes.get("VoidRobeHelm")), new ResearchPage((InfusionRecipe)recipes.get("VoidRobeChest")), new ResearchPage((InfusionRecipe)recipes.get("VoidRobeLegs"))).setParents("VOIDMETAL", "ENCHFABRIC", "ELDRITCHMAJOR").setConcealed().setSecondary().registerResearchItem();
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
      (new ResearchItem("ROD_primal_staff", "ELDRITCH",
              (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 9)
                      .addAll(Aspects.EARTH, 9)
                      .addAll(Aspects.FIRE, 9)
                      .addAll(Aspects.WATER, 9)
                      .addAll(Aspects.ORDER, 9)
                      .addAll(Aspects.ENTROPY, 9)
                      .addAll(Aspects.TOOL, 9)
                      .addAll(Aspects.MAGIC, 12),
              6, 2, 3,
              new ItemStack(ConfigItems.itemWandRod, 1, 100)))
              .setPages(new ResearchPage("tc.research_page.ROD_primal_staff.1"),
                      new ResearchPage((InfusionRecipe)recipes.get("WandRodPrimalStaff")))
              .setHidden()
              .setEntityTriggers("Thaumcraft.PrimalOrb")
              .setItemTriggers(new ItemStack(ConfigItems.itemFocusPrimal))
              .setParents("FOCUSPRIMAL")
              .setParentsHidden("ROD_silverwood_staff",
                      "ROD_bone_staff",
                      "ROD_greatwood_staff",
                      "ROD_blaze_staff",
                      "ROD_reed_staff",
                      "ROD_obsidian_staff",
                      "ROD_quartz_staff",
                      "ROD_ice_staff")
              .registerResearchItem();
      ThaumcraftApi.addWarpToResearch("ROD_primal_staff", 3);
      ThaumcraftApi.addWarpToItem(new ItemStack(ConfigItems.itemWandRod, 1, 100), 1);
   }
}
'''
categoryName = 'eldritch'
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