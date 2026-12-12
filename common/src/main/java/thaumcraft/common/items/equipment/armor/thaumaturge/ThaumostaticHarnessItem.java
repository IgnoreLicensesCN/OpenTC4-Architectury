package thaumcraft.common.items.equipment.armor.thaumaturge;

import com.google.common.collect.MapMaker;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.SlotAccess;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ClickAction;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.*;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.common.items.ThaumcraftToolAndArmorMaterial;
import thaumcraft.common.items.abstracts.IDefaultEssentiaFueledItem;
import thaumcraft.common.items.abstracts.IFlyingAbilityProviderWearing;
import thaumcraft.common.items.abstracts.IVisDiscountGearItem;
import thaumcraft.common.lib.enchantment.ThaumcraftEnchantments;
import thaumcraft.common.runicshield.IAugmentationRunicShieldProviderItem;

import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

import static com.linearity.opentc4.utils.equip.ArmorSlotAccess.CHESTPLATE_ACCESS;
import static thaumcraft.common.lib.utils.EntityUtils.ThaumcraftAttributeCategoryInstances.FLYING_SPEED_CONTROL_OVERRIDE;
import static thaumcraft.common.lib.utils.EntityUtils.ThaumcraftAttributeCategoryInstances.HARNESS_FUEL_DURATION_ADD_PERCENT;

public class ThaumostaticHarnessItem extends ArmorItem implements
        IDefaultEssentiaFueledItem,
        IVisDiscountGearItem,
        IAugmentationRunicShieldProviderItem,
        IFlyingAbilityProviderWearing
{
    public ThaumostaticHarnessItem(ArmorMaterial armorMaterial,Type type, Properties properties) {
        super(armorMaterial, type, properties);
    }
    public ThaumostaticHarnessItem(){
        this(ThaumcraftToolAndArmorMaterial.SPECIAL, Type.CHESTPLATE, new Properties().stacksTo(1).rarity(Rarity.EPIC).durability(400));
    }

    @Override
    public boolean overrideStackedOnOther(ItemStack harnessStack, Slot slot, ClickAction clickAction, Player player) {
        return bundleOverrideStackedOnOther(harnessStack, slot, clickAction, player);
    }

    @Override
    public boolean overrideOtherStackedOnMe(ItemStack harnessStack, ItemStack stackInSlot, Slot slot, ClickAction clickAction, Player player, SlotAccess slotAccess) {
        return bundleOverrideOtherStackedOnMe(harnessStack, stackInSlot, slot, clickAction, player, slotAccess);
    }

    @Override
    public int getVisCostPercentDecrease(ItemStack stack, @Nullable LivingEntity living, @Nullable Aspect aspect) {
        return aspect == Aspects.AIR?5:2;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, @Nullable Level level, List<Component> list, TooltipFlag tooltipFlag) {
        super.appendHoverText(itemStack, level, list, tooltipFlag);
    }

    @Override
    public void addVisDiscountToolTip(ItemStack stack, @Nullable Level world, List<Component> tooltip, TooltipFlag flag) {
        IVisDiscountGearItem.super.addVisDiscountToolTip(stack, world, tooltip, flag);
        addVisDiscountToolTipFor(stack,world,tooltip,flag,null,Aspects.AIR);
    }

    @Override
    public Aspect getRequiringAspect() {
        return Aspects.ENERGY;
    }

    @Override
    public boolean isBarVisible(ItemStack itemStack) {
        return getFuelProgressAndMaxProgress(itemStack).rightInt() > 0;
    }

    private static final int barColor = Aspects.ENERGY.color;
    @Override
    public int getBarColor(ItemStack itemStack) {
        return barColor;
    }

    @Override
    public int getBarWidth(ItemStack itemStack) {
        var progressInfo = getFuelProgressAndMaxProgress(itemStack);
        return Math.min(1 + 12 * progressInfo.leftInt() / progressInfo.rightInt(), 13);
    }

    private static final Map<Player,AtomicInteger> PLAYER_NEXT_COST_ASPECT_TICK = new MapMaker().weakKeys().makeMap();
    public static final int DEFAULT_COST_TICK_DURATION = 360;
    @Override
    public void inventoryTick(ItemStack harnessStack, Level level, Entity entity, int i, boolean bl) {
        if (i != Type.CHESTPLATE.getSlot().getIndex() + 36){
            return;
        }
        if (entity instanceof Player p) {
            var abilities = p.getAbilities();
            var fuelInfo = getFuelProgressAndMaxProgress(harnessStack);
            var costTicker = PLAYER_NEXT_COST_ASPECT_TICK.get(p);

            boolean costTickerTicking = true;
            if (costTicker != null){
                if (costTicker.get() <= 0){
                    costTickerTicking = false;
                }
            }
            boolean canFlyForFuel = (fuelInfo.leftInt() != 0 || costTickerTicking);

            if (abilities.flying) {
                checkAndConsumeFuel(harnessStack, p);
                multiplySpeed(harnessStack,p);
                p.resetFallDistance();
            }
            if (abilities.mayfly && !canFlyForFuel) {
                FlyingAbilityProviderCheck.unregisterFlyingProviderForPlayer(p, CHESTPLATE_ACCESS);
            } else if (!abilities.mayfly && canFlyForFuel) {
                FlyingAbilityProviderCheck.registerFlyingProviderForPlayer(p, CHESTPLATE_ACCESS);
            }
        }
    }

    protected void multiplySpeed(ItemStack harnessStack,Player player){
        int haste = EnchantmentHelper.getItemEnchantmentLevel(ThaumcraftEnchantments.ThaumcraftEnchantmentInstances.HASTE(), harnessStack);
        double flyingSpeedModifier = (0.7F + 0.075F * (float) haste) * (1+player.getAttributeValue(FLYING_SPEED_CONTROL_OVERRIDE()));
        var speed = player.getDeltaMovement();
        player.setDeltaMovement(speed.x * flyingSpeedModifier, speed.y, speed.z * flyingSpeedModifier);
    }
    protected void checkAndConsumeFuel(ItemStack itemStack, Player p) {
        var costAtomic = PLAYER_NEXT_COST_ASPECT_TICK.computeIfAbsent(p, _ignored -> new AtomicInteger());
        if (costAtomic.decrementAndGet() <= 0) {
            if (consumeFuel(itemStack)){
                costAtomic.addAndGet((int) (DEFAULT_COST_TICK_DURATION * (1 + p.getAttributeValue(HARNESS_FUEL_DURATION_ADD_PERCENT()))));
            }
        }
    }

    @Override
    public boolean canProvideFlyingAbilityWhenEquipped(ItemStack selfStack, Player player) {
        var costTicker = PLAYER_NEXT_COST_ASPECT_TICK.get(player);
        if (costTicker != null) {
            if (costTicker.get() > 0){
                return true;
            }
        }
        return getFuelProgressAndMaxProgress(selfStack).leftInt() > 0;
    }
    @Override
    public @NotNull EquipmentSlot getEquipmentSlot() {
        return EquipmentSlot.CHEST;
    }
}
