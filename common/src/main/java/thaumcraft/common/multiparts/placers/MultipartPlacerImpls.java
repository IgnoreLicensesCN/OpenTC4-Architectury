package thaumcraft.common.multiparts.placers;

import com.linearity.opentc4.utils.directions.ComplexHorizontalDirection;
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
import thaumcraft.common.lib.network.fx.PacketFXBlockSparkleS2C;
import thaumcraft.common.tiles.crafted.jars.NodeJarBlockEntity;
import thaumcraft.common.tiles.node.NodeBlockEntity;

import static com.linearity.opentc4.utils.LevelBlockEntityAccessing.getExistingBlockEntity;
import static com.linearity.opentc4.utils.directions.ComplexHorizontalDirection.*;
import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.*;
import static thaumcraft.common.blocks.crafted.infusion.InfusionMatrixBlock.LIT;
import static thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceCornerBlock.*;
import static thaumcraft.common.multiparts.placers.MultipartPlacerImpls.InfusionAltarPlacerImpls.*;
import static thaumcraft.common.multiparts.placers.MultipartPlacerImpls.NodeJarPlacerImpls.AIR_PLACER;
import static thaumcraft.common.multiparts.placers.MultipartPlacerImpls.NodeJarPlacerImpls.NODE_TO_JAR_PLACER;

public class MultipartPlacerImpls {
    public static class InfernalFurnaceBlockPlacerImpls {
        @Contract(pure = true)
        public static @NotNull IBlockPlacer getCornerPlacerWithStateDown() {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_CORNER().defaultBlockState()
                                .setValue(CORNER_UP, false);
                setBlockAndSparkle(level, pos, state);
            });
        }

        @Contract(pure = true)
        public static @NotNull IBlockPlacer getCornerPlacerWithStateUp() {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_CORNER().defaultBlockState()
                                .setValue(CORNER_UP, true);
                setBlockAndSparkle(level, pos, state);
            });
        }

        @Contract(pure = true)
        public static @NotNull IBlockPlacer getXAxisPlacerWithState() {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_X_AXIS().defaultBlockState();
                setBlockAndSparkle(level, pos, state);
            });
        }

        @Contract(pure = true)
        public static @NotNull IBlockPlacer getYAxisPlacerWithState() {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_Y_AXIS().defaultBlockState();
                setBlockAndSparkle(level, pos, state);
            });
        }

        @Contract(pure = true)
        public static @NotNull IBlockPlacer getZAxisPlacerWithState() {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_Z_AXIS().defaultBlockState();
                setBlockAndSparkle(level, pos, state);
            });
        }

        @Contract(pure = true)
        public static @NotNull IBlockPlacer getSidePlacerWithState() {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_SIDE().defaultBlockState();
                setBlockAndSparkle(level, pos, state);
            });
        }

        //        public static final IBlockPlacer BOTTOM_PLACER = ((level, pos, multipartMatchInfo) -> {
