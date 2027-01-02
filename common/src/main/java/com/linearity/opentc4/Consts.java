package com.linearity.opentc4;

import com.linearity.opentc4.utils.compoundtag.accessors.architectury.FluidStackTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.array.ByteArrayTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.mc.BlockPosAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.mc.BlockStateAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.mc.DirectionTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.mc.ItemStackTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.FocusUpgradeTypeTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.aspect.*;
import com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.golem.MarkerTagAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.NullableCrucibleRecipeAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.basic.*;
import com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.node.NodeInfoAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.tc4specific.researches.HexGridAccessor;
import com.linearity.opentc4.utils.compoundtag.accessors.resourcelocation.*;
import com.linearity.opentc4.utils.compoundtag.accessors.utility.collection.*;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.crafting.crucible.CrucibleRecipe;
import thaumcraft.api.wands.focus.upgrade.FocusUpgradeType;
import thaumcraft.common.entities.golems.Marker;

import java.lang.ref.WeakReference;

public class Consts {
    public static final WeakReference<?> EMPTY_WEAK_REF = new WeakReference<>(null);
    @SuppressWarnings("unchecked")
    public static <T> WeakReference<T> getEmptyWeakRef() {
        return (WeakReference<T>) EMPTY_WEAK_REF;
    }
    public static final int TAINT_SPREAD_DOWN_DISTANCE = -1;
    public static final int TAINT_SPREAD_UP_DISTANCE = 64;
    public static final int PURE_NODE_Y_RANGE = 8;


    public static class WorldCoordsCompoundTagAccessors {
        private static final String WORLD_X = "w_x"; // int
        public static final IntTagAccessor WORLD_X_ACCESSOR = new IntTagAccessor(WORLD_X);

        private static final String WORLD_Y = "w_y"; // int
        public static final IntTagAccessor WORLD_Y_ACCESSOR = new IntTagAccessor(WORLD_Y);

        private static final String WORLD_Z = "w_z"; // int
        public static final IntTagAccessor WORLD_Z_ACCESSOR = new IntTagAccessor(WORLD_Z);

        private static final String WORLD_DIM = "w_d"; // String
        public static final StringTagAccessor WORLD_DIM_ACCESSOR = new StringTagAccessor(WORLD_DIM);
    }

    public static class BlockPosCompoundTagKeys {
        private static final String BLOCK_X = "b_x"; // int
        public static final IntTagAccessor BLOCK_X_ACCESSOR = new IntTagAccessor(BLOCK_X);

        private static final String BLOCK_Y = "b_y"; // int
        public static final IntTagAccessor BLOCK_Y_ACCESSOR = new IntTagAccessor(BLOCK_Y);

        private static final String BLOCK_Z = "b_z"; // int
        public static final IntTagAccessor BLOCK_Z_ACCESSOR = new IntTagAccessor(BLOCK_Z);
    }

    public static class ResearchNoteCompoundTagAccessors {

        private static final String RESEARCH_NOTE_COLOR = "color";
        public static final IntTagAccessor RESEARCH_NOTE_COLOR_ACCESSOR =
                new IntTagAccessor(RESEARCH_NOTE_COLOR);

        private static final String RESEARCH_NOTE_COMPLETE = "complete";
        public static final BooleanTagAccessor RESEARCH_NOTE_COMPLETE_ACCESSOR =
                new BooleanTagAccessor(RESEARCH_NOTE_COMPLETE);

        private static final String RESEARCH_NOTE_COPIES = "copies";
        public static final IntTagAccessor RESEARCH_NOTE_COPIES_ACCESSOR =
                new IntTagAccessor(RESEARCH_NOTE_COPIES);

        private static final String RESEARCH_NOTE_HEXGRID = "hexgrid";
        public static final HexGridAccessor RESEARCH_NOTE_HEXGRID_ACCESSOR =
                new HexGridAccessor(RESEARCH_NOTE_HEXGRID);
        public static final ResearchItemResourceLocationTagAccessor RESEARCH_NOTE_RESEARCH_ACCESSOR =
                new ResearchItemResourceLocationTagAccessor("research");
    }

