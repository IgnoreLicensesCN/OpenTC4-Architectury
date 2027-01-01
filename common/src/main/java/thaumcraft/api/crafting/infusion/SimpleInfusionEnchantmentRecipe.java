package thaumcraft.api.crafting.infusion;

import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.EnchantableMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.EnchantableResultMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import lombok.Getter;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectView;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.lib.network.fx.PacketFXInfusionSourceS2C;
import thaumcraft.common.lib.resourcelocations.InfusionRecipeResourceLocation;

import java.util.*;

import static com.linearity.opentc4.OpenTC4.platformUtils;
import static com.linearity.opentc4.utils.consts.EntityTypeTests.PLAYER_TEST;
import static thaumcraft.api.research.ThaumcraftResearches.INFUSION_ENCHANTMENT;


public class SimpleInfusionEnchantmentRecipe extends InfusionRecipe {

    public static final Codec<SimpleInfusionEnchantmentRecipe> CODEC =
            RecordCodecBuilder.create(instance -> instance.group(
                            InfusionRecipeResourceLocation.CODEC.fieldOf("id").forGetter(
                                    SimpleInfusionEnchantmentRecipe::getRecipeID),
                            RecipeItemMatcher.DISPATCHER.asDispatchCodec.listOf().fieldOf("basic_components").forGetter(
                                    SimpleInfusionEnchantmentRecipe::getComponents),
                            BuiltInRegistries.ENCHANTMENT.byNameCodec().fieldOf("enchantment").forGetter(
                                    SimpleInfusionEnchantmentRecipe::getEnchantment),
                            UnmodifiableAspectList.CODEC.fieldOf("essentia_required_basic").forGetter(
                                    SimpleInfusionEnchantmentRecipe::getBasicCostAspects),
                            ResearchItem.CODEC.fieldOf("required_research").orElse(null).forGetter(
                                    SimpleInfusionEnchantmentRecipe::getResearch),
                            Codec.INT.fieldOf("instability").orElse(1).forGetter(
                                    SimpleInfusionEnchantmentRecipe::getInstability),
                            Codec.INT.fieldOf("instability").orElse(1).forGetter(
                                    SimpleInfusionEnchantmentRecipe::getRecipeXP)
                    ).apply(instance, SimpleInfusionEnchantmentRecipe::new)
            );
    @Getter
    public final AspectList<Aspect> basicCostAspects;
    @Getter
    public final @Unmodifiable List<RecipeItemMatcher> components;
    @Getter
    public final Enchantment enchantment;
    @Getter
    public final int recipeXP;
    @Getter
    public final int instability;
    @Getter
    public final @Nullable ResearchItem research;
    public final EnchantableMatcher matcher;
    public final EnchantableResultMatcher resultMatcher;

    public SimpleInfusionEnchantmentRecipe(
            InfusionRecipeResourceLocation id,
            List<RecipeItemMatcher> components,
            Enchantment toEnchant,
            AspectList<Aspect> basicCostAspects,
            @Nullable ResearchItem research,
            int instability
    ) {
        this(
                id,
                components,
                toEnchant,
                basicCostAspects,
                research,
                instability,
                Math.max(1, toEnchant.getMinCost(1) / 3)
        );
    }

    public SimpleInfusionEnchantmentRecipe(
            InfusionRecipeResourceLocation id,
            List<RecipeItemMatcher> components,
            Enchantment toEnchant,
            AspectList<Aspect> basicCostAspects,
            @Nullable ResearchItem research,
            int instability,
            int recipeXP
    ) {
        super(id);
        this.basicCostAspects = basicCostAspects;
        this.research = research;
        this.instability = instability;
        this.enchantment = toEnchant;
        this.recipeXP = recipeXP;
        this.components = Collections.unmodifiableList(components);
        this.matcher = EnchantableMatcher.of(this.enchantment);
        this.resultMatcher = EnchantableResultMatcher.of(this.enchantment);
    }

    @Override
    public List<ItemStack> getExampleRecipeInput() {
        return matcher.opentc4$getAvailableItemStackSample();
    }

    @Override
    public ItemStack getRecipeOutput(ItemStack input) {
        var result = input.copy();
        var enchantmentMap = new HashMap<>(EnchantmentHelper.getEnchantments(input));
        enchantmentMap.put(
                enchantment,
                EnchantmentHelper.getEnchantments(input).getOrDefault(enchantment, 0) + 1
        );
        EnchantmentHelper.setEnchantments(enchantmentMap, result);
        return result;
    }

    @Override
    public AspectList<Aspect> getAspects(ItemStack input) {
        return getAspectsModified(input, this.basicCostAspects);
    }

