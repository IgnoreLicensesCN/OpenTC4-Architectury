package thaumcraft.api.listeners.wand;

import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import lombok.AllArgsConstructor;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.PrimalAspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.listeners.wandconsumption.ThaumcraftWandConsumptionTypes;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.blocks.crafted.essentia.thaumatorium.ThaumatoriumBottomBlock;
import thaumcraft.common.entities.SpecialItemEntity;
import thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;
import thaumcraft.common.lib.network.fx.PacketFXBlockSparkleS2C;
import thaumcraft.common.multiparts.constructmatch.IMultipartConstructMatcher;
import thaumcraft.common.multiparts.placers.IMultipartPlacer;

import static net.minecraft.world.level.block.Block.UPDATE_CLIENTS;
import static thaumcraft.api.research.ThaumcraftResearches.*;
import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.CRUCIBLE;
import static thaumcraft.common.items.ThaumcraftItemInstances.THAUMONOMICON;
import static thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem.CENTIVIS_MULTIPLIER;
import static thaumcraft.common.multiparts.constructmatch.MultipartMatcherImpls.*;
import static thaumcraft.common.multiparts.placers.MultipartPlacerImpls.*;

@AllArgsConstructor
public abstract class WandInteractAtBlockPosEvent implements Comparable<WandInteractAtBlockPosEvent> {
    public static final ListenerManager<WandInteractAtBlockPosEvent>
            WAND_INTERACT_BLOCK_POS_EVENTS = new ListenerManager<>();
    public final int weight;

    @Override
    public int compareTo(@NotNull WandInteractAtBlockPosEvent o) {
        return Integer.compare(this.weight, o.weight);
    }

    public abstract boolean/*should stop events from checking*/tryTriggerEventAt(
            Level level,
            ItemStack wand,
            @Nullable LivingEntity wandUser,
            BlockPos pos,
            Direction side
    );

    @AllArgsConstructor
    public enum DefaultImpl {
        CREATE_THAUMONOMICON(new WandInteractAtBlockPosEvent(0) {
            @Override
            public boolean tryTriggerEventAt(
                    Level level,
                    ItemStack wand,
                    @Nullable LivingEntity wandUser,
                    BlockPos pos,
                    Direction side
            ) {
                return createThaumonomicon(level, wand, wandUser, pos, side);
            }
        }),
        CREATE_CRUCIBLE(new WandInteractAtBlockPosEvent(100) {
            @Override
            public boolean tryTriggerEventAt(
                    Level level,
                    ItemStack wand,
                    @Nullable LivingEntity wandUser,
                    BlockPos pos,
                    Direction side
            ) {
                return createCrucible(level, wand, wandUser, pos, side);
            }
        }),
        CREATE_INFERNAL_FURNACE(new WandInteractAtBlockPosEvent(200) {
            @Override
            public boolean tryTriggerEventAt(
                    Level level,
                    ItemStack wand,
                    @Nullable LivingEntity wandUser,
                    BlockPos pos,
                    Direction side
            ) {
                return createInfernalFurnace(level, wand, wandUser, pos, side);
            }
        }),
        CREATE_ADVANCED_ALCHEMICAL_FURNACE(new WandInteractAtBlockPosEvent(300) {
            @Override
            public boolean tryTriggerEventAt(
                    Level level,
                    ItemStack wand,
                    @Nullable LivingEntity wandUser,
                    BlockPos pos,
                    Direction side
            ) {
                return createAdvancedAlchemicalFurnace(level, wand, wandUser, pos, side);
            }
        }),
        CREATE_THAUMATORIUM(new WandInteractAtBlockPosEvent(400) {
            @Override
            public boolean tryTriggerEventAt(
                    Level level,
                    ItemStack wand,
                    @Nullable LivingEntity wandUser,
                    BlockPos pos,
                    Direction side
            ) {
                return createThaumatorium(level, wand, wandUser, pos, side);
            }
        }),
        CREATE_INFUSION_ALTAR(new WandInteractAtBlockPosEvent(500) {
            @Override
            public boolean tryTriggerEventAt(
                    Level level,
                    ItemStack wand,
                    @Nullable LivingEntity wandUser,
                    BlockPos pos,
                    Direction side
            ) {
                return createInfusionAltar(level, wand, wandUser, pos, side);
            }
        }),
        CREATE_NODE_JAR(new WandInteractAtBlockPosEvent(600) {
            @Override
            public boolean tryTriggerEventAt(
                    Level level,
                    ItemStack wand,
                    @Nullable LivingEntity wandUser,
                    BlockPos pos,
                    Direction side
            ) {
                return createNodeJar(level, wand, wandUser, pos, side);
            }
        }),
        ;
        private static final int WEIGHT = 0;
        public final WandInteractAtBlockPosEvent event;