    public static class TileVisNodeCompoundTagAccessors {
        public static final BlockPosAccessor PARENT_POS_ACCESSOR = new BlockPosAccessor("parent");
//        private static final String TILE_VIS_NODE_LINKS = "Link";
//        public static final ModifiableListAccessor<BlockPos> TILE_VIS_NODE_LINKS_ACCESSOR =
//                new ModifiableListAccessor<>(TILE_VIS_NODE_LINKS,new BlockPosAccessor(TILE_VIS_NODE_LINKS + "_block_pos"));
    }
    public static class NodeBlockEntityCompoundTagAccessors {
        public static final NodeInfoAccessor NODE_INFO = new NodeInfoAccessor("node_info");
        public static final String NODE_LAST_ACTIVE = "lastActive";
        public static final LongTagAccessor NODE_LAST_ACTIVE_ACCESSOR = new LongTagAccessor(NODE_LAST_ACTIVE);
    }


    public static class MazeHandlerCompoundTagAccessors {
        private static final String MAZE_HANDLER_CELLS = "cells";
        public static final ListCompoundTagAccessor MAZE_HANDLER_CELLS_ACCESSOR = new ListCompoundTagAccessor(MAZE_HANDLER_CELLS);
        private static final String MAZE_HANDLER_CELL_LOC_X = "x";
        private static final String MAZE_HANDLER_CELL_LOC_Z = "z";
        private static final String MAZE_HANDLER_CELL_ID = "cell";
        public static final IntTagAccessor MAZE_HANDLER_CELL_LOC_X_ACCESSOR = new IntTagAccessor(MAZE_HANDLER_CELL_LOC_X);
        public static final IntTagAccessor MAZE_HANDLER_CELL_LOC_Z_ACCESSOR = new IntTagAccessor(MAZE_HANDLER_CELL_LOC_Z);
        public static final ShortTagAccessor MAZE_HANDLER_CELL_INFO_ACCESSOR = new ShortTagAccessor(MAZE_HANDLER_CELL_ID);
    }

    public static class WandCastingCompoundTagAccessors {
        public static final ItemStackTagAccessor WAND_CAP_ACCESSOR = new ItemStackTagAccessor("cap");
        public static final ItemStackTagAccessor WAND_ROD_ACCESSOR = new ItemStackTagAccessor("rod");
        public static final ItemStackTagAccessor WAND_FOCUS_ACCESSOR = new ItemStackTagAccessor("focus");
        public static final CentiVisListAccessor.WrappedAndCopyForReturn WAND_OWING_VIS_ACCESSOR = new CentiVisListAccessor.WrappedAndCopyForReturn("owning_vis");
    }
    public static class VisAmuletCompoundTagAccessors {
        public static final CentiVisListAccessor.WrappedAndCopyForReturn VIS_AMULET_OWING_VIS = new CentiVisListAccessor.WrappedAndCopyForReturn("owning_vis");
    }

    public static class FocusUpgradeCompoundTagAccessors {
        private static final String WAND_UPGRADE = "upgrade";
        public static final UnmodifiableObject2IntMapAccessor<FocusUpgradeType> FOCUS_UPGRADE_ACCESSOR =
                new UnmodifiableObject2IntMapAccessor<>(WAND_UPGRADE,new FocusUpgradeTypeTagAccessor(WAND_UPGRADE));
    }

    public static class StructureInfoAccessor {
        public static final IntTagAccessor WIDTH_ACCESSOR = new IntTagAccessor("width");
        public static final IntTagAccessor HEIGHT_ACCESSOR = new IntTagAccessor("height");
    }

    public static class OwnedBlockEntityTagAccessors {
        public static final ModifiableStringSetTagAccessor OWNERS_ACCESSOR = new ModifiableStringSetTagAccessor("owners");
    }

