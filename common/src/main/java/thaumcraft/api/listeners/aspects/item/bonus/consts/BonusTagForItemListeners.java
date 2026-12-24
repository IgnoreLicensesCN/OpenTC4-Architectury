package thaumcraft.api.listeners.aspects.item.bonus.consts;

import com.linearity.annotations.Modifiable;
import com.mojang.authlib.GameProfile;
import net.minecraft.Util;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.item.*;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.listeners.aspects.item.bonus.IBonusAspectOwnerItem;
import thaumcraft.api.listeners.aspects.item.bonus.listeners.BonusTagForItemListener;

import java.util.List;
import java.util.Map;

import static thaumcraft.api.listeners.aspects.entity.basic.EntityBasicAspectGetters.getAspectsForGameProfile;
import static thaumcraft.api.listeners.aspects.item.bonus.consts.HelperConsts.*;


public enum BonusTagForItemListeners {

    DEFAULT_ON_BONUS_OWNER(new BonusTagForItemListener(10) {
        @Override
        public void onItem(
                @NotNull Item item,
                @NotNull ItemStack itemstack,
                @NotNull UnmodifiableAspectList<Aspect> basicAspects,
                @NotNull AspectList<Aspect> currentAspects
        ) {
            onBonusOwner(item, itemstack, basicAspects, currentAspects);
        }
    }),

    DEFAULT_ON_ARMOR(new BonusTagForItemListener(20) {
        @Override
        public void onItem(@NotNull Item item, @NotNull ItemStack itemstack, @NotNull UnmodifiableAspectList<Aspect> basicAspects, @Modifiable @NotNull AspectList<Aspect> currentAspects) {
            armor(item, itemstack, basicAspects, currentAspects);
        }
    }),

    DEFAULT_ON_SWORD(new BonusTagForItemListener(30) {
        @Override
        public void onItem(@NotNull Item item, @NotNull ItemStack itemstack, @NotNull UnmodifiableAspectList<Aspect> basicAspects, @Modifiable @NotNull AspectList<Aspect> currentAspects) {
            sword(item, itemstack, basicAspects, currentAspects);
        }
    }),

    DEFAULT_ON_BOW(new BonusTagForItemListener(40) {
        @Override
        public void onItem(@NotNull Item item, @NotNull ItemStack itemstack, @NotNull UnmodifiableAspectList<Aspect> basicAspects, @Modifiable @NotNull AspectList<Aspect> currentAspects) {
            bow(item, itemstack, basicAspects, currentAspects);
        }
    }),

    DEFAULT_ON_PICKAXE(new BonusTagForItemListener(50) {
        @Override
        public void onItem(@NotNull Item item, @NotNull ItemStack itemstack, @NotNull UnmodifiableAspectList<Aspect> basicAspects, @Modifiable @NotNull AspectList<Aspect> currentAspects) {
            pickaxe(item, itemstack, basicAspects, currentAspects);
        }
    }),
    DEFAULT_ON_TOOL(new BonusTagForItemListener(60) {
        @Override
        public void onItem(@NotNull Item item, @NotNull ItemStack itemstack, @NotNull UnmodifiableAspectList<Aspect> basicAspects, @Modifiable @NotNull AspectList<Aspect> currentAspects) {
            tool(item, itemstack, basicAspects, currentAspects);
        }
    }),

    DEFAULT_ON_SHEARS(new BonusTagForItemListener(70) {
        @Override
        public void onItem(@NotNull Item item, @NotNull ItemStack itemstack, @NotNull UnmodifiableAspectList<Aspect> basicAspects, @Modifiable @NotNull AspectList<Aspect> currentAspects) {
            shears(item, itemstack, basicAspects, currentAspects);
        }
    }),
    DEFAULT_ON_HOE(new BonusTagForItemListener(70) {
        @Override
        public void onItem(@NotNull Item item, @NotNull ItemStack itemstack, @NotNull UnmodifiableAspectList<Aspect> basicAspects, @Modifiable @NotNull AspectList<Aspect> currentAspects) {
            hoe(item, itemstack, basicAspects, currentAspects);
        }
    }),

    //yes yes you can put your own enchantment XD

