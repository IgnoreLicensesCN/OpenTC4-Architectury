package fake.linearity;

import fake.linearity.fakeaspects.Aspect;
import fake.linearity.fakeaspects.AspectResourceLocation;
import fake.linearity.fakeaspects.Aspects;
import fake.linearity.fakeaspects.aspectlists.AspectList;
import fake.linearity.fakeaspects.aspectlists.baseimpl.LinkedHashAspectList;
import org.jetbrains.annotations.NotNull;

import java.util.*;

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
            return "ItemMatcher.of(" + item + "," /*+ count + ","*/ + damage + ")";
        }
    }
    public static class ConfigResearch{
        public static final Map<String,SimpleShapedArcaneRecipe> recipes = new HashMap<>();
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
    public interface AbstractArcaneRecipe {
        static SimpleShapedArcaneRecipe addArcaneCraftingRecipe(
                String researchNeeded,
                ItemStack stack,
                AspectList<Aspect> aspects,
                Object... args
        ){
            List<String> pattern = new ArrayList<>();
            int l = -1;
            for (int i=0;i<3;i++){
                if(args[0] instanceof String s){
                    pattern.add(s);
                    args = Arrays.copyOfRange(args, 1, args.length);
                    if (l == -1){
                        l = s.length();
                    } else if (s.length() != l){
                        throw new IllegalArgumentException(Arrays.toString(args));
                    }
                } else {
                    break;
                }
            }
            if (args.length %2 != 0){
                throw new IllegalArgumentException(Arrays.toString(args));
            }
            Map<Character,String> slotMapping = new HashMap<>();
            slotMapping.put(' ',"EMPTY_MATCHER");
            for (int i=0;i<args.length;i+=2){
                var s = (Character) args[i];
                var v = args[i+1];
                slotMapping.put(s,v instanceof ItemStack st? st.toItemMatcherString():"ItemMatcher.of("+v+")");
            }
            String[][] matcherPatterns = new String[pattern.size()][];
            for (int i=0;i<pattern.size();i++){
                var line = pattern.get(i);
                matcherPatterns[i]=new String[line.length()];
                var charArr = line.toCharArray();
                for (int j=0;j<charArr.length;j++){
                    matcherPatterns[i][j] =(slotMapping.get(charArr[j]));
                }
            }
//            System.out.println(Arrays.deepToString(matcherPatterns).replace("[", "{").replace("]", "}"));


//            System.out.println(slotMapping);
            return new SimpleShapedArcaneRecipe(
                    researchNeeded,stack,aspects,matcherPatterns
            );
        }
    }public record SimpleShapedArcaneRecipe(
//            AbstractArcaneRecipeResourceLocation id,
            String research,
            ItemStack result,
            AspectList<Aspect> centiVisCost,
            String[][] input,
            int width,
            int height
    ) implements AbstractArcaneRecipe{
        public SimpleShapedArcaneRecipe(
        String research,
        ItemStack result,
        AspectList<Aspect> centiVisCost,
        String[][] input
        ){
            this(research,result,centiVisCost,input,input[0].length,input.length);
        }
    }
    public static class WandRod {


        private String tag;

        /**
         * Cost to craft this wand. Combined with the rod cost.
         */
        private int craftCost;

        /**
         * The amount of vis that can be stored - this number is actually multiplied
         * by 100 for use by the wands internals
         */
        int capacity;

        /**
         * The texture that will be used for the ingame wand rod
         */
        protected AspectResourceLocation texture;

        /**
         * A class that will be called whenever the wand onUpdate tick is run
         */
//        IWandRodOnUpdate onUpdate;

        /**
         * Does the rod glow in the dark?
         */
        boolean glow;

        public static LinkedHashMap<String,WandRod> rods = new LinkedHashMap<>();

        public WandRod (String tag, int capacity, int craftCost, AspectResourceLocation texture) {
            this.setTag(tag);
            this.capacity = capacity;
            this.texture = texture;
            this.setCraftCost(craftCost);
            rods.put(tag, this);
        }

//        public WandRod (String tag, int capacity, ItemStack item, int craftCost, IWandRodOnUpdate onUpdate, AspectResourceLocation texture) {
//            this.setTag(tag);
//            this.capacity = capacity;
//            this.texture = texture;
//            this.item=item;
//            this.setCraftCost(craftCost);
//            rods.put(tag, this);
//            this.onUpdate = onUpdate;
//        }

        public WandRod (String tag, int capacity, int craftCost) {
            this.setTag(tag);
            this.capacity = capacity;
            this.texture = new AspectResourceLocation("thaumcraft","textures/models/wand_rod_"+getTag()+".png");

            this.setCraftCost(craftCost);
            rods.put(tag, this);
        }

//        public WandRod (String tag, int capacity, ItemStack item, int craftCost, IWandRodOnUpdate onUpdate) {
//            this.setTag(tag);
//            this.capacity = capacity;
//            this.texture = new AspectResourceLocation("thaumcraft","textures/models/wand_rod_"+getTag()+".png");
//            this.item=item;
//            this.setCraftCost(craftCost);
//            rods.put(tag, this);
//            this.onUpdate = onUpdate;
//        }

        public String getTag() {
            return tag;
        }

        public void setTag(String tag) {
            this.tag = tag;
        }

        public int getCapacity() {
            return capacity;
        }

        public void setCapacity(int capacity) {
            this.capacity = capacity;
        }

        public AspectResourceLocation getTexture() {
            return texture;
        }

        public void setTexture(AspectResourceLocation texture) {
            this.texture = texture;
        }

        public int getCraftCost() {
            return craftCost;
        }

        public void setCraftCost(int craftCost) {
            this.craftCost = craftCost;
        }

//        public IWandRodOnUpdate getOnUpdate() {
//            return onUpdate;
//        }

//        public void setOnUpdate(IWandRodOnUpdate onUpdate) {
//            this.onUpdate = onUpdate;
//        }

        public boolean isGlowing() {
            return glow;
        }

        public void setGlowing(boolean hasGlow) {
            this.glow = hasGlow;
        }

        /**
         * The research a player needs to have finished to be able to craft a wand with this rod.
         */
        public String getResearch() {
            return "ROD_"+getTag();
        }

        //  Some examples:
        //	WandRod WAND_ROD_WOOD = new WandRod("wood",25,new ItemStack(Item.stick),1);
        //	WandRod WAND_ROD_BLAZE = new WandRod("blaze",100,new ItemStack(Item.blazeRod),7,new WandRodBlazeOnUpdate());
    }
    public static class WandCap {

        private String tag;

        /**
         * Cost to craft this wand. Combined with the rod cost.
         */
        private int craftCost;

        /**
         * the amount by which all aspect costs are multiplied
         */
        float baseCostModifier;

        /**
         * specifies a list of primal aspects that use the special discount figure instead of the normal discount.
         */
        List<Aspect> specialCostModifierAspects;

        /**
         * the amount by which the specified aspect costs are multiplied
         */
        float specialCostModifier;

        /**
         * The texture that will be used for the ingame wand cap
         */
        AspectResourceLocation texture;


        public static LinkedHashMap<String,WandCap> caps = new LinkedHashMap<>();

        public WandCap (String tag, float discount, int craftCost) {
            this.setTag(tag);
            this.baseCostModifier = discount;
            this.specialCostModifierAspects = null;
            texture = new AspectResourceLocation("thaumcraft","textures/models/wand_cap_"+getTag()+".png");

            this.setCraftCost(craftCost);
            caps.put(tag, this);
        }

        public WandCap (String tag, float discount, List<Aspect> specialAspects, float discountSpecial, int craftCost) {
            this.setTag(tag);
            this.baseCostModifier = discount;
            this.specialCostModifierAspects = specialAspects;
            this.specialCostModifier = discountSpecial;
            texture = new AspectResourceLocation("thaumcraft","textures/models/wand_cap_"+getTag()+".png");

            this.setCraftCost(craftCost);
            caps.put(tag, this);
        }

        public float getBaseCostModifier() {
            return baseCostModifier;
        }

        public List<Aspect> getSpecialCostModifierAspects() {
            return specialCostModifierAspects;
        }

        public float getSpecialCostModifier() {
            return specialCostModifier;
        }

        public AspectResourceLocation getTexture() {
            return texture;
        }

        public void setTexture(AspectResourceLocation texture) {
            this.texture = texture;
        }

        public String getTag() {
            return tag;
        }

        public void setTag(String tag) {
            this.tag = tag;
        }


        public int getCraftCost() {
            return craftCost;
        }

        public void setCraftCost(int craftCost) {
            this.craftCost = craftCost;
        }

        /**
         * The research a player needs to have finished to be able to craft a wand with this cap.
         */
        public String getResearch() {
            return "CAP_"+getTag();
        }

        //  Some examples:
        //  WandCap WAND_CAP_IRON = new WandCap("iron", 1.1f, Arrays.asList(Aspects.ORDER),1, new ItemStack(ConfigItems.ITEMWandCap,1,0),1);
        //  WandCap WAND_CAP_GOLD = new WandCap("gold", 1f, new ItemStack(ConfigItems.ITEMWandCap,1,1),3);

    }
    public static class StaffRod extends WandRod {

        boolean runes=false;

        public StaffRod(String tag, int capacity, int craftCost) {
            super(tag+"_staff", capacity, craftCost);
            this.texture = new AspectResourceLocation("thaumcraft","textures/models/wand_rod_"+tag+".png");
        }

//        public StaffRod(String tag, int capacity, ItemStack item, int craftCost,
//                        IWandRodOnUpdate onUpdate, AspectResourceLocation texture) {
//            super(tag+"_staff", capacity, item, craftCost, onUpdate, texture);
//        }
//
//        public StaffRod(String tag, int capacity, ItemStack item, int craftCost,
//                        IWandRodOnUpdate onUpdate) {
//            super(tag+"_staff", capacity, item, craftCost, onUpdate);
//            this.texture = new AspectResourceLocation("thaumcraft","textures/models/wand_rod_"+tag+".png");
//        }

        public StaffRod(String tag, int capacity, int craftCost,
                        AspectResourceLocation texture) {
            super(tag+"_staff", capacity, craftCost, texture);
        }

        public boolean hasRunes() {
            return runes;
        }

        public void setRunes(boolean hasRunes) {
            this.runes = hasRunes;
        }


    }


    public static WandCap WAND_CAP_IRON;
    public static WandCap WAND_CAP_COPPER;
    public static WandCap WAND_CAP_GOLD;
    public static WandCap WAND_CAP_SILVER;
    public static WandCap WAND_CAP_THAUMIUM;
    public static WandCap WAND_CAP_VOID;
    public static WandRod WAND_ROD_WOOD;
    public static WandRod WAND_ROD_GREATWOOD;
    public static WandRod WAND_ROD_OBSIDIAN;
    public static WandRod WAND_ROD_BLAZE;
    public static WandRod WAND_ROD_ICE;
    public static WandRod WAND_ROD_QUARTZ;
    public static WandRod WAND_ROD_BONE;
    public static WandRod WAND_ROD_REED;
    public static WandRod WAND_ROD_SILVERWOOD;
    public static StaffRod STAFF_ROD_GREATWOOD;
    public static StaffRod STAFF_ROD_OBSIDIAN;
    public static StaffRod STAFF_ROD_BLAZE;
    public static StaffRod STAFF_ROD_ICE;
    public static StaffRod STAFF_ROD_QUARTZ;
    public static StaffRod STAFF_ROD_BONE;
    public static StaffRod STAFF_ROD_REED;
    public static StaffRod STAFF_ROD_SILVERWOOD;
    public static StaffRod STAFF_ROD_PRIMAL;
    public static void initWand(){
            WAND_CAP_COPPER = new WandCap("copper", 1.1F, Arrays.asList(Aspects.ORDER, Aspects.ENTROPY), 1.0F, 2);


        WAND_CAP_SILVER = new WandCap("silver", 1.0F, Arrays.asList(Aspects.AIR, Aspects.EARTH, Aspects.FIRE, Aspects.WATER), 0.95F, 4);
        WAND_CAP_IRON = new WandCap("iron", 1.1F,  1);
        WAND_CAP_GOLD = new WandCap("gold", 1.0F,  3);
        WAND_CAP_THAUMIUM = new WandCap("thaumium", 0.9F,  6);
        WAND_CAP_VOID = new WandCap("void", 0.8F,  9);
//        WAND_ROD_WOOD = new WandRod("wood", 25, new ItemStack(Items.STICK), 1);
        WAND_ROD_GREATWOOD = new WandRod("greatwood", 50,  3);
        WAND_ROD_OBSIDIAN = new WandRod("obsidian", 75,  6);
        WAND_ROD_BLAZE = new WandRod("blaze", 75,  6);
        WAND_ROD_ICE = new WandRod("ice", 75,  6);
        WAND_ROD_QUARTZ = new WandRod("quartz", 75,  6);
        WAND_ROD_BONE = new WandRod("bone", 75,  6);
        WAND_ROD_REED = new WandRod("reed", 75,  6);
        WAND_ROD_SILVERWOOD = new WandRod("silverwood", 100,  9);
        WAND_ROD_BLAZE.setGlowing(true);
        STAFF_ROD_GREATWOOD = new StaffRod("greatwood", 125,  8);
        STAFF_ROD_OBSIDIAN = new StaffRod("obsidian", 175,  14);
        STAFF_ROD_BLAZE = new StaffRod("blaze", 175,  14);
        STAFF_ROD_ICE = new StaffRod("ice", 175,  14);
        STAFF_ROD_QUARTZ = new StaffRod("quartz", 175,  14);
        STAFF_ROD_BONE = new StaffRod("bone", 175,  14);
        STAFF_ROD_REED = new StaffRod("reed", 175,  14);
        STAFF_ROD_SILVERWOOD = new StaffRod("silverwood", 250,  24);
        STAFF_ROD_PRIMAL = new StaffRod("primal", 250,  32);
        STAFF_ROD_PRIMAL.setRunes(true);
        STAFF_ROD_BLAZE.setGlowing(true);
    }
    public static void main(String[] args) {
        initWand();
//        initializeAlchemyRecipes();
        initializeArcaneRecipes();
        for (var entry: ConfigResearch.recipes.entrySet()){
            var r = entry.getValue();
            System.out.println("new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,\""
                    + entry.getKey().replaceAll("(?<!^)[A-Z]", "_$0").toLowerCase()
                    +"\"),ThaumcraftResearches."+r.research + "," + r.result + "," + r.centiVisCost + "," + Arrays.deepToString(r.input).replace("[", "{").replace("]", "}") + "," + r.width + "," + r.height + ")");
        }
        
    }
    private static void initializeArcaneRecipes() {
//        ConfigResearch.recipes.put("ArcaneStone2", addShapedRecipe(new ItemStack("BLOCKCosmeticSolid", 4, 7), "SS", "SS", 'S', new ItemStack("BLOCKCosmeticSolid", 1, 6)));
//        ConfigResearch.recipes.put("ArcaneStone3", addShapedRecipe(new ItemStack("BLOCKStairsArcaneStone", 4, 0), "K  ", "KK ", "KKK", 'K', new ItemStack("BLOCKCosmeticSolid", 1, 7)));
//        ConfigResearch.recipes.put("ArcaneStone4", addShapedRecipe(new ItemStack("BLOCKSlabStone", 6, 0), "KKK", 'K', new ItemStack("BLOCKCosmeticSolid", 1, 7)));
//
//
//        ConfigResearch.recipes.put("MirrorGlass", AbstractArcaneRecipe.addShapelessArcaneCraftingRecipe("BASICARTIFACE", new ItemStack("ThaumcraftItemInstances.MIRRORED_GLASS()", 1), (new LinkedHashAspectList<>()).addAll(
//                Aspects.FIRE, 10).addAll(Aspects.EARTH, 10), new ItemStack(QUICK_SILVER), "Items.GLASS_PANE"));
//        ConfigResearch.recipes.put("TubeValve", AbstractArcaneRecipe.addShapelessArcaneCraftingRecipe("TUBES", new ItemStack("BLOCKTube", 1, 1), (new LinkedHashAspectList<>()).addAll(
//                Aspects.WATER, 5).addAll(Aspects.ORDER, 5), new ItemStack("BLOCKTube", 1, 0), new ItemStack("Items.LEVER")));
//        ConfigResearch.recipes.put("TubeFilter", AbstractArcaneRecipe.addShapelessArcaneCraftingRecipe("TUBEFILTER", new ItemStack("BLOCKTube", 1, 3), (new LinkedHashAspectList<>()).addAll(
//                Aspects.WATER, 5).addAll(Aspects.ORDER, 16), new ItemStack("BLOCKTube", 1, 0), new ItemStack("ThaumcraftItemInstances.ESSENTIA_FILTER()")));
//        ConfigResearch.recipes.put("TubeRestrict", AbstractArcaneRecipe.addShapelessArcaneCraftingRecipe("TUBEFILTER", new ItemStack("BLOCKTube", 1, 5), (new LinkedHashAspectList<>()).addAll(
//                Aspects.WATER, 5).addAll(Aspects.EARTH, 16), new ItemStack("BLOCKTube", 1, 0), "stone"));
//        ConfigResearch.recipes.put("TubeOneway", AbstractArcaneRecipe.addShapelessArcaneCraftingRecipe("TUBEFILTER", new ItemStack("BLOCKTube", 1, 6), (new LinkedHashAspectList<>()).addAll(
//                Aspects.WATER, 5).addAll(Aspects.ORDER, 8).addAll(Aspects.ENTROPY, 8), new ItemStack("BLOCKTube", 1, 0), "dyeBlue"));



        ConfigResearch.recipes.put("gold_wand_cap", AbstractArcaneRecipe.addArcaneCraftingRecipe("gold_wand_cap", new ItemStack("itemWandCap", 1, 1), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandCap.caps.get("gold").getCraftCost()).addAll(Aspects.FIRE, WandCap.caps.get("gold").getCraftCost()).addAll(
                Aspects.AIR, WandCap.caps.get("gold").getCraftCost()), "NNN", "N N", 'N', "Items.GOLD_NUGGET"));
        if (/*Config.foundCopperIngot*/true) {
            ConfigResearch.recipes.put("copper_wand_cap", AbstractArcaneRecipe.addArcaneCraftingRecipe("copper_wand_cap", new ItemStack("itemWandCap", 1, 3), (new LinkedHashAspectList<>()).addAll(
                    Aspects.ORDER, WandCap.caps.get("copper").getCraftCost()).addAll(Aspects.FIRE, WandCap.caps.get("copper").getCraftCost()).addAll(
                    Aspects.AIR, WandCap.caps.get("copper").getCraftCost()), "NNN", "N N", 'N', "nuggetCopper"));
        }

        if (/*Config.foundSilverIngot*/true) {
            ConfigResearch.recipes.put("silverinert_wand_cap", AbstractArcaneRecipe.addArcaneCraftingRecipe("silver_wand_cap", new ItemStack("itemWandCap", 1, 5), (new LinkedHashAspectList<>()).addAll(
                    Aspects.ORDER, WandCap.caps.get("silver").getCraftCost()).addAll(Aspects.FIRE, WandCap.caps.get("silver").getCraftCost()).addAll(
                    Aspects.AIR, WandCap.caps.get("silver").getCraftCost()), "NNN", "N N", 'N', "nuggetSilver"));
        }

        ConfigResearch.recipes.put("thaumiuminert_wand_cap", AbstractArcaneRecipe.addArcaneCraftingRecipe("thaumium_wand_cap", new ItemStack("itemWandCap", 1, 6), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandCap.caps.get("thaumium").getCraftCost()).addAll(Aspects.FIRE, WandCap.caps.get("thaumium").getCraftCost()).addAll(
                Aspects.AIR, WandCap.caps.get("thaumium").getCraftCost()), "NNN", "N N", 'N', "nuggetThaumium"));
        ConfigResearch.recipes.put("voidinert_wand_cap", AbstractArcaneRecipe.addArcaneCraftingRecipe("void_wand_cap", new ItemStack("itemWandCap", 1, 8), (new LinkedHashAspectList<>()).addAll(
                Aspects.ENTROPY, WandCap.caps.get("void").getCraftCost() * 3).addAll(Aspects.ORDER, WandCap.caps.get("void").getCraftCost() * 3).addAll(
                Aspects.FIRE, WandCap.caps.get("void").getCraftCost() * 2).addAll(Aspects.AIR, WandCap.caps.get("void").getCraftCost() * 2), "NNN", "N N", 'N', "nuggetVoid"));
        ConfigResearch.recipes.put("greatwood_wand_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("greatwood_wand_rod", new ItemStack("itemWandRod", 1, 0), (new LinkedHashAspectList<>()).addAll(
                Aspects.ENTROPY, WandRod.rods.get("greatwood").getCraftCost()), " G", "G ", 'G', new ItemStack("BLOCKMagicalLog", 1, 0)));
        ConfigResearch.recipes.put("greatwood_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("greatwood_staff_rod", new ItemStack("itemWandRod", 1, 50), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandRod.rods.get("greatwood_staff").getCraftCost()),
                "  S", " G ", "G  ", 'S', new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1), 'G', new ItemStack("itemWandRod", 1, 0)));
        ConfigResearch.recipes.put("obsidian_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("obsidian_staff_rod", new ItemStack("itemWandRod", 1, 51), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandRod.rods.get("obsidian_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1), 'G', new ItemStack("itemWandRod", 1, 1)));
        ConfigResearch.recipes.put("silverwood_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("silverwood_staff_rod", new ItemStack("itemWandRod", 1, 52), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandRod.rods.get("silverwood_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1), 'G', new ItemStack("itemWandRod", 1, 2)));
        ConfigResearch.recipes.put("ice_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("ice_staff_rod", new ItemStack("itemWandRod", 1, 53), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandRod.rods.get("ice_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1), 'G', new ItemStack("itemWandRod", 1, 3)));
        ConfigResearch.recipes.put("quartz_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("quartz_staff_rod", new ItemStack("itemWandRod", 1, 54), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandRod.rods.get("quartz_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1), 'G', new ItemStack("itemWandRod", 1, 4)));
        ConfigResearch.recipes.put("reed_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("reed_staff_rod", new ItemStack("itemWandRod", 1, 55), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandRod.rods.get("reed_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1), 'G', new ItemStack("itemWandRod", 1, 5)));
        ConfigResearch.recipes.put("blaze_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("blaze_staff_rod", new ItemStack("itemWandRod", 1, 56), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandRod.rods.get("blaze_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1), 'G', new ItemStack("itemWandRod", 1, 6)));
        ConfigResearch.recipes.put("bone_staff_rod", AbstractArcaneRecipe.addArcaneCraftingRecipe("bone_staff_rod", new ItemStack("itemWandRod", 1, 57), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandRod.rods.get("bone_staff").getCraftCost()), "  S", " G ", "G  ", 'S', new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1), 'G', new ItemStack("itemWandRod", 1, 7)));


        ConfigResearch.recipes.put("PrimalCharm", AbstractArcaneRecipe.addArcaneCraftingRecipe("BASICARTIFACE",
                new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1),
                (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 25).addAll(Aspects.FIRE, 25).addAll(Aspects.AIR, 25).addAll(Aspects.WATER, 25).addAll(
                Aspects.ORDER, 25).addAll(Aspects.ENTROPY, 25), "123", "ISI", "456", 'S', new ItemStack("ThaumcraftItemInstances.BALANCE_SHARD()", 1), 'I', "Items.GOLD_INGOT", '1', new ItemStack("itemShard", 1, 0), '2', new ItemStack("itemShard", 1, 1), '3', new ItemStack("itemShard", 1, 2), '4', new ItemStack("itemShard", 1, 3), '5', new ItemStack("itemShard", 1, 4), '6', new ItemStack("itemShard", 1, 5)));
        ConfigResearch.recipes.put("ArcaneDoor", AbstractArcaneRecipe.addArcaneCraftingRecipe("WARDEDARCANA", new ItemStack("itemArcaneDoor"), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 20).addAll(Aspects.ORDER, 10).addAll(Aspects.EARTH, 10).addAll(Aspects.FIRE, 5), "TDT", "DBD", "TDT", 'T', "ingotThaumium", 'B', new ItemStack("itemZombieBrain"), 'D', new ItemStack("BLOCKWoodenDevice", 1, 6)));
        ConfigResearch.recipes.put("WardedGlass", AbstractArcaneRecipe.addArcaneCraftingRecipe("WARDEDARCANA", new ItemStack("BLOCKCosmeticOpaque", 8, 2), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 5).addAll(Aspects.ORDER, 10).addAll(Aspects.EARTH, 5).addAll(Aspects.FIRE, 5), "GGG", "WBW", "GGG", 'B', new ItemStack("itemZombieBrain"), 'G', new ItemStack("Items.GLASS"), 'W', new ItemStack("BLOCKWoodenDevice", 1, 6)));
        ConfigResearch.recipes.put("IronKey", AbstractArcaneRecipe.addArcaneCraftingRecipe("WARDEDARCANA", new ItemStack("itemKey", 2, 0), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 5).addAll(Aspects.ORDER, 5), "NNI", "N  ", 'I', "Items.IRON_INGOT", 'N', "nuggetIron"));
        ConfigResearch.recipes.put("FluxScrubber", AbstractArcaneRecipe.addArcaneCraftingRecipe("FLUXSCRUB", new ItemStack("ThaumcraftItemInstances.FLUX_SCRUBBER"), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 16).addAll(Aspects.ORDER, 16).addAll(Aspects.AIR, 8), " B ", "GOG", "STS", 'B', new ItemStack("BLOCKWoodenDevice"), 'G', new ItemStack("Items.IRON_BARS"), 'T', new ItemStack("BLOCKTube"), 'O', new ItemStack("ThaumcraftItemInstances.ESSENTIA_FILTER()"), 'S', new ItemStack("BLOCKCosmeticSolid", 1, 7)));
        if (/*Config.wardedStone*/true) {
            ConfigResearch.recipes.put("GoldKey", AbstractArcaneRecipe.addArcaneCraftingRecipe("WARDEDARCANA", new ItemStack("itemKey", 2, 1), (new LinkedHashAspectList<>()).addAll(
                    Aspects.WATER, 5).addAll(Aspects.ORDER, 5), "NNI", "N  ", 'I', "Items.GOLD_INGOT", 'N', "Items.GOLD_NUGGET"));
            ConfigResearch.recipes.put("ArcanePressurePlate", AbstractArcaneRecipe.addArcaneCraftingRecipe("WARDEDARCANA", new ItemStack("BLOCKWoodenDevice", 1, 2), (new LinkedHashAspectList<>()).addAll(
                    Aspects.WATER, 20).addAll(Aspects.ORDER, 10).addAll(Aspects.FIRE, 5).addAll(Aspects.EARTH, 10), " B ", "TDT", 'T', new ItemStack("ThaumcraftItemInstances.THAUMIUM_INGOT()"), 'B', new ItemStack("itemZombieBrain"), 'D', new ItemStack("BLOCKWoodenDevice", 1, 6)));
        }

        ConfigResearch.recipes.put("NodeStabilizerBlock", AbstractArcaneRecipe.addArcaneCraftingRecipe("NODESTABILIZER", new ItemStack("BLOCKStoneDevice", 1, 9), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 32).addAll(Aspects.EARTH, 32).addAll(Aspects.ORDER, 32), " G ", "QPQ", "SNS", 'S', new ItemStack("BLOCKCosmeticSolid", 1, 7), 'G', new ItemStack("Items.GOLD_INGOT"), 'P', new ItemStack("Items.PISTON"), 'Q', new ItemStack("Items.QUARTZ_BLOCK"), 'N', new ItemStack("ThaumcraftItemInstances.NITOR()")));
        ConfigResearch.recipes.put("NodeTransducer", AbstractArcaneRecipe.addArcaneCraftingRecipe("VISPOWER", new ItemStack("BLOCKStoneDevice", 1, 11), (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 32).addAll(Aspects.AIR, 32).addAll(Aspects.ENTROPY, 32), "RCR", "ISI", "RAR", 'S', new ItemStack("BLOCKStoneDevice", 1, 9), 'C', new ItemStack("Items.COMPARATOR"), 'I', new ItemStack("Items.IRON_INGOT"), 'R', new ItemStack("Items.REDSTONE_BLOCK"), 'A', new ItemStack("ThaumcraftItemInstances.NITOR()")));
        ConfigResearch.recipes.put("NodeRelay", AbstractArcaneRecipe.addArcaneCraftingRecipe("VISPOWER", new ItemStack("BLOCKMetalDevice", 2, 14), (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 8).addAll(Aspects.ORDER, 8), " I ", "ISI", " I ", 'I', new ItemStack("Items.IRON_INGOT"), 'S', new ItemStack("ThaumcraftItemInstances.BALANCE_SHARD()", 1)));
        ConfigResearch.recipes.put("NodeChargeRelay", AbstractArcaneRecipe.addArcaneCraftingRecipe("VISCHARGERELAY", new ItemStack("BLOCKMetalDevice", 1, 2), (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 16).addAll(Aspects.ORDER, 16).addAll(Aspects.AIR, 16), " R ", "W W", "I I", 'I', new ItemStack("Items.IRON_INGOT"), 'R', new ItemStack("BLOCKMetalDevice", 1, 14), 'W', new ItemStack("itemWandRod", 1, 0)));
        ConfigResearch.recipes.put("FocalManipulator", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCALMANIPULATION", new ItemStack("BLOCKStoneDevice", 1, 13), (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 32).addAll(Aspects.AIR, 32).addAll(Aspects.ENTROPY, 32).addAll(Aspects.EARTH, 32).addAll(
                Aspects.WATER, 32).addAll(Aspects.ORDER, 32), "IQI", "SPS", "GTG", 'Q', new ItemStack("BLOCKSlabStone", 1, 0), 'S', new ItemStack("BLOCKCosmeticSolid", 1, 6), 'T', new ItemStack("BLOCKTable"), 'I', new ItemStack("Items.IRON_INGOT"), 'G', new ItemStack("Items.GOLD_INGOT"), 'P', new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1)));
        ConfigResearch.recipes.put("GolemFetter", AbstractArcaneRecipe.addArcaneCraftingRecipe("GOLEMFETTER", new ItemStack("BLOCKCosmeticSolid", 1, 9), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 5).addAll(Aspects.ORDER, 5), "SSS", "IRI", "BBB", 'S', new ItemStack("BLOCKCosmeticSolid", 1, 6), 'I', new ItemStack("Items.IRON_INGOT"), 'B', new ItemStack("BLOCKCosmeticSolid", 1, 7), 'R', new ItemStack("Items.REDSTONE_BLOCK")));
        ConfigResearch.recipes.put("ArcaneStone1", AbstractArcaneRecipe.addArcaneCraftingRecipe("ARCANESTONE", new ItemStack("BLOCKCosmeticSolid", 9, 6), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 1).addAll(Aspects.FIRE, 1), "SSS", "SCS", "SSS", 'S', "stone", 'C', new ItemStack("itemShard", 1, 32767)));
        ConfigResearch.recipes.put("PaveTravel", AbstractArcaneRecipe.addArcaneCraftingRecipe("PAVETRAVEL", new ItemStack("BLOCKCosmeticSolid", 4, 2), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 10).addAll(Aspects.AIR, 10), "SAS", "SBS", 'S', new ItemStack("BLOCKCosmeticSolid", 1, 7), 'A', new ItemStack("itemShard", 1, 0), 'B', new ItemStack("itemShard", 1, 3)));
        ConfigResearch.recipes.put("ArcaneLamp", AbstractArcaneRecipe.addArcaneCraftingRecipe("ARCANELAMP", new ItemStack("BLOCKMetalDevice", 1, 7), (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 8).addAll(Aspects.AIR, 8).addAll(Aspects.WATER, 4).addAll(Aspects.ENTROPY, 4), " S ", "IAI", " N ", 'A', new ItemStack("BLOCKCosmeticOpaque", 1, 0), 'S', new ItemStack("Items.DAYLIGHT_DETECTOR"), 'N', new ItemStack("ThaumcraftItemInstances.NITOR()"), 'I', new ItemStack("Items.IRON_INGOT")));
        ConfigResearch.recipes.put("ArcaneSpa", AbstractArcaneRecipe.addArcaneCraftingRecipe("ARCANESPA", new ItemStack("BLOCKStoneDevice", 1, 12), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 16).addAll(Aspects.ORDER, 8).addAll(Aspects.EARTH, 4), "QIQ", "SJS", "SPS", 'P', new ItemStack("Items.PISTON"), 'J', new ItemStack("BLOCKJar"), 'S', new ItemStack("BLOCKCosmeticSolid", 1, 6), 'Q', new ItemStack("Items.QUARTZ_BLOCK"), 'I', new ItemStack("Items.IRON_BARS")));
        ConfigResearch.recipes.put("PaveWard", AbstractArcaneRecipe.addArcaneCraftingRecipe("PAVEWARD", new ItemStack("BLOCKCosmeticSolid", 4, 3), (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 10).addAll(Aspects.ORDER, 10), "SAS", "SBS", 'S', new ItemStack("BLOCKCosmeticSolid", 1, 7), 'A', new ItemStack("itemShard", 1, 1), 'B', new ItemStack("itemShard", 1, 4)));
        ConfigResearch.recipes.put("Levitator", AbstractArcaneRecipe.addArcaneCraftingRecipe("LEVITATOR", new ItemStack("BLOCKLifter"), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 10).addAll(Aspects.EARTH, 5), "WEW", "BNB", "WAW", 'W', new ItemStack("BLOCKWoodenDevice", 1, 6), 'E', new ItemStack("itemShard", 1, 3), 'A', new ItemStack("itemShard", 1, 0), 'N', new ItemStack("ThaumcraftItemInstances.NITOR()"), 'B', "Items.IRON_INGOT"));
        ConfigResearch.recipes.put("ArcaneEar", AbstractArcaneRecipe.addArcaneCraftingRecipe("ARCANEEAR", new ItemStack("BLOCKWoodenDevice", 1, 1), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 10).addAll(Aspects.ORDER, 10), "GIG", "GBG", "WRW", 'W', new ItemStack("BLOCKWoodenDevice", 1, 6), 'R', "Items.REDSTONE", 'I', "Items.IRON_INGOT", 'G', "Items.GOLD_INGOT", 'B', new ItemStack("itemZombieBrain")));
        ConfigResearch.recipes.put("BoneBow",
                AbstractArcaneRecipe.addArcaneCraftingRecipe(
                        "BONEBOW",
                        new ItemStack("itemBowBone"), (new LinkedHashAspectList<>()).addAll(Aspects.AIR, 16).addAll(Aspects.ENTROPY, 32), "SB ", "SEB", "SB ", 'E', new ItemStack("itemShard", 1, 5), 'B', "Items.BONE", 'S', "Items.STRING"));
        Aspect[] pa = new Aspect[]{Aspects.AIR, Aspects.FIRE, Aspects.WATER, Aspects.EARTH, Aspects.ORDER, Aspects.ENTROPY};

        for(int a = 0; a < 6; ++a) {
            ConfigResearch.recipes.put("PrimalArrow" + pa[a].aspectKey.getPath().toLowerCase(Locale.ROOT), AbstractArcaneRecipe.addArcaneCraftingRecipe("PRIMALARROW", new ItemStack("itemPrimalArrow", 8, a), (new LinkedHashAspectList<>()).addAll(pa[a], 8), "AAA", "ASA", "AAA", 'A', "Items.ARROW", 'S', new ItemStack(pa[a] + "_shard")));
        }

        ConfigResearch.recipes.put("InfusionMatrix", AbstractArcaneRecipe.addArcaneCraftingRecipe("INFUSION", new ItemStack("BLOCKStoneDevice", 1, 2), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, 40), "SBS", "BEB", "SBS", 'S', new ItemStack("BLOCKCosmeticSolid", 1, 6), 'E', "Items.ENDER_PEARL", 'B', new ItemStack("itemShard", 1, 32767)));
        ConfigResearch.recipes.put("ArcanePedestal", AbstractArcaneRecipe.addArcaneCraftingRecipe("INFUSION", new ItemStack("BLOCKStoneDevice", 2, 1), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 5), "SSS", " S ", "SSS", 'S', new ItemStack("BLOCKCosmeticSolid", 1, 6)));
        ConfigResearch.recipes.put("WardedJar", AbstractArcaneRecipe.addArcaneCraftingRecipe("DISTILESSENTIA", new ItemStack("BLOCKJar", 1, 0), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 1), "GWG", "G G", "GGG", 'W', "slabWood", 'G', "Items.GLASS_PANE"));
        ConfigResearch.recipes.put("JarVoid", AbstractArcaneRecipe.addArcaneCraftingRecipe("JARVOID", new ItemStack("BLOCKJar", 1, 3), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 5).addAll(Aspects.ENTROPY, 15), "O", "J", "P", 'O', "Items.OBSIDIAN", 'P', "Items.BLAZE_POWDER", 'J', new ItemStack("BLOCKJar", 1, 0)));
        ConfigResearch.recipes.put("FocusFire", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSFIRE", new ItemStack("ThaumcraftItemInstances.FIRE_FOCUS()"), (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 20).addAll(Aspects.ENTROPY, 10), "CQC", "Q#Q", "CQC", '#', "Items.FIRE_CHARGE", 'Q', "Items.QUARTZ", 'C', new ItemStack("itemShard", 1, 1)));
        ConfigResearch.recipes.put("FocusFrost", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSFROST", new ItemStack("ThaumcraftItemInstances.FROST_FOCUS()"), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 10).addAll(Aspects.ORDER, 10).addAll(Aspects.ENTROPY, 10), "CQC", "Q#Q", "CQC", '#', "Items.DIAMOND", 'Q', "Items.QUARTZ", 'C', new ItemStack("itemShard", 1, 2)));
        ConfigResearch.recipes.put("FocusShock", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSSHOCK", new ItemStack("ThaumcraftItemInstances.SHOCK_FOCUS()"), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 10).addAll(Aspects.ORDER, 10).addAll(Aspects.ENTROPY, 10), "CQC", "Q#Q", "CQC", '#', "Items.POTATO", 'Q', "Items.QUARTZ", 'C', new ItemStack("itemShard", 1, 0)));
        ConfigResearch.recipes.put("FocusTrade", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSTRADE", new ItemStack("ThaumcraftItemInstances.TRADE_FOCUS()"), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, 15).addAll(Aspects.ENTROPY, 15).addAll(Aspects.EARTH, 10), "CQE", "Q#Q", "CQE", '#', new ItemStack("QUICK_SILVER()"), 'Q', "Items.QUARTZ", 'C', new ItemStack("ThaumcraftItemInstances.BALANCE_SHARD()", 1), 'E', new ItemStack("ThaumcraftItemInstances.BALANCE_SHARD()", 1)));
        ConfigResearch.recipes.put("FocusExcavation", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSEXCAVATION", new ItemStack("ThaumcraftItemInstances.EXCAVATION_FOCUS()"), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 20).addAll(Aspects.ENTROPY, 5).addAll(Aspects.ORDER, 5), "CQC", "Q#Q", "CQC", '#', "gemEmerald", 'Q', "Items.QUARTZ", 'C', new ItemStack("itemShard", 1, 3)));
        ConfigResearch.recipes.put("FocusPrimal", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSPRIMAL", new ItemStack("ThaumcraftItemInstances.PRIMAL_FOCUS()"), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 25).addAll(Aspects.ENTROPY, 25).addAll(Aspects.ORDER, 25).addAll(Aspects.AIR, 25).addAll(
                Aspects.FIRE, 25).addAll(Aspects.WATER, 25), "CQC", "Q#Q", "CQC", '#', new ItemStack("ThaumcraftItemInstances.PRIMAL_CHARM()", 1), 'Q', "Items.QUARTZ", 'C', "Items.DIAMOND"));
        ConfigResearch.recipes.put("FocusPouch", AbstractArcaneRecipe.addArcaneCraftingRecipe("FOCUSPOUCH", new ItemStack("ThaumcraftItemInstances.POUCH_FOCUS()"), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 10).addAll(Aspects.ORDER, 10).addAll(Aspects.ENTROPY, 10), "LGL", "LBL", "LLL", 'B', new ItemStack("itemBaubleBlanks", 1, 2), 'L', "Items.LEATHER", 'G', "Items.GOLD_INGOT"));
        ConfigResearch.recipes.put("Deconstructor", AbstractArcaneRecipe.addArcaneCraftingRecipe("DECONSTRUCTOR", new ItemStack("BLOCKTable", 1, 14), (new LinkedHashAspectList<>()).addAll(
                Aspects.ENTROPY, 20), " S ", "ATP", 'T', new ItemStack("BLOCKTable", 1, 0), 'S', new ItemStack("ThaumcraftItemInstances.THAUMOMETER()"), 'P', new ItemStack("Items.GOLDEN_PICKAXE"), 'A', new ItemStack("Items.GOLDEN_AXE")));
        ConfigResearch.recipes.put("ArcaneBoreBase", AbstractArcaneRecipe.addArcaneCraftingRecipe("ARCANEBORE", new ItemStack("BLOCKWoodenDevice", 1, 4), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 10).addAll(Aspects.ORDER, 10), "WIW", "IDI", "WIW", 'W', new ItemStack("BLOCKWoodenDevice", 1, 6), 'I', "Items.IRON_INGOT", 'D', "Items.DISPENSER"));
        ConfigResearch.recipes.put("EnchantedFabric", AbstractArcaneRecipe.addArcaneCraftingRecipe("ENCHFABRIC", new ItemStack("ThaumcraftItemInstances.ENCHANTED_FABRIC()"), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 1).addAll(Aspects.EARTH, 1).addAll(Aspects.FIRE, 1).addAll(Aspects.WATER, 1).addAll(Aspects.ORDER, 1).addAll(
                Aspects.ENTROPY, 1), " S ", "SCS", " S ", 'S', new ItemStack("Items.STRING", 1, 32767), 'C', new ItemStack("Items.WOOL", 1, 32767)));
        ConfigResearch.recipes.put("RobeChest", AbstractArcaneRecipe.addArcaneCraftingRecipe("ENCHFABRIC", new ItemStack("itemChestRobe", 1), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 5), "I I", "III", "III", 'I', new ItemStack("ThaumcraftItemInstances.ENCHANTED_FABRIC()")));
        ConfigResearch.recipes.put("RobeLegs", AbstractArcaneRecipe.addArcaneCraftingRecipe("ENCHFABRIC", new ItemStack("itemLegsRobe", 1), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 5), "III", "I I", "I I", 'I', new ItemStack("ThaumcraftItemInstances.ENCHANTED_FABRIC()")));
        ConfigResearch.recipes.put("RobeBoots", AbstractArcaneRecipe.addArcaneCraftingRecipe("ENCHFABRIC", new ItemStack("itemBootsRobe", 1), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 3), "I I", "I I", 'I', new ItemStack("ThaumcraftItemInstances.ENCHANTED_FABRIC()")));

        ConfigResearch.recipes.put("Goggles", AbstractArcaneRecipe.addArcaneCraftingRecipe("GOGGLES", new ItemStack("itemGoggles"), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 5).addAll(Aspects.FIRE, 5).addAll(Aspects.WATER, 5).addAll(Aspects.EARTH, 5).addAll(Aspects.ENTROPY, 3).addAll(
                Aspects.ORDER, 3), "LGL", "L L", "TGT", 'T', "ThaumcraftItemInstances.THAUMOMETER()", 'G', "Items.GOLD_INGOT", 'L', "Items.LEATHER"));
        ConfigResearch.recipes.put("HungryChest", AbstractArcaneRecipe.addArcaneCraftingRecipe("HUNGRYCHEST", new ItemStack("BLOCKChestHungry"), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 5).addAll(Aspects.ORDER, 3).addAll(Aspects.ENTROPY, 3), "WTW", "W W", "WWW", 'W', "plankWood", 'T', "Items.TRAPDOOR"));
        ConfigResearch.recipes.put("GolemBell", AbstractArcaneRecipe.addArcaneCraftingRecipe("GOLEMBELL", new ItemStack("itemGolemBell"), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, 5), " QQ", " QQ", "S  ", 'S', "stickWood", 'Q', "Items.QUARTZ"));
        ConfigResearch.recipes.put("CoreBlank", AbstractArcaneRecipe.addArcaneCraftingRecipe("COREGATHER", new ItemStack("itemGolemCore", 1, 100), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, 5).addAll(Aspects.FIRE, 5), " C ", "CNC", " C ", 'C', "Items.BRICK", 'N', new ItemStack("ThaumcraftItemInstances.NITOR()")));
        ConfigResearch.recipes.put("UpgradeAir", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEAIR", new ItemStack("itemGolemUpgrade", 1, 0), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 10), "NNN", "NCN", "NNN", 'N', "Items.GOLD_NUGGET", 'C', new ItemStack("itemShard", 1, 0)));
        ConfigResearch.recipes.put("UpgradeEarth", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEEARTH", new ItemStack("itemGolemUpgrade", 1, 1), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 10), "NNN", "NCN", "NNN", 'N', "Items.GOLD_NUGGET", 'C', new ItemStack("itemShard", 1, 3)));
        ConfigResearch.recipes.put("UpgradeFire", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEFIRE", new ItemStack("itemGolemUpgrade", 1, 2), (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 10), "NNN", "NCN", "NNN", 'N', "Items.GOLD_NUGGET", 'C', new ItemStack("itemShard", 1, 1)));
        ConfigResearch.recipes.put("UpgradeWater", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEWATER", new ItemStack("itemGolemUpgrade", 1, 3), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 10), "NNN", "NCN", "NNN", 'N', "Items.GOLD_NUGGET", 'C', new ItemStack("itemShard", 1, 2)));
        ConfigResearch.recipes.put("UpgradeOrder", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEORDER", new ItemStack("itemGolemUpgrade", 1, 4), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, 10), "NNN", "NCN", "NNN", 'N', "Items.GOLD_NUGGET", 'C', new ItemStack("itemShard", 1, 4)));
        ConfigResearch.recipes.put("UpgradeEntropy", AbstractArcaneRecipe.addArcaneCraftingRecipe("UPGRADEENTROPY", new ItemStack("itemGolemUpgrade", 1, 5), (new LinkedHashAspectList<>()).addAll(
                Aspects.ENTROPY, 10), "NNN", "NCN", "NNN", 'N', "Items.GOLD_NUGGET", 'C', new ItemStack("itemShard", 1, 5)));
        ConfigResearch.recipes.put("TinyHat", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYHAT", new ItemStack("itemGolemDecoration", 1, 0), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, 8).addAll(Aspects.FIRE, 8), " C ", " G ", "CCC", 'C', new ItemStack("Items.WOOL", 1, 15), 'G', "Items.GOLD_INGOT"));
        ConfigResearch.recipes.put("TinyFez", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYFEZ", new ItemStack("itemGolemDecoration", 1, 3), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 4).addAll(Aspects.EARTH, 4), "CCS", "CCS", "  S", 'C', new ItemStack("Items.WOOL", 1, 14), 'S', "Items.STRING"));
        ConfigResearch.recipes.put("TinyBowtie", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYBOWTIE", new ItemStack("itemGolemDecoration", 1, 2), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 4).addAll(Aspects.ORDER, 4), "CSC", "C C", 'C', new ItemStack("Items.WOOL", 1, 15), 'S', "Items.STRING"));
        ConfigResearch.recipes.put("TinyGlasses", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYGLASSES", new ItemStack("itemGolemDecoration", 1, 1), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 4).addAll(Aspects.WATER, 4), "GIG", 'G', "Items.GLASS", 'I', "Items.IRON_INGOT"));
        ConfigResearch.recipes.put("TinyDart", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYDART", new ItemStack("itemGolemDecoration", 1, 4), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 4).addAll(Aspects.FIRE, 4), "AIA", "ADA", "AIA", 'I', "Items.IRON_INGOT", 'D', "Items.DISPENSER", 'A', "Items.ARROW"));
        ConfigResearch.recipes.put("TinyVisor", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYVISOR", new ItemStack("itemGolemDecoration", 1, 5), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 4).addAll(Aspects.WATER, 4), "IHI", 'I', "Items.IRON_INGOT", 'H', new ItemStack("Items.IRON_HELMET", 1, 32767)));
        ConfigResearch.recipes.put("TinyArmor", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYARMOR", new ItemStack("itemGolemDecoration", 1, 6), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 8), "I I", "IAI", 'I', "Items.IRON_INGOT", 'A', new ItemStack("Items.IRON_CHESTPLATE")));
        ConfigResearch.recipes.put("TinyHammer", AbstractArcaneRecipe.addArcaneCraftingRecipe("TINYHAMMER", new ItemStack("itemGolemDecoration", 1, 7), (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 4).addAll(Aspects.FIRE, 4), "III", "III", " I ", 'I', "Items.IRON_INGOT"));
        ConfigResearch.recipes.put("Filter", AbstractArcaneRecipe.addArcaneCraftingRecipe("DISTILESSENTIA", new ItemStack("ThaumcraftItemInstances.ESSENTIA_FILTER()", 2), (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, 5).addAll(Aspects.WATER, 5), "GWG", 'G', "Items.GOLD_INGOT", 'W', new ItemStack("BLOCKWoodenDevice", 1, 7)));
        ConfigResearch.recipes.put("AlchemyFurnace", AbstractArcaneRecipe.addArcaneCraftingRecipe("DISTILESSENTIA", new ItemStack("BLOCKStoneDevice", 1, 0), (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 5).addAll(Aspects.WATER, 5), "SCS", "SFS", "SSS", 'C', new ItemStack("BLOCKMetalDevice", 1, 0), 'F', "Items.FURNACE", 'S', new ItemStack("BLOCKCosmeticSolid", 1, 6)));
        ConfigResearch.recipes.put("Alembic", AbstractArcaneRecipe.addArcaneCraftingRecipe("DISTILESSENTIA", new ItemStack("BLOCKMetalDevice", 1, 1), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 5).addAll(Aspects.WATER, 5), "FIG", "IBI", "I I", 'I', "Items.IRON_INGOT", 'B', "Items.BUCKET", 'G', "Items.GOLD_INGOT", 'F', new ItemStack("ThaumcraftItemInstances.ESSENTIA_FILTER()"), 'L', new ItemStack("BLOCKMagicalLeaves", 1, 1)));
        ConfigResearch.recipes.put("Bellows", AbstractArcaneRecipe.addArcaneCraftingRecipe("BELLOWS", new ItemStack("BLOCKWoodenDevice", 1, 0), (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 10).addAll(Aspects.ORDER, 5), "WW ", "LCI", "WW ", 'W', "plankWood", 'C', new ItemStack("itemShard", 1, 0), 'I', "Items.IRON_INGOT", 'L', "Items.LEATHER"));
        ConfigResearch.recipes.put("Tube", AbstractArcaneRecipe.addArcaneCraftingRecipe("TUBES", new ItemStack("BLOCKTube", 8, 0), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 5).addAll(Aspects.ORDER, 5), " Q ", "IGI", " B ", 'I', "Items.IRON_INGOT", 'B', "Items.GOLD_NUGGET", 'G', "Items.GLASS", 'Q', new ItemStack("itemNugget", 1, 5)));
        ConfigResearch.recipes.put("Resonator", AbstractArcaneRecipe.addArcaneCraftingRecipe("TUBES", new ItemStack("itemResonator"), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 5).addAll(Aspects.AIR, 5), "I I", "INI", " S ", 'I', "Items.IRON_INGOT", 'N', "Items.QUARTZ", 'S', "stickWood"));
        ConfigResearch.recipes.put("TubeBuffer", AbstractArcaneRecipe.addArcaneCraftingRecipe("CENTRIFUGE", new ItemStack("BLOCKTube", 1, 4), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 5).addAll(Aspects.ORDER, 5), "PVP", "T T", "PRP", 'T', new ItemStack("BLOCKTube", 1, 0), 'V', new ItemStack("BLOCKTube", 1, 1), 'R', new ItemStack("BLOCKTube", 1, 5), 'P', new ItemStack("itemEssence", 1, 0)));
        ConfigResearch.recipes.put("AlchemicalConstruct", AbstractArcaneRecipe.addArcaneCraftingRecipe("DISTILESSENTIA", new ItemStack("BLOCKMetalDevice", 1, 9), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 5).addAll(Aspects.ORDER, 5), "VTF", "TWT", "FTV", 'W', new ItemStack("BLOCKWoodenDevice", 1, 6), 'V', new ItemStack("BLOCKTube", 1, 1), 'T', new ItemStack("BLOCKTube", 1, 0), 'F', new ItemStack("ThaumcraftItemInstances.ESSENTIA_FILTER()")));
        ConfigResearch.recipes.put("AdvAlchemyConstruct", AbstractArcaneRecipe.addArcaneCraftingRecipe("ADVALCHEMYFURNACE", new ItemStack("BLOCKMetalDevice", 4, 3), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 10).addAll(Aspects.ORDER, 30).addAll(Aspects.EARTH, 10), "VAV", "APA", "VAV", 'A', new ItemStack("BLOCKMetalDevice", 1, 9), 'V', new ItemStack("ThaumcraftItemInstances.VOID_INGOT()",1), 'P', new ItemStack("ThaumcraftItemInstances.PRIME_PEARL()")));
        ConfigResearch.recipes.put("Centrifuge", AbstractArcaneRecipe.addArcaneCraftingRecipe("CENTRIFUGE", new ItemStack("BLOCKTube", 1, 2), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 5).addAll(Aspects.ORDER, 5).addAll(Aspects.ENTROPY, 5), " T ", "ACP", " T ", 'T', new ItemStack("BLOCKTube", 1, 0), 'P', new ItemStack("Items.PISTON"), 'A', new ItemStack("BLOCKMetalDevice", 1, 1), 'C', new ItemStack("BLOCKMetalDevice", 1, 9)));
        ConfigResearch.recipes.put("EssentiaCrystalizer", AbstractArcaneRecipe.addArcaneCraftingRecipe("ESSENTIACRYSTAL", new ItemStack("BLOCKTube", 1, 7), (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 5).addAll(Aspects.EARTH, 15).addAll(Aspects.ORDER, 5), "IDI", "QCQ", "WTW", 'T', new ItemStack("BLOCKTube", 1, 0), 'D', new ItemStack("Items.DISPENSER"), 'Q', new ItemStack("ThaumcraftItemInstances.BALANCE_SHARD()", 1), 'I', "ingotIron", 'W', "plankWood", 'C', new ItemStack("BLOCKMetalDevice", 1, 9)));
        ConfigResearch.recipes.put("MnemonicMatrix", AbstractArcaneRecipe.addArcaneCraftingRecipe("THAUMATORIUM", new ItemStack("BLOCKMetalDevice", 1, 12), (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 5).addAll(Aspects.WATER, 5).addAll(Aspects.ORDER, 5), "IAI", "ABA", "IAI", 'B', new ItemStack("ZOMBIE_BRAIN()"), 'A', new ItemStack("ThaumcraftItemInstances.AMBER_GEM()"), 'I', new ItemStack("Items.IRON_INGOT")));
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