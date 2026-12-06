package thaumcraft.common.lib.crafting;

//import com.linearity.opentc4.OpenTC4;
//import net.minecraft.core.NonNullList;
//import net.minecraft.world.Container;
//import net.minecraft.world.effect.MobEffect;
//import net.minecraft.world.effect.MobEffectInstance;
//import net.minecraft.world.effect.MobEffects;
//import net.minecraft.world.entity.player.Player;
//import net.minecraft.world.item.Item;
//import net.minecraft.world.item.ItemStack;
//import net.minecraft.world.item.PotionItem;
//import net.minecraft.world.item.ThrowablePotionItem;
//import net.minecraft.world.item.alchemy.PotionUtils;
//import net.minecraft.world.item.crafting.Ingredient;
//import net.minecraft.world.item.crafting.RecipeType;
//import org.jetbrains.annotations.Nullable;
//import tc4tweak.modules.findRecipes.FindRecipes;
//import tc4tweak.modules.objectTag.GetObjectTags;
//import thaumcraft.api.ThaumcraftApi;
//import thaumcraft.api.aspects.Aspect;
//import thaumcraft.api.aspects.aspectlists.AspectList;
//import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;
//import thaumcraft.api.aspects.Aspects;
//import thaumcraft.api.crafting.arcane.AbstractArcaneRecipe;
//import thaumcraft.api.crafting.crucible.CrucibleRecipe;
//import thaumcraft.api.crafting.infusion.InfusionRecipe;
//import thaumcraft.api.crafting.infusion.SimpleInfusionEnchantmentRecipe;
//import thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectRegistration;
//import thaumcraft.api.listeners.aspects.item.bonus.ItemBonusAspectCalculator;
//import thaumcraft.common.items.abstracts.wandabstraction.component.ICraftingCostAspectOwnerComponentItem;
//import thaumcraft.common.items.wands.wandtypes.WandCastingItem;
//import thaumcraft.common.lib.research.ResearchManager;
//
//import java.util.ArrayList;
//import java.util.Iterator;
//import java.util.List;
//import java.util.concurrent.atomic.AtomicInteger;
//import java.util.concurrent.atomic.AtomicReference;
//
//import static com.linearity.opentc4.OpenTC4.platformUtils;
//import static thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem.CENTIVIS_MULTIPLIER;