    public static class ArcaneDoorBlockEntityTagAccessors {
        public static final ModifiableStringSetTagAccessor USERS = new ModifiableStringSetTagAccessor("users");
    }
    public static class InfernalFurnaceBlockEntityTagAccessors {
        private static final String PROCESSED_TICKS = "processed_ticks";
        public static final IntTagAccessor PROCESSED_TICKS_ACCESSOR = new IntTagAccessor(PROCESSED_TICKS);
        private static final String PROCESSING_ITEM_STACK = "processing_item_stack";
        public static final ItemStackTagAccessor PROCESSING_ITEM_STACK_ACCESSOR = new ItemStackTagAccessor(PROCESSING_ITEM_STACK);

    }

    public static class DeconstructionTableBlockEntityTagAccessors {
        private static final String STORING_ASPECT = "storing_aspect";
        public static final AspectAccessor STORING_ASPECT_ACCESSOR = new AspectAccessor(STORING_ASPECT);
        private static final String BREAK_TIME_REMAINING = "break_time_remaining";
        public static final IntTagAccessor BREAK_TIME_ACCESSOR = new IntTagAccessor(BREAK_TIME_REMAINING);
    }
    public static class ResearchTableBlockEntityTagAccessors {
        private static final String TICK_COUNT = "tick_count";
        public static final IntTagAccessor TICK_COUNT_ACCESSOR = new IntTagAccessor(TICK_COUNT);
        private static final String BONUS_ASPECT = "bonus_aspect";
        public static final ModifiableAspectListAccessor.WrappedAndCopyForReturn BONUS_ASPECT_ACCESSOR = new ModifiableAspectListAccessor.WrappedAndCopyForReturn(BONUS_ASPECT);
    }
    public static class EnergizedAuraNodeBlockEntityTagAccessors {
        public static final NodeInfoAccessor NODE_INFO = NodeBlockEntityCompoundTagAccessors.NODE_INFO;
        public static final CentiVisListAccessor.WrappedAndCopyForReturn NODE_CENTIVIS_BASE_ACCESSOR = new CentiVisListAccessor.WrappedAndCopyForReturn("centivis_base");
    }
    public static class NodeTransducerBlockEntityTagAccessors {
        public static final IntTagAccessor TRANSDUCER_TICK_COUNT = new IntTagAccessor("tick_count");
        public static final IntTagAccessor TRANSDUCER_STATUS_CODE = new IntTagAccessor("status_code");
    }
    public static class AlchemicalFurnaceBlockEntityTagAccessors {
        public static final ModifiableAspectListAccessor.WrappedAndCopyForReturn ASPECTS_OWNING = new ModifiableAspectListAccessor.WrappedAndCopyForReturn("aspects_owning");
        public static final IntTagAccessor COOKED_TIME = new IntTagAccessor("cooked_time");
        public static final IntTagAccessor REQUIRED_COOK_TIME = new IntTagAccessor("required_cook_time");
        public static final IntTagAccessor FUEL_REMAINING_TIME = new IntTagAccessor("fuel_remaining_time");
        public static final IntTagAccessor FUEL_TOTAL_TIME = new IntTagAccessor("fuel_total_time");
    }
    public static class ArcaneWorkbenchBlockEntityTagAccessors {
        public static final ResourceLocationTagAccessor CURRENT_RECIPE =  new ResourceLocationTagAccessor("current_recipe");
    }
    public static class ArcaneAlembicBlockEntityTagAccessors {
        public static final IntTagAccessor ASPECT_AMOUNT = new IntTagAccessor("aspect_amount");
        public static final AspectAccessor ASPECT_CURRENT = new AspectAccessor("aspect_current");
        public static final AspectAccessor ASPECT_FILTER = new AspectAccessor("aspect_filter");
    }
    public static class EssentiaJarBlockEntityTagAccessors {
        public static final IntTagAccessor ASPECT_AMOUNT = new IntTagAccessor("aspect_amount");
        public static final AspectAccessor ASPECT_CURRENT = new AspectAccessor("aspect_current");
        public static final AspectAccessor ASPECT_FILTER = new AspectAccessor("aspect_filter");
    }
    public static class EssentiaReservoirBlockEntityTagAccessors {
        public static final ModifiableAspectListAccessor.WrappedAndCopyForReturn ASPECTS_OWNING = new ModifiableAspectListAccessor.WrappedAndCopyForReturn("aspects_owning");
    }
    public static class AdvancedAlchemicalFurnaceBlockEntityTagAccessors {
        public static final ModifiableAspectListAccessor.WrappedAndCopyForReturn ASPECTS_OWNING = new ModifiableAspectListAccessor.WrappedAndCopyForReturn("aspects_owning");
        public static final IntTagAccessor FUEL_AMOUNT_FIRE = new IntTagAccessor("fuel_amount_fire");
        public static final IntTagAccessor FUEL_AMOUNT_ENTROPY = new IntTagAccessor("fuel_amount_entropy");
        public static final IntTagAccessor FUEL_AMOUNT_WATER = new IntTagAccessor("fuel_amount_water");
    }
    public static class JarLabelTagAccessors {
        public static final AspectAccessor LABEL_ASPECT = new AspectAccessor("aspect");
    }
    public static class EssentiaJarTagAccessors {
        public static final AspectAccessor ASPECT = new AspectAccessor("aspect");
        public static final AspectAccessor ASPECT_FILTER = new AspectAccessor("aspect_filter");
        public static final IntTagAccessor AMOUNT = new IntTagAccessor("amount");
    }
    public static class EssentiaPhialTagAccessors {
        public static final AspectAccessor ASPECT = new AspectAccessor("aspect");
    }
    public static class BrainJarTagAccessors {
        public static final IntTagAccessor EXP = new IntTagAccessor("exp");
    }
    public static class NodeJarTagAccessors {
        public static final NodeInfoAccessor NODE_INFO = new NodeInfoAccessor("jar_node_info");
    }
    public static class CrucibleTagAccessors {
        public static final ModifiableAspectListAccessor.WrappedAndCopyForReturn OWNING_ASPECTS = new ModifiableAspectListAccessor.WrappedAndCopyForReturn("aspects");
        public static final IntTagAccessor HEAT = new IntTagAccessor("heat");
    }
    public static class SingleFluidContainerBlockEntityTagAccessors{
        public static final FluidStackTagAccessor FLUID = new FluidStackTagAccessor("fluid");
    }
    public static class GrowthArcaneLampTagAccessors {
        public static final IntTagAccessor CHARGE = new IntTagAccessor("charge");
    }
    public static class FertilityArcaneLampTagAccessors {
        public static final IntTagAccessor CHARGE = new IntTagAccessor("charge");
    }

