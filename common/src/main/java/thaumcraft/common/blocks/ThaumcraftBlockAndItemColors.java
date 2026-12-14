package thaumcraft.common.blocks;

import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.mixin.client.BlockColorsAccessor;
import com.linearity.opentc4.mixin.client.ItemColorAccessor;
import com.linearity.opentc4.mixin.client.render.ModelPredicateProviderRegistryAccessor;
import com.linearity.opentc4.mixinattachments.CoordLookupOwnerLevel;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.client.color.item.ItemColor;
import net.minecraft.client.color.item.ItemColors;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DyeableLeatherItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GrassColor;
import net.minecraft.world.level.block.Blocks;
import thaumcraft.api.nodes.NodeType;
import thaumcraft.common.blocks.abstracts.AbstractCrystalBlock;
import thaumcraft.common.blocks.crafted.TallowCandleBlock;
import thaumcraft.common.blocks.worldgenerated.ores.AbstractInfusedStoneBlock;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.items.abstracts.IGoggles;
import thaumcraft.common.items.misc.CompassStoneItem;
import thaumcraft.common.items.misc.SanityCheckerItem;
import thaumcraft.common.lib.utils.EntityUtils;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static thaumcraft.common.items.ThaumcraftItemInstances.*;
import static thaumcraft.common.tiles.abstracts.AbstractNodeBlockEntity.COORD_LOOKUP_KEY_FOR_NODE;

public class ThaumcraftBlockAndItemColors {

    public static final @RGBColor int TAINT_COLOR = 0x6d4189;

    public static void init() {
//        Minecraft client = Minecraft.getInstance();
//        BlockColors blockColors = client.getBlockColors();


        ColorHandlerRegistry.registerItemColors(
                (itemStack, i) -> AbstractCrystalBlock.CRYSTAL_COLORS[0],
                ThaumcraftItemInstances.AIR_SHARD()
        );
        ColorHandlerRegistry.registerItemColors(
                (itemStack, i) -> AbstractCrystalBlock.CRYSTAL_COLORS[1],
                ThaumcraftItemInstances.FIRE_SHARD()
        );
        ColorHandlerRegistry.registerItemColors(
                (itemStack, i) -> AbstractCrystalBlock.CRYSTAL_COLORS[2],
                ThaumcraftItemInstances.WATER_SHARD()
        );
        ColorHandlerRegistry.registerItemColors(
                (itemStack, i) -> AbstractCrystalBlock.CRYSTAL_COLORS[3],
                ThaumcraftItemInstances.EARTH_SHARD()
        );
        ColorHandlerRegistry.registerItemColors(
                (itemStack, i) -> AbstractCrystalBlock.CRYSTAL_COLORS[4],
                ThaumcraftItemInstances.ORDER_SHARD()
        );
        ColorHandlerRegistry.registerItemColors(
                (itemStack, i) -> AbstractCrystalBlock.CRYSTAL_COLORS[5],
                ThaumcraftItemInstances.ENTROPY_SHARD()
        );

    }

    public static void registerModelPredicateProviders() {

        ModelPredicateProviderRegistryAccessor.opentc4$register(BONE_BOW(), new ResourceLocation("pulling"), (itemStack, clientLevel, livingEntity, i) -> livingEntity != null && livingEntity.isUsingItem() && livingEntity.getUseItem() == itemStack ? 1.0F : 0.0F);
        ModelPredicateProviderRegistryAccessor.opentc4$register(
                BONE_BOW(), new ResourceLocation("pull"), (itemStack, clientLevel, livingEntity, i) -> {

                    if (livingEntity == null) {
                        return 0.0F;
                    }

                    return livingEntity.getUseItem() != itemStack
                            ? 0.0F
                            : (itemStack.getUseDuration() - livingEntity.getUseItemRemainingTicks())
                            / 20.0F;

                }
        );


        //TODO:[maybe wont finished]rotate the compass stone like compass(wtf)
        //TODO:[maybe wont finished]texture it
        ModelPredicateProviderRegistryAccessor.opentc4$register(
                COMPASS_STONE(),
                new ResourceLocation(OpenTC4.MOD_ID, "near_node"), ((itemStack, clientLevel, livingEntity, i) -> ((CompassStoneItem)(itemStack.getItem())).getNearNode(itemStack))
        );
        ModelPredicateProviderRegistryAccessor.opentc4$register(SANITY_CHECKER(), new ResourceLocation(OpenTC4.MOD_ID, "warp_index"), (itemStack, clientLevel, livingEntity, i) -> ((SanityCheckerItem)itemStack.getItem()).getWarpIndexFrom(itemStack));
    }