    //    public SimpleInfusionEnchantmentRecipe(
//            InfusionRecipeResourceLocation id,
//            ResearchItem research,
//            Enchantment toApply,
//            AspectList<Aspect> basicCostAspects,
//            int inst,
//            RecipeItemMatcher[] recipe
//    ) {
//        super(
//                id,
//                research, itemStacks -> {
//                    var inCenter = itemStacks[itemStacks.length - 1];
//                    if (inCenter == null || inCenter.isEmpty()) {
//                        return ItemStack.EMPTY;
//                    }
//                    inCenter = inCenter.copy();
//                    if (!toApply.canEnchant(inCenter)) {
//                        return ItemStack.EMPTY;
//                    }
//                    var currentLevel = EnchantmentHelper.getItemEnchantmentLevel(toApply, inCenter);
//                    if (toApply.getMaxLevel() <= currentLevel) {
//                        return ItemStack.EMPTY;
//                    }
//                    EnchantmentHelper.setEnchantmentLevel(inCenter.getOrCreateTag(), currentLevel + 1);
//                    return inCenter;
//
//                },
//                inst,
//                basicCostAspects,
//                EnchantmentItemMatcher.of(toApply),
//                recipe,
//                EnchantmentItemMatcher.of(toApply)
//        );
//        this.enchantment = toApply;
//        this.components = recipe;
//        this.inputSampleArr = new ItemStack[components.length + 1];
//        this.inputSampleArr[components.length] = new ItemStack(Items.ENCHANTED_BOOK);
//        this.basicCostAspects = basicCostAspects;
//        this.instability = inst;
//        this.recipeXP = Math.max(1, toApply.getMinCost(1) / 3);
//    }

    /**
     * Used to check if a recipe matches current crafting inventory
     *
     */
    @Override
    public boolean matches(
            List<ItemStack> input,
            ItemStack central,
            Level world,
            LivingEntity entityExecutingRecipe,
            BlockPos probablyInfusionMatrixPos
    ) {
        if (!simpleMatch(input, central, entityExecutingRecipe, research, components, matcher)) {
            return false;
        }
        if (!INFUSION_ENCHANTMENT.isLivingEntityCompletedResearch(entityExecutingRecipe)) {
            return false;
        }

        if (!enchantment.canEnchant(central)) {
            return false;
        }

        Map<Enchantment, Integer> map1 = EnchantmentHelper.getEnchantments(central);
        for (Map.Entry<Enchantment, Integer> enchantmentLevelEntry : map1.entrySet()) {
            int lvl = enchantmentLevelEntry.getValue();
            Enchantment ench = enchantmentLevelEntry.getKey();
            boolean enchantmentEqualFlag = Objects.equals(ench, enchantment);
            if (enchantmentEqualFlag &&
                    lvl >= ench.getMaxLevel()) {
                return false;
            }
            if (!enchantmentEqualFlag &&
                    (!enchantment.isCompatibleWith(ench) ||
                            !ench.isCompatibleWith(enchantment))) {
                return false;
            }
        }
        return checkPlayersNearbyExperience(
                entityExecutingRecipe,
                probablyInfusionMatrixPos,
                calcXP(central)
        );
    }

