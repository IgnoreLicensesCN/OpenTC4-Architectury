package thaumcraft.common.blocks.multipartcomponent.infernalfurnace;

import com.linearity.annotations.InterfaceShouldAttachTo;
import com.linearity.opentc4.recipeclean.itemmatch.RecipeItemMatcher;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import com.linearity.opentc4.utils.collectionlike.SimplePair;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.pathfinder.PathComputationType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.blockapi.IEntityInLavaBlock;
import thaumcraft.common.items.ThaumcraftItemInstances;
import thaumcraft.common.tiles.ThaumcraftBlockEntities;
import thaumcraft.common.tiles.crafted.infernalfurnace.InfernalFurnaceBlockEntity;

import java.util.*;
import java.util.function.Function;
import java.util.function.Supplier;

import static thaumcraft.common.items.ThaumcraftItems.ItemTags.*;

public class InfernalFurnaceLavaBlock extends AbstractInfernalFurnaceComponent implements IEntityInLavaBlock, EntityBlock {

    public static final VoxelShape STABLE_SHAPE = Block.box(0.0, 0.0, 0.0, 16.0, 8.0, 16.0);

    public InfernalFurnaceLavaBlock(Properties properties) {
        super(properties);
    }

    public InfernalFurnaceLavaBlock() {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.FIRE)
                .replaceable()
                .noCollission()
                .strength(10.0F, 500.0F)
                .lightLevel(blockStatex -> 13)
                .pushReaction(PushReaction.DESTROY)
                .noLootTable()
                .sound(SoundType.EMPTY)
        );
    }


    public static final BlockPos SELF_POS_1_1_1 = new BlockPos(1, 1, 1);

    @InterfaceShouldAttachTo({Item.class})
    public interface IInfernalFurnaceBonusOwnerItem {
        @NotNull("but could be empty") ItemStack getInfernalFurnaceBonus(ItemStack stack);
    }

    //TODO:[maybe wont finished]listener api
    public static class InfernalFurnaceSmeltingBonusManager {
        private static final List<SimplePair<RecipeItemMatcher, Supplier<ItemStack>>> INFERNAL_FURNACE_SMELTING_BONUS_MATCHERS = new ArrayList<>();
        private static final Map<Item, Supplier<ItemStack>> INFERNAL_FURNACE_SMELTING_BONUS_FOR_ITEMS = new IdentityHashMap<>();
        private static final Map<TagKey<Item>, Supplier<ItemStack>> INFERNAL_FURNACE_SMELTING_BONUS_FOR_TAGS = new HashMap<>();

        private static final Map<Item, Supplier<ItemStack>> INFERNAL_FURNACE_SMELTING_BONUS_FOR_TAGS_CACHED = new IdentityHashMap<>();

        private static final List<Function<ItemStack, ItemStack>> SMELTING_BONUS_GETTERS = new ArrayList<>();

        static {
            SMELTING_BONUS_GETTERS.add(s -> {
                if (s.getItem() instanceof IInfernalFurnaceBonusOwnerItem bonusOwner) {
                    return bonusOwner.getInfernalFurnaceBonus(s);
                }
                return ItemStack.EMPTY;
            });
            SMELTING_BONUS_GETTERS.add(InfernalFurnaceSmeltingBonusManager::fromItemMapping);
            SMELTING_BONUS_GETTERS.add(InfernalFurnaceSmeltingBonusManager::fromTag);
            SMELTING_BONUS_GETTERS.add(InfernalFurnaceSmeltingBonusManager::fromItemMatcher);
        }

        /**
         * Returns the bonus item produced from a smelting operation in the infernal furnace
         *
         * @param in The input of the smelting operation. e.g. new ItemStack(oreGold)
         * @return the The bonus item that can be produced
         */
        public static @NotNull ItemStack getSmeltingBonus(ItemStack in) {
            for (var getter : SMELTING_BONUS_GETTERS) {
                var out = getter.apply(in);
                if (out != null && !out.isEmpty()) {
                    return out;
                }
            }
            return ItemStack.EMPTY;
        }

        private static @Nullable ItemStack fromItemMatcher(ItemStack in) {
            for (var pair : INFERNAL_FURNACE_SMELTING_BONUS_MATCHERS) {
                if (pair.a().opentc4$matches(in)) {
                    var result = pair.b().get();
                    if (result != null && !result.isEmpty()) {
                        return result;
                    }
                }
            }
            return null;
        }

        private static @Nullable ItemStack fromTag(ItemStack in) {
            return INFERNAL_FURNACE_SMELTING_BONUS_FOR_TAGS_CACHED.computeIfAbsent(
                    in.getItem(), i -> {
                        var tag = i.builtInRegistryHolder()
                                .tags()
                                .filter(INFERNAL_FURNACE_SMELTING_BONUS_FOR_TAGS::containsKey)
                                .findFirst()
                                .orElse(null);
                        if (tag == null) {
                            return () -> ItemStack.EMPTY;
                        }
                        var result = INFERNAL_FURNACE_SMELTING_BONUS_FOR_TAGS.get(tag);
                        if (result == null) {
                            return () -> ItemStack.EMPTY;
                        }
                        return result;
                    }
            ).get();
        }

        private static @Nullable ItemStack fromItemMapping(ItemStack in) {
            var outSupplier = INFERNAL_FURNACE_SMELTING_BONUS_FOR_ITEMS.get(in.getItem());
            ItemStack out = null;
            if (outSupplier != null) {
                out = outSupplier.get();
                if (out != null && !out.isEmpty()) {
                    return out;
                }
            }
            return null;
        }

        public static void addInfernalFurnaceSmeltingBonus(Item in, Supplier<ItemStack> out) {
            INFERNAL_FURNACE_SMELTING_BONUS_FOR_ITEMS.put(in, out);
        }

        public static void addInfernalFurnaceSmeltingBonus(TagKey<Item> in, Supplier<ItemStack> out) {
            INFERNAL_FURNACE_SMELTING_BONUS_FOR_TAGS.put(in, out);
        }

        /**
         * This method is used to determine what bonus items are generated when the infernal furnace smelts items
         *
         * @param in  The tag string input of the smelting operation. e.g. "oreGold"
         * @param out The bonus item that can be produced from the smelting operation e.g. new ItemStack(nuggetGold,0,0).
         *            Stacksize should be 0 unless you want to guarantee that at least 1 item is always produced.
         */
        public static void addInfernalFurnaceSmeltingBonus(RecipeItemMatcher in, Supplier<ItemStack> out) {
            INFERNAL_FURNACE_SMELTING_BONUS_MATCHERS.add(new SimplePair<>(in, out));
        }

        public static void onDatapackReload() {
            clearLoaded();
            initBonus();
        }

        private static void clearLoaded() {
            INFERNAL_FURNACE_SMELTING_BONUS_FOR_TAGS_CACHED.clear();

            INFERNAL_FURNACE_SMELTING_BONUS_MATCHERS.clear();
            INFERNAL_FURNACE_SMELTING_BONUS_FOR_ITEMS.clear();
            INFERNAL_FURNACE_SMELTING_BONUS_FOR_TAGS.clear();
        }

        private static void initBonus() {
            for (var oreName : ORE_NAMES) {
                var nuggetSupplier = itemStackSupplierForTags(getNuggetTags(oreName));
                for (var tag : getRawOreTags(oreName)) {
                    addInfernalFurnaceSmeltingBonus(tag, nuggetSupplier);
                }
                for (var tag : getOreTags(oreName)) {
                    addInfernalFurnaceSmeltingBonus(tag, nuggetSupplier);
                }
            }
            addInfernalFurnaceSmeltingBonus(Items.CHICKEN, ThaumcraftItemInstances.CHICKEN_NUGGET()::getDefaultInstance);
            addInfernalFurnaceSmeltingBonus(Items.BEEF, ThaumcraftItemInstances.BEEF_NUGGET()::getDefaultInstance);
            addInfernalFurnaceSmeltingBonus(Items.PORKCHOP, ThaumcraftItemInstances.PORK_NUGGET()::getDefaultInstance);
            addInfernalFurnaceSmeltingBonus(Items.COD, ThaumcraftItemInstances.COD_NUGGET()::getDefaultInstance);
        }
    }

    @Override
    public @NotNull VoxelShape getCollisionShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return STABLE_SHAPE;
    }

    @Override
    public boolean propagatesSkylightDown(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    @Override
    public @NotNull BlockPos findSelfPosRelatedInMultipart(Level level, BlockState state, BlockPos pos) {
        return SELF_POS_1_1_1;
    }

    @Override
    public void onMultipartDestroyed(Level level, BlockState state, BlockPos pos) {
        if (level instanceof ServerLevel serverLevel) {
            serverLevel.setBlock(pos, Blocks.AIR.defaultBlockState(), 3);
            Blaze blaze = new Blaze(EntityType.BLAZE, serverLevel);
            blaze.setYRot(0);
            blaze.setXRot(0);
            blaze.setPos(pos.getX() + 0.5, pos.getY() + 1, pos.getZ() + 0.5);
            blaze.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 6000, 2));
            blaze.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 12000, 0));
            serverLevel.addFreshEntity(blaze);
        }
    }

    @Override
    public boolean consideredAsLava(BlockState state, Level level, BlockPos pos, @Nullable Entity entityCollideWith) {
        return !considerEntityAsItem(entityCollideWith);
    }

    public static boolean considerEntityAsItem(@Nullable Entity entity) {
        return entityAsItemStack(entity) != null;
    }

    public static @Nullable ItemStack entityAsItemStack(Entity entity) {
        if (entity instanceof ItemEntity itemEntity) {
            return itemEntity.getItem();
        }
        return null;
    }

    public static void putItemStackIntoEntity(Entity entity, ItemStack stack) {
        if (entity instanceof ItemEntity itemEntity) {
            itemEntity.setItem(stack);
            return;
        }
        throw new IllegalArgumentException("entity not supported to set itemStack");
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new InfernalFurnaceBlockEntity(blockPos, blockState);
    }

    @Override
    @Nullable
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level0, BlockState blockState0, BlockEntityType<T> blockEntityType) {
        if (level0.isClientSide()) {
            return null;
        }
        if (blockEntityType != ThaumcraftBlockEntities.BlockEntityTypeInstances.INFERNAL_FURNACE()) {
            return null;
        }
        return ((level, blockPos, blockState, blockEntity) -> {
            if (blockEntity instanceof InfernalFurnaceBlockEntity infernalFurnaceBlockEntity) {
                infernalFurnaceBlockEntity.serverTick();
            }
        }
        );
    }

    public static final Vec3 IN_LAVA_SPEED_MULTIPLIER = new Vec3(0.5, 0.025F, 0.5);

    @Override
    public void entityInside(BlockState blockState, Level level, BlockPos blockPos, Entity entity) {
        var itemStack = entityAsItemStack(entity);
        if (itemStack != null) {
            if (entity.onGround() && !level.isClientSide) {

                var bEntity = LevelBlockEntityAccessing.getExistingBlockEntity(level, blockPos);
                if (bEntity instanceof InfernalFurnaceBlockEntity infernalFurnace) {
                    itemStack = infernalFurnace.insertItemStack(itemStack);
                    if (itemStack.isEmpty()) {
                        entity.discard();
                        return;
                    }
                    putItemStackIntoEntity(entity, itemStack);
                }

                //maybe some of you can play some redstone tricks?
                //throw too high leads to it's so easy to push item to next furnace? idk
                //but i must tell to others that THIS FURNACE HAS LIMITED CAPACITY.
                entity.addDeltaMovement(new Vec3(0, 0.9, 0));
                return;
            }
            entity.makeStuckInBlock(blockState, IN_LAVA_SPEED_MULTIPLIER);
        } else {
            entity.makeStuckInBlock(blockState, IN_LAVA_SPEED_MULTIPLIER);
        }
    }

    //===========from lava============
    @Override
    public boolean isPathfindable(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, PathComputationType pathComputationType) {
        return false;
    }

    @Override
    public @NotNull RenderShape getRenderShape(BlockState blockState) {
        return RenderShape.INVISIBLE;
    }

    @Override
    public @NotNull VoxelShape getShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return Shapes.empty();
    }

    @Override
    public void animateTick(BlockState blockState, Level level, BlockPos blockPos, RandomSource randomSource) {
        BlockPos blockpos = blockPos.above();
        if (level.getBlockState(blockpos).isAir()) {
            if (randomSource.nextInt(100) == 0) {
                double d0 = blockPos.getX() + randomSource.nextDouble();
                double d1 = blockPos.getY() + 1.0;
                double d2 = blockPos.getZ() + randomSource.nextDouble();
                level.addParticle(ParticleTypes.LAVA, d0, d1, d2, 0.0, 0.0, 0.0);
                level.playLocalSound(d0, d1, d2, SoundEvents.LAVA_POP, SoundSource.BLOCKS, 0.2F + randomSource.nextFloat() * 0.2F, 0.9F + randomSource.nextFloat() * 0.15F, false);
            }

            if (randomSource.nextInt(200) == 0) {
                level.playLocalSound(
                        blockPos.getX(),
                        blockPos.getY(),
                        blockPos.getZ(),
                        SoundEvents.LAVA_AMBIENT,
                        SoundSource.BLOCKS,
                        0.2F + randomSource.nextFloat() * 0.2F,
                        0.9F + randomSource.nextFloat() * 0.15F,
                        false
                );
            }
            for (int i = 0; i < 3; i++) {
                double d0 = blockPos.getX() + randomSource.nextDouble();
                double d1 = blockPos.getY() + 1.0 + randomSource.nextDouble() * 0.5;
                double d2 = blockPos.getZ() + randomSource.nextDouble();
                level.addParticle(ParticleTypes.LARGE_SMOKE, d0, d1, d2, 0.0, 0.0, 0.0);
            }
        }
    }
}
