package thaumcraft.common.items.equipment.armor.thaumaturge;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.obj2intcalc.CalcCacheableObject2IntMap;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Unmodifiable;
import thaumcraft.api.IWarpingGear;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.common.items.ThaumcraftToolAndArmorMaterial;
import thaumcraft.common.items.abstracts.IGoggles;
import thaumcraft.common.items.abstracts.IItemStackRepairableItem;
import thaumcraft.common.items.abstracts.IVisDiscountGearItem;
import thaumcraft.common.items.abstracts.armorcomponents.*;
import thaumcraft.common.runicshield.IRunicShieldProviderItem;
import thaumcraft.common.runicshield.shieldtypes.AbstractRunicShieldType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.linearity.opentc4.Consts.ThaumiumFortressHelmetItemTagAccessors.GOGGLES;
import static com.linearity.opentc4.Consts.ThaumiumFortressHelmetItemTagAccessors.MASK;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.FORTRESS_HELMET_MASK_TAG;

public class ThaumiumFortressHelmetItem extends ThaumiumFortressArmorItem
        implements
        IArmorComponentsOwnerItem,
        IVisDiscountGearItem ,
        IGoggles,
        IAttackOthersListenerArmor,
        IBeingAttackedListenerArmor,
        IWarpingGear,
        IItemStackRepairableItem
{
    public ThaumiumFortressHelmetItem(ArmorMaterial armorMaterial, Type type, Properties properties) {
        super(armorMaterial, type, properties);
    }
    public ThaumiumFortressHelmetItem() {
        this(ThaumcraftToolAndArmorMaterial.THAUMIUM_FORTRESS, Type.HELMET, new Properties().stacksTo(1).rarity(Rarity.RARE));
    }
    @Override
    public void appendHoverText(ItemStack helmetStack, @Nullable Level level, List<Component> list, TooltipFlag tooltipFlag) {
        super.appendHoverText(helmetStack, level, list, tooltipFlag);
        var components = getArmorComponents(helmetStack);
        for (var stack:components) {
            list.add(stack.getDisplayName().copy().withStyle(style ->  style.withColor(stack.getRarity().color)));
            stack.getItem().appendHoverText(stack, level, list, tooltipFlag);
        }
    }

    @Override
    public void addWarpTooltip(ItemStack itemStack, Level level, List<Component> list, TooltipFlag tooltipFlag) {
        var components = getArmorComponents(itemStack);
        for (var stack:components) {
            if (stack.getItem() instanceof IWarpingGearComponent warpingGear) {
                warpingGear.addWarpTooltipAsComponent(stack,itemStack,level,list,tooltipFlag);
            }
        }
    }

    @Override
    public int getVisCostPercentDecrease(ItemStack helmetStack, @Nullable LivingEntity living, @Nullable Aspect aspect) {
        int decreases = 0;
        for (var stack:getArmorComponents(helmetStack)){
            if (stack.getItem() instanceof IVisDiscountGearItem visDiscountGear) {
                decreases += visDiscountGear.getVisCostPercentDecrease(stack, living, aspect);//changed:added vis discount
            }
        }
        return decreases;
    }

    @Override
    public @Unmodifiable CalcCacheableObject2IntMap<AbstractRunicShieldType<?>> getRunicCharge(ItemStack helmetStack) {
        var finalMap = super.getRunicCharge(helmetStack);
        for (var stack:getArmorComponents(helmetStack)){
            if (stack.getItem() instanceof IRunicShieldProviderItem shieldProviderItem) {
                finalMap = finalMap.add(shieldProviderItem.getRunicCharge(stack), SORTED_SHIELD_MAP_PROVIDER);
            }
        }
        return finalMap;
    }

    @Override
    public List<ItemStack> getArmorComponents(ItemStack helmetStack) {
        var tag = helmetStack.getTag();
        if (tag == null) {
            return Collections.emptyList();
        }
        var result = new ArrayList<ItemStack>(2);
        var gogglesStack = GOGGLES.readFromCompoundTag(tag);
        if (!gogglesStack.isEmpty()) {
            result.add(gogglesStack);
        }
        var maskStack = MASK.readFromCompoundTag(tag);
        if (!maskStack.isEmpty()) {
            result.add(maskStack);
        }
        return result;
    }

    @Override
    public @NotNull ItemStack getRepairedResult(ItemStack helmetStack, ItemStack repairWith) {
        helmetStack = helmetStack.copy();
        var tag = helmetStack.getOrCreateTag();
        var maskStack = MASK.readFromCompoundTag(tag);
        if (!maskStack.isEmpty()) {
            return ItemStack.EMPTY;
        }
        if (!repairWith.is(FORTRESS_HELMET_MASK_TAG)){
            return ItemStack.EMPTY;
        }
        MASK.writeToCompoundTag(tag, repairWith);
        return helmetStack;
    }

    @Override
    public boolean showAsWearingGogglesOfRevealing(ItemStack itemstack, LivingEntity player) {
        for (var stack:getArmorComponents(itemstack)) {
            if (stack.getItem() instanceof IGoggles gogglesItem) {
                if (gogglesItem.showAsWearingGogglesOfRevealing(stack, player)) {
                    return true;
                }
            }
        }
        return false;
    }


    @Override
    public void inventoryTick(ItemStack helmetStack, Level level, Entity entity, int i, boolean bl) {
        super.inventoryTick(helmetStack, level, entity, i, bl);
        if (i != (36 + type.getSlot().getIndex()) || !(entity instanceof LivingEntity livingEntity)) {
            return;
        }
        for (var stack:getArmorComponents(helmetStack)) {
            if (stack.getItem() instanceof IArmorTickableComponentItem tickableComponentItem) {
                tickableComponentItem.tickAsComponent(stack,helmetStack,livingEntity);
            }
        }
    }

    @Override
    public void onAttackOtherEntity(ItemStack helmetStack, Entity user, LivingEntity beingAttacked, DamageSource damageSource, float damageCausedNoArmorReduce, float damageCausedReduced) {
        for (var stack:getArmorComponents(helmetStack)) {
            if (stack.getItem() instanceof IArmorAttackOthersListenerComponentItem componentItem){
                componentItem.onAttackOtherEntity(stack,helmetStack,user,beingAttacked,damageSource, damageCausedNoArmorReduce);
            }
        }
    }

    @Override
    public void onBeingAttackedByOtherEntity(@Unmodifiable ItemStack helmetStack, LivingEntity user, DamageSource damageSource, float damageCausedNoArmorReduce, float damageCausedReduced) {
        for (var stack:getArmorComponents(helmetStack)) {
            if (stack.getItem() instanceof IArmorBeingAttackedListenerComponentItem componentItem){
                componentItem.onBeingAttackedByOtherEntity(stack,helmetStack,user,damageSource, damageCausedNoArmorReduce);
            }
        }
    }

    @Override
    public int getWarp(ItemStack helmetStack, @Nullable Entity entityEquipped) {
        int totalWarps = 0;
        for (var stack:getArmorComponents(helmetStack)) {
            if (stack.getItem() instanceof IWarpingGearComponent componentItem) {
                totalWarps += componentItem.getWarpAsComponent(stack,helmetStack,entityEquipped);
            }
        }
        return totalWarps;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand interactionHand) {
        //remove mask
        if (player != null && player.isShiftKeyDown()){
            var stackInHand = player.getItemInHand(interactionHand);
            var tag = stackInHand.getTag();
            if (tag != null) {
                var mask = MASK.readFromCompoundTag(tag);
                if (!mask.isEmpty()) {
                    if (!level.isClientSide) {
                        MASK.removeFromCompoundTag(tag);
                        player.drop(mask, false);
                    }
                    return InteractionResultHolder.sidedSuccess(stackInHand,level.isClientSide());
                }
            }
        }
        return super.use(level, player, interactionHand);
    }
}
