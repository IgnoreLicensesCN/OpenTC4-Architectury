package thaumcraft.common.lib.world.feature;

import com.google.common.collect.ClassToInstanceMap;
import com.google.common.collect.MutableClassToInstanceMap;
import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import thaumcraft.api.listeners.worldgen.node.NodeGenContext;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.lib.world.feature.configuration.SilverwoodTreeConfiguration;

import java.util.IdentityHashMap;

import static thaumcraft.api.listeners.worldgen.node.NodeGenerationManager.createRandomNodeAt;
import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.SILVERWOOD_SAPLING;
import static thaumcraft.common.lib.world.registries.ThaumcraftWorldGen.PATCH_SHIMMER_LEAF_KEY;

//note that TreeConfiguration isnt used.
public class SilverwoodTreeFeature extends Feature<SilverwoodTreeConfiguration> {

    public SilverwoodTreeFeature(/*boolean doBlockNotify,int minHeight, int randomHeight*/) {
        this(SilverwoodTreeConfiguration.CODEC);
//        this.worldGen = !doBlockNotify;
//        this.minHeight = minHeight;
//        randomHeight = randomHeight;
    }

    public SilverwoodTreeFeature(Codec<SilverwoodTreeConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<SilverwoodTreeConfiguration> context) {
        var worldGenLevel = context.level();
        var pos = context.origin();
        var knotState = ThaumcraftBlocks.ThaumcraftBlockInstances.SILVERWOOD_KNOT().defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y);
        var leaveState = ThaumcraftBlocks.ThaumcraftBlockInstances.SILVERWOOD_LEAVES().defaultBlockState();
        var logFaceY = ThaumcraftBlocks.ThaumcraftBlockInstances.SILVERWOOD_LOG().defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Y);
        var logFaceX = ThaumcraftBlocks.ThaumcraftBlockInstances.SILVERWOOD_LOG().defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.X);
        var logFaceZ = ThaumcraftBlocks.ThaumcraftBlockInstances.SILVERWOOD_LOG().defaultBlockState().setValue(RotatedPillarBlock.AXIS, Direction.Axis.Z);

        var config = context.config();
        var randomHeight = config.randomHeight;
        var minHeight = config.minHeight;
        var worldGenerated = config.worldGenerated;

        var mutable = new BlockPos.MutableBlockPos();

        var x = pos.getX();
        var y = pos.getY();
        var z = pos.getZ();
        var random = worldGenLevel.getRandom();
        int height = random.nextInt(randomHeight) + minHeight;
        boolean yInWorld = y >= worldGenLevel.getMinBuildHeight() + 1 && y + height + 1 < worldGenLevel.getMaxBuildHeight();
        if (!yInWorld) {
            return false;
        }
        if (isBlocked(x, y, z, height, worldGenLevel, mutable)) {
            return false;
        }

        boolean canSurvive = SILVERWOOD_SAPLING().canSurvive(SILVERWOOD_SAPLING().defaultBlockState(), worldGenLevel, pos);
        if (!canSurvive) {
            return false;
        }


        placeLeaves(worldGenLevel, x, y, z, mutable, random, height, leaveState);
        placeCoreLogs(height, mutable, x, y, z, worldGenLevel, random, knotState, logFaceY);

        placeRootLogs(worldGenLevel, mutable, x, y, z, logFaceY, random, logFaceX, logFaceZ, height);

        placeDecoration(worldGenerated, worldGenLevel,context.chunkGenerator(),context.random(),mutable.set(x,y,z));

        return true;

    }

    private static void placeRootLogs(WorldGenLevel worldGenLevel, BlockPos.MutableBlockPos mutable, int x, int y, int z, BlockState logFaceY, RandomSource random, BlockState logFaceX, BlockState logFaceZ, int height) {
        worldGenLevel.setBlock(mutable.set(x - 1, y, z - 1), logFaceY, 3);
        worldGenLevel.setBlock(mutable.set(x - 1, y, z + 1), logFaceY, 3);
        worldGenLevel.setBlock(mutable.set(x + 1, y, z - 1), logFaceY, 3);
        worldGenLevel.setBlock(mutable.set(x + 1, y, z + 1), logFaceY, 3);

        if (random.nextInt(3) != 0) {
            worldGenLevel.setBlock(mutable.set(x - 1, y + 1, z - 1), logFaceY, 3);
        }

        if (random.nextInt(3) != 0) {
            worldGenLevel.setBlock(mutable.set(x + 1, y + 1, z + 1), logFaceY, 3);
        }

        if (random.nextInt(3) != 0) {
            worldGenLevel.setBlock(mutable.set(x - 1, y + 1, z + 1), logFaceY, 3);
        }

        if (random.nextInt(3) != 0) {
            worldGenLevel.setBlock(mutable.set(x + 1, y + 1, z - 1), logFaceY, 3);
        }

        worldGenLevel.setBlock(mutable.set(x - 2, y, z), logFaceX, 3);
        worldGenLevel.setBlock(mutable.set(x + 2, y, z), logFaceX, 3);
        worldGenLevel.setBlock(mutable.set(x, y, z - 2), logFaceZ, 3);
        worldGenLevel.setBlock(mutable.set(x, y, z + 2), logFaceZ, 3);

        worldGenLevel.setBlock(mutable.set(x - 2, y - 1, z), logFaceY, 3);
        worldGenLevel.setBlock(mutable.set(x + 2, y - 1, z), logFaceY, 3);
        worldGenLevel.setBlock(mutable.set(x, y - 1, z - 2), logFaceY, 3);
        worldGenLevel.setBlock(mutable.set(x, y - 1, z + 2), logFaceY, 3);

        worldGenLevel.setBlock(mutable.set(x - 1, y + (height - 4), z - 1), logFaceY, 3);
        worldGenLevel.setBlock(mutable.set(x + 1, y + (height - 4), z + 1), logFaceY, 3);
        worldGenLevel.setBlock(mutable.set(x - 1, y + (height - 4), z + 1), logFaceY, 3);
        worldGenLevel.setBlock(mutable.set(x + 1, y + (height - 4), z - 1), logFaceY, 3);
        if (random.nextInt(3) == 0) {
            worldGenLevel.setBlock(mutable.set(x - 1, y + (height - 5), z - 1), logFaceY, 3);
        }

        if (random.nextInt(3) == 0) {
            worldGenLevel.setBlock(mutable.set(x + 1, y + (height - 5), z + 1), logFaceY, 3);
        }

        if (random.nextInt(3) == 0) {
            worldGenLevel.setBlock(mutable.set(x - 1, y + (height - 5), z + 1), logFaceY, 3);
        }

        if (random.nextInt(3) == 0) {
            worldGenLevel.setBlock(mutable.set(x + 1, y + (height - 5), z - 1), logFaceY, 3);
        }

        worldGenLevel.setBlock(mutable.set(x - 2, y + (height - 4), z), logFaceX, 3);
        worldGenLevel.setBlock(mutable.set(x + 2, y + (height - 4), z), logFaceX, 3);
        worldGenLevel.setBlock(mutable.set(x, y + (height - 4), z - 2), logFaceZ, 3);
        worldGenLevel.setBlock(mutable.set(x, y + (height - 4), z + 2), logFaceZ, 3);
    }

    protected void placeDecoration(boolean worldGenerated, WorldGenLevel worldGenLevel, ChunkGenerator chunkGenerator, RandomSource randomSource, BlockPos placeAt) {
        if (worldGenerated) {
            var placedRef = worldGenLevel.holderLookup(Registries.PLACED_FEATURE).get(PATCH_SHIMMER_LEAF_KEY).orElse(null);
            if (placedRef != null) {
                var feature = placedRef.value();
                feature.place(worldGenLevel, chunkGenerator, randomSource, placeAt);
            }
        }
    }

    protected void placeCoreLogs(int height, BlockPos.MutableBlockPos mutable, int x, int y, int z, WorldGenLevel worldGenLevel, RandomSource random, BlockState knotState, BlockState logFaceY) {
        int nodeChance = (int) ((double) height * (double) 1.5F);
        boolean placedNode = false;

        int heightOffset;
        for (heightOffset = 0; heightOffset < height; ++heightOffset) {
            var canBeLogPos = mutable.set(x, y + heightOffset, z);
            var stateBeforeLog = worldGenLevel.getBlockState(canBeLogPos);
            if (stateBeforeLog.isAir()
                    || stateBeforeLog.is(BlockTags.LEAVES)
                    || stateBeforeLog.canBeReplaced()
            ) {
                if (heightOffset > 0 && !placedNode && random.nextInt(nodeChance) == 0) {
                    worldGenLevel.setBlock(canBeLogPos, knotState, 3);
                    ClassToInstanceMap<NodeGenContext> ctx = MutableClassToInstanceMap.create(new IdentityHashMap<>());
                    ctx.putInstance(NodeGenContext.DefaultNodeGenContext.class,NodeGenContext.DefaultNodeGenContext.SILVERWOOD_GEN);
                    createRandomNodeAt(
                            worldGenLevel,
                            canBeLogPos,
                            random,
                            ctx);
                    nodeChance += height;
                    placedNode = true;
                } else {
                    worldGenLevel.setBlock(canBeLogPos, logFaceY, 3);
                    placedNode = false;
                }

                worldGenLevel.setBlock(canBeLogPos.east(), logFaceY, 3);
                worldGenLevel.setBlock(canBeLogPos.west(), logFaceY, 3);
                worldGenLevel.setBlock(canBeLogPos.north(), logFaceY, 3);
                worldGenLevel.setBlock(canBeLogPos.south(), logFaceY, 3);
            }
        }
        worldGenLevel.setBlock(mutable.set(x, y + heightOffset, z), logFaceY, 3);
    }

    protected void placeLeaves(WorldGenLevel worldGenLevel, int x, int y, int z, BlockPos.MutableBlockPos mutable, RandomSource random, int height, BlockState leaveState) {
        int startY = y + height - 5;
        int endY = y + height + 3 + random.nextInt(3);

        for (int placeAtY = startY; placeAtY <= endY; ++placeAtY) {
            int cty = MathHelper.clamp_int(placeAtY, y + height - 3, y + height);

            for (int placeAtX = x - 5; placeAtX <= x + 5; ++placeAtX) {
                for (int placeAtZ = z - 5; placeAtZ <= z + 5; ++placeAtZ) {
                    double d3 = placeAtX - x;
                    double d4 = placeAtY - cty;
                    double d5 = placeAtZ - z;
                    double distSqr = d3 * d3 + d4 * d4 + d5 * d5;

                    var checkingState = worldGenLevel.getBlockState(mutable.set(placeAtX, placeAtY, placeAtZ));
                    boolean canBeReplacedByLeaves = blockCanBeReplacedByLeaves(checkingState);

                    if (distSqr < (double) (10 + random.nextInt(8)) && canBeReplacedByLeaves
                    ) {
                        worldGenLevel.setBlock(mutable.set(placeAtX,placeAtY,placeAtZ), leaveState, 3);
                    }
                }
            }
        }
    }

    protected boolean isBlocked(
            int x,
            int y,
            int z,
            int height,
            WorldGenLevel worldGenLevel,
            BlockPos.MutableBlockPos mutable) {
        int yUpper = y + height + 1;
        boolean heightInRange = y >= worldGenLevel.getMinBuildHeight() && yUpper < worldGenLevel.getMaxBuildHeight();
        if (!heightInRange) {
            return false;
        }
        for (int checkY = y; checkY <= yUpper; ++checkY) {
            byte checkXZRange = 1;
            if (checkY == y) {
                checkXZRange = 0;
            }

            if (checkY >= y + 1 + height - 2) {
                checkXZRange = 3;
            }
            for (int checkX = x - checkXZRange; checkX <= x + checkXZRange; ++checkX) {
                for (int checkZ = z - checkXZRange; checkZ <= z + checkXZRange; ++checkZ) {
                    var blockState = worldGenLevel.getBlockState(mutable.set(checkX, checkY, checkZ));
                    if (blockCanBeReplacedByLeaves(blockState) && checkY > y) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    protected boolean blockCanBeReplacedByLeaves(BlockState blockState) {
        return !blockState.isAir() && !blockState.is(BlockTags.LEAVES) && !blockState.canBeReplaced();
    }

}
