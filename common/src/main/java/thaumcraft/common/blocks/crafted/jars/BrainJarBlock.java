package thaumcraft.common.blocks.crafted.jars;

import com.linearity.opentc4.annotations.SoftImplement;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.IValueContainerBasedComparatorSignalProviderBlockEntity;
import thaumcraft.api.blockapi.IEnchantmentPowerProviderBlock;
import thaumcraft.common.tiles.ThaumcraftBlockEntities;
import thaumcraft.common.tiles.crafted.jars.BrainJarBlockEntity;

public class BrainJarBlock extends JarBlock implements EntityBlock, IEnchantmentPowerProviderBlock {
    public BrainJarBlock(Properties properties) {
        super(properties);
    }
    public BrainJarBlock(){
        this(JAR_PROPERTIES);
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        if (blockState.getBlock() == this) {
            return new BrainJarBlockEntity(blockPos,blockState);
        }
        return null;
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState blockState, BlockEntityType<T> blockEntityType) {
        if (blockEntityType == ThaumcraftBlockEntities.BlockEntityTypeInstances.BRAIN_JAR()) {
            if (level.isClientSide()) {
                return ((level1, blockPos, blockState1, blockEntity) -> {
                    if (blockEntity instanceof BrainJarBlockEntity brainJar) {
                        brainJar.clientTick();
                    }
                });
            }
            return ((level1, blockPos, blockState1, blockEntity) -> {
                if (blockEntity instanceof BrainJarBlockEntity brainJar) {
                    brainJar.serverTick();
                }
            });
        }
        return null;
    }

    @Override
    public @NotNull InteractionResult use(BlockState blockState, Level level, BlockPos blockPos, Player player, InteractionHand interactionHand, BlockHitResult blockHitResult) {
        var be = LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos);
        if (be instanceof BrainJarBlockEntity brainJar) {
            if (level.isClientSide()) {
                playJarSound(level,blockPos,.2f);
                return InteractionResult.SUCCESS;
            }
            brainJar.eatDelay = 40;


            int xpsToDrop = level.random.nextInt(Math.min(brainJar.xp + 1, 64));
            if (xpsToDrop > 0) {
                brainJar.xp -= xpsToDrop;

                dropXPsToOrbs(level, xpsToDrop,blockPos);
                brainJar.markDirtyAndUpdateSelf();
            }
            return InteractionResult.CONSUME;
        }
        return super.use(blockState, level, blockPos, player, interactionHand, blockHitResult);
    }

    protected void dropXPsToOrbs(Level level,int xp, BlockPos blockPos) {
        var addToPos = blockPos.getCenter();
        while (xp > 0) {
            int var2 = ExperienceOrb.getExperienceValue(xp);
            xp -= var2;
            level.addFreshEntity(new ExperienceOrb(level, addToPos.x,addToPos.y,addToPos.z, var2));
        }
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean isMoving) {
        var be = LevelBlockEntityAccessing.getExistingBlockEntity(level, pos);
        if (be instanceof BrainJarBlockEntity brainJar) {
            if (!level.isClientSide()) {
                dropXPsToOrbs(level,brainJar.xp, pos);
            }
        }
        super.onRemove(state, level, pos, newState, isMoving);
    }

    @Override
    public boolean hasAnalogOutputSignal(BlockState arg) {
        return true;
    }

    @Override
    public int getAnalogOutputSignal(BlockState state, Level level, BlockPos pos) {
        return !(LevelBlockEntityAccessing.getExistingBlockEntity(level, pos) instanceof IValueContainerBasedComparatorSignalProviderBlockEntity signalProvider)
                ? 0 : signalProvider.getComparatorSignal();
    }


    @SoftImplement("IForgeBlock")
    @Override
    public float getEnchantPowerBonus(BlockState state, LevelReader world, BlockPos pos) {
        return 2;
    }
}