    public boolean checkPlayersNearbyExperience(
            LivingEntity entityExecutedRecipe,
            BlockPos probablyInfusionMatrixPos,
            int toCost
    ) {
        var level = entityExecutedRecipe.level();

        List<Player> targets =
                level.getEntities(
                        PLAYER_TEST,
                        new AABB(entityExecutedRecipe.blockPosition())
                                .inflate(10.0F, 10.0F, 10.0F),
                        _ignored -> true
                );
        int levelRemaining = toCost;
        if (!targets.isEmpty()) {
            for (Player playerBeingTokenXP : targets) {
                //taking XP from players(yes multiple players!)
                if (playerBeingTokenXP.experienceLevel > 0) {
                    levelRemaining -= Math.min(playerBeingTokenXP.experienceLevel, levelRemaining);
                    if (levelRemaining == 0) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void costPlayersNearbyExperience(
            Player player,
            BlockPos probablyInfusionMatrixPos,
            int toCost
    ) {
        var level = player.level();
        if (!(level instanceof ServerLevel serverLevel)) {
            throw new IllegalCallerException("should be called in serverLevel");
        }

        List<Player> targets =
                level.getEntities(
                        PLAYER_TEST,
                        new AABB(player.blockPosition()).inflate(10.0F, 10.0F, 10.0F),
                        _ignored -> true
                );
        int levelRemaining = toCost;
        if (!targets.isEmpty()) {
            for (Player playerBeingTokenXP : targets) {
                //taking XP from players(yes multiple players!)
                if (playerBeingTokenXP.experienceLevel > 0) {
                    levelRemaining -= Math.min(playerBeingTokenXP.experienceLevel, levelRemaining);


                    playerBeingTokenXP.giveExperienceLevels(-playerBeingTokenXP.experienceLevel);
                    playerBeingTokenXP.hurt(level.damageSources().magic(), level.random.nextInt(2));
                    @RGBColor int pickColor = playerBeingTokenXP.getTeamColor();
                    if (pickColor == 0xffffff) {
                        pickColor =
                                ((level.random.nextInt(64) + 32) << 16)
                                        + ((level.random.nextInt(64) + 32) << 8)
                                        + (level.random.nextInt(64) + 32);
                    }
                    new PacketFXInfusionSourceS2C(
                            probablyInfusionMatrixPos.getX(),
                            probablyInfusionMatrixPos.getY(),
                            probablyInfusionMatrixPos.getZ(),
                            (byte) 0,
                            (byte) 0,
                            (byte) 0,
                            pickColor
                    ).sendToAllAround(serverLevel, player.blockPosition(), 32 * 32);
                    level.playSound(/*playerBeingTokenXP*/null,
                            playerBeingTokenXP.blockPosition(),
                            SoundEvents.LAVA_EXTINGUISH,
                            SoundSource.PLAYERS,
                            1.0F,
                            2.0F + level.random.nextFloat() * 0.4F
                    );
                    if (levelRemaining == 0) {
                        return;
                    }

                }
            }
        }
    }


    @Override
    public AspectList<Aspect> getAspectsExample() {
        return basicCostAspects;
    }

    @Override
    public int getInstability(ItemStack recipeInput) {
        int i = 0;
        Map<Enchantment, Integer> map1 = EnchantmentHelper.getEnchantments(recipeInput);
        for (Map.Entry<Enchantment, Integer> entry : map1.entrySet()) {
//            Enchantment ench = entry.getKey();
            int lvl = entry.getValue();
            i += lvl;
        }
        return (i / 2) + instability;
    }

    public int calcXP(ItemStack recipeInput) {
        var got = EnchantmentHelper.getEnchantments(recipeInput).get(enchantment);;
        return recipeXP * (1 + (got == null ? 0 : got));
    }

    protected final Int2ObjectMap<AspectList<Aspect>> cachedResultMap =
            new Int2ObjectOpenHashMap<>();

    protected AspectList<Aspect> getAspectsModified(
            ItemStack recipeInput,
            AspectList<Aspect> basicCostAspects
    ) {
        var got = EnchantmentHelper.getEnchantments(recipeInput).get(enchantment);;
        float mod = got == null ? 1 : got;
        Map<Enchantment, Integer> map1 = EnchantmentHelper.getEnchantments(recipeInput);
        for (Map.Entry<Enchantment, Integer> entry : map1.entrySet()) {
            Enchantment ench = entry.getKey();
            int lvl = entry.getValue();
            if (ench != enchantment) {
                mod += lvl * 0.1f;
            }
        }
        int index = (int) (mod * 10);
        var cached = this.cachedResultMap.get(index);
        if (cached == null) {
            AspectList<Aspect> aspsResult = new LinkedHashAspectList<>(basicCostAspects.size());
            for (var pair : basicCostAspects) {
                var asp = pair.left();
                var amount = pair.rightInt();
                aspsResult.put(asp, (int) (amount * mod));
            }
            cached = new UnmodifiableAspectView<>(aspsResult);
            cachedResultMap.put(index, cached);
        }
        return cached;
    }

    @Override
    public void onInfusionStart(
            Level atLevel,
            BlockPos matrixPos,
            @Nullable String playerNameActivatedInfusion,
            ItemStack centralStack
    ) {
        super.onInfusionStart(atLevel, matrixPos, playerNameActivatedInfusion, centralStack);
        Player player = playerNameActivatedInfusion == null
                ? null
                : platformUtils.getServer().getPlayerList().getPlayerByName(
                playerNameActivatedInfusion);
        if (player == null) {
            player = atLevel.getNearestPlayer(
                    matrixPos.getX() + 0.5,
                    matrixPos.getY() + 0.5,
                    matrixPos.getZ() + 0.5,
                    10, false
            );
        }
        if (player != null) {
            costPlayersNearbyExperience(player, matrixPos, calcXP(centralStack));
        }
    }

    @Override
    public List<ItemStack> getRemainingStacks(List<ItemStack> inputsNotCenter) {
        List<ItemStack> outStacks = new ArrayList<>(inputsNotCenter.size());
        for (var stack : inputsNotCenter) {
            var i = stack.getItem().getCraftingRemainingItem();
            outStacks.add(i == null ? ItemStack.EMPTY : i.getDefaultInstance());
        }
        return outStacks;
    }

    @Override
    public boolean matchViaOutput(ItemStack res) {
        return resultMatcher.opentc4$matches(res);
    }

    public static final ResourceLocation TYPE =
            new ResourceLocation(OpenTC4.MOD_ID, "simple_infusion_enchantment_recipe");

    @Override
    public ResourceLocation opentc4$type() {
        return TYPE;
    }
}
