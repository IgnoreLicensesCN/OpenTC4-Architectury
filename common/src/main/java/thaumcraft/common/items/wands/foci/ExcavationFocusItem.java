package thaumcraft.common.items.wands.foci;

import com.linearity.annotations.Modifiable;
import com.linearity.opentc4.mixin.accessors.DropExperienceBlockAccessor;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import com.linearity.opentc4.utils.random.EasyLCGGenerator;
import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.wands.focus.upgrade.FocusUpgradeType;
import thaumcraft.client.fx.migrated.beams.FXBeamWand;
import thaumcraft.common.ClientFXUtils;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;

import static com.linearity.opentc4.utils.consts.DirectionShuffles.DIRECTIONS_SHUFFLED;
import static net.minecraft.world.level.block.Block.getDrops;
import static thaumcraft.api.listeners.wandconsumption.ThaumcraftWandConsumptionTypes.CONSUMPTION_FOCUS;
import static thaumcraft.api.wands.focus.upgrade.ThaumcraftFocusUpgradeTypes.DOWSING;
import static thaumcraft.api.wands.focus.upgrade.ThaumcraftFocusUpgradeTypes.ENLARGE;
import static thaumcraft.api.wands.focus.upgrade.ThaumcraftFocusUpgradeTypes.FRUGAL;
import static thaumcraft.api.wands.focus.upgrade.ThaumcraftFocusUpgradeTypes.POTENCY;
import static thaumcraft.api.wands.focus.upgrade.ThaumcraftFocusUpgradeTypes.SILKTOUCH;
import static thaumcraft.api.wands.focus.upgrade.ThaumcraftFocusUpgradeTypes.TREASURE;
import static thaumcraft.common.lib.enchantment.ThaumcraftEnchantments.ThaumcraftEnchantmentInstances.DOWSING;

public class ExcavationFocusItem extends BasicFocusItem {
    public static final CentiVisList<Aspect> BASIC_COST =
            UnmodifiableCentiVisList.of(Aspects.EARTH, 15);

    public static final CentiVisList<Aspect> WITH_SILKTOUCH_OR_DOWSING =
            UnmodifiableCentiVisList.of(
                    Aspects.AIR, 1,
                    Aspects.FIRE, 1,
                    Aspects.EARTH, 16,
                    Aspects.WATER, 1,
                    Aspects.ORDER, 1,
                    Aspects.ENTROPY, 1
            );

    public ExcavationFocusItem() {
        super(new Properties().stacksTo(1).rarity(Rarity.RARE));
    }

    @Override
    public CentiVisList<Aspect> getCentiVisCost(
            ItemStack focusStack,
            Object2IntMap<FocusUpgradeType> upgrades
    ) {
        if (isUpgradedWith(focusStack, SILKTOUCH, upgrades)
                || isUpgradedWith(focusStack, DOWSING, upgrades)
        ) {
            return WITH_SILKTOUCH_OR_DOWSING;
        }
        return BASIC_COST;
    }

    @Override
    public int getActivationCooldownTicks(ItemStack focusStack, @NotNull ItemStack wandStack) {
        return 0;
    }

    public static final List<FocusUpgradeType> RANK_0_UPGRADES =
            List.of(FRUGAL, POTENCY, TREASURE);

    public static final List<FocusUpgradeType> RANK_1_UPGRADES =
            List.of(FRUGAL, POTENCY, ENLARGE);

    public static final List<FocusUpgradeType> RANK_2_UPGRADES =
            List.of(FRUGAL, POTENCY, TREASURE, DOWSING);

    public static final List<FocusUpgradeType> RANK_3_UPGRADES =
            List.of(FRUGAL, POTENCY, ENLARGE);

    public static final List<FocusUpgradeType> RANK_4_UPGRADES =
            List.of(FRUGAL, POTENCY, TREASURE, SILKTOUCH);