    public static class ThaumatoriumBlockEntityTagAccessors {
        public static final NullFilteredModifiableListAccessor<CrucibleRecipe> RECIPES = new NullFilteredModifiableListAccessor<>("recipes",new NullableCrucibleRecipeAccessor("recipe"));
        public static final ModifiableAspectListAccessor.WrappedAndCopyForReturn OWNING_ASPECTS = new ModifiableAspectListAccessor.WrappedAndCopyForReturn("aspects");
    }

    public static class ManaBeanBlockEntityOrItemStackTagAccessors {
        public static final AspectAccessor OWNING_ASPECT = new AspectAccessor("owning_aspect");
    }

    public static class EssentiaTubeBlockEntityTagAccessors {
        public static final AspectAccessor OWNING_ASPECT = new AspectAccessor("owning_aspect");
        public static final ByteTagAccessor OPEN_SIDES = new ByteTagAccessor("open_sides");
        public static final AspectAccessor SUCTION_TYPE = new AspectAccessor("suction_type");
        public static final IntTagAccessor SUCTION_AMOUNT = new IntTagAccessor("suction_amount");
    }

    public static class EssentiaTubeFilterBlockEntityTagAccessors {
        public static final AspectAccessor ASPECT_FILTER = new AspectAccessor("aspect_filter");
    }