//            BlockState state = ThaumcraftBlocks.INFERNAL_FURNACE_BOTTOM.defaultBlockState();
//            state = AbstractInfernalFurnaceComponent.setRotation(state, multipartMatchInfo.usingRotation());
//            level.setBlock(pos, state,UPDATE_CLIENTS);
//        });
        public static final IBlockPlacer LAVA_PLACER = ((level, pos, multipartMatchInfo) -> {
            BlockState state =
                    ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_LAVA().defaultBlockState();
            if (level instanceof ServerLevel serverLevel) {
                new PacketFXBlockSparkleS2C(pos, -9999).sendToAllAround(serverLevel, pos, 32 * 32);
            }
            level.setBlock(pos, state, UPDATE_CLIENTS);
        });
        public static final IBlockPlacer BAR_PLACER =
                ((level, pos, multipartMatchInfo) -> {
                    BlockState state = ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_BAR().defaultBlockState();
                    setBlockAndSparkle(level, pos, state);
                });

        public static final IBlockPlacer[][][] PLACER = new IBlockPlacer[][][]{
                {
                        {getCornerPlacerWithStateDown(), getZAxisPlacerWithState(), getCornerPlacerWithStateDown(
                        )},
                        {getXAxisPlacerWithState(), getSidePlacerWithState(), getXAxisPlacerWithState(),},
                        {getCornerPlacerWithStateDown(), getZAxisPlacerWithState(), getCornerPlacerWithStateDown(
                        )},
                },
                {
                        {getYAxisPlacerWithState(), getSidePlacerWithState(), getYAxisPlacerWithState(),},
                        {getSidePlacerWithState(), LAVA_PLACER, getSidePlacerWithState(),},
                        {getYAxisPlacerWithState(), BAR_PLACER, getYAxisPlacerWithState()},
                },
                {
                        {getCornerPlacerWithStateUp(), getZAxisPlacerWithState(), getCornerPlacerWithStateUp(
                        )},
                        {getXAxisPlacerWithState(), null, getXAxisPlacerWithState(),},
                        {getCornerPlacerWithStateUp(), getZAxisPlacerWithState(), getCornerPlacerWithStateUp(
                        )},
                },
        };
    }

    public static class AdvancedAlchemicalPlacerImpls {
        public static IBlockPlacer getCornerPlacer(ComplexHorizontalDirection cornerType) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_FURNACE_BASE_CORNER().defaultBlockState().setValue(
                                AdvancedAlchemicalFurnaceBaseCornerBlock.AT_CORNER, cornerType);
                setBlockAndSparkle(level, pos, state);
            });
        }

        public static IBlockPlacer getAlembicPlacer(ComplexHorizontalDirection cornerType) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_FURNACE_ALEMBIC().defaultBlockState().setValue(
                                AdvancedAlchemicalFurnaceAlembicBlock.AT_CORNER, cornerType);
                setBlockAndSparkle(level, pos, state);
            });
        }

        public static IBlockPlacer getFencePlacer(Direction direction) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_FURNACE_UPPER_FENCE().defaultBlockState().setValue(
                                AdvancedAlchemicalFurnaceUpperFenceBlock.FACING, direction);
                setBlockAndSparkle(level, pos, state);
            });
        }

        public static IBlockPlacer getNozzlePlacer(Direction direction) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_FURNACE_NOZZLE().defaultBlockState().setValue(
                                AdvancedAlchemicalFurnaceNozzleBlock.FACING, direction);
                setBlockAndSparkle(level, pos, state);
            });
        }

        public static final IBlockPlacer BASE_PLACER = (level, pos, multipartMatchInfo) -> {
            BlockState state =
                    ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_FURNACE_BASE().defaultBlockState();
            setBlockAndSparkle(level, pos, state);
        };
        //↑x-(W)
        //←z-(N)→z+(S)
        //↓x+E
        public static final IBlockPlacer[][][] PLACER = new IBlockPlacer[][][]{
                {
                        {getCornerPlacer(NORTH_WEST), getNozzlePlacer(Direction.WEST), getCornerPlacer(
                                SOUTH_WEST)},
                        {getNozzlePlacer(Direction.NORTH), BASE_PLACER, getNozzlePlacer(Direction.SOUTH)},
                        {getCornerPlacer(NORTH_EAST), getNozzlePlacer(Direction.EAST), getCornerPlacer(
                                SOUTH_EAST)},
                },
                {
                        {getAlembicPlacer(NORTH_WEST), getFencePlacer(Direction.WEST), getAlembicPlacer(
                                SOUTH_WEST)},
                        {getFencePlacer(Direction.NORTH), null, getNozzlePlacer(Direction.SOUTH)},
                        {getAlembicPlacer(NORTH_EAST), getNozzlePlacer(Direction.EAST), getFencePlacer(
                                Direction.SOUTH), getAlembicPlacer(SOUTH_EAST)},
                }
        };
    }

    public static class InfusionAltarPlacerImpls {
        public static IBlockPlacer getLitMatrixPlacer() {
            return ((level, pos, multipartMatchInfo)
                    -> setBlockAndSparkle(
                    level,
                    pos,
                    INFUSION_MATRIX().defaultBlockState().setValue(LIT, true)
            )
            );
        }

        public static IBlockPlacer getPillarPlacerDown(ComplexHorizontalDirection cornerType) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.INFUSION_PILLAR().defaultBlockState()
                                .setValue(InfusionPillarBlock.ABOVE, false)
                                .setValue(InfusionPillarBlock.FACING, cornerType);
                setBlockAndSparkle(level, pos, state);
            });
        }

        public static IBlockPlacer getPillarPlacerUp(ComplexHorizontalDirection cornerType) {
            return ((level, pos, multipartMatchInfo) -> {
                BlockState state =
                        ThaumcraftBlocks.ThaumcraftBlockInstances.INFUSION_PILLAR().defaultBlockState()
                                .setValue(InfusionPillarBlock.ABOVE, true)
                                .setValue(InfusionPillarBlock.FACING, cornerType);
                setBlockAndSparkle(level, pos, state);
            });
        }
    }

    public static class NodeJarPlacerImpls {
        public static final IBlockPlacer AIR_PLACER =
                (placeAtLevel, placeAtWorldPos, multipartMatchInfo) -> placeAtLevel.setBlock(
                        placeAtWorldPos,
                        Blocks.AIR.defaultBlockState(),
                        UPDATE_CLIENTS
                );
        public static final IBlockPlacer NODE_TO_JAR_PLACER =
                (placeAtLevel, placeAtWorldPos, multipartMatchInfo) -> {
                    if (getExistingBlockEntity(
                            placeAtLevel,
                            placeAtWorldPos
                    ) instanceof NodeBlockEntity nodeBlockEntity) {
                        var nodeInfo = nodeBlockEntity.getNodeInfo();
                        setBlockAndSparkle(
                                placeAtLevel,
                                placeAtWorldPos,
                                NODE_JAR().defaultBlockState()
                        );
                        if (getExistingBlockEntity(
                                placeAtLevel,
                                placeAtWorldPos
                        ) instanceof NodeJarBlockEntity nodeJarBlockEntity) {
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
    public static final IMultipartPlacer ADVANCED_ALCHEMICAL_FURNACE_PLACER =
            new SimpleMultipartPlacer(
                    AdvancedAlchemicalPlacerImpls.PLACER,
                    new BlockPos(1, 0, 1)
            );
    public static final IMultipartPlacer THAUMATORIUM_PLACER = new SimpleMultipartPlacer(
            new IBlockPlacer[][][]{
                    {{(_ig, _no, _red) -> {
                    }}},
                    {{(placeAtLevel, placeAtWorldPos, multipartMatchInfo) -> setBlockAndSparkle(
                            placeAtLevel,
                            placeAtWorldPos,
                            THAUMATORIUM_BOTTOM().defaultBlockState()
                    )}},
                    {{(placeAtLevel, placeAtWorldPos, multipartMatchInfo) -> setBlockAndSparkle(
                            placeAtLevel,
                            placeAtWorldPos,
                            THAUMATORIUM_TOP().defaultBlockState()
                    )}},
            },
            BlockPos.ZERO.above(2)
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
