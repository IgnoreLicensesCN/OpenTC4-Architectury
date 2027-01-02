package thaumcraft.common.tiles.crafted.infernalfurnace;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.visnet.VisNetHandler;
import thaumcraft.common.blocks.ThaumcraftBlocks;
import thaumcraft.common.blocks.abstracts.IInfernalFurnaceTickDiscounter;
import thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceBarBlock;
import thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceLavaBlock;
import thaumcraft.common.tiles.ThaumcraftBlockEntities;
import thaumcraft.common.tiles.TileThaumcraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.linearity.opentc4.Consts.InfernalFurnaceBlockEntityTagAccessors.PROCESSED_TICKS_ACCESSOR;
import static com.linearity.opentc4.Consts.InfernalFurnaceBlockEntityTagAccessors.PROCESSING_ITEM_STACK_ACCESSOR;

public class InfernalFurnaceBlockEntity extends TileThaumcraft {
    protected NonNullList<ItemStack> items = NonNullList.withSize(32, ItemStack.EMPTY);
    public int processedTick = 0;
    public int speedyTime = 0;
    protected ItemStack processingStack = ItemStack.EMPTY;

    public InfernalFurnaceBlockEntity(
            BlockEntityType<?> blockEntityType,
            BlockPos blockPos,
            BlockState blockState
    ) {
        super(blockEntityType, blockPos, blockState);
    }

    public InfernalFurnaceBlockEntity(BlockPos blockPos, BlockState blockState) {
        this(
                ThaumcraftBlockEntities.BlockEntityTypeInstances.INFERNAL_FURNACE(),
                blockPos,
                blockState
        );
    }

    public void serverTick() {
        if (!(this.level instanceof ServerLevel serverLevel)) {
            return;
        }
        if (processingStack.isEmpty()) {
            processedTick = 0;
            for (ItemStack itemStack : items) {
                if (!itemStack.isEmpty()) {
                    processingStack = itemStack.split(1);
                }
            }
        }
        if (!processingStack.isEmpty()) {
            InfernalFurnaceOutput outputs = calculateOutput(processingStack, serverLevel);
            if (outputs.outputStacks.length == 0) {
                processedTick = 0;
                processingStack.setCount(0);
                serverLevel.playSound(
                        null,
                        this.getBlockPos(),
                        SoundEvents.FIRE_EXTINGUISH,
                        SoundSource.BLOCKS,
                        1.0f,
                        1.0f
                );
                return;
            }
            processedTick++;
            if (speedyTime == 0) {
                this.tryConsumeCentiVis();
            }
            if (processedTick >= calculateRequiredProcessTick()) {
                processingStack.shrink(1);
                outputResult(outputs);
                level.blockEvent(
                        this.getBlockPos().relative(getBarDirection()),
                        ThaumcraftBlocks.ThaumcraftBlockInstances.INFERNAL_FURNACE_BAR(),
                        1, 0
                );
            }
            if (speedyTime > 0) {
                speedyTime--;
            }
        }
    }

    public static final double OUTPUT_OFFSET = 1.6;
    public static final double OUTPUT_VELOCITY = 0.13;
    public static final Vec3 outputVelocityRelatedInMultipart = new Vec3(0.13, 0, 0);

    private static final ThreadLocal<BlockPos.MutableBlockPos> BAR_DIR_HELPER_THREADLOCAL =
            ThreadLocal.withInitial(BlockPos.MutableBlockPos::new);

    public Direction getBarDirection() {
        Direction d = Direction.NORTH;
        if (level != null) {
            for (var direction : Direction.Plane.HORIZONTAL) {
                var relativeState =
                        level.getBlockState(BAR_DIR_HELPER_THREADLOCAL.get().setWithOffset(
                                getBlockPos(),
                                direction
                        ));
                if (relativeState.getBlock() instanceof InfernalFurnaceBarBlock) {
                    return relativeState.getValue(InfernalFurnaceBarBlock.FACING);
                }
            }
        }
        return d;
    }

    public void outputResult(InfernalFurnaceOutput outputs) {
        if (this.level == null) {
            return;
        }
        var pos = this.getBlockPos();
        var dir = getBarDirection();
        for (ItemStack toOutput : outputs.outputStacks) {
            if (toOutput == null || toOutput.isEmpty()) {
                continue;
            }
            ItemEntity itemEntity = new ItemEntity(
                    this.level,
                    pos.getX() + 0.5 + dir.getStepX() * OUTPUT_OFFSET,
                    pos.getY() + 0.5 + dir.getStepY() * OUTPUT_OFFSET,
                    pos.getZ() + 0.5 + dir.getStepZ() * OUTPUT_OFFSET,
                    toOutput,
                    OUTPUT_VELOCITY * dir.getStepX(),
                    OUTPUT_VELOCITY * dir.getStepY(),
                    OUTPUT_VELOCITY * dir.getStepZ()
            );
            this.level.addFreshEntity(itemEntity);
        }
        if (outputs.outputExpCount > 0) {
            ExperienceOrb experienceOrb = new ExperienceOrb(
                    this.level,
                    pos.getX() + 0.5 + dir.getStepX() * OUTPUT_OFFSET,
                    pos.getY() + 0.5 + dir.getStepY() * OUTPUT_OFFSET,
                    pos.getZ() + 0.5 + dir.getStepZ() * OUTPUT_OFFSET,
                    outputs.getOutputExp(this.level.getRandom())
            );
            this.level.addFreshEntity(experienceOrb);
        }
    }

