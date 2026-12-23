package thaumcraft.common.items.wands.wandtypes;

import com.linearity.annotations.Modifiable;
import com.linearity.annotations.ModifyingFakeFieldAsResult;
import com.linearity.annotations.ReturnValueFakeFieldOf;
import com.linearity.annotations.forvalue.PercentageFloatValue;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import com.linearity.opentc4.utils.LevelBlockEntityAccessing;
import com.linearity.opentc4.utils.collectionlike.obj2intcalc.CalcCacheableCentiVisList;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import org.jetbrains.annotations.UnmodifiableView;
import thaumcraft.api.IWarpingGear;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.aspectlists.CentiVisList;
import thaumcraft.api.aspects.aspectlists.baseimpl.centivis.ArrayCentiVisList;
import thaumcraft.api.listeners.wand.WandInteractionManager;
import thaumcraft.common.items.abstracts.IAttackBlockListenerItem;
import thaumcraft.common.items.abstracts.wandabstraction.component.*;
import thaumcraft.common.items.abstracts.wandabstraction.focus.IWandFocusItem;
import thaumcraft.common.items.abstracts.wandabstraction.wand.*;
import thaumcraft.common.items.abstracts.wandabstraction.wandinteractable.IWandInteractableBlockOrBlockEntity;
import thaumcraft.common.items.wands.foci.AbstractFocusEffectsFakeField;
import thaumcraft.common.items.wands.render.waveanimations.AbstractWandWaveAnimation;
import thaumcraft.common.items.wands.render.waveanimations.IDefaultWandWaveAnimationOwnerItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;

import static com.linearity.opentc4.Consts.WandCastingCompoundTagAccessors.*;
import static com.linearity.opentc4.OpenTC4.platformUtils;
import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static thaumcraft.api.wands.WandUtils.appendWandHoverText;
import static thaumcraft.common.items.wands.foci.AbstractFocusEffectsFakeField.getOrCreateCachedFocusEffectFieldFrom;