        public static boolean createThaumonomicon(
                Level level,
                ItemStack wand,
                @Nullable LivingEntity wandUser,
                BlockPos pos,
                Direction side
        ) {
            if (wandHasCore(wand)) {
                return false;
            }

            if (!level.isClientSide && level.getBlockState(pos).getBlock() == Blocks.BOOKSHELF) {
                level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                var entityItem = new SpecialItemEntity(
                        level,
                        pos.getX() + 0.5F,
                        pos.getY() + 0.5F,
                        pos.getZ() + 0.5F,
                        THAUMONOMICON().getDefaultInstance()
                );
                entityItem.setDeltaMovement(Vec3.ZERO);
                level.addFreshEntity(entityItem);
                if (level instanceof ServerLevel serverLevel) {
                    new PacketFXBlockSparkleS2C(pos, -9999).sendToAllAround(
                            serverLevel,
                            pos,
                            32 * 32
                    );
                }
                level.playSound(/*wandUser*/null,
                        pos,
                        ThaumcraftSounds.WAND,
                        SoundSource.BLOCKS,
                        1.0F,
                        1.0F
                );
                return true;
            }
            return false;
        }

        public static boolean createCrucible(
                Level level,
                ItemStack wand,
                @Nullable LivingEntity wandUser,
                BlockPos pos,
                Direction side
        ) {
            if (wandHasCore(wand)) {
                return false;
            }
            if (level.getBlockState(pos).getBlock() != Blocks.CAULDRON) {
                return false;
            }

            if (!level.isClientSide) {
                level.setBlockAndUpdate(pos, CRUCIBLE().defaultBlockState());
                level.blockEvent(pos, CRUCIBLE(), 1, 1);
                level.playSound(/*wandUser*/null,
                        pos,
                        ThaumcraftSounds.WAND,
                        SoundSource.BLOCKS,
                        1.0F,
                        1.0F
                );
            }
            return true;
        }