    public record InfernalFurnaceOutput(ItemStack[] outputStacks, float outputExpCount) {
        public int getOutputExp(RandomSource random) {
            return ((int) outputExpCount) + (random.nextFloat() <= (outputExpCount - ((int) outputExpCount)) ? 1 : 0);
        }
    }

    public static final Map<Level, Map<ItemStack, InfernalFurnaceOutput>> outputCache =
            new ConcurrentHashMap<>();

    //note that multi-items (input count >= 1 or input type != 1) input isn't supported here
    @NotNull
    public InfernalFurnaceOutput calculateOutput(ItemStack input, Level level) {
        return outputCache.computeIfAbsent(level, k -> new ConcurrentHashMap<>())
                .computeIfAbsent(
                        input,
                        inStack -> {
                            List<ItemStack> outputStacks = new ArrayList<>();
                            for (var smeltingRecipe : level.getRecipeManager()
                                    .getAllRecipesFor(RecipeType.SMELTING)) {
                                var ingredients = smeltingRecipe.getIngredients();

                                boolean matchesIngredient = false;
                                for (var ingredient : ingredients) {
                                    if (ingredient.test(inStack)) {
                                        matchesIngredient = true;
                                    }
                                }
                                if (!matchesIngredient) {
                                    continue;
                                }
                                var vanillaResult =
                                        smeltingRecipe.getResultItem(level.registryAccess());
                                float exp = smeltingRecipe.getExperience();
                                var thaumcraftSmeltingBonus =
                                        InfernalFurnaceLavaBlock.InfernalFurnaceSmeltingBonusManager.getSmeltingBonus(
                                                inStack);
                                if (!vanillaResult.isEmpty()) {
                                    outputStacks.add(vanillaResult.copy());
                                }
                                outputStacks.add(thaumcraftSmeltingBonus);
                                return new InfernalFurnaceOutput(
                                        outputStacks.toArray(new ItemStack[0]),
                                        exp
                                );
                            }
                            return new InfernalFurnaceOutput(new ItemStack[0], 0);
                        }
                );
    }

    public int calculateRequiredProcessTick() {
        return (this.speedyTime > 0 ? 80 : 140) - this.getProcessingTickDiscounts();
    }

    public static final Map<Direction, BlockPos>
            EXPOSED_DIRECTIONS_AND_EXPECTED_DISCOUNTER_POSITION_RELATIVE = Map.of(
            Direction.SOUTH, new BlockPos(0, 0, 2),
            Direction.NORTH, new BlockPos(0, 0, -2),
//            Direction.EAST,new  BlockPos(2,0,0),
            Direction.WEST, new BlockPos(-2, 0, 0),
            Direction.DOWN, new BlockPos(0, -2, 0)
    );

    private static final ThreadLocal<BlockPos.MutableBlockPos> PROCESSING_TICK_DISCOUNT_HELPER =
            ThreadLocal.withInitial(BlockPos.MutableBlockPos::new);

    public int getProcessingTickDiscounts() {
        int discount = 0;
        if (level == null) {
            return discount;
        }
        for (var dir : Direction.values()) {
            if (dir == Direction.UP) {
                continue;
            }
            var mutable = PROCESSING_TICK_DISCOUNT_HELPER.get();
            var selfPos = getBlockPos();
            var probablyDiscounterState = level.getBlockState(mutable.set(
                    selfPos.getX() + dir.getStepX() * 2,
                    selfPos.getY() + dir.getStepY() * 2,
                    selfPos.getZ() + dir.getStepZ() * 2
            ));
            if (probablyDiscounterState.getBlock() instanceof IInfernalFurnaceTickDiscounter discounter) {
                discount += discounter.getInfernalFurnaceTickDiscount(
                        level,
                        probablyDiscounterState,
                        mutable,
                        dir
                );
            }
        }
        return discount;
    }

    public void tryConsumeCentiVis() {
        speedyTime +=
                VisNetHandler.drainCentiVis(this.level, this.getBlockPos(), Aspects.FIRE, 5, 8);
    }

    public ItemStack insertItemStack(ItemStack itemStackIn) {
        for (int i = 0; i < items.size(); i++) {
            if (items.get(i).isEmpty()) {
                items.set(i, itemStackIn);
                return ItemStack.EMPTY;
            }
        }
        return itemStackIn;
    }

    @Override
    public void writeCustomNBT(CompoundTag compoundTag) {
        PROCESSED_TICKS_ACCESSOR.writeIntToCompoundTag(compoundTag, processedTick);
        PROCESSING_ITEM_STACK_ACCESSOR.writeToCompoundTag(compoundTag, processingStack);
        ContainerHelper.saveAllItems(compoundTag, this.items);
    }

    @Override
    public void readCustomNBT(CompoundTag compoundTag) {
        ContainerHelper.loadAllItems(compoundTag, this.items);
        processedTick = PROCESSED_TICKS_ACCESSOR.readIntFromCompoundTag(compoundTag);
        processingStack = PROCESSING_ITEM_STACK_ACCESSOR.readFromCompoundTag(compoundTag);
    }

}