//maybe just an example,you can also make you own one.
//i will use interface instead of (item instanceof WandCastingItem wandCasting)
/*assumed stack size 1*/
public class WandCastingItem extends Item
        implements
        //oh it's too looooooong. but it's reasonable i have to say
        IEnchantmentRepairVisProviderItem,//if someone wants
        IArcaneCraftingVisMultiplierProviderItem,//Staff should make this not work
        IVisCostModifierOwnerItem,
        IArcaneCraftingWandItem,//Staff should make this not work
        IWandFocusEngineItem,//SceptreCastingItem should make this not work
        ICentiVisContainerItem<Aspect>,//i think this should be impl for every wand--stores centiVis
        IWandComponentsOwnerItem,//anyone wants more than cap&rod?
        IWandComponentNameOwnerItem,//get name "iron cap&wood rod wand"
        IAttackBlockListenerItem,//maybe some focus would use in some cases
        IInventoryTickableComponentItem,//ticking in inventory.add warp randomly or more?
        IWandBonusAspectOwner,//easier to change(override) than what in listeners
        IWarpingGear,
        IDefaultWandWaveAnimationOwnerItem
{

    public WandCastingItem(
            Properties properties
    ) {
        super(properties);
        platformUtils.registerOnLeftClickBlockListenerForItem(this, this);
    }

    public WandCastingItem() {
        this(
                new Properties().stacksTo(1)
                        .rarity(Rarity.UNCOMMON)
        );
    }

    @Override
    public int getWarp(ItemStack itemstack, @Nullable Entity entityEquipped) {
        int totalWarp = 0;
        for (var componentStack : getWandComponents(itemstack)) {
            if (componentStack.getItem() instanceof IWarpingGear warpingGearComponent) {
                totalWarp += warpingGearComponent.getWarp(componentStack, entityEquipped);
            }
        }
        return totalWarp;
    }

    @NotNull("null -> empty")
    protected @Unmodifiable ItemStack getWandCapAsItemStack(@NotNull ItemStack stack) {
        if (!stack.hasTag()) {
            return ItemStack.EMPTY;
        }
        var tag = stack.getTag();
        if (tag == null) {
            return ItemStack.EMPTY;
        }
        return WAND_CAP_ACCESSOR.readFromCompoundTagWithoutCopyCache(tag);
    }

    @NotNull("null -> empty")
    protected @Unmodifiable ItemStack getWandRodAsItemStack(@NotNull ItemStack stack) {
        if (!stack.hasTag()) {
            return ItemStack.EMPTY;
        }
        var tag = stack.getTag();
        if (tag == null) {
            return ItemStack.EMPTY;
        }
        return WAND_ROD_ACCESSOR.readFromCompoundTagWithoutCopyCache(tag);
    }

    public static class WandCastingItemCachedObjectsForItemStack implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<ItemStack> {
        public static final Supplier<WandCastingItemCachedObjectsForItemStack> SUPPLIER =
                () -> new WandCastingItemCachedObjectsForItemStack(
                        new ArrayList<>(3)
                );
        public final @Modifiable List<ItemStack> components;
        public final @UnmodifiableView List<ItemStack> componentsView;

        public WandCastingItemCachedObjectsForItemStack(@Modifiable List<ItemStack> components) {
            this.components = components;
            this.componentsView = Collections.unmodifiableList(components);
        }
    }

    @Override
    public
    @UnmodifiableView
    @ModifyingFakeFieldAsResult
    List<ItemStack> getWandComponents(
            @NotNull
            @ReturnValueFakeFieldOf
            ItemStack componentOwnerStack
    ) {

        var cached = opentc4$getOrCreateCachedObjectFrom(
                componentOwnerStack,
                WandCastingItemCachedObjectsForItemStack.class,
                WandCastingItemCachedObjectsForItemStack.SUPPLIER
        );

        var items = cached.components;
        items.clear();
        var cap = getWandCapAsItemStack(componentOwnerStack);
        if (!cap.isEmpty()) {
            items.add(cap);
        }
        var rod = getWandRodAsItemStack(componentOwnerStack);
        if (!rod.isEmpty()) {
            items.add(rod);
        }
        if (this.canApplyFocus(componentOwnerStack)) {
            var focus = getFocusItemStack(componentOwnerStack);
            if (!focus.isEmpty()) {
                items.add(focus);
            }
        }
        return cached.componentsView;
    }


    //a wand wont be component for something in vanilla tc4 
    // but i want it tick in a bag.(can be a big one from thaumicTinker?)
    @Override
    public void tickAsComponent(
            @NotNull ItemStack finalParentStack,
            @NotNull ItemStack directParentStack,
            @NotNull ItemStack selfStack,
            Level level,
            Entity owner,
            int finalParentAtContainerIndex,
            boolean parentSelected
    ) {
        for (var component : getWandComponents(finalParentStack)) {
            if (component.getItem() instanceof IInventoryTickableComponentItem listener) {
                listener.tickAsComponent(
                        finalParentStack,
                        selfStack,
                        component,
                        level,
                        owner,
                        finalParentAtContainerIndex,
                        parentSelected
                );
            }
        }
    }

    @Override
    public void inventoryTick(ItemStack usingWand, Level level, Entity entity, int i, boolean bl) {
        this.tickAsComponent(usingWand, usingWand, usingWand, level, entity, i, bl);
    }

    @Override
    public float getCraftingVisDecreasePercent(ItemStack usingWand, Aspect aspect) {
        double result = 1;
        for (var componentStack : getWandComponents(usingWand)) {
            if (componentStack.getItem() instanceof IArcaneCraftingVisMultiplierProviderComponentItem provider) {
                result *= provider.getCraftingVisMultiplier(usingWand, aspect);
            }
        }
        return (float) result;
    }

    @Override
    public @NotNull @Unmodifiable ItemStack getFocusItemStack(ItemStack wand) {
        if (!wand.hasTag()) {
            return ItemStack.EMPTY;
        }
        var tag = wand.getTag();
        if (tag == null) {
            return ItemStack.EMPTY;
        }
        return WAND_FOCUS_ACCESSOR.readFromCompoundTagWithoutCopyCache(tag);
    }

    @Override
    public @Modifiable @NotNull ItemStack changeFocusItemStack(
            ItemStack wand,
            @Modifiable ItemStack focus
    ) {
        if (!canApplyFocus(wand)) {
            throw new IllegalStateException("cannot change focus but called changeFocusItemStack!");
        }
        if (wand.getCount() > 1) {
            throw new IllegalStateException(
                    "cannot change focus with more than one wand at the same time!");
        }
        if (!(focus.getItem() instanceof IWandFocusItem<?>) && !focus.isEmpty()) {
            throw new IllegalStateException("changing into " + focus + " is not IWandFocusItem!");
        }
        var tag = wand.getOrCreateTag();
        if (!WAND_FOCUS_ACCESSOR.compoundTagHasKey(tag)) {
            WAND_FOCUS_ACCESSOR.writeToCompoundTag(tag, focus.split(1));
            return ItemStack.EMPTY;
        }
        var result = WAND_FOCUS_ACCESSOR.readFromCompoundTag(tag);
        WAND_FOCUS_ACCESSOR.writeToCompoundTag(
                tag,
                focus.isEmpty() ? ItemStack.EMPTY : focus.split(1)
        );
        return result;
    }

    @Override
    public boolean tryCastAspectClass(Class<? extends Aspect> aspClass) {
        return Aspect.class.isAssignableFrom(aspClass);
    }

    @Override
    public CentiVisList<Aspect> getAllCentiVisOwning(ItemStack usingWand) {
        CompoundTag tag = usingWand.getOrCreateTag();
        return WAND_OWING_VIS_ACCESSOR.readFromCompoundTag(tag);
    }

    @Override
    public void storeCentiVisOwning(ItemStack itemStack, CentiVisList<? extends Aspect> aspects) {
        CompoundTag tag = itemStack.getOrCreateTag();
        WAND_OWING_VIS_ACCESSOR.writeToCompoundTag(tag, (CentiVisList<Aspect>) aspects);
    }

    //costs high and maybe should be cached
    @Override
    public CentiVisList<Aspect> getAllCentiVisCapacity(ItemStack usingWand) {
        CalcCacheableCentiVisList<Aspect> result = CalcCacheableCentiVisList.emptySingleton();
        for (var componentStack : getWandComponents(usingWand)) {
            var componentItem = componentStack.getItem();
            if (componentItem instanceof IAspectCapacityOwnerComponentItem<?> owner) {
                result = result.add(
                        (CalcCacheableCentiVisList<Aspect>) owner.getCentiVisCapacity(componentStack),
                        ArrayCentiVisList::new
                );
            }
        }
        return result.wrapped;
    }


    @Override
    public void appendHoverText(
            ItemStack stack,
            @Nullable Level level,
            List<Component> list,
            TooltipFlag tooltipFlag
    ) {
        appendWandHoverText(this, stack, level, list, tooltipFlag, null, false);
    }

    @Override
    public @NotNull Component getName(ItemStack itemStack) {
        var wandComponentNames = Component.empty();
        var components = getWandComponents(itemStack);
        for (var component : components) {
            if (component.getItem() instanceof IWandComponentNameOwnerComponentItem owner) {
                wandComponentNames = wandComponentNames.append(owner.getComponentName());
            }
        }
        wandComponentNames = wandComponentNames.append(this.getComponentName());
        return wandComponentNames;
    }

    @Override
    public Component getComponentName() {
        return Component.translatable("item.Wand.wand.obj");
    }

    @Override
    public int getUseDuration(ItemStack itemStack) {
        return 1728000;
    }

//    public static Map<LivingEntity, BlockPos> entityUsingBlockMapping = new MapMaker().weakKeys()
//            .concurrencyLevel(2)
//            .makeMap();

    public static class EntityUsingBlockPosFakeField extends AbstractFocusEffectsFakeField {
        public @Nullable BlockPos pos;
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext useOnContext) {
        var usingWand = useOnContext.getItemInHand();

        var focusStack = getFocusItemStack(usingWand);
        if (!focusStack.isEmpty()) {
            var focusItem = focusStack.getItem();
            if (focusItem instanceof IWandFocusItem<?> focus) {
                var result = focus.onFocusUseOn(useOnContext, focusStack);
                if (result != null) {
                    return result;
                }
            }
        }

        var player = useOnContext.getPlayer();
        if (player != null) {
            var onBlockState = player.level()
                    .getBlockState(useOnContext.getClickedPos());
            InteractionResult result = InteractionResult.PASS;
            if (onBlockState.getBlock() instanceof IWandInteractableBlockOrBlockEntity interactableBlock) {
                var usedResult = interactableBlock.useOnWandInteractable(useOnContext);
                if (usedResult == InteractionResult.CONSUME || usedResult == InteractionResult.SUCCESS) {
                    result = usedResult;
                    getOrCreateCachedFocusEffectFieldFrom(
                            useOnContext.getPlayer(),
                            EntityUsingBlockPosFakeField.class,
                            EntityUsingBlockPosFakeField::new
                    ).pos = useOnContext.getClickedPos();
                }
            }
            if (LevelBlockEntityAccessing.getExistingBlockEntity(
                    player.level(),
                    useOnContext.getClickedPos()
            )
                    instanceof IWandInteractableBlockOrBlockEntity interactableBlock) {
                var usedResult = interactableBlock.useOnWandInteractable(useOnContext);
                if (usedResult == InteractionResult.CONSUME || usedResult == InteractionResult.SUCCESS) {
                    result = usedResult;
                    getOrCreateCachedFocusEffectFieldFrom(
                            useOnContext.getPlayer(),
                            EntityUsingBlockPosFakeField.class,
                            EntityUsingBlockPosFakeField::new
                    ).pos = useOnContext.getClickedPos();
                }
            }
            if (result != InteractionResult.CONSUME && result != InteractionResult.SUCCESS) {
                if (WandInteractionManager.tryTriggerEventForInteractAtBlockPos(
                        useOnContext.getLevel(),
                        usingWand,
                        useOnContext.getPlayer(),
                        useOnContext.getClickedPos(),
                        useOnContext.getClickedFace()
                )) {
                    result = InteractionResult.sidedSuccess(player.level().isClientSide());
                }
            }
            return result;
        }
        return super.useOn(useOnContext);
    }

    @Override
    public void onUseTick(
            Level level,
            LivingEntity livingEntity,
            ItemStack usingWand,
            int useRemainingCount
    ) {

        var usingBlockField =
                getOrCreateCachedFocusEffectFieldFrom(
                        livingEntity,
                        EntityUsingBlockPosFakeField.class,
                        EntityUsingBlockPosFakeField::new
                );
        var usingBlockPos = usingBlockField.pos;
        if (usingBlockPos != null) {
            var blockState = level.getBlockState(usingBlockPos);
            var blockEntity =
                    LevelBlockEntityAccessing.getExistingBlockEntity(level, usingBlockPos);
            var interacting = false;
            if (blockState.getBlock() instanceof IWandInteractableBlockOrBlockEntity wandInteractableBlock) {
                wandInteractableBlock.interactOnWandInteractable(
                        level,
                        livingEntity,
                        usingWand,
                        useRemainingCount
                );
                interacting = true;
            }
            if (blockEntity instanceof IWandInteractableBlockOrBlockEntity wandInteractableBlock) {
                wandInteractableBlock.interactOnWandInteractable(
                        level,
                        livingEntity,
                        usingWand,
                        useRemainingCount
                );
                interacting = true;
            }
            if (!interacting) {
                usingBlockField.pos = null;
            }
        } else if (canApplyFocus(usingWand)) {
            var focusStack = getFocusItemStack(usingWand);
            if (!focusStack.isEmpty()) {
                var focusItem = focusStack.getItem();
                if (focusItem instanceof IWandFocusItem<?> focus) {
                    focus.onUsingFocusTick(usingWand, focusStack, livingEntity, useRemainingCount);
                }
            }
        }
    }

    //hope you can replace player with LivingEntity (TLM again?)
    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(
            Level level,
            Player player,
            InteractionHand interactionHand
    ) {

        if (canApplyFocus(player.getItemInHand(interactionHand))) {
            var usingWand =
                    interactionHand == InteractionHand.MAIN_HAND ? player.getMainHandItem() : player.getOffhandItem();
            var focusStack = getFocusItemStack(usingWand);
            if (!focusStack.isEmpty()) {
                var focusItem = focusStack.getItem();
                if (focusItem instanceof IWandFocusItem<?> focus) {
                    return focus.onFocusRightClick(
                            usingWand,
                            focusStack,
                            level,
                            player,
                            interactionHand
                    );
                }
            }
        }
        return super.use(level, player, interactionHand);
    }

    @Override
    public boolean useOnRelease(ItemStack itemStack) {
        return true;
    }

    @Override
    public @NotNull ItemStack finishUsingItem(
            ItemStack itemStack,
            Level level,
            LivingEntity livingEntity
    ) {
        getOrCreateCachedFocusEffectFieldFrom(
                livingEntity,
                EntityUsingBlockPosFakeField.class,
                EntityUsingBlockPosFakeField::new
        ).pos = null;
        return super.finishUsingItem(itemStack, level, livingEntity);
    }

    @Override
    public void releaseUsing(
            ItemStack usingWand,
            Level level,
            LivingEntity user,
            int useRemainingTicks
    ) {

        getOrCreateCachedFocusEffectFieldFrom(
                user,
                EntityUsingBlockPosFakeField.class,
                EntityUsingBlockPosFakeField::new
        ).pos = null;
        if (canApplyFocus(usingWand)) {
            var focusStack = getFocusItemStack(usingWand);
            if (!focusStack.isEmpty()) {
                var focusItem = focusStack.getItem();
                if (focusItem instanceof IWandFocusItem<?> focus) {
                    focus.onStoppedUsingFocus(
                            usingWand,
                            focusStack,
                            level,
                            user,
                            useRemainingTicks
                    );
                }
            }
        }
    }

    @Override
    public InteractionResult onLeftClickBlock(
            Player user,
            Level level,
            InteractionHand interactionHand,
            BlockPos blockPos,
            Direction direction
    ) {
        if (canApplyFocus(user.getItemInHand(interactionHand))) {
            var usingWand =
                    interactionHand == InteractionHand.MAIN_HAND ? user.getMainHandItem() : user.getOffhandItem();
            var focusStack = getFocusItemStack(usingWand);
            if (!focusStack.isEmpty()) {
                var focusItem = focusStack.getItem();
                if (focusItem instanceof IWandFocusItem<?> focus) {
                    focus.onLeftClickBlock(usingWand, focusStack, user, interactionHand);
                }
            }
        }
        return InteractionResult.PASS;
    }

//    public List<BlockPos> getArchitectBlocks(ItemStack usingWand, Level world, BlockPos pos, Direction side, Player player) {
//        if (canApplyFocus()) {
//            var focusStack = getFocusItemStack(usingWand);
//            if (!focusStack.isEmpty()) {
//                var focusItem = focusStack.getItem();
//                if (focusItem instanceof IWandFocusItem<?> focus
//                        && focus.isUpgradedWith(focusStack, ThaumcraftFocusUpgradeTypes.ARCHITECT)
//                        && focus instanceof IArchitectDisplayItem architect
//                ) {
//                    return architect.getArchitectBlocks(usingWand, world, pos, side, player);
//                }
//            }
//        }
//        return null;
//    }
//
//    public boolean showAxis(ItemStack usingWand, Level world, Player player, Direction side, EnumAxis axis) {
//        if (canApplyFocus()) {
//            var focusStack = getFocusItemStack(usingWand);
//            if (!focusStack.isEmpty()) {
//                var focusItem = focusStack.getItem();
//                if (focusItem instanceof IWandFocusItem<?> focus
//                        && focus.isUpgradedWith(focusStack, ThaumcraftFocusUpgradeTypes.ARCHITECT)
//                        && focus instanceof IArchitectDisplayItem architect
//                ) {
//                    return architect.showAxis(usingWand, world, player, side, axis);
//                }
//            }
//        }
//        return false;
//    }

    @Override
    public @NotNull UseAnim getUseAnimation(ItemStack itemStack) {
        return UseAnim.NONE;
    }

    @Override
    public @PercentageFloatValue float getCostDiscountForAspect(
            ItemStack wandStack,
            Aspect aspect
    ) {
        var cap = getWandCapAsItemStack(wandStack);
        if (cap.getItem() instanceof IVisCostModifierOwnerComponentItem visCostModifierOwner) {
            return visCostModifierOwner.getSpecialCostModifierAspects(cap).getOrDefault(
                    aspect,
                    visCostModifierOwner.getBaseCostModifier(cap)
            );
        }
        return 0;
    }

    @Override
    public AbstractWandWaveAnimation getDefaultWandWaveAnimation(ItemStack stack) {
        return IDefaultWandWaveAnimationOwnerItem.super.getDefaultWandWaveAnimation(stack);
    }
}