@Deprecated(forRemoval = true)
public class ThaumcraftCraftingManager {

//    @Deprecated(forRemoval = true)
//    public static CrucibleRecipe findMatchingCrucibleRecipe(String username, AspectList<Aspect> aspects, ItemStack lastDrop) {
//        int highest = Integer.MIN_VALUE;
//        CrucibleRecipe resultRecipe = null;
//
//        for (CrucibleRecipe recipe : CrucibleRecipe.getCrucibleRecipes()) {
//            ItemStack temp = lastDrop.copy();
//            temp.setCount(1);
//            if (ResearchManager.isResearchComplete(username, recipe.research) && recipe.matches(aspects, temp)) {
//                int result = recipe.aspectsRequiring.size();
//                if (result > highest) {
//                    highest = result;
//                    resultRecipe = recipe;
//                }
//            }
//        }
//
//        return resultRecipe;
//    }
//
//    @Deprecated(forRemoval = true)
//    public static ItemStack findMatchingArcaneRecipe(Container awb, Player player) {
//        AbstractArcaneRecipe recipe = FindRecipes.findArcaneRecipe(awb, player);
//        return recipe == null ? null : recipe.getCraftingResult(awb);
////      int var2 = 0;
////      ItemStack var3 = null;
////      ItemStack var4 = null;
////
////      for(int var5 = 0; var5 < 9; ++var5) {
////         ItemStack var6 = awb.getStackInSlot(var5);
////         if (var6 != null) {
////            if (var2 == 0) {
////            }
////
////            if (var2 == 1) {
////            }
////
////            ++var2;
////         }
////      }
////
////      AbstractArcaneRecipe var13 = null;
////
////      for(Object var11 : ThaumcraftApi.getCraftingRecipes()) {
////         if (var11 instanceof AbstractArcaneRecipe && ((AbstractArcaneRecipe)var11).matches(awb, player.level(), player)) {
////            var13 = (AbstractArcaneRecipe)var11;
////            break;
////         }
////      }
////
////      return var13 == null ? null : var13.getCraftingResult(awb);
//    }
//
//    @Deprecated(forRemoval = true)
//    public static AspectList<Aspect> findMatchingArcaneRecipeAspects(Container awb, Player player) {
//        AbstractArcaneRecipe recipe = FindRecipes.findArcaneRecipe(awb, player);
//        return recipe == null ? new LinkedHashAspectList<>() :
//                recipe.getCentiVisCost() == null
//                        ? recipe.getCentiVisCost(awb)
//                        : recipe.getCentiVisCost();
////      int var2 = 0;
////      ItemStack var3 = null;
////      ItemStack var4 = null;
////
////      for(int var5 = 0; var5 < 9; ++var5) {
////         ItemStack var6 = awb.getStackInSlot(var5);
////         if (var6 != null) {
////            if (var2 == 0) {
////            }
////
////            if (var2 == 1) {
////            }
////
////            ++var2;
////         }
////      }
////
////      AbstractArcaneRecipe var13 = null;
////
////      for(Object var11 : ThaumcraftApi.getCraftingRecipes()) {
////         if (var11 instanceof AbstractArcaneRecipe && ((AbstractArcaneRecipe)var11).matches(awb, player.level(), player)) {
////            var13 = (AbstractArcaneRecipe)var11;
////            break;
////         }
////      }
////
////      return var13 == null ? new LinkedTreeAspectList<>() : (var13.getAspects() != null ? var13.getAspects() : var13.getAspects(awb));
//    }
//
//    @Deprecated(forRemoval = true)
//    public static InfusionRecipe findMatchingInfusionRecipe(List<ItemStack> items, ItemStack input, Player player) {
//        InfusionRecipe var13 = null;
//
//        for (InfusionRecipe var11 : InfusionRecipe.getInfusionRecipes()) {
//            if (var11 instanceof InfusionRecipe && var11.matches(items, input, player.level(), player)) {
//                var13 = var11;
//                break;
//            }
//        }
//
//        return var13;
//    }
//
//    @Deprecated(forRemoval = true)
//    public static SimpleInfusionEnchantmentRecipe findMatchingInfusionEnchantmentRecipe(List<ItemStack> items, ItemStack input, Player player) {
//        SimpleInfusionEnchantmentRecipe var13 = null;
//
//        for (SimpleInfusionEnchantmentRecipe var11 : InfusionRecipe.getInfusionEnchantmentRecipes()) {
//            if (var11 instanceof SimpleInfusionEnchantmentRecipe && var11.matches(items, input, player.level(), player)) {
//                var13 = var11;
//                break;
//            }
//        }
//
//        return var13;
//    }
//
//    @Deprecated(forRemoval = true,since = "ItemBasicAspectGetter.getBasicAspectsServer")
//    @Nullable
//    public static AspectList<Aspect> getObjectTags(ItemStack itemstack) {
//        return GetObjectTags.getObjectTags(itemstack);
//    }
//
//    @Deprecated(forRemoval = true,since = "ItemBasicAspectGetter.getBasicAspectsServer")
//    public static AspectList<Aspect> getObjectTagsOriginal(ItemStack itemstack) {
//        Item item;
////      int meta;
//        boolean ignoresDamageFlag;
//        item = itemstack.getItem();
//
//        AspectList<Aspect> tmp = ThaumcraftApi.objectTags.get(item);
//        if (tmp == null) {
//            tmp = generateBaseAspects(item);
//        }
//
//        //TODO:Separate to wand additional aspects to API
//        if (itemstack.getItem() instanceof WandCastingItem wand) {
//            if (tmp == null) {
//                tmp = new LinkedHashAspectList<>();
//            }
//            var totalAvgAspects = 0;
//            for (var componentItem : wand.getWandComponents(itemstack)) {
//                var craftCostTotalCentiVis = 0;
//                var aspectCount = 0;
//                if (componentItem.getItem() instanceof ICraftingCostAspectOwnerComponentItem<? extends Aspect> costAspectOwner) {
//                    var aspectList = costAspectOwner.getCraftingCostCentiVis();
//                    for (var centiVisValue : aspectList.getAspectView().values()) {
//                        craftCostTotalCentiVis += centiVisValue;
//                        aspectCount += 1;
//                    }
//                }
//                totalAvgAspects += (craftCostTotalCentiVis / CENTIVIS_MULTIPLIER) / aspectCount;
//            }
//
//            tmp.mergeWithHighest(Aspects.MAGIC, (totalAvgAspects) / 2);
//            tmp.mergeWithHighest(Aspects.TOOL, (totalAvgAspects) / 3);
//        }
//
//        //TODO:Potion effect aspects to API
//        if (item instanceof PotionItem potionItem) {
//            tmp.mergeWithHighest(Aspects.WATER, 1);
//            List<MobEffectInstance> effects = PotionUtils.getMobEffects(itemstack);
//            if (!effects.isEmpty()) {
//                if (potionItem instanceof ThrowablePotionItem) {
//                    tmp.mergeWithHighest(Aspects.ENTROPY, 2);
//                }
//
//                for (MobEffectInstance var6 : effects) {
//                    tmp.mergeWithHighest(Aspects.MAGIC, (var6.getAmplifier() + 1) * 2);
//                    MobEffect effect = var6.getEffect();
//                    if (effect == MobEffects.BLINDNESS) {
//                        tmp.mergeWithHighest(Aspects.DARKNESS, (var6.getAmplifier() + 1) * 3);
//                    } else if (effect == MobEffects.CONFUSION) { // Potion.confusion
//                        tmp.mergeWithHighest(Aspects.ELDRITCH, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.DAMAGE_BOOST) { // Potion.damageBoost
//                        tmp.mergeWithHighest(Aspects.WEAPON, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.DIG_SLOWDOWN) { // Potion.digSlowdown
//                        tmp.mergeWithHighest(Aspects.TRAP, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.DIG_SPEED) { // Potion.digSpeed
//                        tmp.mergeWithHighest(Aspects.TOOL, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.FIRE_RESISTANCE) { // Potion.fireResistance
//                        tmp.mergeWithHighest(Aspects.ARMOR, var6.getAmplifier() + 1);
//                        tmp.mergeWithHighest(Aspects.FIRE, (var6.getAmplifier() + 1) * 2);
//
//                    } else if (effect == MobEffects.HARM) { // Potion.harm
//                        tmp.mergeWithHighest(Aspects.DEATH, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.HEAL) { // Potion.heal
//                        tmp.mergeWithHighest(Aspects.HEAL, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.HUNGER) { // Potion.hunger
//                        tmp.mergeWithHighest(Aspects.DEATH, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.INVISIBILITY) { // Potion.invisibility
//                        tmp.mergeWithHighest(Aspects.SENSES, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.JUMP) { // Potion.jump
//                        tmp.mergeWithHighest(Aspects.FLIGHT, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.MOVEMENT_SLOWDOWN) { // Potion.moveSlowdown
//                        tmp.mergeWithHighest(Aspects.TRAP, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.MOVEMENT_SPEED) { // Potion.moveSpeed
//                        tmp.mergeWithHighest(Aspects.MOTION, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.NIGHT_VISION) { // Potion.nightVision
//                        tmp.mergeWithHighest(Aspects.SENSES, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.POISON) { // Potion.poison
//                        tmp.mergeWithHighest(Aspects.POISON, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.REGENERATION) { // Potion.regeneration
//                        tmp.mergeWithHighest(Aspects.HEAL, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.DAMAGE_RESISTANCE) { // Potion.resistance
//                        tmp.mergeWithHighest(Aspects.ARMOR, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.WATER_BREATHING) { // Potion.waterBreathing
//                        tmp.mergeWithHighest(Aspects.AIR, (var6.getAmplifier() + 1) * 3);
//
//                    } else if (effect == MobEffects.WEAKNESS) { // Potion.weakness
//                        tmp.mergeWithHighest(Aspects.DEATH, (var6.getAmplifier() + 1) * 3);
//                    }
//                }
//            }
//        }
//
//        return capAspects(tmp, 64);
//    }
//
//    //set aspect no more than (amount)
//    @Deprecated(forRemoval = true)
//    private static <Asp extends Aspect> AspectList<Asp> capAspects(AspectList<Asp> sourcetags, int amount) {
//        if (sourcetags == null) {
//            return sourcetags;
//        } else {
//            AspectList<Asp> out = new LinkedHashAspectList<>();
//
//            for (var aspect : sourcetags.keySet()) {
//                out.mergeWithHighest(aspect, Math.min(amount, sourcetags.get(aspect)));
//            }
//
//            return out;
//        }
//    }
//
//    @Deprecated(forRemoval = true,since = "ItemBonusAspectCalculator.getBonusAspects")
//    public static AspectList<Aspect> getBonusAspects(ItemStack itemstack, AspectList<Aspect> sourcetags) {
//        return ItemBonusAspectCalculator.getBonusAspects(itemstack, sourcetags);
//    }
//
//    @Deprecated(forRemoval = true,since = "ItemBasicAspectGetter.getBasicAspectsServer")
//    public static AspectList<Aspect> generateBaseAspects(Item item) {
//        return generateBaseAspects(item, new ArrayList<>());
//    }
//
//    @Deprecated(forRemoval = true)
//    public static AspectList<Aspect> generateBaseAspects(Item item, List<ItemStack> history) {
//
//        if (ThaumcraftApi.exists(item)) {
//            return getObjectTagsOriginal(new ItemStack(item));
//        } else if (
//                history.contains((item.getDefaultInstance()))
//        ) {
//            return null;
//        } else {
//            history.add(item.getDefaultInstance());
//            if (history.size() < 100) {
//                AspectList<Aspect> ret = generateTagsFromRecipes(item, history);
//                ret = capAspects(ret, 64);
//                ItemBasicAspectRegistration.registerItemBasicAspects(new ItemStack(item), ret);
//                return ret;
//            } else {
//                return null;
//            }
//        }
//    }
//
//    @Deprecated(forRemoval = true)
//    private static AspectList<Aspect> generateTagsFromCrucibleRecipes(Item item, List<ItemStack> history) {
//        CrucibleRecipe cr = CrucibleRecipe.getCrucibleRecipe(new ItemStack(item, 1));
//        if (cr != null) {
//            AspectList<Aspect> ot = cr.aspectsRequiring.copy();
//            int ss = cr.getRecipeOutputExample()
//                    .getCount();
//            AspectList<Aspect> ot2 = null;
//            for (var cat:cr.catalyst.getAvailableItemStackSample()){
//                ot2 = generateBaseAspects(cat.getItem(), history);
//            }
//            AspectList<Aspect> out = new LinkedHashAspectList<>();
//            if (ot2 != null && !ot2.isEmpty()) {
//                for (Aspect tt : ot2.keySet()) {
//                    out.addAll(tt, ot2.get(tt));
//                }
//            }
//
//            for (Aspect tt : ot.keySet()) {
//                int amt = (int) (Math.sqrt(ot.get(tt)) / (double) ss);
//                out.addAll(tt, amt);
//            }
//
//            for (Aspect as : out.keySet()) {
//                if (out.get(as) <= 0) {
//                    out.remove(as);
//                }
//            }
//
//            return out;
//        } else {
//            return null;
//        }
//    }
//
//    @Deprecated(forRemoval = true)
//    private static AspectList<Aspect> generateTagsFromArcaneRecipes(Item item, List<ItemStack> history) {
//        AspectList<Aspect> ret = null;
//        int value = 0;
//        List<AbstractArcaneRecipe> recipeList = AbstractArcaneRecipe.getAbstractArcaneRecipes();
//
//        for (var arcaneRecipe : recipeList) {
//            if (arcaneRecipe.getRecipeOutput() != null) {
//                if (arcaneRecipe.getRecipeOutput()
//                        .getItem() == item) {
//                    ArrayList<ItemStack> ingredients = new ArrayList<>();
//                    new LinkedHashAspectList<>();
//
//                    try {
//                        for (var stackArr:arcaneRecipe.getAllInputSample()){
//                            for (var stack : stackArr){
//                                if (stack == null || stack.isEmpty()) continue;
//                                AspectList<Aspect> obj = generateBaseAspects(stack.getItem(), history);
//                                if (obj != null && !obj.isEmpty()) {
//                                    ItemStack is = stack.copy();
//                                    is.setCount(1);
//                                    ingredients.add(is);
//                                    break;
//                                }
//                            }
//                        }
//                        AspectList<Aspect> ph = getAspectsFromIngredients(ingredients, arcaneRecipe.getRecipeOutput(), history);
//                        if (arcaneRecipe.getCentiVisCost() != null) {
//                            for (var a : arcaneRecipe.getCentiVisCost().keySet()
//                            ) {
//                                ph.addAll(
//                                        a, (int) (Math.sqrt(arcaneRecipe.getCentiVisCost()
//                                                .get(a)) / (double) ((float) arcaneRecipe.getRecipeOutput()
//                                                .getCount()))
//                                );
//                            }
//                        }
//
//                        for (Aspect as : ph.copy()
//                                .keySet()) {
//                            //remove <=0(why this will be executed?)
//                            if (ph.get(as) <= 0) {
//                                ph.remove(as);
//                            }
//                        }
//
//                        //pick minimum AspectList
//                        if (ph.visSize() < value && ph.visSize() > 0) {
//                            ret = ph;
//                            value= ph.visSize() ;
//                        }
//
////                            if (cval >= value) {
////                                ret = ph;
////                                value = cval;
////                            }//azanor drunk too much?
//                    } catch (Exception e) {
//                        OpenTC4.LOGGER.error(e);
//                    }
//                }
//            }
//        }
//
//        return ret;
//    }
//
//    @Deprecated(forRemoval = true)
//    private static AspectList<Aspect> generateTagsFromInfusionRecipes(Item item, List<ItemStack> history) {
//        InfusionRecipe cr = InfusionRecipe.getInfusionRecipe(new ItemStack(item, 1));
//        if (cr == null) {
//            return null;
//        } else {
//            AspectList<Aspect> ot = cr.getAspectsExample().copy();
//            ArrayList<ItemStack> ingredients = new ArrayList<>();
//            ItemStack is = cr.getExampleRecipeInput().copy();
//            is.setCount(1);
//            ingredients.add(is);
//
//            for (ItemStack cat : cr.getComponents()) {
//                ItemStack is2 = cat.copy();
//                is2.setCount(1);
//                ingredients.add(is2);
//            }
//
//            AspectList<Aspect> out = new LinkedHashAspectList<>();
//            AspectList<Aspect> ot2 = getAspectsFromIngredients(ingredients, cr.getExampleRecipeOutput(), history);
//
//            for (var tt : ot2.keySet()) {
//                out.addAll(tt, ot2.get(tt));
//            }
//
//            for (var tt : ot.keySet()) {
//                int amt = (int) (Math.sqrt(ot.get(tt)) / (double) cr.getExampleRecipeOutput()
//                        .getCount());
//                out.addAll(tt, amt);
//            }
//
//            for (Aspect as : out.keySet()) {
//                if (out.get(as) <= 0) {
//                    out.remove(as);
//                }
//            }
//
//            return out;
//        }
//    }
//
//    @Deprecated(forRemoval = true)
//    private static AspectList<Aspect> generateTagsFromCraftingRecipes(Item item, List<ItemStack> history) {
//        AtomicReference<AspectList<Aspect>> ret = new AtomicReference<>();
//        AtomicInteger value = new AtomicInteger(Integer.MAX_VALUE);
//        var server = platformUtils.getServer();
//
//
//        server.getAllLevels()
//                .forEach(level -> {
//                    var manager = level.getRecipeManager();
//                    manager.getAllRecipesFor(RecipeType.CRAFTING)
//                            .forEach(recipe -> {
//                                var resultStack = recipe.getResultItem(level.registryAccess());
//                                if (!resultStack.is(item)) {return;}//of course recipe need to match item we expect for.
//                                List<ItemStack> ingredients = new ArrayList<>();
//                                NonNullList<Ingredient> ingredientsInternal = recipe.getIngredients();
//                                for (var ingredientInner : ingredientsInternal) {
//                                    for (ItemStack stack : ingredientInner.getItems()) {
//                                        AspectList<Aspect> obj = generateBaseAspects(stack.getItem(), history);
//                                        if (obj != null && !obj.isEmpty()) {
//                                            ItemStack is = stack.copy();
//                                            is.setCount(1);
//                                            ingredients.add(is);
//                                            break;
//                                        }
//                                    }
//                                }
//                                AspectList<Aspect> ph = getAspectsFromIngredients(ingredients, resultStack, history);
//
//                                for (var as : ph.copy()
//                                        .keySet()) {
//                                    if (ph.get(as) <= 0) {
//                                        ph.remove(as);
//                                    }
//                                }
//
//                                if (ph.visSize() < value.get() && ph.visSize() > 0) {
//                                    ret.set(ph);
//                                    value.set(ph.visSize());
//                                }
//                            });
//                });
//        return ret.get();
//    }
//
//    @Deprecated(forRemoval = true)
//    private static AspectList<Aspect> getAspectsFromIngredients(List<ItemStack> ingredients, ItemStack recipeOut, List<ItemStack> history) {
//        AspectList<Aspect> out = new LinkedHashAspectList<>();
//        AspectList<Aspect> mid = new LinkedHashAspectList<>();
//        Iterator<ItemStack> i$ = ingredients.iterator();
//
//        while (true) {
//            AspectList<Aspect> obj;
//            label57:
//            while (true) {
//                if (!i$.hasNext()) {
//                    for (var as : mid.keySet()) {
//                        if (as != null) {
//                            out.addAll(as, (int) ((float) mid.get(as) * 0.75F / (float) recipeOut.getCount()));
//                        }
//                    }
//
//                    for (Aspect as : out.keySet()) {
//                        if (out.get(as) <= 0) {
//                            out.remove(as);
//                        }
//                    }
//
//                    return out;
//                }
//
//                ItemStack is = i$.next();
//                obj = generateBaseAspects(is.getItem(), history);
//                if (!is.getItem()
//                        .hasCraftingRemainingItem()) {
//                    break;
//                }
//
//                if (is.getItem()
//                        .getCraftingRemainingItem() != is.getItem()) {
//                    AspectList<Aspect> remainingItemAspects = generateBaseAspects(
//                            is.getItem()
//                                    .getCraftingRemainingItem(), history
//                    );
//                    if (remainingItemAspects != null && !remainingItemAspects.isEmpty()) {
//                        var aspTypes = remainingItemAspects.keySet().stream().toList();
//                        int len$ = aspTypes.size();
//                        int counter = 0;
//
//                        while (true) {
//                            if (counter >= len$) {
//                                break label57;
//                            }
//
//                            Aspect as = aspTypes.get(counter);
//                            out.tryReduce(as, remainingItemAspects.get(as));
//                            ++counter;
//                        }
//                    }
//                }
//            }
//
//            if (obj != null) {
//                for (Aspect as : obj.keySet()) {
//                    if (as != null) {
//                        mid.addAll(as, obj.get(as));
//                    }
//                }
//            }
//        }
//    }
//
//    @Deprecated(forRemoval = true)
//    private static AspectList<Aspect> generateTagsFromRecipes(Item item, List<ItemStack> history) {
//        AspectList<Aspect> ret;
//        ret = generateTagsFromCrucibleRecipes(item, history);
//        if (ret != null) {
//            return ret;
//        }
//
//        ret = generateTagsFromArcaneRecipes(item, history);
//        if (ret == null) {
//            ret = generateTagsFromInfusionRecipes(item, history);
//            if (ret == null) {
//                ret = generateTagsFromCraftingRecipes(item, history);
//            }
//        }
//        return ret;
//
//    }
}