    @Override
    public @NotNull List<FocusUpgradeType> getPossibleUpgradesByRank(
            ItemStack focusStack,
            int rank
    ) {
        if (focusStack == null) {
            return List.of();
        }
        if (rank == 0) return RANK_0_UPGRADES;
        if (rank == 1) return RANK_1_UPGRADES;
        if (rank == 2) return RANK_2_UPGRADES;
        if (rank == 3) return RANK_3_UPGRADES;
        if (rank == 4) return RANK_4_UPGRADES;
        return List.of();
    }

//    @Override
//    public String getSortingHelper(ItemStack focusstack) {
//        return "BE" + super.getSortingHelper(focusstack);
//    }

    @Override
    public boolean isCentiVisCostPerTick(
            ItemStack focusStack,
            @NotNull("null -> empty") ItemStack wandStack
    ) {
        return true;
    }

    @Override
    public InteractionResultHolder<ItemStack> onFocusRightClick(
            ItemStack wandStack,
            ItemStack focusStack,
            Level level,
            LivingEntity user,
            InteractionHand interactionHand
    ) {

        if (!user.isUsingItem()) {
            user.startUsingItem(interactionHand);
        }
        return new InteractionResultHolder<>(InteractionResult.CONSUME, wandStack);
    }

//    private static final Map<Entity, BlockPos> lastUsingAtCoords = new MapMaker().weakKeys().concurrencyLevel(2).makeMap();
//    private static final Map<Entity, Long> soundDelay = new MapMaker().weakKeys().concurrencyLevel(2).makeMap();
//    private static final Map<Entity, FXBeamWand> beam = new MapMaker().weakKeys().concurrencyLevel(2).makeMap();
//    private static final Map<Entity, Float> breakCount = new MapMaker().weakKeys().concurrencyLevel(2).makeMap();

    public static class ExcavationFocusFakeField extends AbstractFocusEffectsFakeField {
        public BlockPos.MutableBlockPos lastUsingAtCoords = new BlockPos.MutableBlockPos(
                Integer.MAX_VALUE,
                Integer.MAX_VALUE,
                Integer.MAX_VALUE
        );
        public int soundTickDelay = 0;
        public float breakCount = 0.0F;
        @Environment(EnvType.CLIENT)
        public @Nullable FXBeamWand fxBeamWand = null;

        public static ExcavationFocusFakeField getExcavationEffectField(LivingEntity living) {
            return AbstractFocusEffectsFakeField.getOrCreateCachedFocusEffectFieldFrom(
                    living,
                    ExcavationFocusFakeField.class,
                    ExcavationFocusFakeField::new
            );
        }
    }

    private static final BlockPos ZERO = new BlockPos(0, 0, 0);
    private static final BlockPos MAX =
            new BlockPos(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE);

