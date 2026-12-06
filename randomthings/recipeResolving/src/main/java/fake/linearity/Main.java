package fake.linearity;

import fake.linearity.fakeaspects.Aspect;
import fake.linearity.fakeaspects.aspectlists.AspectList;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static final Map<String,ItemStack> stackMapping = new HashMap<>();
    static {
        stackMapping.put("itemShard.0",new ItemStack("ThaumcraftItemInstances.AIR_SHARD()"));
        stackMapping.put("itemShard.1",new ItemStack("ThaumcraftItemInstances.FIRE_SHARD()"));
        stackMapping.put("itemShard.2",new ItemStack("ThaumcraftItemInstances.WATER_SHARD()"));
        stackMapping.put("itemShard.3",new ItemStack("ThaumcraftItemInstances.EARTH_SHARD()"));
        stackMapping.put("itemShard.4",new ItemStack("ThaumcraftItemInstances.ORDER_SHARD()"));
        stackMapping.put("itemShard.5",new ItemStack("ThaumcraftItemInstances.ENTROPY_SHARD()"));
        stackMapping.put("itemShard.6",new ItemStack("ThaumcraftItemInstances.BALANCE_SHARD()"));
        stackMapping.put("itemGolemCore.100",new ItemStack("ThaumcraftItemInstances.EMPTY_GOLEM_CORE()"));
        stackMapping.put("blockCosmeticSolid.5",new ItemStack("ThaumcraftItemInstances.TALLOW_BLOCK()"));

    }
    public record ItemStack(String item,int count,int damage){
        public ItemStack(String item){
            this(item,1,0);
        }
        public ItemStack(String item,int count){
            this(item,count,0);
        }

        public static ItemStack of(String item){
            return of(item,1,0);
        }
        public static ItemStack of(String item,int count){
            return of(item,count,0);
        }
        public static ItemStack of(String item,int count,int damage){
            if (stackMapping.containsKey(item + "." + damage) && stackMapping.get(item + "." + damage) != null){return stackMapping.get(item + "." + damage);}
            if (!stackMapping.containsKey(item) && stackMapping.get(item) != null){
                return stackMapping.get(item);
            }
            return new ItemStack("Items."+item.toUpperCase(Locale.ROOT),count,damage);
        }
        public ItemStack setCount(int count){
            return new ItemStack(item,count,damage);
        }

        @Override
        public @NotNull String toString() {
            if (damage == 0){
                if (count == 1){
                    return "new ItemStack(" + item + ")";
                }
                return "new ItemStack(" + item + "," + count + ")";
            }
            return "new ItemStack(" + item + "," + count + "," + damage + ")";
        }
        public @NotNull String toItemMatcherString() {
            if (damage == 0){
                if (count == 1){
                    return "ItemMatcher.of(" + item + ")";
                }
                return "ItemMatcher.of(" + item + "," + count + ")";
            }
            return "ItemMatcher.of(" + item + "," + count + "," + damage + ")";
        }
    }
    public static class ConfigResearch{
        public static final Map<String,Object> recipes = new HashMap<>();
    }
    public interface CrucibleRecipe{
        record SimpleCrucibleRecipe(ItemStack in, ItemStack out,AspectList<Aspect> aspects) implements CrucibleRecipe{
        }
        record TagInCrucibleRecipe(String tagIn, ItemStack out,AspectList<Aspect> aspects) implements CrucibleRecipe{

        }
        Map<String,SimpleCrucibleRecipe> SIMPLE = new HashMap<>();
        Map<String,TagInCrucibleRecipe> TAG_IN = new HashMap<>();
        static CrucibleRecipe registerCrucibleRecipe(
                String researchNeeded, ItemStack out, String tagIn,AspectList<Aspect> aspects
        ){
            researchNeeded = researchNeeded.toUpperCase();
            var instance = new TagInCrucibleRecipe(tagIn,out,aspects);
            TAG_IN.put(researchNeeded,new TagInCrucibleRecipe(tagIn,out,aspects));
            System.out.println("new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID,\""+researchNeeded.toLowerCase(Locale.ROOT)+"\")," + /*instance.in.toItemMatcherString()*/tagIn + "," + instance.out + "," + aspects + ",ThaumcraftResearches." + researchNeeded + ");");
            return instance;
        }
        static CrucibleRecipe registerCrucibleRecipe(
                String researchNeeded, ItemStack out, ItemStack in,AspectList<Aspect> aspects
                ){
            researchNeeded = researchNeeded.toUpperCase();
            var instance = new SimpleCrucibleRecipe(in,out,aspects);
            SIMPLE.put(researchNeeded,new SimpleCrucibleRecipe(in,out,aspects));
//            System.out.println("new SimpleCrucibleRecipe(CrucibleRecipeResourceLocation.of(OpenTC4.MOD_ID,\""+researchNeeded.toLowerCase(Locale.ROOT)+"\")," + instance.in.toItemMatcherString() + "," + instance.out + "," + aspects + ",ThaumcraftResearches." + researchNeeded + ");");
            return instance;
        }
    }
    public static void main(String[] args) {

//        initializeAlchemyRecipes();
//        for (var entry : CrucibleRecipe.SIMPLE.entrySet()) {
//            System.out.println(entry.getKey() + "  " + entry.getValue());
//        }
        
    }
