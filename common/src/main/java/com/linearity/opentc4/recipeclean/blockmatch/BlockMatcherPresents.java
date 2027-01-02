package com.linearity.opentc4.recipeclean.blockmatch;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.material.Fluids;
import thaumcraft.common.blocks.ThaumcraftBlocks;

public class BlockMatcherPresents {
    public static final IBlockMatcher AIR_BLOCK_MATCHER = (atLevel, state, pos) -> state.isAir();
    public static final SimpleBlockMatcher OBSIDIAN_MATCHER = SimpleBlockMatcher.of(Blocks.OBSIDIAN);
    public static final SimpleBlockMatcher NETHER_BRICKS_MATCHER = SimpleBlockMatcher.of(Blocks.NETHER_BRICKS);
    public static final SimpleBlockMatcher IRON_BARS_MATCHER = SimpleBlockMatcher.of(Blocks.IRON_BARS);
    public static final TagAndStatePredicationBlockMatcher WOOD_HALF_BRICK_MATCHER = new TagAndStatePredicationBlockMatcher(
            TagBlockMatcher.of(BlockTags.WOODEN_SLABS),
            state ->
                 state.hasProperty(SlabBlock.TYPE)
                        && state.getValue(SlabBlock.TYPE) == SlabType.BOTTOM

    );
    public static final TagBlockMatcher GLASS_BLOCK_MATCHER = TagBlockMatcher.of(ThaumcraftBlocks.Tags.GLASS_BLOCKS);
    public static final SimpleFluidMatcher LAVA_SOURCE_MATCHER = new SimpleFluidMatcher(Fluids.LAVA, true);

    public static final SimpleBlockMatcher ADVANCED_ALCHEMICAL_CONSTRUCT_MATCHER = SimpleBlockMatcher.of(
            ThaumcraftBlocks.ThaumcraftBlockInstances.ADVANCED_ALCHEMICAL_CONSTRUCT()
    );
    public static final SimpleBlockMatcher ALCHEMICAL_CONSTRUCT_MATCHER = SimpleBlockMatcher.of(
            ThaumcraftBlocks.ThaumcraftBlockInstances.ALCHEMICAL_CONSTRUCT()
    );
    public static final SimpleBlockMatcher CRUCIBLE_MATCHER = SimpleBlockMatcher.of(
            ThaumcraftBlocks.ThaumcraftBlockInstances.CRUCIBLE()
    );
    public static final SimpleBlockMatcher ALCHEMICAL_FURNACE_MATCHER = SimpleBlockMatcher.of(
            ThaumcraftBlocks.ThaumcraftBlockInstances.ALCHEMICAL_FURNACE()
    );
    public static final SimpleBlockMatcher ARCANE_ALEMBIC_MATCHER = SimpleBlockMatcher.of(
            ThaumcraftBlocks.ThaumcraftBlockInstances.ARCANE_ALEMBIC()
    );
    public static final SimpleBlockMatcher ARCANE_STONE_BRICKS_MATCHER = SimpleBlockMatcher.of(
            ThaumcraftBlocks.ThaumcraftBlockInstances.ARCANE_STONE_BRICKS()
    );
    public static final SimpleBlockMatcher ARCANE_STONE_BLOCK_MATCHER = SimpleBlockMatcher.of(
            ThaumcraftBlocks.ThaumcraftBlockInstances.ARCANE_STONE_BLOCK()
    );
    public static final SimpleBlockMatcher INFUSION_MATRIX_MATCHER = SimpleBlockMatcher.of(
            ThaumcraftBlocks.ThaumcraftBlockInstances.INFUSION_MATRIX()
    );
    public static final SimpleBlockMatcher ARCANE_PEDESTAL_MATCHER = SimpleBlockMatcher.of(
            ThaumcraftBlocks.ThaumcraftBlockInstances.ARCANE_PEDESTAL()
    );

}
