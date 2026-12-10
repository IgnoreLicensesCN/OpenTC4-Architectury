package fake.linearity;

import fake.linearity.fakeaspects.Aspect;
import fake.linearity.fakeaspects.AspectResourceLocation;
import fake.linearity.fakeaspects.Aspects;
import fake.linearity.fakeaspects.aspectlists.AspectList;
import fake.linearity.fakeaspects.aspectlists.baseimpl.LinkedHashAspectList;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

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
        public static final Map<String,InfusionEnchantmentRecipe> recipes = new LinkedHashMap<>();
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
    public record InfusionEnchantmentRecipe(
            String researchName,
            List<ItemStack> components,
            String enchantment,
            AspectList<Aspect> basicCostAspects,
            @Nullable String research,
            int instability
//            ,
//            int recipeXP
    ){}
    public interface InfusionRecipe {
        static SimpleInfusionRecipe addInfusionCraftingRecipe(String researchName,ItemStack result,int instability,AspectList<Aspect> essentiaRequired,ItemStack centralStack,ItemStack[] ingredients){
            return new SimpleInfusionRecipe(researchName, result, instability, essentiaRequired, centralStack, ingredients);
        }
        static InfusionEnchantmentRecipe addInfusionEnchantmentRecipe(String researchName,String enchantment,int instability,AspectList<Aspect> cost,ItemStack[] components){
            return new InfusionEnchantmentRecipe(researchName, Arrays.stream(components).toList(),enchantment,cost,"INFUSION_ENCHANTMENT",instability);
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
//        initializeInfusionRecipes();
//        for(var entry:ConfigResearch.recipes.entrySet()){
//            var r = entry.getValue();
//            var ingredientsString = new StringBuilder("List.of(");
//            Arrays.stream(r.ingredients).map(ItemStack::toItemMatcherString).forEach(i -> ingredientsString.append(i).append(", "));
//            ingredientsString.setLength(ingredientsString.length() - 2);
//            ingredientsString.append(")");
//            System.out.println("new SimpleInfusionRecipe(\n" +
//                    "    InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,\""+entry.getKey().replaceAll("(?<!^)[A-Z]", "_$0").toLowerCase()+"\"),\n" +
//                    "    " + r.centralStack.toItemMatcherString() + ",\n" +
//                    "    " + ingredientsString + ",\n" +
//                    "    " + r.result + ",\n" +
//                    "    " + r.essentiaRequired + ",\n" +
//                    "    ThaumcraftResearches."+r.researchName + ",\n" +
//                    "    " + r.instability + ");"
//            );
//        }
        initializeInfusionEnchantmentRecipes();
        for(var entry:ConfigResearch.recipes.entrySet()){
            var r = entry.getValue();
            var ingredientsString = new StringBuilder("List.of(");
            r.components.stream().map(ItemStack::toItemMatcherString).forEach(i -> ingredientsString.append(i).append(", "));
            ingredientsString.setLength(ingredientsString.length() - 2);
            ingredientsString.append(")");
            System.out.println("new SimpleInfusionRecipe(\n" +
                    "    InfusionRecipeResourceLocation.of(OpenTC4.MOD_ID,\"infusion_enchantment_"+r.enchantment.replace("ThaumcraftEnchantmentInstances.","").replace("()","").replace("ENCHANTMENT","").toLowerCase(Locale.ROOT)+"\"),\n" +
                    "    " + ingredientsString + ",\n" +
                    "    " + r.enchantment + ",\n" +
                    "    " + r.basicCostAspects + ",\n" +
                    "    ThaumcraftResearches."+r.researchName + ",\n" +
                    "    " + r.instability + ");"
            );
        }
    }
    private static void initializeInfusionEnchantmentRecipes() {
    ConfigResearch.recipes.put("InfEnchRepair", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "ThaumcraftEnchantmentInstances.REPAIR()", 4, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 8).addAll(Aspects.CRAFT, 10).addAll(Aspects.ORDER, 10), new ItemStack[]{new ItemStack("Items.ANVIL"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnchHaste", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "ThaumcraftEnchantmentInstances.HASTE()", 3, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.TRAVEL, 8).addAll(Aspects.FLIGHT, 8), new ItemStack[]{new ItemStack("ThaumcraftItemInstances.NITOR()"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch0", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.PROTECTION", 1, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.ARMOR, 8), new ItemStack[]{new ItemStack("Items.IRON_INGOT"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch1", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.FIRE_PROTECTION", 1, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.ARMOR, 4).addAll(Aspects.FIRE, 4), new ItemStack[]{new ItemStack("Items.IRON_INGOT"), new ItemStack("Items.MAGMA_CREAM"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch2", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.BLAST_PROTECTION", 1, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.ARMOR, 4).addAll(Aspects.ENTROPY, 4), new ItemStack[]{new ItemStack("Items.IRON_INGOT"), new ItemStack("Items.GUNPOWDER"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch3", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.PROJECTILE_PROTECTION", 1, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.ARMOR, 4).addAll(Aspects.FLIGHT, 4), new ItemStack[]{new ItemStack("Items.IRON_INGOT"), new ItemStack("Items.ARROW"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch4", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.FEATHER_FALLING", 1, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.AIR, 4).addAll(Aspects.FLIGHT, 4), new ItemStack[]{new ItemStack("Items.FEATHER"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch5", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.RESPIRATION", 2, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.AIR, 8).addAll(Aspects.WATER, 8), new ItemStack[]{new ItemStack("Items.REEDS"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch6", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.AQUA_AFFINITY", 2, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.MOTION, 8).addAll(Aspects.WATER, 8), new ItemStack[]{new ItemStack("Items.REEDS"), new ItemStack("Items.SLIME_BALL"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch7", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.THORNS", 2, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 8).addAll(Aspects.PLANT, 8), new ItemStack[]{new ItemStack("Items.DEADBUSH"), new ItemStack("Items.QUARTZ"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch8", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.SHARPNESS", 2, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 8), new ItemStack[]{new ItemStack("Items.IRON_SWORD"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch9", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.SMITE", 2, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 4).addAll(Aspects.UNDEAD, 4), new ItemStack[]{new ItemStack("Items.IRON_SWORD"), new ItemStack("Items.GLOWSTONE_DUST"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch10", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.BANE_OF_ARTHROPODS", 2, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 4).addAll(Aspects.BEAST, 4), new ItemStack[]{new ItemStack("Items.IRON_SWORD"), new ItemStack("ThaumcraftItemInstances.AMBER_GEM()"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch11", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.KNOCKBACK", 1, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 3).addAll(Aspects.MOTION, 3), new ItemStack[]{new ItemStack("Items.PISTON"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch12", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.FIRE_ASPECT", 3, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 4).addAll(Aspects.FIRE, 8), new ItemStack[]{new ItemStack("Items.IRON_SWORD"), new ItemStack("Items.BLAZE_POWDER"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch13", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.LOOTING", 3, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 4).addAll(Aspects.GREED, 8), new ItemStack[]{new ItemStack("Items.IRON_SWORD"), new ItemStack("Items.DIAMOND"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch14", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.EFFICIENCY", 2, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.TOOL, 4).addAll(Aspects.ORDER, 4), new ItemStack[]{new ItemStack("Items.IRON_PICKAXE"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch15", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.SILK_TOUCH", 5, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 16).addAll(Aspects.TOOL, 16).addAll(Aspects.ORDER, 16).addAll(Aspects.HARVEST, 16).addAll(
            Aspects.MINE, 16), new ItemStack[]{new ItemStack("Items.IRON_PICKAXE"), new ItemStack("Items.WEB"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch16", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.UNBREAKING", 2, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.TOOL, 4).addAll(Aspects.ORDER, 8), new ItemStack[]{new ItemStack("Items.IRON_PICKAXE"), new ItemStack("Items.OBSIDIAN"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch17", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.FORTUNE", 3, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.TOOL, 4).addAll(Aspects.GREED, 8), new ItemStack[]{new ItemStack("Items.IRON_PICKAXE"), new ItemStack("Items.DIAMOND"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch18", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.POWER", 2, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 8), new ItemStack[]{new ItemStack("Items.BOW"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch19", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.PUNCH", 2, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 3).addAll(Aspects.MOTION, 3), new ItemStack[]{new ItemStack("Items.PISTON"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch20", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.FLAME", 3, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 4).addAll(Aspects.WEAPON, 4).addAll(Aspects.FIRE, 8), new ItemStack[]{new ItemStack("Items.BOW"), new ItemStack("Items.BLAZE_POWDER"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
    ConfigResearch.recipes.put("InfEnch21", InfusionRecipe.addInfusionEnchantmentRecipe("INFUSIONENCHANTMENT", "Enchantments.INFINITY", 5, (new LinkedHashAspectList<>()).addAll(
            Aspects.MAGIC, 8).addAll(Aspects.WEAPON, 16).addAll(Aspects.VOID, 16).addAll(Aspects.EXCHANGE, 16), new ItemStack[]{new ItemStack("Items.BOW"), new ItemStack("Items.ARROW"), new ItemStack("ThaumcraftItemInstances.SALIS_MUNDUS()", 1)}));
}
}