    DEFAULT_ENCHANTMENTS(new BonusTagForItemListener(80) {
        @Override
        public void onItem(@NotNull Item item, @NotNull ItemStack itemstack, @NotNull UnmodifiableAspectList<Aspect> basicAspects, @Modifiable @NotNull AspectList<Aspect> currentAspects) {
            enchantments(item, itemstack, basicAspects, currentAspects);
        }
    }),
    MIGRATED_POTION(new BonusTagForItemListener(90) {
        @Override
        public void onItem(@NotNull Item item, @NotNull ItemStack itemstack, @NotNull UnmodifiableAspectList<Aspect> basicAspects, @Modifiable @NotNull AspectList<Aspect> currentAspects) {
            onPotion(item, itemstack, basicAspects, currentAspects);
        }
    }),
    ;

    public static void hoe(
            @NotNull Item item,
            @NotNull ItemStack itemstack,
            @NotNull UnmodifiableAspectList<Aspect> basicAspects,
            @NotNull AspectList<Aspect> currentAspects
    ) {
        if (item instanceof HoeItem hoe) {
            int maxDamage = hoe.getMaxDamage();
            currentAspects.mergeWithHighest(
                    Aspects.HARVEST, aspectValueByDurabilityMap.higherEntry(maxDamage)
                            .getValue()
            );
        }
    }

    public static void shears(
            @NotNull Item item,
            @NotNull ItemStack itemstack,
            @NotNull UnmodifiableAspectList<Aspect> basicAspects,
            @NotNull AspectList<Aspect> currentAspects) {
        if (item instanceof ShearsItem shears) {
            int maxDamage = shears.getMaxDamage();
            currentAspects.mergeWithHighest(
                    Aspects.HARVEST, aspectValueByDurabilityMap.higherEntry(maxDamage)
                            .getValue()
            );
        }
    }

    public static void tool(
            @NotNull Item item,
            @NotNull ItemStack itemstack,
            @NotNull UnmodifiableAspectList<Aspect> basicAspects,
            @NotNull AspectList<Aspect> currentAspects
    ) {
        if (item instanceof TieredItem tiered) {
            Tier tier = tiered.getTier();
            currentAspects.mergeWithHighest(Aspects.MINE, tier.getLevel() + 1);//yeah harvest lvl
        }
    }

    public static void pickaxe(
            @NotNull Item item,
            @NotNull ItemStack itemstack,
            @NotNull UnmodifiableAspectList<Aspect> basicAspects,
            @NotNull AspectList<Aspect> currentAspects
    ) {
        if (item instanceof PickaxeItem pickaxe) {
            Tier tier = pickaxe.getTier();
            currentAspects.mergeWithHighest(Aspects.MINE, tier.getLevel() + 1);//yeah harvest lvl
        }
    }

    public static void bow(
            @NotNull Item item,
            @NotNull ItemStack itemstack,
            @NotNull UnmodifiableAspectList<Aspect> basicAspects,
            @NotNull AspectList<Aspect> currentAspects
    ) {
        if (item instanceof BowItem) {
            currentAspects.mergeWithHighest(Aspects.WEAPON, 3);
            currentAspects.mergeWithHighest(Aspects.FLIGHT, 1);
        }
    }

    public static void sword(
            @NotNull Item item,
            @NotNull ItemStack itemstack,
            @NotNull UnmodifiableAspectList<Aspect> basicAspects,
            @NotNull AspectList<Aspect> currentAspects
    ) {
        if (item instanceof SwordItem swordItem) {
            float damage = swordItem.getTier()
                    .getAttackDamageBonus() + swordItem.getDamage();
            if (damage > 0.F) {
                currentAspects.mergeWithHighest(Aspects.WEAPON, (int) damage);
            }
        }
    }

    public static void armor(
            @NotNull Item item,
            @NotNull ItemStack itemstack,
            @NotNull UnmodifiableAspectList<Aspect> basicAspects,
            @NotNull AspectList<Aspect> currentAspects
    ) {
        if (item instanceof ArmorItem armorItem) {
            currentAspects.mergeWithHighest(
                    Aspects.ARMOR, armorItem.getMaterial()
                            .getDefenseForType(armorItem.getType())
            );
        }
    }