        public static final CentiVisList<PrimalAspect> INFERNAL_FURNACE_COST =
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE,
                        50 * CENTIVIS_MULTIPLIER,
                        Aspects.EARTH,
                        50 * CENTIVIS_MULTIPLIER
                );
        public static final CentiVisList<PrimalAspect> ADVANCED_ALCHEMICAL_FURNACE_COST =
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE,
                        50 * CENTIVIS_MULTIPLIER,
                        Aspects.WATER,
                        50 * CENTIVIS_MULTIPLIER,
                        Aspects.ORDER,
                        50 * CENTIVIS_MULTIPLIER
                );
        public static final CentiVisList<PrimalAspect> THAUMATORIUM_COST =
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE,
                        15 * CENTIVIS_MULTIPLIER,
                        Aspects.WATER,
                        30 * CENTIVIS_MULTIPLIER,
                        Aspects.ORDER,
                        30 * CENTIVIS_MULTIPLIER
                );
        public static final CentiVisList<PrimalAspect> INFUSION_ALTAR_COST =
                UnmodifiableCentiVisList.of(
                        Aspects.FIRE, 25 * CENTIVIS_MULTIPLIER,
                        Aspects.WATER, 25 * CENTIVIS_MULTIPLIER,
                        Aspects.ORDER, 25 * CENTIVIS_MULTIPLIER,
                        Aspects.ENTROPY, 25 * CENTIVIS_MULTIPLIER,
                        Aspects.AIR, 25 * CENTIVIS_MULTIPLIER,
                        Aspects.EARTH, 25 * CENTIVIS_MULTIPLIER
                );
        public static final CentiVisList<PrimalAspect> NODE_JAR_COST = UnmodifiableCentiVisList.of(
                Aspects.FIRE, 70 * CENTIVIS_MULTIPLIER,
                Aspects.WATER, 70 * CENTIVIS_MULTIPLIER,
                Aspects.ORDER, 70 * CENTIVIS_MULTIPLIER,
                Aspects.ENTROPY, 70 * CENTIVIS_MULTIPLIER,
                Aspects.AIR, 70 * CENTIVIS_MULTIPLIER,
                Aspects.EARTH, 70 * CENTIVIS_MULTIPLIER
        );

        public static boolean createNodeJar(
                Level level,
                ItemStack wand,
                @Nullable LivingEntity wandUser,
                BlockPos pos,
                Direction side
        ) {
            return matchAndPlaceMultipart(
                    level, wand, wandUser, pos, side,
                    NODE_JAR,
                    NODE_JAR_CONSTRUCT_MATCHER,
                    NODE_JAR_PLACER,
                    NODE_JAR_COST
            );
        }

        public static boolean createInfernalFurnace(
                Level level,
                ItemStack wand,
                @Nullable LivingEntity wandUser,
                BlockPos pos,
                Direction side
        ) {
            return matchAndPlaceMultipart(
                    level, wand, wandUser, pos, side,
                    INFERNAL_FURNACE,
                    INFERNAL_FURNACE_CONSTRUCT_MATCHER,
                    INFERNAL_FURNACE_PLACER,
                    INFERNAL_FURNACE_COST
            );
        }

        public static boolean createAdvancedAlchemicalFurnace(
                Level level,
                ItemStack wand,
                @Nullable LivingEntity wandUser,
                BlockPos pos,
                Direction side
        ) {
            return matchAndPlaceMultipart(
                    level, wand, wandUser, pos, side,
                    ADVANCED_ALCHEMICAL_FURNACE,
                    ADVANCED_ALCHEMICAL_FURNACE_CONSTRUCT_MATCHER,
                    ADVANCED_ALCHEMICAL_FURNACE_PLACER,
                    ADVANCED_ALCHEMICAL_FURNACE_COST
            );
        }

        public static boolean createThaumatorium(
                Level level,
                ItemStack wand,
                @Nullable LivingEntity wandUser,
                BlockPos pos,
                Direction side
        ) {
            if (matchAndPlaceMultipart(
                    level, wand, wandUser, pos, side,
                    THAUMATORIUM,
                    THAUMATORIUM_CONSTRUCT_MATCHER,
                    THAUMATORIUM_PLACER,
                    THAUMATORIUM_COST
            )) {
                var stateBelow = level.getBlockState(pos);
                if (stateBelow.hasProperty(ThaumatoriumBottomBlock.FACING)) {
                    level.setBlock(
                            pos,
                            stateBelow.setValue(ThaumatoriumBottomBlock.FACING, side),
                            UPDATE_CLIENTS
                    );
                }
                pos = pos.above();
                var stateUp = level.getBlockState(pos);
                if (stateUp.hasProperty(ThaumatoriumBottomBlock.FACING)) {
                    level.setBlock(
                            pos,
                            stateUp.setValue(ThaumatoriumBottomBlock.FACING, side),
                            UPDATE_CLIENTS
                    );
                }
                return true;
            }
            return false;
        }

        public static boolean createInfusionAltar(
                Level level,
                ItemStack wand,
                @Nullable LivingEntity wandUser,
                BlockPos pos,
                Direction side
        ) {
            return matchAndPlaceMultipart(
                    level, wand, wandUser, pos, side,
                    INFUSION,
                    INFUSION_ALTAR_CONSTRUCT_MATCHER,
                    INFUSION_ALTAR_PLACER,
                    INFUSION_ALTAR_COST
            );
        }

        public static <A extends Aspect> boolean matchAndPlaceMultipart(
                Level level,
                ItemStack wand,
                @Nullable LivingEntity wandUser,
                BlockPos pos,
                Direction side,
                ResearchItem research,
                IMultipartConstructMatcher multipartMatcher,
                IMultipartPlacer multipartPlacer,
                CentiVisList<A> cost
        ) {
            if (!research.isLivingEntityCompletedResearch(wandUser)) {
                return false;
            }
            var matchResult = multipartMatcher.match(level, pos);
            if (matchResult != null && wand.getItem() instanceof ICentiVisContainerItem<?> centiVisContainerNotCasted &&
                    centiVisContainerNotCasted
                            .consumeAllCentiVis(
                                    wand,
                                    wandUser,
                                    cost,
                                    true,
                                    ThaumcraftWandConsumptionTypes.CONSUMPTION_MULTIBLOCK_CONSTRUCT,
                                    !level.isClientSide
                            )) {
                if (!level.isClientSide) {
                    multipartPlacer.place(level, pos, matchResult);
                }
                return true;
            }
            return false;
        }

        public static boolean wandHasCore(ItemStack wand) {
            return wand.getItem() instanceof IWandFocusEngineItem engine
                    && engine.canApplyFocus(wand)
                    && !engine.getFocusItemStack(wand).isEmpty();
        }

        public static void init() {
            for (var v : DefaultImpl.values()) {
                WAND_INTERACT_BLOCK_POS_EVENTS.registerListener(v.event);
            }
        }
    }

    public static void init() {
        DefaultImpl.init();
    }
}
