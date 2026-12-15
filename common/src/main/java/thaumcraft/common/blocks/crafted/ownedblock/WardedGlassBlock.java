package thaumcraft.common.blocks.crafted.ownedblock;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GlassBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;
import thaumcraft.common.items.abstracts.wandabstraction.wandinteractable.IWandInteractableOwnedBlock;
import thaumcraft.common.ClientFXUtils;

import static thaumcraft.api.ThaumcraftApiHelper.rayTraceIgnoringSource;

public class WardedGlassBlock extends GlassBlock implements IWandInteractableOwnedBlock {
    public WardedGlassBlock(Properties properties) {
        super(properties);
    }
    public WardedGlassBlock() {
        super(
                BlockBehaviour.Properties.copy(Blocks.GLASS)
                        .strength(-1,999)
                        .sound(SoundType.STONE)
                        .isValidSpawn(SuppressedWarningBlock::never)
                        .isRedstoneConductor(SuppressedWarningBlock::never)
                        .isSuffocating(SuppressedWarningBlock::never)
                        .isViewBlocking(SuppressedWarningBlock::never)
        );
    }
    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState blockState, @Nullable LivingEntity livingEntity, ItemStack itemStack) {
        super.setPlacedBy(level, pos, blockState, livingEntity, itemStack);
        setPlacedOwnedBlockBy(level, pos, blockState, livingEntity, itemStack);
    }
}
