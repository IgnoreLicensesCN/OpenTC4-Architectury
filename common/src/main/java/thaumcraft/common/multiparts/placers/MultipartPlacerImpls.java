package thaumcraft.common.multiparts.placers;

import com.linearity.opentc4.ComplexHorizontalDirection;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.blocks.crafted.infusion.InfusionPillarBlock;
import thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace.AdvancedAlchemicalFurnaceAlembicBlock;
import thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace.AdvancedAlchemicalFurnaceBaseCornerBlock;
import thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace.AdvancedAlchemicalFurnaceNozzleBlock;
import thaumcraft.common.blocks.multipartcomponent.advancedalchemicalfurnace.AdvancedAlchemicalFurnaceUpperFenceBlock;
import thaumcraft.common.blocks.multipartcomponent.infernalfurnace.AbstractInfernalFurnaceComponent;
import thaumcraft.common.lib.network.fx.PacketFXBlockSparkleS2C;
import thaumcraft.common.tiles.crafted.jars.NodeJarBlockEntity;
import thaumcraft.common.tiles.node.NodeBlockEntity;

import static com.linearity.opentc4.ComplexHorizontalDirection.*;
import static com.linearity.opentc4.utils.LevelBlockEntityAccessing.getExistingBlockEntity;
import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.*;
import static thaumcraft.common.blocks.crafted.infusion.InfusionMatrixBlock.LIT;
import static thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceCornerBlock.*;
import static thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceCornerBlock.UPDATE_CLIENTS;
import static thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceEdgeXAxisBlock.*;
import static thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceEdgeYAxisBlock.*;
import static thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceEdgeZAxisBlock.*;
import static thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceSideBlock.*;
import static thaumcraft.common.multiparts.placers.MultipartPlacerImpls.InfusionAltarPlacerImpls.*;
import static thaumcraft.common.multiparts.placers.MultipartPlacerImpls.NodeJarPlacerImpls.AIR_PLACER;
import static thaumcraft.common.multiparts.placers.MultipartPlacerImpls.NodeJarPlacerImpls.NODE_TO_JAR_PLACER;

public class MultipartPlacerImpls {
    public static class InfernalFurnaceBlockPlacerImpls {
        @Contract(pure = true)
        public static @NotNull IBlockPlacer getCornerPlacerWithStateDown(ComplexHorizontalDirection dir) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_CORNER().defaultBlockState()
                        .setValue(CORNER_UP, false)
                        .setValue(
                                AT_CORNER, dir);
                state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
                setBlockAndSparkle(level, pos, state);
            });
        }

        @Contract(pure = true)
        public static @NotNull IBlockPlacer getCornerPlacerWithStateUp(ComplexHorizontalDirection dir) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_CORNER().defaultBlockState()
                        .setValue(CORNER_UP, true)
                        .setValue(AT_CORNER, dir);
                state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
                setBlockAndSparkle(level, pos, state);
            });
        }

        @Contract(pure = true)
        public static @NotNull IBlockPlacer getXAxisPlacerWithState(int stateValue) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_X_AXIS().defaultBlockState().setValue(
                        EDGE_TYPE_X_AXIS, stateValue);
                state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
                setBlockAndSparkle(level, pos, state);
            });
        }

        @Contract(pure = true)
        public static @NotNull IBlockPlacer getYAxisPlacerWithState(int stateValue) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_Y_AXIS().defaultBlockState().setValue(
                        EDGE_TYPE_Y_AXIS, stateValue);
                state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
                setBlockAndSparkle(level, pos, state);
            });
        }

        @Contract(pure = true)
        public static @NotNull IBlockPlacer getZAxisPlacerWithState(int stateValue) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_Z_AXIS().defaultBlockState().setValue(
                        EDGE_TYPE_Z_AXIS, stateValue);
                state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
                setBlockAndSparkle(level, pos, state);
            });
        }

        @Contract(pure = true)
        public static @NotNull IBlockPlacer getSidePlacerWithState(int stateValue) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_SIDE().defaultBlockState().setValue(
                        SIDE_TYPE, stateValue);
                state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
                setBlockAndSparkle(level, pos, state);
            });
        }

        //        public static final IBlockPlacer BOTTOM_PLACER = ((level, pos, multipartMatchInfo) -> {
