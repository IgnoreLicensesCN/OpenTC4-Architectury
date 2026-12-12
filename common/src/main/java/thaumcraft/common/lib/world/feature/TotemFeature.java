package thaumcraft.common.lib.world.feature;

import com.google.common.collect.ClassToInstanceMap;
import com.google.common.collect.MutableClassToInstanceMap;
import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import thaumcraft.api.listeners.worldgen.node.NodeGenContext;
import thaumcraft.common.config.Config;
import thaumcraft.common.lib.utils.Utils;
import thaumcraft.common.lib.world.feature.configuration.TotemConfiguration;

import java.util.IdentityHashMap;

import static net.minecraft.tags.BlockTags.LEAVES;
import static thaumcraft.api.listeners.worldgen.node.NodeGenerationManager.createRandomNodeAt;
import static thaumcraft.common.blocks.ThaumcraftBlocks.Tags.OBSIDIAN_TOTEM_CAN_GENERATE_ON;
import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.*;

//im lazy for this part so if you want to make it structure you may have to make pr yourselves.
public class TotemFeature extends Feature<TotemConfiguration> {
    public TotemFeature(){
        this(TotemConfiguration.CODEC);
    }
    public TotemFeature(Codec<TotemConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<TotemConfiguration> featurePlaceContext) {

        var randomPatchConfiguration = featurePlaceContext.config();
        RandomSource randomSource = featurePlaceContext.random();
        BlockPos blockPos = featurePlaceContext.origin();
        int i = 0;
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        int j = randomPatchConfiguration.xzSpread + 1;
        int k = randomPatchConfiguration.ySpread + 1;

        for (int l = 0; l < randomPatchConfiguration.tries; l++) {
            mutableBlockPos.setWithOffset(
                    blockPos,
                    randomSource.nextInt(j) - randomSource.nextInt(j),
                    randomSource.nextInt(k) - randomSource.nextInt(k),
                    randomSource.nextInt(j) - randomSource.nextInt(j)
            );
            if (randomSource.nextInt(10* Config.nodeRarity)==0 && startPlace(featurePlaceContext)) {
                return true;
            }
        }

        return false;
    }

    protected boolean startPlace(FeaturePlaceContext<TotemConfiguration> featurePlaceContext) {
        ClassToInstanceMap<NodeGenContext> ctx = MutableClassToInstanceMap.create(new IdentityHashMap<>());
        ctx.putInstance(NodeGenContext.DefaultNodeGenContext.class,NodeGenContext.DefaultNodeGenContext.EERIE_GEN);


        boolean placed = false;
        var random = featurePlaceContext.random();
        var world = featurePlaceContext.level();
        var pos = featurePlaceContext.origin();


        var maxHeight = world.getMaxBuildHeight();
        var minHeight = world.getMinBuildHeight();

        int x = pos.getX() + random.nextInt(16) - 8;
        int z = pos.getZ() + random.nextInt(16);
        var gotHeight = world.getHeight(Heightmap.Types.WORLD_SURFACE,x, z);
        BlockPos.MutableBlockPos mutable;
        {
            int top = gotHeight - 1;
            if (gotHeight == world.getMaxBuildHeight()) {
                top = Utils.getFirstUncoveredY(world, x, z) - 1;
            }
            if (top + 4 > world.getMaxBuildHeight()) {
                return false;
            }
            mutable = new BlockPos.MutableBlockPos(x, top, z);
        }
        //try move down
        var statePicked = world.getBlockState(mutable);
        if (!statePicked.isAir() && statePicked.is(LEAVES)) {
            do {
                mutable.move(Direction.DOWN);
            } while (
                    world.getBlockState(mutable).is(Blocks.GRASS_BLOCK)
                            && mutable.getY() > 40);
        }

        while (mutable.getY() > minHeight && world.getBlockState(mutable).canBeReplaced()) {
            mutable.move(Direction.DOWN);
        }

        if (world.getBlockState(mutable).is(OBSIDIAN_TOTEM_CAN_GENERATE_ON)) {
            int replaceableCounts = 0;
            var mutable2 = new BlockPos.MutableBlockPos(mutable.getX(), mutable.getY(), mutable.getZ());
            while (replaceableCounts < 3) {
                if (world.getBlockState(mutable2.move(Direction.UP)).canBeReplaced()){
                    replaceableCounts += 1;
                }else {
                    break;
                }

            }

            if (replaceableCounts >= 2) {
                world.setBlock(mutable,OBSIDIAN_TILE().defaultBlockState(),3);
                replaceableCounts = 1;

                while (world.getBlockState(mutable2.set(x, mutable.getY() + replaceableCounts, z)).canBeReplaced()
                         && replaceableCounts < 5) {
                    world.setBlock(mutable2,OBSIDIAN_TOTEM().defaultBlockState(),3);
                    if (replaceableCounts > 1
                            && random.nextInt(4) == 0
                            || replaceableCounts == 4
                    ) {
                        world.setBlock(mutable2, OBSIDIAN_TOTEM_WITH_NODE().defaultBlockState(), 3);
                        createRandomNodeAt(world, mutable2, random, ctx);
                        placed = true;
                        break;
                    }
                    ++replaceableCounts;
                }
            }
        }
        return placed;
    }
}