    public static void enchantments(
            @NotNull Item item,
            @NotNull ItemStack itemstack,
            @NotNull UnmodifiableAspectList<Aspect> basicAspects,
            @NotNull AspectList<Aspect> currentAspects
    ) {
        if (!itemstack.isEmpty()) {
            //what i will replace the default read nbt ways with
            Map<Enchantment, Integer> enchantments = EnchantmentHelper.getEnchantments(itemstack);

            int totalLevel = 0;
            for (Map.Entry<Enchantment, Integer> entry : enchantments.entrySet()) {
                Enchantment ench = entry.getKey();
                int lvl = entry.getValue();

                AspectList<Aspect> aspects = ENCHANTMENT_ASPECT_MAP.get(ench);
                if (aspects != null) {
                    for (var pair:aspects){
                        var asp = pair.left();
                        var amt = pair.rightInt();
                        currentAspects.mergeWithHighest(asp, lvl * amt);
                    }
                }

                totalLevel += lvl;
            }

            if (totalLevel > 0) {
                currentAspects.mergeWithHighest(Aspects.MAGIC, totalLevel);
            }
        }
    }

    public static void onPotion(
            @NotNull Item item,
            @NotNull ItemStack itemstack,
            @NotNull UnmodifiableAspectList<Aspect> basicAspects,
            @NotNull AspectList<Aspect> currentAspects
    ) {
        if (!(item instanceof PotionItem potionItem)) {
            return;
        }
        currentAspects.mergeWithHighest(Aspects.WATER, 1);
        List<MobEffectInstance> effects = PotionUtils.getMobEffects(itemstack);
        if (!effects.isEmpty()) {
            if (item instanceof SplashPotionItem) {
                currentAspects.mergeWithHighest(Aspects.ENTROPY, 2);
            }
            if (item instanceof LingeringPotionItem) {
                currentAspects.mergeWithHighest(Aspects.ORDER, 2);//added
            }

            for (MobEffectInstance effectInstance : effects) {
                int effectLvl = effectInstance.getAmplifier() + 1;
                if (effectLvl < 0) {
                    continue;
                }
                var effect = effectInstance.getEffect();
                currentAspects.mergeWithHighest(Aspects.MAGIC, effectLvl * 2);
                var aspectForEffect = ASPECTS_FOR_EFFECT_PER_LEVEL.getOrDefault(effect, UnmodifiableAspectList.EMPTY);
                if (!aspectForEffect.isEmpty()) {
                    for (var pair:aspectForEffect){
                        var asp = pair.left();
                        var amt = pair.rightInt();
                        currentAspects.mergeWithHighest(asp, amt * effectLvl);
                    }
                }
            }
        }
    }

    public static void onBonusOwner(
            @NotNull Item item,
            @NotNull ItemStack itemstack,
            @NotNull UnmodifiableAspectList<Aspect> basicAspects,
            @NotNull AspectList<Aspect> currentAspects
    ) {
        if (item instanceof IBonusAspectOwnerItem<?> owner) {
            var aspectsFromContainer = owner.opentc4$getOwningBonusAspects(itemstack);
            if (!aspectsFromContainer.isEmpty()) {
                for (var pair : aspectsFromContainer) {
                    var aspect = pair.left();
                    var value = pair.rightInt();
                    if (value > 0) {
                        currentAspects.addAll(aspect, value);
                    }
                }
            }
            currentAspects.removeIfNotPositive();
        }
    }

    //applied to PlayerHeadItem
    public static AspectList<Aspect> getBonusAspectsForPlayerHead(/*PlayerHeadItem*/ItemStack stack) {
        var tag = stack.getTag();
        if (tag == null) {
            return UnmodifiableAspectList.of();
        }
        if (tag.contains("SkullOwner", 8) && !Util.isBlank(tag.getString("SkullOwner"))) {
            GameProfile gameProfile = new GameProfile(null, tag.getString("SkullOwner"));
            return getAspectsForGameProfile(gameProfile);
        }
        return UnmodifiableAspectList.of();
    }

    public final BonusTagForItemListener listener;

    BonusTagForItemListeners(BonusTagForItemListener listener) {
        this.listener = listener;
    }
}
