package thaumcraft.common.blocks;

import com.google.common.collect.MapMaker;
import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.mixin.client.render.ModelPredicateProviderRegistryAccessor;
import com.linearity.opentc4.mixinattachments.CoordLookupOwnerLevel;
import dev.architectury.registry.client.rendering.ColorHandlerRegistry;
import net.minecraft.client.color.block.BlockColors;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GrassColor;
import thaumcraft.api.nodes.NodeType;
import thaumcraft.api.warp.WarpInfo;
import thaumcraft.common.blocks.abstracts.AbstractCrystalBlock;
import thaumcraft.common.blocks.crafted.TallowCandleBlock;
import thaumcraft.common.blocks.worldgenerated.ores.AbstractInfusedStoneBlock;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.items.abstracts.IGoggles;
import thaumcraft.common.lib.utils.EntityUtils;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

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

    private static final Map<LivingEntity, Integer> mappingCache = new MapMaker().weakKeys().makeMap();//TODO:[maybe wont finished]insert to livingEntity(client mixin,since this texture is client-side logic) as a field

    public static void registerModelPredicateProviders() {

        ModelPredicateProviderRegistryAccessor.opentc4$register(
                SANITY_CHECKER(),
                new ResourceLocation(OpenTC4.MOD_ID, "warp_index"),
                (itemStack, clientLevel, livingEntity, i) ->
                        calculateWarpProgressKindStateForLiving(livingEntity)
        );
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
        ModelPredicateProviderRegistryAccessor.opentc4$register(
                COMPASS_STONE(),
                new ResourceLocation(OpenTC4.MOD_ID, "near_node"), (itemStack, clientLevel, livingEntity, i) -> {
                    if (livingEntity == null) {
                        return 0.0F;
                    }
                    AtomicBoolean foundNode = new AtomicBoolean(false);

                    var hasGoggles = false;
                    for (var stack : livingEntity.getArmorSlots()) {
                        if (stack.getItem() instanceof IGoggles goggles && goggles.showAsWearingGogglesOfRevealing(
                                stack, livingEntity
                        )) {
                            hasGoggles = true;
                            break;
                        }
                    }
                    boolean finalHasGoggles = hasGoggles;
                    if (clientLevel != null) {
                        for (var lookup : ((CoordLookupOwnerLevel) clientLevel).opentc4$getCoordLookupsForType(COORD_LOOKUP_KEY_FOR_NODE)) {
                            var iter = lookup.forItemsNearPosWithRangeIterator(livingEntity.blockPosition(), 256);
                            while (iter.hasNext()) {
                                var nodeBEs = iter.next();
                                for (var nodeBE : nodeBEs) {
                                    if (nodeBE.getNodeType() == NodeType.DARK) {
                                        var nodePos = nodeBE.getBlockPos();

                                        if (EntityUtils.isVisibleTo(
                                                finalHasGoggles ? (float) Math.PI / 2 //added to avoid players' anger
                                                        : 0.66F,
                                                livingEntity,
                                                nodePos.getCenter(),
                                                256.0F
                                        )
                                        ) {
                                            foundNode.set(true);//TODO:[maybe wont finished]"vote in democracy" to remove this "isVisible" condition needed
                                            break;
                                        }
                                    }
                                }
                            }
                            if (foundNode.get()) {
                                return 1.0F;
                            }
                        }
                    }
                    return 0.0F;
                }
        );
        ModelPredicateProviderRegistryAccessor.opentc4$register(
                SANITY_CHECKER(),
                new ResourceLocation(OpenTC4.MOD_ID, "warp_index"),
                (itemStack, clientLevel, livingEntity, i) ->
                        calculateWarpProgressKindStateForLiving(livingEntity)
        );
    }

    public static int calculateWarpProgressKindStateForLiving(LivingEntity livingEntity) {
        var info = WarpInfo.getFromLivingEntity(livingEntity);
        if (info == null) return 0;
        if (mappingCache.containsKey(livingEntity) && livingEntity.tickCount % 20 != 0) {
            return mappingCache.get(livingEntity);
        }
        int[] infoNotScaled = new int[4];
        infoNotScaled[0] = info.getPermWarp();
        infoNotScaled[1] = info.getStickyWarp();
        infoNotScaled[2] = info.getTempWarp();
        infoNotScaled[3] = Math.clamp(100 - infoNotScaled[0] - infoNotScaled[1] - infoNotScaled[2], 0, 100);
        int total = infoNotScaled[0] + infoNotScaled[1] + infoNotScaled[2] + infoNotScaled[3];
        double[] allScaledDouble = {infoNotScaled[0] * 8. / total, infoNotScaled[1] * 8. / total, infoNotScaled[2] * 8. / total, infoNotScaled[3] * 8. / total};

        int[] totalScaled = new int[4];
        double maxReminder = -1;
        int maxReminderIndex = -1;
        for (int i = 0; i < 4; i++) {
            totalScaled[i] = (int) allScaledDouble[i];
            double remaining = allScaledDouble[i] - totalScaled[i];
            if (remaining > maxReminder) {
                maxReminder = remaining;
                maxReminderIndex = i;
            }
        }
        if (maxReminderIndex != -1) {
            totalScaled[maxReminderIndex] += 1;
        }
        int resultIndex = arrayTo165Index(totalScaled);
        mappingCache.put(livingEntity, resultIndex);
        return resultIndex;
    }

    private static int arrayTo165Index(int[] arr) {
        // 假设 arr 长度为 4 且总和为 8
        int a = arr[0];
        int b = arr[1];
        int c = arr[2];

        int index = 0;

        // 1. 处理第一个数 a 带来的偏移量
        if (a > 0) {
            // 相当于执行了对 C(8-v+2, 2) 的求和化简
            index += (a * (a * a - 27 * a + 242)) / 6;
        }

        // 2. 处理第二个数 b 带来的偏移量
        if (b > 0) {
            int rem1 = 8 - a;
            // 相当于执行了对 (rem1 - v + 1) 的求sum化简
            index += b * (2 * rem1 - b + 3) / 2;
        }

        // 3. 处理第三个数 c 带来的偏移量
        index += c;

        return index;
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
