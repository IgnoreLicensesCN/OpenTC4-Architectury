package thaumcraft.common.tiles.crafted;

import com.linearity.opentc4.mixin.accessors.ContainerOpenersCounterAccessor;
import com.linearity.opentc4.mixinattachments.ChestBlockEntityAccessor;
import com.linearity.opentc4.mixinattachments.ExtendedItemStack;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.ContainerOpenersCounter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;
import thaumcraft.common.tiles.ThaumcraftBlockEntities;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

import static com.linearity.opentc4.utils.LevelBlockEntityAccessing.getExistingBlockEntity;
import static com.linearity.opentc4.utils.consts.EntityTypeTests.ITEM_ENTITY_TEST;

public class HungryChestBlockEntity extends ChestBlockEntity {
    private NonNullList<ItemStack> items;
    public AtomicBoolean eating = new AtomicBoolean(false);

    @NotNullByDefault
    public static class HungryChestOpenersCounter extends ContainerOpenersCounter {
        private final ContainerOpenersCounterAccessor internal;

        public HungryChestOpenersCounter(ContainerOpenersCounterAccessor internal) {
            this.internal = internal;
        }

        public HungryChestOpenersCounter(ContainerOpenersCounter internal) {
            this((ContainerOpenersCounterAccessor) internal);
        }

        @Override
        protected void onOpen(Level level, BlockPos blockPos, BlockState blockState) {
            if (getExistingBlockEntity(level, blockPos) instanceof HungryChestBlockEntity hungryChest) {
                if (hungryChest.eating.getAndSet(false)) {
                    playSound(level, blockPos, blockState, SoundEvents.GENERIC_EAT);
                } else {
                    playSound(level, blockPos, blockState, SoundEvents.CHEST_OPEN);
                }
            } else {
                internal.opentc4$onOpen(level, blockPos, blockState);
            }

        }

        @Override
        protected void onClose(Level level, BlockPos blockPos, BlockState blockState) {
            if (getExistingBlockEntity(level, blockPos) instanceof HungryChestBlockEntity hungryChest) {
                if (hungryChest.eating.getAndSet(false)) {
                    playSound(level, blockPos, blockState, SoundEvents.GENERIC_EAT);
                } else {
                    playSound(level, blockPos, blockState, SoundEvents.CHEST_CLOSE);
                }
            } else {
                internal.opentc4$onClose(level, blockPos, blockState);
            }
        }

        @Override
        protected void openerCountChanged(Level level, BlockPos blockPos, BlockState blockState, int i, int j) {
            internal.opentc4$openerCountChanged(level, blockPos, blockState, i, j);
        }

        @Override
        protected boolean isOwnContainer(Player player) {
            return internal.opentc4$isOwnContainer(player);
        }
    }

    protected HungryChestBlockEntity(BlockEntityType<?> blockEntityType, BlockPos blockPos, BlockState blockState) {
        super(blockEntityType, blockPos, blockState);
        this.items = NonNullList.withSize(27, ItemStack.EMPTY);
        ((ChestBlockEntityAccessor) this).opentc4$setOpenersCounter(new HungryChestOpenersCounter(((ChestBlockEntityAccessor) this).opentc4$getOpenersCounter()));
    }

    public HungryChestBlockEntity(BlockPos blockPos, BlockState blockState) {
        this(ThaumcraftBlockEntities.BlockEntityTypeInstances.HUNGRY_CHEST(), blockPos, blockState);
    }

    static void playSound(Level level, BlockPos blockPos, BlockState blockState, SoundEvent soundEvent) {
        ChestType chestType = blockState.getValue(ChestBlock.TYPE);
        if (chestType != ChestType.LEFT) {
            double d = blockPos.getX() + 0.5;
            double e = blockPos.getY() + 0.5;
            double f = blockPos.getZ() + 0.5;
            if (chestType == ChestType.RIGHT) {
                Direction direction = ChestBlock.getConnectedDirection(blockState);
                d += direction.getStepX() * 0.5;
                f += direction.getStepZ() * 0.5;
            }

            level.playSound(null, d, e, f, soundEvent, SoundSource.BLOCKS, 0.5F, level.random.nextFloat() * 0.1F + 0.9F);
        }
    }

    public ContainerOpenersCounter getOpenersCounter() {
        return ((ChestBlockEntityAccessor) this).opentc4$getOpenersCounter();
    }

    @Override
    public void startOpen(@Nullable Player player) {
        var level = this.getLevel();
        if (level == null) return;

        if (!this.remove && (player == null || !player.isSpectator())) {
            getOpenersCounter().incrementOpeners(player, level, this.getBlockPos(), this.getBlockState());
        }
    }

    @Override
    public void stopOpen(@Nullable Player player) {
        var level = this.getLevel();
        if (level == null) return;
        if (!this.remove && (player == null || !player.isSpectator())) {
            getOpenersCounter().decrementOpeners(player, level, this.getBlockPos(), this.getBlockState());
        }
    }