    public static void handleBlockColors(BlockColors blockColors) {
        registerCrystalColor(
                blockColors,
                ThaumcraftBlocks.ThaumcraftBlockInstances.AIR_CRYSTAL(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.FIRE_CRYSTAL(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.WATER_CRYSTAL(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.EARTH_CRYSTAL(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.ORDER_CRYSTAL(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.ENTROPY_CRYSTAL()
        );
        blockColors.register(
                (blockState, blockAndTintGetter, pos, i)
                        -> ThaumcraftBlocks.ThaumcraftBlockInstances.MIXED_CRYSTAL().particleColors[(int) (((pos == null ? 0x39c5bb : pos.asLong() * 3129871L) ^ 0xBADC0FFEEL) % ThaumcraftBlocks.ThaumcraftBlockInstances.MIXED_CRYSTAL().particleColors.length)],
                ThaumcraftBlocks.ThaumcraftBlockInstances.STRANGE_CRYSTALS()
        );
        registerCrystalColor(blockColors, ThaumcraftBlocks.ThaumcraftBlockInstances.STRANGE_CRYSTALS());
        registerForInfusedStone(
                blockColors,
                ThaumcraftBlocks.ThaumcraftBlockInstances.AIR_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.FIRE_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.WATER_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.EARTH_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.ORDER_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.ENTROPY_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.DEEPSLATE_AIR_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.DEEPSLATE_FIRE_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.DEEPSLATE_WATER_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.DEEPSLATE_EARTH_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.DEEPSLATE_ORDER_INFUSED_STONE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.DEEPSLATE_ENTROPY_INFUSED_STONE()
        );

        registerColorForTallowCandle(
                blockColors,
                ThaumcraftBlocks.ThaumcraftBlockInstances.WHITE_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.ORANGE_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.MAGENTA_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.LIGHT_BLUE_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.YELLOW_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.LIME_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.PINK_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.GRAY_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.LIGHT_GRAY_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.CYAN_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.PURPLE_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.BLUE_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.BROWN_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.GREEN_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.RED_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.BLACK_TALLOW_CANDLE()
        );

        blockColors.register(
                (blockState, blockAndTintGetter, blockPos, i) -> {
                    if (i == 1) {
                        return TAINT_COLOR;
                    }
                    return GrassColor.get(0.5D, 1.0D);
                },
                ThaumcraftBlocks.ThaumcraftBlockInstances.CRUSTED_TAINT(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.TAINTED_GRASS()
        );


        blockColors.register(
                Objects.requireNonNull(((BlockColorsAccessor)blockColors).opentc4$getInnerColors().byId(BuiltInRegistries.BLOCK.getId(Blocks.OAK_LEAVES))),
                ThaumcraftBlocks.ThaumcraftBlockInstances.GREATWOOD_LEAVES()
        );
    }

    public static void handleItemColors(ItemColors itemColors, BlockColors blockColors) {
        itemColors.register(
                (itemStack, i) -> i > 0 ? -1 : ((DyeableLeatherItem) itemStack.getItem()).getColor(itemStack),
                VOID_ROBE_CHESTPLATE(), VOID_ROBE_HELMET(), VOID_ROBE_LEGGINGS(), ROBE_BOOTS(), ROBE_CHESTPLATE(), ROBE_LEGGINGS()
        );

        itemColors.register(
                Objects.requireNonNull(((ItemColorAccessor)itemColors).opentc4$getInnerColors().byId(BuiltInRegistries.ITEM.getId(Blocks.GRASS_BLOCK.asItem()))),
                GREATWOOD_LEAVES()
        );
        registerColorForTallowCandle(
                itemColors,
                ThaumcraftBlocks.ThaumcraftBlockInstances.WHITE_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.ORANGE_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.MAGENTA_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.LIGHT_BLUE_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.YELLOW_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.LIME_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.PINK_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.GRAY_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.LIGHT_GRAY_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.CYAN_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.PURPLE_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.BLUE_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.BROWN_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.GREEN_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.RED_TALLOW_CANDLE(),
                ThaumcraftBlocks.ThaumcraftBlockInstances.BLACK_TALLOW_CANDLE()
        );
    }

    private static void registerCrystalColor(BlockColors blockColors, AbstractCrystalBlock... crystal) {
        blockColors.register(
                (blockState, blockAndTintGetter, blockPos, i)
                        -> ((AbstractCrystalBlock) blockState.getBlock()).particleColors[0], crystal
        );
    }

    private static void registerColorForTallowCandle(BlockColors blockColors, TallowCandleBlock... candle) {
        blockColors.register(
                (blockState, blockAndTintGetter, blockPos, i) -> ((TallowCandleBlock) blockState.getBlock()).color,
                candle
        );
    }
    private static void registerColorForTallowCandle(ItemColors itemColors, TallowCandleBlock... candle) {
        itemColors.register((itemStack, i) -> ((TallowCandleBlock)((BlockItem)itemStack.getItem()).getBlock()).color,candle);
    }

    public static void registerForInfusedStone(BlockColors blockColors, AbstractInfusedStoneBlock... infStone) {
        blockColors.register(
                (blockState, blockAndTintGetter, blockPos, i)
                        -> {
                    if (i == 0) {
                        return ((AbstractInfusedStoneBlock) blockState.getBlock()).rgbColor;
                    }
                    return 0xFFFFFF;
                }, infStone
        );
    }
}