//    private static void initializeAlchemyRecipes() {
//        Aspect[] aspect = new Aspect[]{Aspects.AIR, Aspects.FIRE, Aspects.WATER, Aspects.EARTH, Aspects.ORDER, Aspects.ENTROPY};
//
//        for(int a = 0; a < 6; ++a) {
//            AspectList<Aspect> al = new LinkedHashAspectList<>();
//
//            for(int b = 0; b < 6; ++b) {
//                if (b != a) {
//                    al.addAll(aspect[b], 2);
//                }
//            }
//
//            ConfigResearch.recipes.put("BalancedShard_" + a, CrucibleRecipe.registerCrucibleRecipe("CRUCIBLE", ItemStack.of("itemShard", 1, 6), ItemStack.of("itemShard", 1, a), al));
//        }
//
//        ConfigResearch.recipes.put("Alumentum", CrucibleRecipe.registerCrucibleRecipe("ALUMENTUM", ItemStack.of("ALUMENTUM()"), ItemStack.of("coal", 1, 32767), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.ENERGY, 3).mergeWithHighest(Aspects.FIRE, 3).mergeWithHighest(Aspects.ENTROPY, 3)));
//        ConfigResearch.recipes.put("Nitor", CrucibleRecipe.registerCrucibleRecipe("NITOR", ItemStack.of("NITOR()"), "dustGlowstone", (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.ENERGY, 3).mergeWithHighest(Aspects.FIRE, 3).mergeWithHighest(Aspects.LIGHT, 3)));
//        ConfigResearch.recipes.put("Thaumium", CrucibleRecipe.registerCrucibleRecipe("THAUMIUM", ItemStack.of("THAUMIUM_INGOT()"), ItemStack.of("iron_ingot"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.MAGIC, 4)));
//        ConfigResearch.recipes.put("VoidMetal", CrucibleRecipe.registerCrucibleRecipe("VOIDMETAL", ItemStack.of("VOID_INGOT()",1), ItemStack.of("VOID_SEED", 1), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.METAL, 8)));
//        ConfigResearch.recipes.put("VoidSeed", CrucibleRecipe.registerCrucibleRecipe("VOIDMETAL", ItemStack.of("VOID_SEED()", 1), ItemStack.of("wheat_seeds"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.DARKNESS, 8).mergeWithHighest(Aspects.VOID, 8).mergeWithHighest(Aspects.ELDRITCH, 2)));
//        ConfigResearch.recipes.put("Tallow", CrucibleRecipe.registerCrucibleRecipe("TALLOW", ItemStack.of("MAGIC_TALLOW()"), ItemStack.of("rotten_flesh"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.MAGIC, 2)));
//        ConfigResearch.recipes.put("AltGunpowder", CrucibleRecipe.registerCrucibleRecipe("ALCHEMICALDUPLICATION", ItemStack.of("GUNPOWDER", 2, 0), ItemStack.of("gunpowder"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.FIRE, 4).mergeWithHighest(Aspects.ENTROPY, 4)));
//        ConfigResearch.recipes.put("AltSlime", CrucibleRecipe.registerCrucibleRecipe("ALCHEMICALDUPLICATION", ItemStack.of("SLIME_BALL", 2, 0), ItemStack.of("slime_ball"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.WATER, 2).mergeWithHighest(Aspects.LIFE, 2)));
//        ConfigResearch.recipes.put("AltClay", CrucibleRecipe.registerCrucibleRecipe("ALCHEMICALDUPLICATION", ItemStack.of("CLAY_BALL", 2, 0), ItemStack.of("clay_ball"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.WATER, 1).mergeWithHighest(Aspects.EARTH, 2)));
//        ConfigResearch.recipes.put("AltGlowstone", CrucibleRecipe.registerCrucibleRecipe("ALCHEMICALDUPLICATION", ItemStack.of("glowstone_dust", 2, 0), "dustGlowstone", (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.LIGHT, 3).mergeWithHighest(Aspects.SENSES, 1)));
//        ConfigResearch.recipes.put("AltInk", CrucibleRecipe.registerCrucibleRecipe("ALCHEMICALDUPLICATION", ItemStack.of("dye", 2, 0), ItemStack.of("dye", 1, 0), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.WATER, 2).mergeWithHighest(Aspects.SENSES, 2)));
//        ConfigResearch.recipes.put("AltWeb", CrucibleRecipe.registerCrucibleRecipe("ALCHEMICALMANUFACTURE", ItemStack.of("web"), ItemStack.of("string"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.TRAP, 2).mergeWithHighest(Aspects.CLOTH, 2)));
//        ConfigResearch.recipes.put("AltMossyCobble", CrucibleRecipe.registerCrucibleRecipe("ALCHEMICALMANUFACTURE", ItemStack.of("mossy_cobblestone"), ItemStack.of("cobblestone"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.PLANT, 2).mergeWithHighest(
//                Aspects.MAGIC, 1)));
//        ConfigResearch.recipes.put("AltIce", CrucibleRecipe.registerCrucibleRecipe("ALCHEMICALMANUFACTURE", ItemStack.of("ice"), ItemStack.of("snow"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.ORDER, 1).mergeWithHighest(Aspects.COLD, 1)));
//        ConfigResearch.recipes.put("AltCrackedBrick", CrucibleRecipe.registerCrucibleRecipe("ENTROPICPROCESSING", ItemStack.of("stonebrick", 1, 2), ItemStack.of("stonebrick"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.ENTROPY, 2)));
//        ConfigResearch.recipes.put("AltBonemeal", CrucibleRecipe.registerCrucibleRecipe("ENTROPICPROCESSING", ItemStack.of("dye", 4, 15), ItemStack.of("bone"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.ENTROPY, 1)));
//        ConfigResearch.recipes.put("PureIron", CrucibleRecipe.registerCrucibleRecipe("PUREIRON", ItemStack.of("itemNugget", 1, 16), "oreIron", (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.METAL, 1).mergeWithHighest(Aspects.ORDER, 1)));
//        ConfigResearch.recipes.put("PureGold", CrucibleRecipe.registerCrucibleRecipe("PUREGOLD", ItemStack.of("itemNugget", 1, 31), "oreGold", (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.METAL, 1).mergeWithHighest(Aspects.ORDER, 1)));
//        if (true) {
//            ConfigResearch.recipes.put("PureCopper", CrucibleRecipe.registerCrucibleRecipe("PURECOPPER", ItemStack.of("itemNugget", 1, 17), "oreCopper", (new LinkedHashAspectList<>()).mergeWithHighest(
//                    Aspects.METAL, 1).mergeWithHighest(Aspects.ORDER, 1)));
//        }
//
//        if (true) {
//            ConfigResearch.recipes.put("PureTin", CrucibleRecipe.registerCrucibleRecipe("PURETIN", ItemStack.of("itemNugget", 1, 18), "oreTin", (new LinkedHashAspectList<>()).mergeWithHighest(
//                    Aspects.METAL, 1).mergeWithHighest(Aspects.ORDER, 1)));
//        }
//
//        if (true) {
//            ConfigResearch.recipes.put("PureSilver", CrucibleRecipe.registerCrucibleRecipe("PURESILVER", ItemStack.of("itemNugget", 1, 19), "oreSilver", (new LinkedHashAspectList<>()).mergeWithHighest(
//                    Aspects.METAL, 1).mergeWithHighest(Aspects.ORDER, 1)));
//        }
//
//        if (true) {
//            ConfigResearch.recipes.put("PureLead", CrucibleRecipe.registerCrucibleRecipe("PURELEAD", ItemStack.of("itemNugget", 1, 20), "oreLead", (new LinkedHashAspectList<>()).mergeWithHighest(
//                    Aspects.METAL, 1).mergeWithHighest(Aspects.ORDER, 1)));
//        }
//
//        ConfigResearch.recipes.put("TransIron", CrucibleRecipe.registerCrucibleRecipe("TRANSIRON", ItemStack.of("itemNugget", 3, 0), "nuggetIron", (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.METAL, 2)));
//        ConfigResearch.recipes.put("TransGold", CrucibleRecipe.registerCrucibleRecipe("TRANSGOLD", ItemStack.of("gold_nugget", 3, 0), ItemStack.of("gold_nugget"), (new LinkedHashAspectList<>()).mergeWithHighest(
//                Aspects.METAL, 2).mergeWithHighest(Aspects.GREED, 1)));
//        if (true) {
//            ConfigResearch.recipes.put("TransCopper", CrucibleRecipe.registerCrucibleRecipe("TRANSCOPPER", ItemStack.of("itemNugget", 3, 1), "nuggetCopper", (new LinkedHashAspectList<>()).mergeWithHighest(
//                    Aspects.METAL, 2).mergeWithHighest(Aspects.EXCHANGE, 1)));
//        }
//
//        if (true) {
//            ConfigResearch.recipes.put("TransTin", CrucibleRecipe.registerCrucibleRecipe("TRANSTIN", ItemStack.of("itemNugget", 3, 2), "nuggetTin", (new LinkedHashAspectList<>()).mergeWithHighest(
//                    Aspects.METAL, 2).mergeWithHighest(Aspects.CRYSTAL, 1)));
//        }
//
//        if (true) {
//            ConfigResearch.recipes.put("TransSilver", CrucibleRecipe.registerCrucibleRecipe("TRANSSILVER", ItemStack.of("itemNugget", 3, 3), "nuggetSilver", (new LinkedHashAspectList<>()).mergeWithHighest(
//                    Aspects.METAL, 2).mergeWithHighest(Aspects.GREED, 1)));
//        }
//
//        if (true) {
//            ConfigResearch.recipes.put("TransLead", CrucibleRecipe.registerCrucibleRecipe("TRANSLEAD", ItemStack.of("itemNugget", 3, 4), "nuggetLead", (new LinkedHashAspectList<>()).mergeWithHighest(
//                    Aspects.METAL, 2).mergeWithHighest(Aspects.ORDER, 1)));
//        }
//
//        ConfigResearch.recipes.put("EtherealBloom", CrucibleRecipe.registerCrucibleRecipe("ETHEREALBLOOM", ItemStack.of("blockCustomPlant", 1, 4), ItemStack.of("blockCustomPlant", 1, 2), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MAGIC, 16).addAll(Aspects.PLANT, 16).addAll(Aspects.HEAL, 16).addAll(Aspects.TAINT, 8)));
//        ConfigResearch.recipes.put("LiquidDeath", CrucibleRecipe.registerCrucibleRecipe("LIQUIDDEATH", ItemStack.of("itemBucketDeath"), ItemStack.of("bucket"), (new LinkedHashAspectList<>()).addAll(
//                Aspects.DEATH, 32).addAll(Aspects.POISON, 32).addAll(Aspects.ENTROPY, 32)));
////        ItemStack bt = ItemStack.of("itemEssence", 1, 1);
////        ((IEssentiaContainerItem) bt.getItem()).setAspects(bt, (new LinkedHashAspectList<>()).addAll(Aspects.TAINT, 8));
////        ConfigResearch.recipes.put("BottleTaint", CrucibleRecipe.registerCrucibleRecipe("BOTTLETAINT", ItemStack.of("itemBottleTaint"),
////        bt, (new LinkedHashAspectList<>()).addAll(
////                Aspects.TAINT, 8).addAll(
////                Aspects.MAGIC, 8)));
//        ConfigResearch.recipes.put("GolemStraw", CrucibleRecipe.registerCrucibleRecipe("GOLEMSTRAW", ItemStack.of("itemGolemPlacer", 1, 0), ItemStack.of("hay_block"), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MAN, 4).addAll(
//                Aspects.MOTION, 4).addAll(Aspects.SOUL, 4)));
//        ConfigResearch.recipes.put("GolemWood", CrucibleRecipe.registerCrucibleRecipe("GOLEMWOOD", ItemStack.of("itemGolemPlacer", 1, 1), ItemStack.of("blockMagicalLog", 1, 0), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MAN, 4).addAll(
//                Aspects.MOTION, 4).addAll(Aspects.SOUL, 4)));
//        ConfigResearch.recipes.put("GolemTallow", CrucibleRecipe.registerCrucibleRecipe("GOLEMTALLOW", ItemStack.of("itemGolemPlacer", 1, 2), ItemStack.of("blockCosmeticSolid", 1, 5), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MAN, 8).addAll(
//                Aspects.MOTION, 8).addAll(Aspects.SOUL, 8)));
//        ConfigResearch.recipes.put("GolemClay", CrucibleRecipe.registerCrucibleRecipe("GOLEMCLAY", ItemStack.of("itemGolemPlacer", 1, 3), ItemStack.of("brick_block"), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MAN, 4).addAll(
//                Aspects.MOTION, 4).addAll(Aspects.SOUL, 4)));
//        ConfigResearch.recipes.put("GolemFlesh", CrucibleRecipe.registerCrucibleRecipe("GOLEMFLESH", ItemStack.of("itemGolemPlacer", 1, 4), ItemStack.of("blockTaint", 1, 2), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MAN, 8).addAll(
//                Aspects.MOTION, 8).addAll(Aspects.SOUL, 8)));
//        ConfigResearch.recipes.put("GolemStone", CrucibleRecipe.registerCrucibleRecipe("GOLEMSTONE", ItemStack.of("itemGolemPlacer", 1, 5), ItemStack.of("stonebrick"), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MAN, 4).addAll(
//                Aspects.MOTION, 4).addAll(Aspects.SOUL, 4)));
//        ConfigResearch.recipes.put("GolemIron", CrucibleRecipe.registerCrucibleRecipe("GOLEMIRON", ItemStack.of("itemGolemPlacer", 1, 6), ItemStack.of("iron_block"), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MAN, 4).addAll(
//                Aspects.MOTION, 4).addAll(Aspects.SOUL, 4)));
//        ConfigResearch.recipes.put("GolemThaumium", CrucibleRecipe.registerCrucibleRecipe("GOLEMTHAUMIUM", ItemStack.of("itemGolemPlacer", 1, 7), ItemStack.of("blockCosmeticSolid", 1, 4), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MAN, 8).addAll(
//                Aspects.MOTION, 8).addAll(Aspects.SOUL, 8)));
//        ConfigResearch.recipes.put("CoreGather", CrucibleRecipe.registerCrucibleRecipe("COREGATHER", ItemStack.of("itemGolemCore", 1, 2), ItemStack.of("itemGolemCore", 1, 100), (new LinkedHashAspectList<>()).addAll(
//                Aspects.GREED, 5).addAll(
//                Aspects.EARTH, 5)));
//        ConfigResearch.recipes.put("CoreFill", CrucibleRecipe.registerCrucibleRecipe("COREFILL", ItemStack.of("itemGolemCore", 1, 0), ItemStack.of("itemGolemCore", 1, 100), (new LinkedHashAspectList<>()).addAll(
//                Aspects.HUNGER, 5).addAll(
//                Aspects.VOID, 5)));
//        ConfigResearch.recipes.put("CoreEmpty", CrucibleRecipe.registerCrucibleRecipe("COREEMPTY", ItemStack.of("itemGolemCore", 1, 1), ItemStack.of("itemGolemCore", 1, 100), (new LinkedHashAspectList<>()).addAll(
//                Aspects.GREED, 5).addAll(
//                Aspects.VOID, 5)));
//        ConfigResearch.recipes.put("CoreHarvest", CrucibleRecipe.registerCrucibleRecipe("COREHARVEST", ItemStack.of("itemGolemCore", 1, 3), ItemStack.of("itemGolemCore", 1, 100), (new LinkedHashAspectList<>()).addAll(
//                Aspects.HARVEST, 5).addAll(Aspects.CROP, 5)));
//        ConfigResearch.recipes.put("CoreGuard", CrucibleRecipe.registerCrucibleRecipe("COREGUARD", ItemStack.of("itemGolemCore", 1, 4), ItemStack.of("itemGolemCore", 1, 100), (new LinkedHashAspectList<>()).addAll(
//                Aspects.WEAPON, 5).addAll(Aspects.TRAP, 5)));
//        ConfigResearch.recipes.put("CoreButcher", CrucibleRecipe.registerCrucibleRecipe("COREBUTCHER", ItemStack.of("itemGolemCore", 1, 9), ItemStack.of("itemGolemCore", 1, 4), (new LinkedHashAspectList<>()).addAll(
//                Aspects.FLESH, 5).addAll(Aspects.BEAST, 5)));
//        ConfigResearch.recipes.put("CoreLiquid", CrucibleRecipe.registerCrucibleRecipe("CORELIQUID", ItemStack.of("itemGolemCore", 1, 5), ItemStack.of("itemGolemCore", 1, 100), (new LinkedHashAspectList<>()).addAll(
//                Aspects.WATER, 5).addAll(Aspects.VOID, 5)));
//        ConfigResearch.recipes.put("BathSalts", CrucibleRecipe.registerCrucibleRecipe("BATHSALTS", ItemStack.of("itemBathSalts"), ItemStack.of("SALIS_MUNDUS()", 1), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MIND, 6).addAll(Aspects.AURA, 6).addAll(
//                Aspects.ORDER, 6).addAll(Aspects.HEAL, 6)));
//        ConfigResearch.recipes.put("SaneSoap", CrucibleRecipe.registerCrucibleRecipe("SANESOAP", ItemStack.of("itemSanitySoap"), ItemStack.of("blockCosmeticSolid", 1, 5), (new LinkedHashAspectList<>()).addAll(
//                Aspects.MIND, 16).addAll(
//                Aspects.ELDRITCH, 16).addAll(Aspects.ORDER, 16).addAll(Aspects.HEAL, 16)));
//    }
}