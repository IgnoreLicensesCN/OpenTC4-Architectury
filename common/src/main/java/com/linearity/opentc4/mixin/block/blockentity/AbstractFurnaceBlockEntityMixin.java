package com.linearity.opentc4.mixin.block.blockentity;

import com.linearity.opentc4.mixinattachments.client.clientbe.AbstractFurnaceBlockEntityAccessor;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.common.blocks.abstracts.IVanillaFurnaceAttachmentBlock;

import java.util.concurrent.atomic.AtomicInteger;

@Mixin(AbstractFurnaceBlockEntity.class)
public abstract class AbstractFurnaceBlockEntityMixin implements AbstractFurnaceBlockEntityAccessor {
    @Shadow int litTime;
    @Shadow int litDuration;
    @Shadow int cookingProgress;
    @Shadow int cookingTotalTime;
    @Shadow protected abstract boolean isLit();

    @Override
    public int opentc4$getLitTime() {
        return litTime;
    }

    @Override
    public int opentc4$getLitDuration() {
        return litDuration;
    }

    @Override
    public int opentc4$getCookingProgress() {
        return cookingProgress;
    }

    @Override
    public int opentc4$getCookingTotalTime() {
        return cookingTotalTime;
    }

    @Override
    public void opentc4$setCookingProgress(int cookingProgress) {
        this.cookingProgress = cookingProgress;
    }

    @Override
    public void opentc4$setCookingTotalTime(int cookingTotalTime) {
        this.cookingTotalTime = cookingTotalTime;
    }

    @Override
    public void opentc4$setLitDuration(int litDuration) {
        this.litDuration = litDuration;
    }

    @Override
    public void opentc4$setLitTime(int litTime) {
        this.litTime = litTime;
    }

    @Override
    public boolean opentc4$isLit() {
        return isLit();
    }

    @Unique int opentc4$tickCount = 0;
    @Override
    public int opentc4$getTickCount() {
        return opentc4$tickCount;
    }

    @Override
    public void opentc4$setTickCount(int tickCount) {
        this.opentc4$tickCount = tickCount;
    }

    @Unique
    private final AtomicInteger opentc4$directionLoopingCounter = new AtomicInteger(0);

    @Override
    public int opentc4$incrementAndGetLoopingCounter(){
        return opentc4$directionLoopingCounter.incrementAndGet();
    }
    public int opentc4$getAndIncrementLoopingCounter(){
        return opentc4$directionLoopingCounter.getAndIncrement();
    }
    @Override
    public int opentc4$decrementAndGetDirectionLoopingCounter(){
        return opentc4$directionLoopingCounter.decrementAndGet();
    }
    @Override
    public int opentc4$getDirectionLoopingCounter(){
        return opentc4$directionLoopingCounter.get();
    }


    @Inject(method = "serverTick",at=@At("TAIL"))
    private static void opentc4$serverTick(Level level, BlockPos blockPos, BlockState blockState, AbstractFurnaceBlockEntity abstractFurnaceBlockEntity, CallbackInfo ci) {
        AbstractFurnaceBlockEntityAccessor accessor = (AbstractFurnaceBlockEntityAccessor) abstractFurnaceBlockEntity;
        if (accessor.opentc4$getAndIncrementLoopingCounter() == 0){
            accessor.opentc4$setTickCount(accessor.opentc4$getTickCount() + 1);
            for (Direction direction : Direction.values()) {
                BlockPos expectedAttachmentPos = blockPos.relative(direction);
                BlockState expectedAttachmentState = level.getBlockState(expectedAttachmentPos);
                if (expectedAttachmentState.getBlock() instanceof IVanillaFurnaceAttachmentBlock attachmentBlock) {
                    attachmentBlock.onVanillaFurnaceBurning(level,abstractFurnaceBlockEntity,blockState,blockPos,expectedAttachmentState,expectedAttachmentPos,ci);
                }
            }
        }
        accessor.opentc4$decrementAndGetDirectionLoopingCounter();
    }

    @Mixin(value = AbstractFurnaceBlockEntity.class,priority = Integer.MIN_VALUE / 2/*not a good idea*/)
    public static class FurnaceMultiBurnMixin{

        @ModifyArg(
                method = "burn",
                at = @At(
                        value = "INVOKE",
                        target = "Lnet/minecraft/world/item/ItemStack;grow(I)V"
                )
        )
        private static int opentc4$fixMultiOutputBurnCount(int originalOne,
                                                           @Local(argsOnly = true) RegistryAccess registryAccess,
                                                           @Local(argsOnly = true) @Nullable Recipe<?> recipe) {
            return recipe == null ? originalOne : recipe.getResultItem(registryAccess).getCount();
        }
        @ModifyConstant(
                method = "canBurn",
                constant = @Constant(intValue = 1),
                require = 0
        )
        private static int opentc4$fixMultiOutputMaxStackCheck(
                int originalOne,
                @Local(argsOnly = true) RegistryAccess registryAccess,
                @Local(argsOnly = true) @Nullable Recipe<?> recipe
        ) {
            return recipe != null ? recipe.getResultItem(registryAccess).getCount() : originalOne;
        }
    }
}