    public static class EssentiaBufferBlockEntityTagAccessors {
        public static final ModifiableAspectListAccessor.WrappedAndCopyForReturn OWNING_ASPECTS = new ModifiableAspectListAccessor.WrappedAndCopyForReturn("owning_aspects");
        public static final ByteTagAccessor OPEN_SIDES = new ByteTagAccessor("open_sides");
        public static final ByteArrayTagAccessor SUCTION_LIMITS = new ByteArrayTagAccessor("suction_limits");

    }
    public static class EssentiaCentrifugeBlockEntityTagAccessors {
        public static final CompoundAspectAccessor ASPECT_IN = new CompoundAspectAccessor("aspect_in");
        public static final AspectAccessor ASPECT_OUT = new AspectAccessor("aspect_out");
    }
    public static class EssentiaCrystallizerBlockEntityTagAccessors {
        public static final AspectAccessor ASPECT_CRYSTALLIZING = new AspectAccessor("aspect_crystallizing");
    }
    public static class CrystalEssenceItemTagAccessors {
        public static final AspectAccessor OWNING_ASPECT = new AspectAccessor("owning_aspect");
    }
    public static class WispEssenceItemTagAccessors {
        public static final AspectAccessor OWNING_ASPECT = new AspectAccessor("owning_aspect");
    }
    public static class ArcaneEarTagAccessors {
        public static final IntTagAccessor SHOULD_TICK_MASKS = new IntTagAccessor("should_tick_masks");
    }
    public static class WardedBlockTagAccessors {
        public static final BlockStateAccessor STORING_BLOCK_STATE = new BlockStateAccessor("storing_state");
    }
    public static class HoleBlockEntityTagAccessors {
        public static final IntTagAccessor TICK_REMAINING = new IntTagAccessor("tick_remaining");
        public static final BlockStateAccessor STORING_BLOCK_STATE = new BlockStateAccessor("storing_state");
        public static final IntTagAccessor SPREAD_DISTANCE = new IntTagAccessor("spread_distance");
        public static final DirectionTagAccessor SPREAD_DIRECTION = new DirectionTagAccessor("spread_direction");
    }
    public static class AbstractMirrorBlockEntityTagAccessors {
        public static final BlockPosAccessor LINKED_POS = new BlockPosAccessor("linked_pos");
        public static final ResourceLocationTagAccessor LINKED_DIM = new ResourceLocationTagAccessor("linked_dim");
    }
    public static class MirrorBlockEntityTagAccessors {
        public static final ModifiableListAccessor<ItemStack> STORED_ITEMS_ACCESSOR = new ModifiableListAccessor<>(
                "stored_items",
                new ItemStackTagAccessor("i")
        );
        public static final IntTagAccessor INSTABILITY = new IntTagAccessor("instability");
    }
    public static class AbstractPedestalBlockEntityTagAccessors {
        public static final ItemStackTagAccessor STORED_ITEM = new ItemStackTagAccessor("stored_item");
    }

