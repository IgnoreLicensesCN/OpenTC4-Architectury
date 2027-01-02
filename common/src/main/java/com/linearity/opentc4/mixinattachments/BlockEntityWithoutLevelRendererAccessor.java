package com.linearity.opentc4.mixinattachments;

import net.minecraft.client.model.ShieldModel;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.TridentModel;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderDispatcher;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SkullBlock;
import net.minecraft.world.level.block.entity.*;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;

public interface BlockEntityWithoutLevelRendererAccessor {
//    private static final ShulkerBoxBlockEntity[] SHULKER_BOXES = (ShulkerBoxBlockEntity[]) Arrays.stream(
//                    DyeColor.values())
//            .sorted(Comparator.comparingInt(DyeColor::getId))
//            .map(arg -> new ShulkerBoxBlockEntity(arg, BlockPos.ZERO, Blocks.SHULKER_BOX.defaultBlockState()))
//            .toArray(ShulkerBoxBlockEntity[]::new);
//    private static final ShulkerBoxBlockEntity DEFAULT_SHULKER_BOX = new ShulkerBoxBlockEntity(BlockPos.ZERO, Blocks.SHULKER_BOX.defaultBlockState());
//    private final ChestBlockEntity chest = new ChestBlockEntity(BlockPos.ZERO, Blocks.CHEST.defaultBlockState());
//    private final ChestBlockEntity trappedChest = new TrappedChestBlockEntity(BlockPos.ZERO, Blocks.TRAPPED_CHEST.defaultBlockState());
//    private final EnderChestBlockEntity enderChest = new EnderChestBlockEntity(BlockPos.ZERO, Blocks.ENDER_CHEST.defaultBlockState());
//    private final BannerBlockEntity banner = new BannerBlockEntity(BlockPos.ZERO, Blocks.WHITE_BANNER.defaultBlockState());
//    private final BedBlockEntity bed = new BedBlockEntity(BlockPos.ZERO, Blocks.RED_BED.defaultBlockState());
//    private final ConduitBlockEntity conduit = new ConduitBlockEntity(BlockPos.ZERO, Blocks.CONDUIT.defaultBlockState());
//    private final DecoratedPotBlockEntity decoratedPot = new DecoratedPotBlockEntity(BlockPos.ZERO, Blocks.DECORATED_POT.defaultBlockState());
//    private ShieldModel shieldModel;
//    private TridentModel tridentModel;
//    private Map<SkullBlock.Type, SkullModelBase> skullModels;
//    private final BlockEntityRenderDispatcher blockEntityRenderDispatcher;
//    private final EntityModelSet entityModelSet;

    ChestBlockEntity opentc4$getChest() ;

    ChestBlockEntity opentc4$getTrappedChest() ;

    EnderChestBlockEntity opentc4$getEnderChest() ;

    BannerBlockEntity opentc4$getBanner() ;

    BedBlockEntity opentc4$getBed() ;

    ConduitBlockEntity opentc4$getConduit() ;

    DecoratedPotBlockEntity opentc4$getDecoratedPot() ;

    ShieldModel opentc4$getShieldModel() ;

    TridentModel opentc4$getTridentModel() ;

    Map<SkullBlock.Type, SkullModelBase> opentc4$getSkullModels() ;

    BlockEntityRenderDispatcher opentc4$getBlockEntityRenderDispatcher() ;

    EntityModelSet opentc4$getEntityModelSet() ;
}