    @Override
    protected @NotNull NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> nonNullList) {
        this.items = nonNullList;
    }

    @Override
    protected @NotNull AbstractContainerMenu createMenu(int i, Inventory inventory) {
        return ChestMenu.threeRows(i, inventory, this);
    }

    public void recheckOpen() {
        var level = this.getLevel();
        if (level == null) {
            return;
        }
        if (!this.remove) {
            getOpenersCounter().recheckOpeners(level, this.getBlockPos(), this.getBlockState());
        }
    }

    @Override
    public int getContainerSize() {
        return super.getContainerSize();
    }

    @Override
    protected @NotNull Component getDefaultName() {
        return Component.translatable("block.thaumcraft.hungry_chest");
    }

    @Override
    public void load(CompoundTag compoundTag) {
        super.load(compoundTag);
        this.items = NonNullList.withSize(this.getContainerSize(), ItemStack.EMPTY);
        if (!this.tryLoadLootTable(compoundTag)) {
            ContainerHelper.loadAllItems(compoundTag, this.items);
        }
    }

    @Override
    protected void saveAdditional(CompoundTag compoundTag) {
        super.saveAdditional(compoundTag);
        if (!this.trySaveLootTable(compoundTag)) {
            ContainerHelper.saveAllItems(compoundTag, this.items);
        }
    }

    public ItemStack addItem(ItemStack stack) {
        if (stack.isEmpty()) return ItemStack.EMPTY;

        NonNullList<ItemStack> items = this.getItems();

        for (ItemStack slot : items) {
            if (!slot.isEmpty()
                    && ItemStack.isSameItemSameTags(slot, stack)
                    && slot.getCount() < slot.getMaxStackSize()) {

                int canMove = Math.min(
                        stack.getCount(),
                        slot.getMaxStackSize() - slot.getCount()
                );

                slot.grow(canMove);
                stack.shrink(canMove);

                if (stack.isEmpty()) {
                    this.setChanged();
                    return ItemStack.EMPTY;
                }
            }
        }

        for (int i = 0; i < items.size(); i++) {
            ItemStack slot = items.get(i);
            if (slot.isEmpty()) {
                items.set(i, stack.copy());
                stack.setCount(0);
                this.setChanged();
                return ItemStack.EMPTY;
            }
        }

        return stack;
    }
    protected static final int EATING_COOLDOWN_PER_ITEM = 5;

    protected int eatingCooldownCounterOld = 0;
    protected int eatingCooldownCounter = 0;

    public boolean countEatingCooldown() {
        eatingCooldownCounterOld =  eatingCooldownCounter;
        if (eatingCooldownCounter > 0) {
            eatingCooldownCounter -= 1;
        }
        return eatingCooldownCounter == 0;
    }

    public void addEatingCooldownForEating() {
        eatingCooldownCounter += EATING_COOLDOWN_PER_ITEM;
    }

    @Override
    public float getOpenNess(float f) {
        float cooldownCounterOpenness = Math.clamp(Mth.lerp(f,eatingCooldownCounterOld,eatingCooldownCounter) / (float)EATING_COOLDOWN_PER_ITEM,0,1);
        return Math.max(cooldownCounterOpenness,super.getOpenNess(f));
    }

    public void clientTick(){
        if (this.level == null) return;
        if (!this.countEatingCooldown()) {
            return;
        }
        var blockPos = this.getBlockPos();
        BlockPos above = blockPos.above();

        listCache.clear();
        List<ItemEntity> list = new ArrayList<>(1);
        this.level.getEntities(
                ITEM_ENTITY_TEST,
                new AABB(above),
                e -> true,
                list,
                1
        );
        for (ItemEntity itemEntity : list) {
            this.addEatingCooldownForEating();
        }
        listCache.clear();
    }

    private final List<ItemEntity> listCache = new ArrayList<>(1);
    public void serverTick() {
        if (this.level == null) return;
        if (!this.countEatingCooldown()) {
            return;
        }
        var blockPos = this.getBlockPos();
        BlockPos above = blockPos.above();
        listCache.clear();
        this.level.getEntities(
                ITEM_ENTITY_TEST,
                new AABB(above),
                e -> true,
                listCache,
                1
        );//found from mc source for my mental illness(better performance)

        for (ItemEntity itemEntity : listCache) {
            ItemStack stack = itemEntity.getItem();
            this.eating.set(true);
            this.startOpen(null);
            ItemStack leftover = this.addItem(ExtendedItemStack.splitAll(stack));
            if (leftover.isEmpty()) {
                itemEntity.remove(Entity.RemovalReason.DISCARDED);
            } else {
                itemEntity.setItem(leftover);
            }
            this.stopOpen(null);
            this.addEatingCooldownForEating();
        }
        listCache.clear();
    }
}