    public static class InfusionMatrixBlockEntityTagAccessors {
        public static final ModifiableAspectListAccessor.WrappedAndCopyForReturn REQUIRING_ASPECTS = new ModifiableAspectListAccessor.WrappedAndCopyForReturn("requiring_aspects");
        public static final ModifiableListAccessor<ItemStack> REQUIRING_ITEMS = new ModifiableListAccessor<>("requiring_items",new ItemStackTagAccessor("i"));
        public static final ModifiableListAccessor<ItemStack> RETURNING_ITEMS = new ModifiableListAccessor<>("returning_items",new ItemStackTagAccessor("i"));
        public static final ItemStackTagAccessor CENTER_STACK = new ItemStackTagAccessor("center_stack");
        public static final ItemStackTagAccessor RESULT =  new ItemStackTagAccessor("result");
        public static final StringTagAccessor PLAYER_LAUNCHED_CRAFTING = new StringTagAccessor("player_launching_crafting");
        public static final ResourceLocationTagAccessor INFUSION_RECIPE_LOCATION = new ResourceLocationTagAccessor("infusion_recipe");
        public static final IntTagAccessor INSTABILITY = new IntTagAccessor("instability");
        public static final BooleanTagAccessor CRAFTING = new BooleanTagAccessor("crafting");

    }
    public static class ArcaneSpaBlockEntityTagAccessors {
        public static final ItemStackTagAccessor STORED_ITEM = new ItemStackTagAccessor("stored_item");
    }
    public static class FocalManipulatorBlockEntityTagAccessors {
        public static final CentiVisListAccessor.WrappedAndCopyForReturn CENTIVIS_REQUIRING = new CentiVisListAccessor.WrappedAndCopyForReturn("centivis_requiring");
        public static final ResourceLocationTagAccessor UPGRADE_TP_APPLY = new ResourceLocationTagAccessor("upgrade_tp_apply");
        public static final ItemStackTagAccessor STORED_ITEM = new ItemStackTagAccessor("stored_item");
    }
    public static class AugmentationRunicShieldTagAccessors {
        public static final IntTagAccessor RUNIC_AUGMENTATION_LEVEL = new IntTagAccessor("runic_augmentation_level");
    }
    public static class BundleLikeItemTagAccessors {
        public static final ModifiableListAccessor<ItemStack> BUNDLE_STACKS = new ModifiableListAccessor<>(
                "bundle_stacks",
                new ItemStackTagAccessor("stack")
        );
    }
    public static class ThaumiumFortressHelmetItemTagAccessors {
        public static final ItemStackTagAccessor GOGGLES = new ItemStackTagAccessor("goggles");
        public static final ItemStackTagAccessor MASK = new ItemStackTagAccessor("mask");
    }
    public static class KeyTagAccessors {
        public static final StringTagAccessor KEY_TYPE = new StringTagAccessor("key_type");
        public static final BlockPosAccessor KEY_POS = new BlockPosAccessor("key_pos");
    }
    public static class ExplosiveOrbEntityTagAccessors {
        public static final IntTagAccessor STRENGTH = new IntTagAccessor("strength");
        public static final BooleanTagAccessor ON_FIRE = new BooleanTagAccessor("on_fire");
    }
    public static class FrostShardEntityTagAccessors {
        public static final FloatTagAccessor BOUNCE = new FloatTagAccessor("bounce");
        public static final IntTagAccessor BOUNCE_LIMIT = new IntTagAccessor("bounce_limit");
        public static final BooleanTagAccessor FRAGILE = new BooleanTagAccessor("fragile");
        public static final FloatTagAccessor DAMAGE = new FloatTagAccessor("damage");
        public static final IntTagAccessor FROSTY = new IntTagAccessor("frosty");
    }
    public static class FireBatEntityTagAccessors {
        public static final ByteTagAccessor FLAGS = new ByteTagAccessor("flags");
        public static final IntTagAccessor DAMAGE_BONUS = new IntTagAccessor("damage_bonus");
        public static final UUIDTagAccessor OWNER =  new UUIDTagAccessor("owner");
    }
    public static class TaintSporeEntityTagAccessors {
        public static final IntTagAccessor SIZE = new IntTagAccessor("size");
    }
    public static class GiantBrainyZombieEntityTagAccessors {
        public static final FloatTagAccessor ANGER = new FloatTagAccessor("anger");
    }
    public static class CultistEntityTagAccessors {
        public static final BlockPosAccessor HOME_POS = new BlockPosAccessor("home_pos");
    }
    public static class CultistClericEntityTagAccessors {
        public static final BooleanTagAccessor IS_RITUALIST = new BooleanTagAccessor("is_ritualist");
    }
    public static class AspectArrowEntityEntityTagAccessors {
        public static final AspectAccessor OWNING_ASPECT = new AspectAccessor("owning_aspect");
    }
    public static class EldritchGuardianEntityTagAccessors {
        public static final BlockPosAccessor HOME_POS = new BlockPosAccessor("home_pos");
    }
    public static class AbstractPechEntityTagAccessors {
        public static final BooleanTagAccessor TAMED = new BooleanTagAccessor("tamed");
        public static final IntTagAccessor ANGER = new IntTagAccessor("anger");
    }
    public static class WispEntityTagAccessors {
        public static final AspectAccessor OWNING_ASPECT = new AspectAccessor("owning_aspect");
    }
    public static class ThaumcraftBossTagAccessors {
        public static final BlockPosAccessor HOME_POS = new BlockPosAccessor("home_pos");
        public static final IntTagAccessor HOME_SIZE = new IntTagAccessor("home_size");
        public static final IntTagAccessor INVULNERABLE_TICKS = new IntTagAccessor("inv_ticks");
    }
    public static class CultistPortalEntityTagAccessors {
        public static final IntTagAccessor STAGE = new IntTagAccessor("stage");
    }
    public static class EldritchGolemEntityTagAccessors {
        public static final BooleanTagAccessor HEADLESS = new BooleanTagAccessor("headless");
    }
    public static class AspectOrbEntityTagAccessors {
        public static final ModifiableAspectListAccessor.WrappedAndCopyForReturn OWNING_ASPECTS = new ModifiableAspectListAccessor.WrappedAndCopyForReturn("owning_aspects");
        public static final IntTagAccessor HEALTH = new IntTagAccessor("health");
        public static final IntTagAccessor AGE = new IntTagAccessor("age");
    }
    public static class AbstractGolemUpgradeApplicableEntityTagAccessors {
        public static final ModifiableListAccessor<ItemStack> UPGRADES = new ModifiableListAccessor<>("upgrades",new ItemStackTagAccessor("upgrade"));
        public static final UUIDTagAccessor OWNER =  new UUIDTagAccessor("owner");
    }
    public static class TravelingTrunkEntityTagAccessors {
        public static final BooleanTagAccessor STAY = new BooleanTagAccessor("stay");
    }
    public static class BaseGolemEntityTagAccessors  {
        public static final IntTagAccessor INVENTORY_SIZE = new IntTagAccessor("inventory_size");
        public static final BlockPosAccessor HOME_POS = new BlockPosAccessor("home_pos");
        public static final ResourceLocationTagAccessor HOME_LEVEL = new ResourceLocationTagAccessor("home_level");
        public static final ModifiableSetTagAccessor<Marker> MARKERS = new ModifiableSetTagAccessor<>("markers",new MarkerTagAccessor("marker"));
        public static final DirectionTagAccessor HOME_FACE = new DirectionTagAccessor("home_face");
    }
    public static class IGolemColorfulMarkerProviderDefaultItemTagAccessors {
        public static final ByteArrayTagAccessor INVENTORY_COLORS = new ByteArrayTagAccessor("inventory_colors");
    }
    public static class GolemBellTagAccessors {
        public static final UUIDTagAccessor GOLEM_ID = new UUIDTagAccessor("golem_id");
    }
    public static class LiquidCoreTagAccessors {
        public static final FluidStackTagAccessor HOLDING_FLUID = new FluidStackTagAccessor("holding_fluid");
    }
    public static class EssentiaCoreTagAccessors {
        public static final AspectAccessor HOLDING_ESSENTIA_TYPE = new AspectAccessor("holding_essentia_type");
        public static final IntTagAccessor HOLDING_ESSENTIA_AMOUNT = new IntTagAccessor("holding_essentia_amount");
    }
    public static class SanityCheckerAccessor {
        public static final FloatTagAccessor SANITY_CHECKER_WARP_INDEX = new FloatTagAccessor("warp_index");
    }
    public static class CompassStoneAccessor {
        public static final FloatTagAccessor COMPASS_STONE_NEAR_NODE = new FloatTagAccessor("near_node");
    }
}
