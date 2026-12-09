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
        stackMapping.put("itemShard.0",new ItemStack("AIR_SHARD()"));
        stackMapping.put("itemShard.1",new ItemStack("FIRE_SHARD()"));
        stackMapping.put("itemShard.2",new ItemStack("WATER_SHARD()"));
        stackMapping.put("itemShard.3",new ItemStack("EARTH_SHARD()"));
        stackMapping.put("itemShard.4",new ItemStack("ORDER_SHARD()"));
        stackMapping.put("itemShard.5",new ItemStack("ENTROPY_SHARD()"));
        stackMapping.put("itemShard.6",new ItemStack("BALANCE_SHARD()"));
        stackMapping.put("itemGolemCore.100",new ItemStack("EMPTY_GOLEM_CORE()"));
        stackMapping.put("blockCosmeticSolid.5",new ItemStack("TALLOW_BLOCK()"));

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
        public static final Map<String,SimpleInfusionRecipe> recipes = new LinkedHashMap<>();
    }
    public interface CrucibleRecipe{
        record SimpleCrucibleRecipe(ItemStack in, ItemStack out,AspectList<Aspect> aspects) implements CrucibleRecipe{
        }
        record TagInCrucibleRecipe(String tagIn, ItemStack out,AspectList<Aspect> aspects) implements CrucibleRecipe{

        }
        Map<String,SimpleCrucibleRecipe> SIMPLE = new LinkedHashMap<>();
        Map<String,TagInCrucibleRecipe> TAG_IN = new LinkedHashMap<>();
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

    public record SimpleInfusionRecipe(
            String researchName,
            ItemStack result,
            int instability,
            AspectList<Aspect> essentiaRequired,
            ItemStack centralStack,
            ItemStack[] ingredients) implements InfusionRecipe {

    }
    public interface InfusionRecipe {
        static SimpleInfusionRecipe addInfusionCraftingRecipe(String researchName,ItemStack result,int instability,AspectList<Aspect> essentiaRequired,ItemStack centralStack,ItemStack[] ingredients){
            return new SimpleInfusionRecipe(researchName, result, instability, essentiaRequired, centralStack, ingredients);
        }
    }
    public static void main(String[] args) {
        initWand();
//        initializeAlchemyRecipes();
//        initializeArcaneRecipes();
//        for (var entry: ConfigResearch.recipes.entrySet()){
//            var r = entry.getValue();
//            System.out.println("new SimpleShapedArcaneRecipe(AbstractArcaneRecipeResourceLocation.of(OpenTC4.MOD_ID,\""
//                    + entry.getKey().replaceAll("(?<!^)[A-Z]", "_$0").toLowerCase()
//                    +"\"),ThaumcraftResearches."+r.research + "," + r.result + "," + r.centiVisCost + "," + Arrays.deepToString(r.input).replace("[", "{").replace("]", "}") + "," + r.width + "," + r.height + ")");
//        }
        initializeInfusionRecipes();
        for(var entry:ConfigResearch.recipes.entrySet()){
            var r = entry.getValue();
            var ingredientsString = new StringBuilder("List.of(");
            Arrays.stream(r.ingredients).map(ItemStack::toItemMatcherString).forEach(i -> ingredientsString.append(i).append(", "));
            ingredientsString.setLength(ingredientsString.length() - 2);
            ingredientsString.append(")");
            System.out.println("new SimpleInfusionRecipe(\n" +
                    "    InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,\""+entry.getKey().replaceAll("(?<!^)[A-Z]", "_$0").toLowerCase()+"\"),\n" +
                    "    " + r.centralStack.toItemMatcherString() + ",\n" +
                    "    " + ingredientsString + ",\n" +
                    "    " + r.result + ",\n" +
                    "    " + r.essentiaRequired + ",\n" +
                    "    ThaumcraftResearches."+r.researchName + ",\n" +
                    "    " + r.instability + ");"
            );
        }

        System.out.println("//========================");
        for (var s:new String[]{"clay","wood","iron","thaumium","tallow","flesh","stone","straw"}){
            System.out.printf(
                    """
                            new SimpleInfusionRecipe(
                                            InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,"advanced_%s_golem"),
                                            ItemMatcher.of(%s_GOLEM()),
                                            List.of(ItemMatcher.of(Items.REDSTONE), ItemMatcher.of(Items.GLOWSTONE_DUST),ItemMatcher.of(Items.GUNPOWDER),ESSENTIA_JAR_MATCHER,ItemMatcher.of(ZOMBIE_BRAIN())),
                                            new ItemStack(ADVANCED_%s_GOLEM()),
                                            UnmodifiableAspectList.of( Aspects.MIND, 8,Aspects.SENSES, 8,Aspects.LIFE, 8 ),
                                            ThaumcraftResearches.ADVANCED_GOLEM,
                                            3
                                    );%n""", s.toLowerCase(Locale.ROOT),s.toUpperCase(Locale.ROOT),s.toUpperCase(Locale.ROOT));
        }

    }
    private static void initializeInfusionRecipes() {
//        InfusionRunicAugmentRecipe ra = new InfusionRunicAugmentRecipe();
//        ThaumcraftApi.getCraftingRecipes().add(ra);
        ConfigResearch.recipes.put("silver_wand_cap", InfusionRecipe.addInfusionCraftingRecipe("silver_wand_cap", new ItemStack("SILVER_WAND_CAP()"), 4, (new LinkedHashAspectList<>()).addAll(
                                Aspects.ENERGY, WandCap.caps.get("silver").getCraftCost() * 2).addAll(Aspects.AURA, WandCap.caps.get("silver").getCraftCost()),
                        new ItemStack("SILVER_INERT_WAND_CAP()"),
                        new ItemStack[]{
                                new ItemStack("SALIS_MUNDUS()", 1),
                                new ItemStack("SALIS_MUNDUS()", 1)
                        }
                )
        );
//        ConfigResearch.recipes.put("HelmGoggles", InfusionRecipe.addInfusionCraftingRecipe("HELMGOGGLES", new Object[]{"goggles", new NBTTagByte((byte)1)}, 5, (new LinkedHashAspectList<>()).addAll(
//                Aspects.SENSES, 32).addAll(Aspects.AURA, 16).addAll(Aspects.ARMOR, 16), new ItemStack("THAUMIUM_FORTRESS_HELMET()"), new ItemStack[]{new ItemStack("Items.SLIME_BALL"), new ItemStack("Items.GOGGLES")}));

//        ConfigResearch.recipes.put("AdvancedGolem", InfusionRecipe.addInfusionCraftingRecipe("ADVANCEDGOLEM", new Object[]{"advanced", new NBTTagByte((byte)1)}, 3, (new LinkedHashAspectList<>()).addAll(
//                Aspects.MIND, 8).addAll(Aspects.SENSES, 8).addAll(
//                Aspects.LIFE, 8), new ItemStack("ConfigItems.itemGolemPlacer, 1, 32767"), new ItemStack[]{new ItemStack("Items.REDSTONE"), new ItemStack("Items.GLOWSTONE_DUST"), new ItemStack("Items.GUNPOWDER"), new ItemStack("ESSENTIA_JAR()"), new ItemStack("ZOMBIE_BRAIN()")}));

        ConfigResearch.recipes.put("thaumium_wand_cap", InfusionRecipe.addInfusionCraftingRecipe("thaumium_wand_cap", new ItemStack("THAUMIUM_WAND_CAP()"), 5, (new LinkedHashAspectList<>()).addAll(
                Aspects.ENERGY, WandCap.caps.get("thaumium").getCraftCost() * 2).addAll(Aspects.AURA, WandCap.caps.get("thaumium").getCraftCost()), new ItemStack("THAUMIUM_INERT_WAND_CAP()"), new ItemStack[]{new ItemStack("SALIS_MUNDUS()", 1), new ItemStack("SALIS_MUNDUS()", 1), new ItemStack("SALIS_MUNDUS()", 1)}));
        ConfigResearch.recipes.put("void_wand_cap", InfusionRecipe.addInfusionCraftingRecipe("void_wand_cap", new ItemStack("VOID_WAND_CAP()"), 8, (new LinkedHashAspectList<>()).addAll(
                Aspects.ENERGY, WandCap.caps.get("void").getCraftCost() * 2).addAll(Aspects.VOID, WandCap.caps.get("void").getCraftCost() * 2).addAll(
                Aspects.ELDRITCH, WandCap.caps.get("void").getCraftCost() * 2).addAll(Aspects.AURA, WandCap.caps.get("void").getCraftCost() * 2), new ItemStack("VOID_INERT_WAND_CAP()"), new ItemStack[]{new ItemStack("SALIS_MUNDUS()", 1), new ItemStack("SALIS_MUNDUS()", 1), new ItemStack("SALIS_MUNDUS()", 1), new ItemStack("SALIS_MUNDUS()", 1)}));
        ConfigResearch.recipes.put("obsidian_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("obsidian_wand_rod", new ItemStack("OBSIDIAN_WAND_ROD()", 1), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, WandRod.rods.get("obsidian").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("obsidian").getCraftCost()).addAll(
                Aspects.DARKNESS, WandRod.rods.get("blaze").getCraftCost()), new ItemStack("Items.OBSIDIAN"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("EARTH_SHARD()")}));
        ConfigResearch.recipes.put("ice_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("ice_wand_rod", new ItemStack("ICE_WAND_ROD()", 1), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, WandRod.rods.get("ice").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("ice").getCraftCost()).addAll(
                Aspects.COLD, WandRod.rods.get("blaze").getCraftCost()), new ItemStack("Items.ICE"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("WATER_SHARD()")}));
        ConfigResearch.recipes.put("quartz_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("quartz_wand_rod", new ItemStack("QUARTZ_WAND_ROD()", 1), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, WandRod.rods.get("quartz").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("quartz").getCraftCost()).addAll(
                Aspects.CRYSTAL, WandRod.rods.get("blaze").getCraftCost()), new ItemStack("Items.QUARTZ_BLOCK"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("ORDER_SHARD()")}));
        ConfigResearch.recipes.put("reed_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("reed_wand_rod", new ItemStack("REED_WAND_ROD()", 1), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, WandRod.rods.get("reed").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("reed").getCraftCost()).addAll(
                Aspects.MOTION, WandRod.rods.get("blaze").getCraftCost()), new ItemStack("Items.REEDS"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("AIR_SHARD()")}));
        ConfigResearch.recipes.put("blaze_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("blaze_wand_rod", new ItemStack("BLAZE_WAND_ROD()", 1), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, WandRod.rods.get("blaze").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("blaze").getCraftCost()).addAll(
                Aspects.BEAST, WandRod.rods.get("blaze").getCraftCost()), new ItemStack("Items.BLAZE_ROD"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("FIRE_SHARD()")}));
        ConfigResearch.recipes.put("bone_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("bone_wand_rod", new ItemStack("BONE_WAND_ROD()", 1), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.ENTROPY, WandRod.rods.get("bone").getCraftCost() * 2).addAll(Aspects.MAGIC, WandRod.rods.get("bone").getCraftCost()).addAll(
                Aspects.UNDEAD, WandRod.rods.get("blaze").getCraftCost()), new ItemStack("Items.BONE"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("ENTROPY_SHARD()")}));
        ConfigResearch.recipes.put("silverwood_wand_rod", InfusionRecipe.addInfusionCraftingRecipe("silverwood_wand_rod", new ItemStack("SILVERWOOD_WAND_ROD()", 1), 5, (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, WandRod.rods.get("silverwood").getCraftCost()).addAll(Aspects.FIRE, WandRod.rods.get("silverwood").getCraftCost()).addAll(
                Aspects.WATER, WandRod.rods.get("silverwood").getCraftCost()).addAll(Aspects.EARTH, WandRod.rods.get("silverwood").getCraftCost()).addAll(
                Aspects.ORDER, WandRod.rods.get("silverwood").getCraftCost()).addAll(Aspects.ENTROPY, WandRod.rods.get("silverwood").getCraftCost()).addAll(
                Aspects.MAGIC, WandRod.rods.get("silverwood").getCraftCost()), new ItemStack("SILVERWOOD_LOG()"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("AIR_SHARD()"), new ItemStack("FIRE_SHARD()"), new ItemStack("WATER_SHARD()"), new ItemStack("EARTH_SHARD()"), new ItemStack("ORDER_SHARD()"), new ItemStack("ENTROPY_SHARD()")}));
        ConfigResearch.recipes.put("primal_staff_rod", InfusionRecipe.addInfusionCraftingRecipe("primal_staff_rod", new ItemStack("PRIMAL_STAFF_ROD()"), 8, (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, WandRod.rods.get("primal_staff").getCraftCost()).addAll(Aspects.FIRE, WandRod.rods.get("primal_staff").getCraftCost()).addAll(
                Aspects.WATER, WandRod.rods.get("primal_staff").getCraftCost()).addAll(Aspects.EARTH, WandRod.rods.get("primal_staff").getCraftCost()).addAll(
                Aspects.ORDER, WandRod.rods.get("primal_staff").getCraftCost()).addAll(Aspects.ENTROPY, WandRod.rods.get("primal_staff").getCraftCost()).addAll(
                Aspects.MAGIC, WandRod.rods.get("primal_staff").getCraftCost() * 2), new ItemStack("SILVERWOOD_WAND_ROD()"), new ItemStack[]{new ItemStack("PRIMAL_CHARM()", 1), new ItemStack("OBSIDIAN_WAND_ROD()"), new ItemStack("ICE_WAND_ROD()"), new ItemStack("QUARTZ_WAND_ROD()"), new ItemStack("PRIMAL_CHARM()", 1), new ItemStack("REED_WAND_ROD()"), new ItemStack("BLAZE_WAND_ROD()"), new ItemStack("BONE_WAND_ROD()")}));
        ConfigResearch.recipes.put("FocusHellbat", InfusionRecipe.addInfusionCraftingRecipe("FOCUSHELLBAT", new ItemStack("HELL_BAT_FOCUS()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 25).addAll(Aspects.AIR, 15).addAll(Aspects.BEAST, 15).addAll(Aspects.ENTROPY, 25), new ItemStack("Items.MAGMA_CREAM"), new ItemStack[]{new ItemStack("Items.QUARTZ"), new ItemStack("FIRE_SHARD()"), new ItemStack("Items.QUARTZ"), new ItemStack("AIR_SHARD()"), new ItemStack("Items.QUARTZ"), new ItemStack("ENTROPY_SHARD()")}));
        ConfigResearch.recipes.put("FocusPortableHole", InfusionRecipe.addInfusionCraftingRecipe("FOCUSPORTABLEHOLE", new ItemStack("PORTABLE_HOLE()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.TRAVEL, 25).addAll(Aspects.ELDRITCH, 10).addAll(Aspects.EXCHANGE, 10).addAll(Aspects.ENTROPY, 25), new ItemStack("Items.ENDER_PEARL"), new ItemStack[]{new ItemStack("Items.QUARTZ"), new ItemStack("EARTH_SHARD()"), new ItemStack("Items.QUARTZ"), new ItemStack("AIR_SHARD()"), new ItemStack("Items.QUARTZ"), new ItemStack("ENTROPY_SHARD()")}));
        ConfigResearch.recipes.put("FocusWarding", InfusionRecipe.addInfusionCraftingRecipe("FOCUSWARDING", new ItemStack("WARDING_FOCUS()"), 4, (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 25).addAll(Aspects.ARMOR, 25).addAll(Aspects.ORDER, 25).addAll(Aspects.MIND, 10), new ItemStack("Items.NETHER_STAR"), new ItemStack[]{new ItemStack("QUICK_SILVER()"), new ItemStack("EARTH_SHARD()"), new ItemStack("Items.QUARTZ"), new ItemStack("ORDER_SHARD()"), new ItemStack("QUICK_SILVER()"), new ItemStack("EARTH_SHARD()"), new ItemStack("Items.QUARTZ"), new ItemStack("ORDER_SHARD()")}));
        ConfigResearch.recipes.put("WandPed", InfusionRecipe.addInfusionCraftingRecipe("WANDPED", new ItemStack("WAND_RECHARGE_PEDESTAL()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.AURA, 10).addAll(
                Aspects.MAGIC, 15).addAll(Aspects.EXCHANGE, 15), new ItemStack("ARCANE_PEDESTAL()"), new ItemStack[]{new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.DIAMOND"), new ItemStack("PRIMAL_CHARM()", 1), new ItemStack("Items.DIAMOND")}));
        ConfigResearch.recipes.put("WandPedFocus", InfusionRecipe.addInfusionCraftingRecipe("WANDPEDFOC", new ItemStack("COMPOUND_RECHARGE_FOCUS()"), 4, (new LinkedHashAspectList<>()).addAll(
                Aspects.ORDER, 10).addAll(Aspects.MAGIC, 15).addAll(Aspects.EXCHANGE, 10), new ItemStack("Items.COMPARATOR"), new ItemStack[]{new ItemStack("EARTH_SHARD()"), new ItemStack("ESSENTIA_FILTER()"), new ItemStack("EARTH_SHARD()"), new ItemStack("ESSENTIA_FILTER()"), new ItemStack("EARTH_SHARD()"), new ItemStack("ESSENTIA_FILTER()"), new ItemStack("EARTH_SHARD()"), new ItemStack("ESSENTIA_FILTER()")}));
        ConfigResearch.recipes.put("NodeStabilizerAdv", InfusionRecipe.addInfusionCraftingRecipe("NODESTABILIZERADV", new ItemStack("ADVANCED_NODE_STABILIZER()"), 10, (new LinkedHashAspectList<>()).addAll(
                Aspects.AURA, 32).addAll(Aspects.MAGIC, 16).addAll(
                Aspects.ORDER, 16).addAll(Aspects.ENERGY, 16), new ItemStack("NODE_STABILIZER()"), new ItemStack[]{new ItemStack("NITOR()"), new ItemStack("Items.REDSTONE_BLOCK"), new ItemStack("ALUMENTUM()"), new ItemStack("Items.REDSTONE_BLOCK"), new ItemStack("NITOR()"), new ItemStack("Items.REDSTONE_BLOCK"), new ItemStack("ALUMENTUM()"), new ItemStack("Items.REDSTONE_BLOCK")}));
        ConfigResearch.recipes.put("JarBrain", InfusionRecipe.addInfusionCraftingRecipe("JARBRAIN", new ItemStack("BRAIN_JAR()"), 4, (new LinkedHashAspectList<>()).addAll(
                Aspects.MIND, 10).addAll(Aspects.SENSES, 10).addAll(Aspects.UNDEAD, 20), new ItemStack("ESSENTIA_JAR"), new ItemStack[]{new ItemStack("ZOMBIE_BRAIN()"), new ItemStack("Items.SPIDER_EYE"), new ItemStack("Items.WATER_BUCKET"), new ItemStack("Items.SPIDER_EYE")}));
        ConfigResearch.recipes.put("HoverHarness", InfusionRecipe.addInfusionCraftingRecipe("HOVERHARNESS", new ItemStack("THAUMOSTATIC_HARNESS()"), 6, (new LinkedHashAspectList<>()).addAll(
                Aspects.FLIGHT, 32).addAll(Aspects.ENERGY, 32).addAll(Aspects.MECHANISM, 32).addAll(Aspects.TRAVEL, 16), new ItemStack("Items.LEATHER_CHESTPLATE"), new ItemStack[]{new ItemStack("AIR_SHARD()"), new ItemStack("AIR_SHARD()"), new ItemStack("GREATWOOD_PLANKS()"), new ItemStack("GREATWOOD_PLANKS()"), new ItemStack("Items.COMPARATOR"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.IRON_INGOT"), new ItemStack("Items.IRON_INGOT")}));
        ConfigResearch.recipes.put("HoverGirdle", InfusionRecipe.addInfusionCraftingRecipe("HOVERGIRDLE", new ItemStack("HOVER_GIRDLE()"), 8, (new LinkedHashAspectList<>()).addAll(
                Aspects.FLIGHT, 16).addAll(Aspects.ENERGY, 32).addAll(Aspects.AIR, 32).addAll(Aspects.TRAVEL, 16), new ItemStack("MUNDANE_BELT()"), new ItemStack[]{new ItemStack("AIR_SHARD()"), new ItemStack("Items.FEATHER"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("EARTH_SHARD()"), new ItemStack("Items.FEATHER"), new ItemStack("Items.GOLD_INGOT")}));
        ConfigResearch.recipes.put("VisAmulet", InfusionRecipe.addInfusionCraftingRecipe("VISAMULET", new ItemStack("REINFORCED_VIS_AMULET()"), 6, (new LinkedHashAspectList<>()).addAll(
                Aspects.AURA, 24).addAll(
                Aspects.ENERGY, 64).addAll(Aspects.MAGIC, 64).addAll(Aspects.VOID, 24), new ItemStack("MUNDANE_AMULET()"), new ItemStack[]{new ItemStack("PRIMAL_CHARM()", 1), new ItemStack("MIXED_CRYSTAL_CLUSTER()"), new ItemStack("MIXED_CRYSTAL_CLUSTER()"), new ItemStack("PRIMAL_CHARM()", 1), new ItemStack("MIXED_CRYSTAL_CLUSTER()"), new ItemStack("MIXED_CRYSTAL_CLUSTER()")}));
        ConfigResearch.recipes.put("RunicAmulet", InfusionRecipe.addInfusionCraftingRecipe("RUNICARMOR", new ItemStack("RUNIC_AMULET()"), 4, (new LinkedHashAspectList<>()).addAll(
                Aspects.ARMOR, 20).addAll(Aspects.MAGIC, 35).addAll(
                Aspects.ENERGY, 35), new ItemStack("MUNDANE_AMULET()"), new ItemStack[]{new ItemStack("PRIMAL_CHARM()", 1), new ItemStack("AMBER_GEM()"), new ItemStack("ENCHANTED_FABRIC()"), new ItemStack("NITOR()"), new ItemStack("NITOR()"), new ItemStack("INK_WELL()")}));
        ConfigResearch.recipes.put("RunicAmuletEmergency", InfusionRecipe.addInfusionCraftingRecipe("RUNICEMERGENCY", new ItemStack("EMERGENCY_RUNIC_AMULET()"), 7, (new LinkedHashAspectList<>()).addAll(
                Aspects.ARMOR, 20).addAll(Aspects.MAGIC, 35).addAll(
                Aspects.EARTH, 32).addAll(Aspects.VOID, 32), new ItemStack("RUNIC_AMULET()"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("EARTH_SHARD()"), new ItemStack("EARTH_SHARD()"), new ItemStack("Items.POTIONITEM", 1, 8233), new ItemStack("EARTH_SHARD()"), new ItemStack("EARTH_SHARD()")}));
        ConfigResearch.recipes.put("RunicRing", InfusionRecipe.addInfusionCraftingRecipe("RUNICARMOR", new ItemStack("RUNIC_SHIELD_RING()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.ARMOR, 10).addAll(Aspects.MAGIC, 25).addAll(
                Aspects.ENERGY, 25), new ItemStack("MUNDANE_RING()"), new ItemStack[]{new ItemStack("PRIMAL_CHARM()", 1), new ItemStack("AMBER_GEM()"), new ItemStack("ENCHANTED_FABRIC()"), new ItemStack("NITOR()"), new ItemStack("INK_WELL()")}));
        ConfigResearch.recipes.put("RunicRingCharged", InfusionRecipe.addInfusionCraftingRecipe("RUNICCHARGED", new ItemStack("CHARGED_RUNIC_SHIELD_RING()"), 6, (new LinkedHashAspectList<>()).addAll(
                Aspects.ARMOR, 16).addAll(Aspects.MAGIC, 16).addAll(
                Aspects.ENERGY, 64), new ItemStack("RUNIC_SHIELD_RING()"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("FIRE_SHARD()"), new ItemStack("FIRE_SHARD()"), new ItemStack("Items.POTIONITEM", 1, 8226), new ItemStack("FIRE_SHARD()"), new ItemStack("FIRE_SHARD()")}));
        ConfigResearch.recipes.put("RunicRingHealing", InfusionRecipe.addInfusionCraftingRecipe("RUNICHEALING", new ItemStack("REVITALIZING_RUNIC_SHIELD_RING()"), 6, (new LinkedHashAspectList<>()).addAll(
                Aspects.ARMOR, 16).addAll(Aspects.MAGIC, 16).addAll(
                Aspects.WATER, 32).addAll(Aspects.HEAL, 32), new ItemStack("RUNIC_SHIELD_RING()"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("WATER_SHARD()"), new ItemStack("WATER_SHARD()"), new ItemStack("Items.POTIONITEM", 1, 8257), new ItemStack("WATER_SHARD()"), new ItemStack("WATER_SHARD()")}));
        ConfigResearch.recipes.put("RunicGirdle", InfusionRecipe.addInfusionCraftingRecipe("RUNICARMOR", new ItemStack("RUNIC_GIRDLE()"), 4, (new LinkedHashAspectList<>()).addAll(
                Aspects.ARMOR, 30).addAll(Aspects.MAGIC, 50).addAll(
                Aspects.ENERGY, 50), new ItemStack("MUNDANE_BELT()"), new ItemStack[]{new ItemStack("PRIMAL_CHARM()", 1), new ItemStack("AMBER_GEM()"), new ItemStack("ENCHANTED_FABRIC()"), new ItemStack("NITOR()"), new ItemStack("NITOR()"), new ItemStack("NITOR()"), new ItemStack("INK_WELL()")}));
        ConfigResearch.recipes.put("RunicGirdleKinetic", InfusionRecipe.addInfusionCraftingRecipe("RUNICKINETIC", new ItemStack("KINETIC_RUNIC_GIRDLE()"), 7, (new LinkedHashAspectList<>()).addAll(
                Aspects.ARMOR, 33).addAll(Aspects.MAGIC, 55).addAll(
                Aspects.AIR, 64), new ItemStack("RUNIC_GIRDLE()"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("AIR_SHARD()"), new ItemStack("AIR_SHARD()"), new ItemStack("Items.POTIONITEM", 1, 16428), new ItemStack("AIR_SHARD()"), new ItemStack("AIR_SHARD()")}));
        ConfigResearch.recipes.put("RunicGirdleKinetic_2", InfusionRecipe.addInfusionCraftingRecipe("RUNICKINETIC", new ItemStack("KINETIC_RUNIC_GIRDLE()"), 7, (new LinkedHashAspectList<>()).addAll(
                Aspects.ARMOR, 33).addAll(Aspects.MAGIC, 55).addAll(
                Aspects.AIR, 64), new ItemStack("RUNIC_GIRDLE()"), new ItemStack[]{new ItemStack("BALANCE_SHARD()"), new ItemStack("AIR_SHARD()"), new ItemStack("AIR_SHARD()"), new ItemStack("Items.POTIONITEM", 1, 24620), new ItemStack("AIR_SHARD()"), new ItemStack("AIR_SHARD()")}));
        
        if (true) {
            ConfigResearch.recipes.put("Mirror", InfusionRecipe.addInfusionCraftingRecipe("MIRROR", new ItemStack("MIRROR()"), 1, (new LinkedHashAspectList<>()).addAll(
                    Aspects.TRAVEL, 8).addAll(Aspects.DARKNESS, 8).addAll(Aspects.EXCHANGE, 8), new ItemStack("MIRRORED_GLASS()", 1), new ItemStack[]{new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.ENDER_PEARL")}));
            ConfigResearch.recipes.put("MirrorHand", InfusionRecipe.addInfusionCraftingRecipe("MIRRORHAND", new ItemStack("HAND_MIRROR()"), 5, (new LinkedHashAspectList<>()).addAll(
                    Aspects.TOOL, 16).addAll(
                    Aspects.TRAVEL, 16), new ItemStack("MIRROR()"), new ItemStack[]{new ItemStack("Items.STICK"), new ItemStack("Items.COMPASS"), new ItemStack("Items.MAP")}));
            ConfigResearch.recipes.put("MirrorEssentia", InfusionRecipe.addInfusionCraftingRecipe("MIRRORESSENTIA", new ItemStack("ESSENTIA_MIRROR()"), 2, (new LinkedHashAspectList<>()).addAll(
                    Aspects.TRAVEL, 8).addAll(Aspects.WATER, 8).addAll(Aspects.EXCHANGE, 8), new ItemStack("MIRRORED_GLASS()", 1), new ItemStack[]{new ItemStack("Items.IRON_INGOT"), new ItemStack("Items.IRON_INGOT"), new ItemStack("Items.IRON_INGOT"), new ItemStack("Items.ENDER_PEARL")}));
        }

        ConfigResearch.recipes.put("ElementalAxe", InfusionRecipe.addInfusionCraftingRecipe("ELEMENTALAXE", new ItemStack("ELEMENTAL_AXE()"), 1, (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 16).addAll(Aspects.TREE, 8), new ItemStack("THAUMIUM_AXE()"), new ItemStack[]{new ItemStack("WATER_SHARD()"), new ItemStack("WATER_SHARD()"), new ItemStack("Items.DIAMOND"), new ItemStack("GREATWOOD_LOG()")}));
        ConfigResearch.recipes.put("ElementalPick", InfusionRecipe.addInfusionCraftingRecipe("ELEMENTALPICK", new ItemStack("ELEMENTAL_PICK()"), 1, (new LinkedHashAspectList<>()).addAll(
                Aspects.FIRE, 8).addAll(Aspects.MINE, 8).addAll(Aspects.SENSES, 8), new ItemStack("THAUMIUM_PICK()"), new ItemStack[]{new ItemStack("FIRE_SHARD()"), new ItemStack("FIRE_SHARD()"), new ItemStack("Items.DIAMOND"), new ItemStack("GREATWOOD_LOG()")}));
        ConfigResearch.recipes.put("ElementalSword", InfusionRecipe.addInfusionCraftingRecipe("ELEMENTALSWORD", new ItemStack("ELEMENTAL_SWORD()"), 1, (new LinkedHashAspectList<>()).addAll(
                Aspects.AIR, 8).addAll(Aspects.MOTION, 8).addAll(Aspects.ENERGY, 8), new ItemStack("THAUMIUM_SWORD()"), new ItemStack[]{new ItemStack("AIR_SHARD()"), new ItemStack("AIR_SHARD()"), new ItemStack("Items.DIAMOND"), new ItemStack("GREATWOOD_LOG()")}));
        ConfigResearch.recipes.put("ElementalShovel", InfusionRecipe.addInfusionCraftingRecipe("ELEMENTALSHOVEL", new ItemStack("ELEMENTAL_SHOVEL()"), 1, (new LinkedHashAspectList<>()).addAll(
                Aspects.EARTH, 16).addAll(Aspects.CRAFT, 8), new ItemStack("THAUMIUM_SHOVEL()"), new ItemStack[]{new ItemStack("EARTH_SHARD()"), new ItemStack("EARTH_SHARD()"), new ItemStack("Items.DIAMOND"), new ItemStack("GREATWOOD_LOG()")}));
        ConfigResearch.recipes.put("ElementalHoe", InfusionRecipe.addInfusionCraftingRecipe("ELEMENTALHOE", new ItemStack("ELEMENTAL_HOE()"), 1, (new LinkedHashAspectList<>()).addAll(
                Aspects.HARVEST, 8).addAll(Aspects.PLANT, 8).addAll(
                Aspects.EARTH, 8), new ItemStack("THAUMIUM_HOE()"), new ItemStack[]{new ItemStack("ORDER_SHARD()"), new ItemStack("ENTROPY_SHARD()"), new ItemStack("Items.DIAMOND"), new ItemStack("GREATWOOD_LOG()")}));
        ConfigResearch.recipes.put("BootsTraveller", InfusionRecipe.addInfusionCraftingRecipe("BOOTSTRAVELLER", new ItemStack("TRAVELLER_BOOTS()"), 1, (new LinkedHashAspectList<>()).addAll(
                Aspects.FLIGHT, 25).addAll(Aspects.TRAVEL, 25), new ItemStack("Items.LEATHER_BOOTS"), new ItemStack[]{new ItemStack("AIR_SHARD()"), new ItemStack("AIR_SHARD()"), new ItemStack("ENCHANTED_FABRIC()"), new ItemStack("ENCHANTED_FABRIC()"), new ItemStack("Items.FEATHER"), new ItemStack("Items.FISH", 1, 32767)}));
        ConfigResearch.recipes.put("CoreAlchemy", InfusionRecipe.addInfusionCraftingRecipe("COREALCHEMY", new ItemStack("ESSENTIA_GOLEM_CORE()"), 2, (new LinkedHashAspectList<>()).addAll(
                Aspects.MAGIC, 15).addAll(
                Aspects.WATER, 15).addAll(Aspects.MOTION, 15), new ItemStack("LIQUID_GOLEM_CORE()"), new ItemStack[]{new ItemStack("ESSENTIA_JAR"), new ItemStack("Items.POTIONITEM"), new ItemStack("Items.POTIONITEM"), new ItemStack("Items.POTIONITEM")}));
        ConfigResearch.recipes.put("CoreSorting", InfusionRecipe.addInfusionCraftingRecipe("CORESORTING", new ItemStack("SORT_GOLEM_CORE()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.VOID, 16).addAll(Aspects.EXCHANGE, 16).addAll(Aspects.HUNGER, 16).addAll(Aspects.GREED, 16), new ItemStack("ZOMBIE_BRAIN()"), new ItemStack[]{new ItemStack("FILL_GOLEM_CORE()"), new ItemStack("Items.COMPARATOR"), new ItemStack("EMPTY_GOLEM_CORE()"), new ItemStack("Items.PAPER")}));
        ConfigResearch.recipes.put("CoreLumber", InfusionRecipe.addInfusionCraftingRecipe("CORELUMBER", new ItemStack("HARVEST_GOLEM_CORE()"), 2, (new LinkedHashAspectList<>()).addAll(
                Aspects.TOOL, 16).addAll(Aspects.TREE, 16).addAll(Aspects.HARVEST, 16), new ItemStack("HARVEST_GOLEM_CORE()"), new ItemStack[]{new ItemStack("ELEMENTAL_AXE()"), new ItemStack("Items.IRON_AXE"), new ItemStack("Items.IRON_AXE"), new ItemStack("Items.IRON_AXE")}));
        ConfigResearch.recipes.put("CoreFishing", InfusionRecipe.addInfusionCraftingRecipe("COREFISHING", new ItemStack("FISHING_GOLEM_CORE()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 16).addAll(Aspects.HARVEST, 16).addAll(Aspects.BEAST, 16), new ItemStack("HARVEST_GOLEM_CORE()"), new ItemStack[]{new ItemStack("Items.FISHING_ROD"), new ItemStack("Items.FISH", 1, 0), new ItemStack("Items.FISH", 1, 3), new ItemStack("Items.FISH", 1, 1)}));
        ConfigResearch.recipes.put("CoreUse", InfusionRecipe.addInfusionCraftingRecipe("COREUSE", new ItemStack("USE_GOLEM_CORE()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.TOOL, 20).addAll(Aspects.MECHANISM, 20).addAll(Aspects.MAN, 20), new ItemStack("EMPTY_GOLEM_CORE()"), new ItemStack[]{new ItemStack("Items.COMPARATOR"), new ItemStack("Items.FLINT_AND_STEEL"), new ItemStack("Items.SHEARS"), new ItemStack("Items.LEVER")}));
        ConfigResearch.recipes.put("ArcaneBore", InfusionRecipe.addInfusionCraftingRecipe("ARCANEBORE", new ItemStack("ARCANE_BORE()"), 4, (new LinkedHashAspectList<>()).addAll(
                Aspects.ENERGY, 16).addAll(Aspects.MINE, 32).addAll(Aspects.MECHANISM, 32).addAll(Aspects.VOID, 16).addAll(
                Aspects.MOTION, 16), new ItemStack("Items.PISTON"), new ItemStack[]{new ItemStack("GREATWOOD_PLANKS()"), new ItemStack("GREATWOOD_PLANKS()"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.DIAMOND_PICKAXE"), new ItemStack("Items.DIAMOND_SHOVEL"), new ItemStack("AIR_SHARD()"), new ItemStack("EARTH_SHARD()")}));
        ConfigResearch.recipes.put("TravelTrunk", InfusionRecipe.addInfusionCraftingRecipe("TRAVELTRUNK", new ItemStack("TRAVELING_TRUNK()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.MOTION, 4).addAll(Aspects.SOUL, 4).addAll(Aspects.TRAVEL, 4).addAll(Aspects.VOID, 16), new ItemStack("HUNGRY_CHEST()"), new ItemStack[]{new ItemStack("Items.IRON_INGOT"), new ItemStack("GREATWOOD_PLANKS()"), new ItemStack("WOOD_GOLEM()"), new ItemStack("GREATWOOD_PLANKS()")}));
        ConfigResearch.recipes.put("LampGrowth", InfusionRecipe.addInfusionCraftingRecipe("LAMPGROWTH", new ItemStack("GROWTH_ARCANE_LAMP()"), 4, (new LinkedHashAspectList<>()).addAll(
                Aspects.PLANT, 16).addAll(
                Aspects.LIGHT, 8).addAll(Aspects.LIFE, 16), new ItemStack("ARCANE_LAMP()"), new ItemStack[]{new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.DYE", 1, 15), new ItemStack("EARTH_SHARD()"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.DYE", 1, 15), new ItemStack("EARTH_SHARD()")}));
        ConfigResearch.recipes.put("LampFertility", InfusionRecipe.addInfusionCraftingRecipe("LAMPFERTILITY", new ItemStack("FERTILITY_ARCANE_LAMP()"), 4, (new LinkedHashAspectList<>()).addAll(
                Aspects.BEAST, 16).addAll(
                Aspects.LIFE, 16).addAll(Aspects.LIGHT, 8), new ItemStack("ARCANE_LAMP()"), new ItemStack[]{new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.WHEAT"), new ItemStack("FIRE_SHARD()"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.CARROT"), new ItemStack("FIRE_SHARD()")}));
        ConfigResearch.recipes.put("ThaumiumFortressHelm", InfusionRecipe.addInfusionCraftingRecipe("ARMORFORTRESS", new ItemStack("THAUMIUM_FORTRESS_HELMET()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.METAL, 24).addAll(Aspects.ARMOR, 16).addAll(Aspects.MAGIC, 16), new ItemStack("THAUMIUM_HELMET()"), new ItemStack[]{new ItemStack("THAUMIUM_INGOT()"), new ItemStack("THAUMIUM_INGOT()"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.EMERALD")}));
        ConfigResearch.recipes.put("ThaumiumFortressChest", InfusionRecipe.addInfusionCraftingRecipe("ARMORFORTRESS", new ItemStack("THAUMIUM_FORTRESS_CHESTPLATE()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.METAL, 24).addAll(Aspects.ARMOR, 24).addAll(Aspects.MAGIC, 16), new ItemStack("THAUMIUM_CHESTPLATE()"), new ItemStack[]{new ItemStack("THAUMIUM_INGOT()"), new ItemStack("THAUMIUM_INGOT()"), new ItemStack("THAUMIUM_INGOT()"), new ItemStack("THAUMIUM_INGOT()"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.LEATHER")}));
        ConfigResearch.recipes.put("ThaumiumFortressLegs", InfusionRecipe.addInfusionCraftingRecipe("ARMORFORTRESS", new ItemStack("THAUMIUM_FORTRESS_LEGS()"), 3, (new LinkedHashAspectList<>()).addAll(
                Aspects.METAL, 24).addAll(Aspects.ARMOR, 20).addAll(Aspects.MAGIC, 16), new ItemStack("THAUMIUM_LEGS()"), new ItemStack[]{new ItemStack("THAUMIUM_INGOT()"), new ItemStack("THAUMIUM_INGOT()"), new ItemStack("THAUMIUM_INGOT()"), new ItemStack("Items.GOLD_INGOT"), new ItemStack("Items.LEATHER")}));
        ConfigResearch.recipes.put("VoidRobeHelm", InfusionRecipe.addInfusionCraftingRecipe("ARMORVOIDFORTRESS", new ItemStack("VOID_ROBE_HELMET()"), 6,
                (new LinkedHashAspectList<>()).addAll(
                Aspects.METAL, 16).addAll(Aspects.SENSES, 16).addAll(Aspects.ARMOR, 16).addAll(Aspects.CLOTH, 16).addAll(
                Aspects.MAGIC, 16).addAll(
                Aspects.ELDRITCH, 16).addAll(Aspects.VOID, 16),
                new ItemStack("VOID_HELMET()"), new ItemStack[]{new ItemStack("Items.GOGGLES"), new ItemStack("ENCHANTED_FABRIC()"), new ItemStack("ENCHANTED_FABRIC()"), new ItemStack("SALIS_MUNDUS()", 1), new ItemStack("ENCHANTED_FABRIC()"), new ItemStack("ENCHANTED_FABRIC()")}));
        ConfigResearch.recipes.put("VoidRobeChest", InfusionRecipe.addInfusionCraftingRecipe("ARMORVOIDFORTRESS", new ItemStack("VOID_ROBE_CHESTPLATE()"), 6, (new LinkedHashAspectList<>()).addAll(
                Aspects.METAL, 24).addAll(Aspects.ARMOR, 24).addAll(Aspects.CLOTH, 24).addAll(Aspects.MAGIC, 16).addAll(
                Aspects.ELDRITCH, 16).addAll(Aspects.VOID, 24), new ItemStack("VOID_CHESTPLATE()"), new ItemStack[]{new ItemStack("ROBE_CHESTPLATE()"), new ItemStack("VOID_INGOT()",1), new ItemStack("THAUMIUM_INGOT()"), new ItemStack("SALIS_MUNDUS()", 1), new ItemStack("ENCHANTED_FABRIC()"), new ItemStack("Items.LEATHER")}));
        ConfigResearch.recipes.put("VoidRobeLegs", InfusionRecipe.addInfusionCraftingRecipe("ARMORVOIDFORTRESS", new ItemStack("VOID_ROBE_LEGS()"), 6, (new LinkedHashAspectList<>()).addAll(
                Aspects.METAL, 20).addAll(Aspects.ARMOR, 20).addAll(Aspects.CLOTH, 20).addAll(Aspects.MAGIC, 16).addAll(
                Aspects.ELDRITCH, 16).addAll(Aspects.VOID, 20), new ItemStack("VOID_LEGS()"), new ItemStack[]{new ItemStack("ROBE_LEGS()"), new ItemStack("VOID_INGOT()",1), new ItemStack("THAUMIUM_INGOT()"), new ItemStack("SALIS_MUNDUS()", 1), new ItemStack("ENCHANTED_FABRIC()"), new ItemStack("Items.LEATHER")}));
//        GameRegistry.addRecipe(new RecipesVoidRobeArmorDyes());
        ConfigResearch.recipes.put("MaskGrinningDevil", InfusionRecipe.addInfusionCraftingRecipe("MASKGRINNINGDEVIL", new ItemStack("GRINNING_DEVIL_MASK()"), 8, (new LinkedHashAspectList<>()).addAll(
                Aspects.MIND, 64).addAll(
                Aspects.HEAL, 64).addAll(Aspects.ARMOR, 16), new ItemStack("THAUMIUM_FORTRESS_HELMET()"), new ItemStack[]{new ItemStack("Items.DYE", 1, 0), new ItemStack("Items.IRON_INGOT"), new ItemStack("Items.LEATHER"), new ItemStack("SHIMMER_LEAF()"), new ItemStack("ZOMBIE_BRAIN()"), new ItemStack("Items.IRON_INGOT")}));
        ConfigResearch.recipes.put("MaskAngryGhost", InfusionRecipe.addInfusionCraftingRecipe("MASKANGRYGHOST", new ItemStack("ANGRY_GHOST_MASK()"), 8, (new LinkedHashAspectList<>()).addAll(
                Aspects.ENTROPY, 64).addAll(Aspects.DEATH, 64).addAll(Aspects.ARMOR, 16), new ItemStack("THAUMIUM_FORTRESS_HELMET()"), new ItemStack[]{new ItemStack("Items.DYE", 1, 15), new ItemStack("Items.IRON_INGOT"), new ItemStack("Items.LEATHER"), new ItemStack("Items.POISONOUS_POTATO"), new ItemStack("Items.SKULL", 1, 1), new ItemStack("Items.IRON_INGOT")}));
        ConfigResearch.recipes.put("MaskSippingFiend", InfusionRecipe.addInfusionCraftingRecipe("MASKSIPPINGFIEND", new ItemStack("SIPPING_FIEND_MASK()"), 8, (new LinkedHashAspectList<>()).addAll(
                Aspects.UNDEAD, 64).addAll(
                Aspects.LIFE, 64).addAll(Aspects.ARMOR, 16), new ItemStack("THAUMIUM_FORTRESS_HELMET()"), new ItemStack[]{new ItemStack("Items.DYE", 1, 1), new ItemStack("Items.IRON_INGOT"), new ItemStack("Items.LEATHER"), new ItemStack("Items.GHAST_TEAR"), new ItemStack("Items.MILK_BUCKET"), new ItemStack("Items.IRON_INGOT")}));
        ConfigResearch.recipes.put("SanityCheck", InfusionRecipe.addInfusionCraftingRecipe("SANITYCHECK", new ItemStack("SANITY_CHECKER()"), 4, (new LinkedHashAspectList<>()).addAll(
                Aspects.MIND, 24).addAll(Aspects.SENSES, 24).addAll(
                Aspects.ELDRITCH, 8), new ItemStack("THAUMOMETER()"), new ItemStack[]{new ItemStack("MIRRORED_GLASS()", 1), new ItemStack("ZOMBIE_BRAIN()"), new ItemStack("Items.DIAMOND")}));
        ConfigResearch.recipes.put("EssentiaReservoir", InfusionRecipe.addInfusionCraftingRecipe("ESSENTIARESERVOIR", new ItemStack("ESSENTIA_RESERVOIR()"), 6, (new LinkedHashAspectList<>()).addAll(
                Aspects.WATER, 8).addAll(Aspects.VOID, 8).addAll(Aspects.MAGIC, 8).addAll(Aspects.EXCHANGE, 8), new ItemStack("ESSENTIA_BUFFER()"), new ItemStack[]{new ItemStack("VOID_INGOT()",1), new ItemStack("ESSENTIA_JAR"), new ItemStack("ESSENTIA_JAR"), new ItemStack("VOID_INGOT()",1), new ItemStack("ESSENTIA_JAR"), new ItemStack("ESSENTIA_JAR")}));
        ConfigResearch.recipes.put("SinStone", InfusionRecipe.addInfusionCraftingRecipe("SINSTONE", new ItemStack("COMPASS_STONE()"), 5, (new LinkedHashAspectList<>()).addAll(
                Aspects.SENSES, 8).addAll(
                Aspects.DARKNESS, 8).addAll(Aspects.ELDRITCH, 8).addAll(Aspects.AURA, 8), new ItemStack("Items.FLINT"), new ItemStack[]{new ItemStack("NITOR()"), new ItemStack("ORDER_SHARD()"), new ItemStack("KNOWLEDGE_FRAGMENT()"), new ItemStack("ENTROPY_SHARD()")}));
        ConfigResearch.recipes.put("PrimalCrusher", InfusionRecipe.addInfusionCraftingRecipe("PRIMALCRUSHER", new ItemStack("PRIMAL_CRUSHER()"), 6, (new LinkedHashAspectList<>()).addAll(
                Aspects.MINE, 24).addAll(Aspects.TOOL, 24).addAll(
                Aspects.ENTROPY, 16).addAll(Aspects.VOID, 16).addAll(Aspects.WEAPON, 16).addAll(Aspects.ELDRITCH, 16).addAll(
                Aspects.GREED, 16), new ItemStack("PRIME_PEARL()"), new ItemStack[]{new ItemStack("PRIMAL_CHARM()", 1), new ItemStack("VOID_PICK()"), new ItemStack("VOID_SHOVEL()"), new ItemStack("PRIMAL_CHARM()", 1), new ItemStack("ELEMENTAL_PICK()"), new ItemStack("ELEMENTAL_SHOVEL()")}));
        ConfigResearch.recipes.put("EldritchEye", InfusionRecipe.addInfusionCraftingRecipe("OCULUS", new ItemStack("ELDRITCH_EYE()"), 5, (new LinkedHashAspectList<>()).addAll(
                Aspects.ELDRITCH, 64).addAll(Aspects.VOID, 16).addAll(Aspects.DARKNESS, 16).addAll(Aspects.TRAVEL, 16), new ItemStack("Items.ENDER_EYE"), new ItemStack[]{new ItemStack("VOID_SEED()", 1), new ItemStack("Items.GOLD_INGOT")}));
    }
}