//            BlockState state = ThaumcraftBlocks.INFERNAL_FURNACE_BOTTOM.defaultBlockState();
//            state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
//            level.setBlock(pos, state,UPDATE_CLIENTS);
//        });
        public static final IBlockPlacer LAVA_PLACER = ((level, pos, multipartMatchInfo) -> {
            BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_LAVA().defaultBlockState();
            state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
            if (level instanceof ServerLevel serverLevel) {
                new PacketFXBlockSparkleS2C(pos, -9999).sendToAllAround(serverLevel, pos, 32 * 32);
            }
            level.setBlock(pos, state, UPDATE_CLIENTS);
        });
        public static final IBlockPlacer BAR_PLACER =
                ((level, pos, multipartMatchInfo) -> {
                    BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_BAR().defaultBlockState();
                    state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
                    setBlockAndSparkle(level, pos, state);
                });

        public static final IBlockPlacer[][][] PLACER = new IBlockPlacer[][][]{
                {
                        {getCornerPlacerWithStateDown(NORTH_WEST), getZAxisPlacerWithState(EDGE_TYPE_0_0_1), getCornerPlacerWithStateDown(NORTH_EAST)},
                        {getXAxisPlacerWithState(EDGE_TYPE_1_0_0), getSidePlacerWithState(SIDE_TYPE_1_0_1), getXAxisPlacerWithState(EDGE_TYPE_1_0_2),},
                        {getCornerPlacerWithStateDown(SOUTH_WEST), getZAxisPlacerWithState(EDGE_TYPE_2_0_1), getCornerPlacerWithStateDown(SOUTH_EAST)},
                },
                {
                        {getYAxisPlacerWithState(EDGE_TYPE_0_1_0), getSidePlacerWithState(SIDE_TYPE_0_1_1), getYAxisPlacerWithState(EDGE_TYPE_0_1_2),},
                        {getSidePlacerWithState(SIDE_TYPE_1_1_0), LAVA_PLACER, getSidePlacerWithState(SIDE_TYPE_1_1_2),},
                        {getYAxisPlacerWithState(EDGE_TYPE_2_1_0), BAR_PLACER, getYAxisPlacerWithState(EDGE_TYPE_2_1_2)},
                },
                {
                        {getCornerPlacerWithStateUp(NORTH_WEST), getZAxisPlacerWithState(EDGE_TYPE_0_2_1), getCornerPlacerWithStateUp(NORTH_EAST)},
                        {getXAxisPlacerWithState(EDGE_TYPE_1_2_0), null, getXAxisPlacerWithState(EDGE_TYPE_1_2_2),},
                        {getCornerPlacerWithStateUp(SOUTH_WEST), getZAxisPlacerWithState(EDGE_TYPE_2_2_1), getCornerPlacerWithStateUp(SOUTH_EAST)},
                },
        };
    }

    public static class AdvancedAlchemicalPlacerImpls {
        public static IBlockPlacer getCornerPlacer(ComplexHorizontalDirection cornerType) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_FURNACE_BASE_CORNER().defaultBlockState().setValue(
                        AdvancedAlchemicalFurnaceBaseCornerBlock.AT_CORNER, cornerType);
                setBlockAndSparkle(level, pos, state);
            });
        }

        public static IBlockPlacer getAlembicPlacer(ComplexHorizontalDirection cornerType) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_FURNACE_ALEMBIC().defaultBlockState().setValue(
                        AdvancedAlchemicalFurnaceAlembicBlock.AT_CORNER, cornerType);
                setBlockAndSparkle(level, pos, state);
            });
        }

        public static IBlockPlacer getFencePlacer(Direction direction) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_FURNACE_UPPER_FENCE().defaultBlockState().setValue(
                        AdvancedAlchemicalFurnaceUpperFenceBlock.FACING, direction);
                setBlockAndSparkle(level, pos, state);
            });
        }

        public static IBlockPlacer getNozzlePlacer(Direction direction) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_FURNACE_NOZZLE().defaultBlockState().setValue(
                        AdvancedAlchemicalFurnaceNozzleBlock.FACING, direction);
                setBlockAndSparkle(level, pos, state);
            });
        }

        public static final IBlockPlacer BASE_PLACER = (level, pos, multipartMatchInfo) -> {
            BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_FURNACE_BASE().defaultBlockState();
            state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
            setBlockAndSparkle(level, pos, state);
        };
        //↑x-(W)
        //←z-(N)→z+(S)
        //↓x+E
        public static final IBlockPlacer[][][] PLACER = new IBlockPlacer[][][]{
                {
                        {getCornerPlacer(NORTH_WEST), getNozzlePlacer(Direction.WEST), getCornerPlacer(SOUTH_WEST)},
                        {getNozzlePlacer(Direction.NORTH), BASE_PLACER, getNozzlePlacer(Direction.SOUTH)},
                        {getCornerPlacer(NORTH_EAST), getNozzlePlacer(Direction.EAST), getCornerPlacer(SOUTH_EAST)},
                },
                {
                        {getAlembicPlacer(NORTH_WEST), getFencePlacer(Direction.WEST), getAlembicPlacer(SOUTH_WEST)},
                        {getFencePlacer(Direction.NORTH), null, getNozzlePlacer(Direction.SOUTH)},
                        {getAlembicPlacer(NORTH_EAST), getNozzlePlacer(Direction.EAST), getFencePlacer(Direction.SOUTH), getAlembicPlacer(SOUTH_EAST)},
                }
        };
    }

    public static class InfusionAltarPlacerImpls {
        public static IBlockPlacer getLitMatrixPlacer() {
            return ((level, pos, multipartMatchInfo)
                    -> setBlockAndSparkle(level, pos, INFUSION_MATRIX().defaultBlockState().setValue(LIT, true))
            );
        }

        public static IBlockPlacer getPillarPlacerDown(ComplexHorizontalDirection cornerType) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFUSION_PILLAR().defaultBlockState()
                        .setValue(InfusionPillarBlock.ABOVE, false)
                        .setValue(InfusionPillarBlock.FACING, cornerType);
                setBlockAndSparkle(level, pos, state);
            });
        }

        public static IBlockPlacer getPillarPlacerUp(ComplexHorizontalDirection cornerType) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFUSION_PILLAR().defaultBlockState()
                        .setValue(InfusionPillarBlock.ABOVE, true)
                        .setValue(InfusionPillarBlock.FACING, cornerType);
                setBlockAndSparkle(level, pos, state);
            });
        }
    }

    public static class NodeJarPlacerImpls {
        public static final IBlockPlacer AIR_PLACER = (placeAtLevel, placeAtWorldPos, multipartMatchInfo) -> placeAtLevel.setBlock(placeAtWorldPos, Blocks.AIR.defaultBlockState(), UPDATE_CLIENTS);
        public static final IBlockPlacer NODE_TO_JAR_PLACER = (placeAtLevel, placeAtWorldPos, multipartMatchInfo) -> {
            if (getExistingBlockEntity(placeAtLevel, placeAtWorldPos) instanceof NodeBlockEntity nodeBlockEntity) {
                var nodeInfo = nodeBlockEntity.getNodeInfo();
                setBlockAndSparkle(placeAtLevel, placeAtWorldPos, NODE_JAR().defaultBlockState());
                if (getExistingBlockEntity(placeAtLevel, placeAtWorldPos) instanceof NodeJarBlockEntity nodeJarBlockEntity) {
                    nodeJarBlockEntity.nodeInfo = nodeInfo;
                }
            }
        };
    }

    public static void setBlockAndSparkle(Level level, BlockPos pos, BlockState state) {
        if (level instanceof ServerLevel serverLevel) {
            new PacketFXBlockSparkleS2C(pos, -9999).sendToAllAround(serverLevel, pos, 32 * 32);
        }
        level.setBlock(pos, state, UPDATE_CLIENTS);
    }

    public static final IMultipartPlacer INFERNAL_FURNACE_PLACER = new SimpleMultipartPlacer(
            InfernalFurnaceBlockPlacerImpls.PLACER
            , new BlockPos(2, 1, 1)
    );
    public static final IMultipartPlacer ADVANCED_ALCHEMICAL_FURNACE_PLACER = new SimpleMultipartPlacer(
            AdvancedAlchemicalPlacerImpls.PLACER,
            new BlockPos(1, 0, 1)
    );
    public static final IMultipartPlacer THAUMATORIUM_PLACER = new SimpleMultipartPlacer(
            new IBlockPlacer[][][]{
                    {{(placeAtLevel, placeAtWorldPos, multipartMatchInfo) -> setBlockAndSparkle(placeAtLevel, placeAtWorldPos, THAUMATORIUM_BOTTOM().defaultBlockState())}},
                    {{(placeAtLevel, placeAtWorldPos, multipartMatchInfo) -> setBlockAndSparkle(placeAtLevel, placeAtWorldPos, THAUMATORIUM_TOP().defaultBlockState())}},
            },
            BlockPos.ZERO
    );
    public static final IMultipartPlacer INFUSION_ALTAR_PLACER = new SimpleMultipartPlacer(
            new IBlockPlacer[][][]{
                    {
                            {getPillarPlacerDown(NORTH_WEST), null, getPillarPlacerDown(NORTH_EAST),},
                            {null, null, null,},
                            {getPillarPlacerDown(SOUTH_WEST), null, getPillarPlacerDown(SOUTH_EAST),},
                    },
                    {
                            {getPillarPlacerUp(NORTH_WEST), null, getPillarPlacerUp(NORTH_EAST),},
                            {null, null, null,},
                            {getPillarPlacerUp(SOUTH_WEST), null, getPillarPlacerUp(SOUTH_EAST),},
                    },
                    {
                            {null, null, null,},
                            {null, getLitMatrixPlacer(), null,},
                            {null, null, null,},
                    }
            },
            new BlockPos(1, 2, 1)
    );
    public static final IMultipartPlacer NODE_JAR_PLACER = new SimpleMultipartPlacer(
            new IBlockPlacer[][][]{

                    {
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                    },
                    {
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                            {AIR_PLACER, NODE_TO_JAR_PLACER, AIR_PLACER,},
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                    },
                    {
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                    },
                    {
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                            {AIR_PLACER, AIR_PLACER, AIR_PLACER,},
                    },
            },
            new BlockPos(1, 2, 1)
    );
}
