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
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.PrimalAspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableCentiVisList;
import thaumcraft.api.listeners.wandconsumption.ThaumcraftWandConsumptionTypes;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.entities.SpecialItemEntity;
import thaumcraft.common.items.abstracts.wandabstraction.wand.ICentiVisContainerItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.IWandFocusEngineItem;
import thaumcraft.common.lib.network.fx.PacketFXBlockSparkleS2C;

import static thaumcraft.api.research.ThaumcraftResearches.INFERNAL_FURNACE;
import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.CRUCIBLE;
import static thaumcraft.common.items.ThaumcraftItemInstances.THAUMONOMICON;
import static thaumcraft.common.multiparts.constructmatch.MultipartMatcherImpls.INFERNAL_FURNACE_CONSTRUCT_MATCHER;
import static thaumcraft.common.multiparts.placers.MultipartPlacerImpls.INFERNAL_FURNACE_PLACER;

@AllArgsConstructor
public abstract class WandInteractAtBlockPosEvent implements Comparable<WandInteractAtBlockPosEvent> {
    public static final ListenerManager<WandInteractAtBlockPosEvent> WAND_INTERACT_BLOCK_POS_EVENTS = new ListenerManager<>();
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
            Direction side);

    @AllArgsConstructor
    public enum DefaultImpl {
        CREATE_THAUMONOMICON(new WandInteractAtBlockPosEvent(0) {
            @Override
            public boolean tryTriggerEventAt(Level level, ItemStack wand, @Nullable LivingEntity wandUser, BlockPos pos, Direction side) {
                return createThaumonomicon(level, wand, wandUser, pos, side);
            }
        }),
        CREATE_CRUCIBLE(new WandInteractAtBlockPosEvent(100) {
            @Override
            public boolean tryTriggerEventAt(Level level, ItemStack wand, @Nullable LivingEntity wandUser, BlockPos pos, Direction side) {
                return createCrucible(level, wand, wandUser, pos, side);
            }
        }),
        CREATE_INFERNAL_FURNACE(new WandInteractAtBlockPosEvent(200) {
            @Override
            public boolean tryTriggerEventAt(Level level, ItemStack wand, @Nullable LivingEntity wandUser, BlockPos pos, Direction side) {
                return createInfernalFurnace(level, wand, wandUser, pos, side);
            }
        }),
        ;
        public final WandInteractAtBlockPosEvent event;

        public static boolean createThaumonomicon(Level level, ItemStack wand,@Nullable LivingEntity wandUser, BlockPos pos, Direction side) {
            if (wandHasCore(wand)) {
                return false;
            }

            if (!level.isClientSide) {
                level.setBlockAndUpdate(pos, Blocks.AIR.defaultBlockState());
                var entityItem = new SpecialItemEntity(level, pos.getX() + 0.5F,pos.getY() + 0.5F,pos.getZ() + 0.5F, THAUMONOMICON().getDefaultInstance());
                entityItem.setDeltaMovement(Vec3.ZERO);
                level.addFreshEntity(entityItem);
                if (level instanceof ServerLevel serverLevel){
                    new PacketFXBlockSparkleS2C(pos, -9999).sendToAllAround(serverLevel,pos,32*32);
                }
                level.playSound(wandUser,pos,ThaumcraftSounds.WAND, SoundSource.BLOCKS, 1.0F, 1.0F);
            }
            return true;
        }
        public static boolean createCrucible(Level level, ItemStack wand,@Nullable LivingEntity wandUser, BlockPos pos, Direction side) {
            if (wandHasCore(wand)) {
                return false;
            }
            if (level.getBlockState(pos).getBlock() != Blocks.CAULDRON){
                return false;
            }

            if (!level.isClientSide) {
                level.setBlockAndUpdate(pos,CRUCIBLE().defaultBlockState());
                level.blockEvent(pos, CRUCIBLE(), 1, 1);
                level.playSound(wandUser,pos,ThaumcraftSounds.WAND, SoundSource.BLOCKS, 1.0F, 1.0F);
            }
            return true;
        }
        public static final CentiVisList<PrimalAspect> INFERNAL_FURNACE_COST = UnmodifiableCentiVisList.of(Aspects.FIRE, 50,Aspects.EARTH, 50);
        public static boolean createInfernalFurnace(Level level, ItemStack wand,@Nullable LivingEntity wandUser, BlockPos pos, Direction side) {
            if (!INFERNAL_FURNACE.isLivingEntityCompletedResearch(wandUser)){
                return false;
            }
            var matchResult = INFERNAL_FURNACE_CONSTRUCT_MATCHER.match(level,pos);
            if (matchResult != null && wand.getItem() instanceof ICentiVisContainerItem<?> centiVisContainerNotCasted && ((ICentiVisContainerItem<PrimalAspect>)centiVisContainerNotCasted).consumeAllCentiVis(
                    wand,wandUser,INFERNAL_FURNACE_COST,false, ThaumcraftWandConsumptionTypes.CONSUMPTION_MULTIBLOCK_CONSTRUCT,!level.isClientSide
            )) {
                if (!level.isClientSide && ((ICentiVisContainerItem<PrimalAspect>)centiVisContainerNotCasted).consumeAllCentiVis(
                        wand,wandUser,INFERNAL_FURNACE_COST,true, ThaumcraftWandConsumptionTypes.CONSUMPTION_MULTIBLOCK_CONSTRUCT,true
                )){
                    INFERNAL_FURNACE_PLACER.place(level, pos, matchResult);
                }
                return true;
            }

            return false;
        }

        public static boolean wandHasCore(ItemStack wand) {
            return wand.getItem() instanceof IWandFocusEngineItem engine
                    && engine.canApplyFocus()
                    && !engine.getFocusItemStack(wand).isEmpty();
        }
        public static void init(){
            for (var v:DefaultImpl.values()){
                WAND_INTERACT_BLOCK_POS_EVENTS.registerListener(v.event);
            }
        }
    }
    public static void init(){
        DefaultImpl.init();
    }
}