    @Override
    public void onUsingFocusTick(
            ItemStack usingWand,
            ItemStack focusStack,
            LivingEntity user,
            int count
    ) {

        if (!checkAndSetCooldown(focusStack, usingWand, user)) {
//            user.stopUsingItem();
            return;
        }

        var wandItem = usingWand.getItem();
        var focusItem = focusStack.getItem();
        if (!((wandItem instanceof ICentiVisContainerItem<?> container)
                && (focusItem instanceof IWandFocusItem<?> wandFocusItem))
        ) {
//            user.stopUsingItem();
            return;
        }
        var upgrades = getFocusUpgradesWithWandModifiers(focusStack, usingWand);
        var level = user.level();
        var serverSideFlag = !level.isClientSide();
        if (!(container.consumeAllCentiVis(
                usingWand,
                user,
                getCentiVisCost(focusStack, upgrades),
                false,
                CONSUMPTION_FOCUS,
                serverSideFlag
        ))
        ) {
//            user.stopUsingItem();
            return;
        }
        {

            var effectField = ExcavationFocusFakeField.getExcavationEffectField(user);
            HitResult mop = user.pick(5, 0, false);
            Vec3 v = user.getLookAngle();
            double tx = user.getX() + v.x() * (double) 10.0F;
            double ty = user.getY() + v.y() * (double) 10.0F;
            double tz = user.getZ() + v.z() * (double) 10.0F;
            int impact = 0;

            if (level.isClientSide && mop.getType() == HitResult.Type.MISS) {
                clientResetEffect(user, level, effectField, tx, ty, tz, impact);
                return;
            }
            var mopVec = mop.getLocation();
            tx = mopVec.x();
            ty = mopVec.y();
            tz = mopVec.z();
            var mopBlockPos = new BlockPos((int) mopVec.x(), (int) mopVec.y(), (int) mopVec.z());
            impact = 5;
            if (serverSideFlag && effectField.soundTickDelay < user.tickCount) {
                level.playSound(
                        null,
                        mopBlockPos,
                        ThaumcraftSounds.RUMBLE,
                        user.getSoundSource(),
                        .3F,
                        1.F
                );
                effectField.soundTickDelay = user.tickCount + 24;
            }
            if (Platform.getEnvironment() == Env.CLIENT) {
                clientAddEffect(user, level, effectField, tx, ty, tz, impact);
            }

            if (mop.getType() != HitResult.Type.BLOCK || !(user instanceof Player player)) {
                effectField.lastUsingAtCoords.set(MAX);
                effectField.breakCount = 0;
                return;
            }

            if (level.mayInteract(player, mopBlockPos)) {
                BlockState blockState = level.getBlockState(mopBlockPos);
                float hardness = blockState.getDestroySpeed(level, mopBlockPos);
                if (hardness >= 0.0F) {
                    int pot = wandFocusItem.getFocusUpgradesWithWandModifiers(
                            focusStack,
                            usingWand
                    ).getOrDefault(POTENCY, 0);
                    float speed = 0.05F + (float) pot * 0.1F;
                    if (blockState.is(BlockTags.BASE_STONE_OVERWORLD) ||
                            blockState.is(BlockTags.DIRT) ||
                            blockState.is(BlockTags.SAND)) {

                        speed = 0.25F + pot * 0.25F;
                    }
                    if (blockState.is(Blocks.OBSIDIAN)) {
                        speed *= 3.0F;
                    }

                    if (Objects.equals(mopBlockPos, effectField.lastUsingAtCoords)
                    ) {
                        float bc = effectField.breakCount;
                        if (!serverSideFlag && bc > 0.0F && !blockState.isAir()) {
                            int progress = (int) (bc / hardness * 9.0F);
                            clientExcavateFX(user, mopBlockPos, blockState, progress);
                        }

                        if (!serverSideFlag) {
                            if (bc >= hardness) {
                                effectField.breakCount = 0;
                            } else {
                                effectField.breakCount = bc + speed;
                            }
                        } else if (bc >= hardness
                                && container.consumeAllCentiVis(
                                usingWand, user, getCentiVisCost(focusStack, upgrades),
                                true, CONSUMPTION_FOCUS, true
                        )) {
                            if (this.excavate(level, usingWand, user, blockState, mopBlockPos)) {
                                for (int a = 0; a < wandFocusItem.getFocusUpgradesWithWandModifiers(
                                        focusStack,
                                        usingWand
                                ).getOrDefault(ENLARGE, 0); ++a) {
                                    if (container.consumeAllCentiVis(
                                            usingWand,
                                            user,
                                            getCentiVisCost(focusStack, upgrades),
                                            false,
                                            CONSUMPTION_FOCUS,
                                            true
                                    )
                                            && this.breakNeighbour(
                                            user,
                                            mopBlockPos,
                                            blockState,
                                            usingWand
                                    )) {
                                        container.consumeAllCentiVis(
                                                usingWand,
                                                user,
                                                getCentiVisCost(focusStack, upgrades),
                                                true,
                                                CONSUMPTION_FOCUS,
                                                true
                                        );
                                    }
                                }
                            }
                            effectField.lastUsingAtCoords.set(MAX);
                            effectField.breakCount = 0;
                        } else {
                            effectField.breakCount = bc + speed;
                        }
                    } else {
                        effectField.lastUsingAtCoords.set(MAX);
                        effectField.breakCount = 0;
                    }
                }
            } else {
                effectField.lastUsingAtCoords.set(MAX);
                effectField.breakCount = 0;
            }

        }
    }


