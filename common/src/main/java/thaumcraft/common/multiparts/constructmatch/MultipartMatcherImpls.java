package thaumcraft.common.multiparts.constructmatch;

import com.linearity.opentc4.recipeclean.blockmatch.IBlockMatcher;
import com.linearity.opentc4.recipeclean.blockmatch.SimpleBlockMatcher;
import net.minecraft.core.BlockPos;

import static com.linearity.opentc4.recipeclean.blockmatch.BlockMatcherPresents.*;
import static thaumcraft.common.blocks.ThaumcraftBlocks.ThaumcraftBlockInstances.AURA_NODE;

public class MultipartMatcherImpls {
    public static final SimpleMultipartConstructMatcher INFERNAL_FURNACE_CONSTRUCT_MATCHER =
            SimpleMultipartConstructMatcher.of(
                    new IBlockMatcher[][][]//[y][x][z]
                            {
                                    {
                                            {NETHER_BRICKS_MATCHER, OBSIDIAN_MATCHER, NETHER_BRICKS_MATCHER},//y=0,x=0
                                            {OBSIDIAN_MATCHER, OBSIDIAN_MATCHER, OBSIDIAN_MATCHER},//y=0,x=1
                                            {NETHER_BRICKS_MATCHER, OBSIDIAN_MATCHER, NETHER_BRICKS_MATCHER},//y=0,x=2
                                    },//y=0
                                    {
                                            {NETHER_BRICKS_MATCHER, OBSIDIAN_MATCHER, NETHER_BRICKS_MATCHER},//y=1,x=0
                                            {OBSIDIAN_MATCHER, LAVA_SOURCE_MATCHER, OBSIDIAN_MATCHER},//y=1,x=1
                                            {NETHER_BRICKS_MATCHER, IRON_BARS_MATCHER, NETHER_BRICKS_MATCHER},//y=1,x=2
                                            /*click here*/
                                    },//y=1,
                                    {
                                            {NETHER_BRICKS_MATCHER, OBSIDIAN_MATCHER, NETHER_BRICKS_MATCHER},//y=2,x=0
                                            {OBSIDIAN_MATCHER, null, OBSIDIAN_MATCHER},//y=2,x=1
                                            {NETHER_BRICKS_MATCHER, OBSIDIAN_MATCHER, NETHER_BRICKS_MATCHER},//y=2,x=2
                                    },//y=2
                            }, new BlockPos(2, 1, 1),
                    false, true, false,
                    false, false, false
            );
    public static final SimpleMultipartConstructMatcher ADVANCED_ALCHEMICAL_FURNACE_CONSTRUCT_MATCHER =
            SimpleMultipartConstructMatcher.of(
                    new IBlockMatcher[][][]{
                            {
                                    {ADVANCED_ALCHEMICAL_CONSTRUCT_MATCHER, ADVANCED_ALCHEMICAL_CONSTRUCT_MATCHER, ADVANCED_ALCHEMICAL_CONSTRUCT_MATCHER},
                                    {ADVANCED_ALCHEMICAL_CONSTRUCT_MATCHER, ALCHEMICAL_FURNACE_MATCHER/*click here*/, ADVANCED_ALCHEMICAL_CONSTRUCT_MATCHER},
                                    {ADVANCED_ALCHEMICAL_CONSTRUCT_MATCHER, ADVANCED_ALCHEMICAL_CONSTRUCT_MATCHER, ADVANCED_ALCHEMICAL_CONSTRUCT_MATCHER},
                            },
                            {
                                    {ARCANE_ALEMBIC_MATCHER, ALCHEMICAL_CONSTRUCT_MATCHER, ARCANE_ALEMBIC_MATCHER},
                                    {ALCHEMICAL_CONSTRUCT_MATCHER, null, ALCHEMICAL_CONSTRUCT_MATCHER},
                                    {ARCANE_ALEMBIC_MATCHER, ALCHEMICAL_CONSTRUCT_MATCHER, ARCANE_ALEMBIC_MATCHER},
                            }
                    }, new BlockPos(1, 0, 1),
                    false,
                    false,
                    false,
                    false,
                    false,
                    false
            );
    public static final SimpleMultipartConstructMatcher THAUMATORIUM_CONSTRUCT_MATCHER =
            SimpleMultipartConstructMatcher.of(
                    new IBlockMatcher[][][]{
                            {{CRUCIBLE_MATCHER}},
                            {{ALCHEMICAL_CONSTRUCT_MATCHER}},
                            {{ALCHEMICAL_CONSTRUCT_MATCHER}}
                    }, BlockPos.ZERO.above(2),
                    false,
                    false,
                    false,
                    false,
                    false,
                    false
            );
    public static final SimpleMultipartConstructMatcher INFUSION_ALTAR_CONSTRUCT_MATCHER =
            SimpleMultipartConstructMatcher.of(
                    new IBlockMatcher[][][]{
                            {
                                    {ARCANE_STONE_BRICKS_MATCHER, null, ARCANE_STONE_BRICKS_MATCHER,},
                                    {null, ARCANE_PEDESTAL_MATCHER, null,},
                                    {ARCANE_STONE_BRICKS_MATCHER, null, ARCANE_STONE_BRICKS_MATCHER,},
                            },
                            {
                                    {ARCANE_STONE_BLOCK_MATCHER, null, ARCANE_STONE_BLOCK_MATCHER,},
                                    {null, null, null,},
                                    {ARCANE_STONE_BLOCK_MATCHER, null, ARCANE_STONE_BLOCK_MATCHER,},
                            },
                            {
                                    {null, null, null,},
                                    {null, INFUSION_MATRIX_MATCHER, null,},
                                    {null, null, null,},
                            }
                    },
                    new BlockPos(1, 2, 1),
                    false, false, false,
                    false, false, false
            );
    public static final SimpleMultipartConstructMatcher NODE_JAR_CONSTRUCT_MATCHER = SimpleMultipartConstructMatcher.of(
            new IBlockMatcher[][][]{
                    {
                            {GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER,},
                            {GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER,},
                            {GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER,},
                    },
                    {
                            {GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER,},
                            {GLASS_BLOCK_MATCHER, SimpleBlockMatcher.of(AURA_NODE()), GLASS_BLOCK_MATCHER,},
                            {GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER,},
                    },
                    {
                            {GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER,},
                            {GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER,},
                            {GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER, GLASS_BLOCK_MATCHER,},
                    },
                    {
                            {WOOD_HALF_BRICK_MATCHER, WOOD_HALF_BRICK_MATCHER, WOOD_HALF_BRICK_MATCHER,},
                            {WOOD_HALF_BRICK_MATCHER, WOOD_HALF_BRICK_MATCHER, WOOD_HALF_BRICK_MATCHER,},
                            {WOOD_HALF_BRICK_MATCHER, WOOD_HALF_BRICK_MATCHER, WOOD_HALF_BRICK_MATCHER,},
                    },
            },
            new BlockPos(2,1,1),
            false, true, false,
            false, false, false
    );
}