    protected boolean excavate(
            Level level,
            ItemStack usingWand,
            LivingEntity user,
            BlockState state,
            BlockPos pos
    ) {
        if (!(user instanceof Player player)) {
            return false;
        }
        GameType gt = GameType.SURVIVAL;

        if (player instanceof ServerPlayer sp) {
            gt = sp.gameMode.getGameModeForPlayer();
        }

        if (!player.mayInteract(level, pos)) {
            return false;
        }
        var wandItem = usingWand.getItem();
        if (!(
                (wandItem instanceof ICentiVisContainerItem<?> centiVisContainer)
                        && (wandItem instanceof IWandFocusEngineItem focusEngine)
        )) {
            return false;
        }
        if (!focusEngine.canApplyFocus(usingWand)) {
            return false;
        }
        var focusStack = focusEngine.getFocusItemStack(usingWand);
        if (focusStack.isEmpty()) {
            return false;
        }
        {
            getResourceFromBlock(
                    focusStack,
                    usingWand,
                    level,
                    state,
                    pos,
                    stack -> Block.popResource(level, pos, stack)
            );

            level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());

            SoundEvent soundEvent = state.getBlock().getSoundType(state).getBreakSound();
            level.playSound(null, pos, soundEvent, SoundSource.BLOCKS, 1.0F, 1.0F);
            return true;
        }
    }

    protected ItemStack getFakePickaxeStackForFocus(
            ItemStack focusStack,
            @Nullable ItemStack wandStack
    ) {
        return getFakePickaxeStackForFocusFromPickaxe(
                focusStack,
                wandStack,
                new ItemStack(Items.DIAMOND_PICKAXE)
        );
    }

    protected ItemStack getFakePickaxeStackForFocusFromPickaxe(
            ItemStack focusStack,
            @Nullable ItemStack wandStack,
            ItemStack pickaxeStack
    ) {
        ItemStack fakeDiamondPickaxeStack = pickaxeStack.copy();
        var enchantments = new HashMap<>(EnchantmentHelper.getEnchantments(focusStack));
        getEnchantmentsFromFocus(
                focusStack,
                wandStack
        ).forEach((enchantment, level) -> enchantments.merge(enchantment, level, Integer::sum));
        EnchantmentHelper.setEnchantments(enchantments, fakeDiamondPickaxeStack);
        return fakeDiamondPickaxeStack;
    }

    protected @Modifiable Map<Enchantment, Integer> getEnchantmentsFromFocus(
            ItemStack focusStack,
            @Nullable ItemStack wandStack
    ) {
        var wandUpgrades = this.getFocusUpgradesWithWandModifiers(
                focusStack,
                wandStack == null ? ItemStack.EMPTY : wandStack
        );
        int fortune = wandUpgrades.getOrDefault(TREASURE, 0);
        int silk = wandUpgrades.getOrDefault(SILKTOUCH, 0);
        int dowsing = wandUpgrades.getOrDefault(DOWSING, 0);

        Map<Enchantment, Integer> enchantments = new HashMap<>();
        if (fortune != 0) {
            enchantments.put(Enchantments.BLOCK_FORTUNE, fortune);
            enchantments.put(Enchantments.SILK_TOUCH, silk);
            enchantments.put(DOWSING(), dowsing);
        }
        return enchantments;
    }

    public void getResourceFromBlock(
            ItemStack focusStack,
            @Nullable ItemStack wandStack,
            Level level,
            BlockState state,
            BlockPos pos,
            ItemStack pickaxeStack,
            Consumer<ItemStack> resourceConsumer
    ) {
        getResourceFromBlock(
                level,
                state,
                pos,
                getFakePickaxeStackForFocusFromPickaxe(focusStack, wandStack, pickaxeStack),
                resourceConsumer
        );
    }

    public void getResourceFromBlock(
            ItemStack focusStack,
            @Nullable ItemStack wandStack,
            Level level,
            BlockState state,
            BlockPos pos,
            Consumer<ItemStack> resourceConsumer
    ) {
        getResourceFromBlock(
                level,
                state,
                pos,
                getFakePickaxeStackForFocus(focusStack, wandStack),
                resourceConsumer
        );
    }

    public static void getResourceFromBlock(
            Level level,
            BlockState state,
            BlockPos pos,
            ItemStack pickaxeStack,
            Consumer<ItemStack> resourceConsumer
    ) {
        if (level instanceof ServerLevel serverLevel) {
            var drops = getDrops(
                    state,
                    serverLevel,
                    pos,
                    LevelBlockEntityAccessing.getExistingBlockEntity(serverLevel, pos),
                    null,
                    pickaxeStack
            );
            drops.forEach(resourceConsumer);

            var block = state.getBlock();
            if (block instanceof DropExperienceBlockAccessor accessor) {
                var enchantments = EnchantmentHelper.getEnchantments(pickaxeStack);
                if (serverLevel.getGameRules().getBoolean(GameRules.RULE_DOBLOCKDROPS)) {
                    ExperienceOrb.award(
                            serverLevel, Vec3.atCenterOf(pos), (accessor).opentc4$getRandomXp(
                                    state,
                                    level,
                                    level.getRandom(),
                                    pos,
                                    enchantments.getOrDefault(Enchantments.BLOCK_FORTUNE, 0),
                                    enchantments.getOrDefault(Enchantments.SILK_TOUCH, 0)
                            )
                    );
                }
            }
        }
    }

    protected EasyLCGGenerator LCGGen = new EasyLCGGenerator(720);

    protected boolean breakNeighbour(
            LivingEntity p,
            BlockPos pos,
            BlockState state,
            ItemStack usingWand
    ) {
        for (var dir : DIRECTIONS_SHUFFLED[LCGGen.next()]) {
            if (p.level().getBlockState(pos.relative(dir)) == state && excavate(
                    p.level(),
                    usingWand,
                    p,
                    state,
                    pos.relative(dir)
            )
            ) {
                return true;
            }
        }
        return false;
    }


    private static void clientResetEffect(
            LivingEntity user,
            Level level,
            ExcavationFocusFakeField effectField,
            double tx,
            double ty,
            double tz,
            int impact
    ) {
        if (level instanceof ClientLevel clientLevel) {
            effectField.lastUsingAtCoords.set(MAX);
            effectField.breakCount = 0;
            effectField.soundTickDelay = 0;
            effectField.fxBeamWand = ClientFXUtils.beamCont(
                    clientLevel,
                    user,
                    tx,
                    ty,
                    tz,
                    2,
                    65382,
                    false,
                    0.0F,
                    effectField.fxBeamWand,
                    impact
            );
        }
    }

    private static void clientExcavateFX(
            LivingEntity user,
            BlockPos mopBlockPos,
            BlockState blockState,
            int progress
    ) {
        ClientFXUtils.excavateFX(
                mopBlockPos,
                user,
                blockState.getBlock().arch$registryName(),
                progress
        );
    }

    private static void clientAddEffect(
            LivingEntity user,
            Level level,
            ExcavationFocusFakeField effectField,
            double tx,
            double ty,
            double tz,
            int impact
    ) {
        if (level instanceof ClientLevel clientLevel) {
            effectField.fxBeamWand = ClientFXUtils.beamCont(
                    clientLevel,
                    user,
                    tx,
                    ty,
                    tz,
                    2,
                    65382,
                    false,
                    2.0F,
                    effectField.fxBeamWand,
                    impact
            );
        }
    }
}
