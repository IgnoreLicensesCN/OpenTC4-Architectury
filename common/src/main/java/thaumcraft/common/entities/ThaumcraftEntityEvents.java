package thaumcraft.common.entities;

import com.linearity.opentc4.mixin.accessors.MobAccessor;
import com.linearity.opentc4.mixinattachments.AvoidEntityMemoryLeakLevel;
import com.linearity.opentc4.mixinattachments.FishingHookOwner;
import com.linearity.opentc4.mixinattachments.FishingHookWeakRefSupplierOwner;
import com.linearity.opentc4.mixinattachments.IClearGoalOnRemovedEntity;
import it.unimi.dsi.fastutil.objects.Object2LongMap;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.biome.MobSpawnSettings;
import org.apache.logging.log4j.util.TriConsumer;
import thaumcraft.api.aspects.aspect.IAspectReducibleToPrimal;
import thaumcraft.api.damage.type.DamageTypeCategories;
import thaumcraft.api.damage.type.InvulnerableTimeCategory;
import thaumcraft.api.listeners.aspects.entity.basic.EntityBasicAspectGetters;
import thaumcraft.common.entities.abstracts.ITaintConvertableEntity;
import thaumcraft.common.entities.championmod.abstracts.entity.IChampionModifierOwnerLivingEntity;
import thaumcraft.common.entities.championmod.abstracts.modifier.IAttackListenerChampionModifier;
import thaumcraft.common.entities.championmod.abstracts.modifier.IDamageListenerChampionModifier;
import thaumcraft.common.entities.championmod.abstracts.modifier.IDamageModifierChampionModifier;
import thaumcraft.common.entities.championmod.abstracts.modifier.ITickableChampionModifier;
import thaumcraft.common.entities.championmod.impl.WardedChampionModifier;
import thaumcraft.common.entities.golems.BaseGolemEntity;
import thaumcraft.common.entities.monster.tainted.ThaumicSlimeEntity;
import thaumcraft.common.items.abstracts.IFlyingAbilityProviderWearing;
import thaumcraft.common.items.abstracts.ISpecialDamageCalculationEquipmentItem;
import thaumcraft.common.items.abstracts.armorcomponents.IAttackOthersListenerArmor;
import thaumcraft.common.items.abstracts.armorcomponents.IBeingAttackedListenerArmor;
import thaumcraft.common.items.golem.upgrade.abstracts.behavior.listeners.IGolemCauseDamageListenerItem;
import thaumcraft.common.lib.effects.ThaumcraftEffects;

import java.util.*;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

import static com.linearity.opentc4.utils.equip.bauble.BaubleUtils.forEachBauble;
import static thaumcraft.api.damage.ThaumcraftDamageSources.Tags.DROPS_CRYSTAL_ESSENCE;
import static thaumcraft.api.damage.ThaumcraftDamageSources.Tags.NO_ASPECT_ORB_DROP;
import static thaumcraft.api.damage.type.DamageTypeCategories.InvulnerableTime.INVULNERABLE_TIME_CATEGORIES_REGISTERED;
import static thaumcraft.common.entities.ThaumcraftEntities.EntityTags.ELDRITCH;
import static thaumcraft.common.items.ThaumcraftItemInstances.CRYSTAL_ESSENCE;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.UNNATURAL_HUNGER_NEEDED;
import static thaumcraft.common.lib.events.EventHandlerEntity.updateSpeedForHasteEnchantment;
import static thaumcraft.common.lib.utils.EntityUtils.ThaumcraftAttributeCategoryInstances.*;

public class ThaumcraftEntityEvents {

    public static void playerTickBefore(Player player) {
        IFlyingAbilityProviderWearing.FlyingAbilityProviderCheck.checkFlyingProviderForPlayer(player);
        updateSpeedForHasteEnchantment(player);
        updatePlayerFishingHooks(player);
    }

    public static void updatePlayerFishingHooks(Player player) {
        var suppliers = ((FishingHookOwner) player).opentc4$getFishingHooks();
        suppliers.removeIf(s -> s.get() == null);
        if (player.fishing != null) {
            suppliers.add(((FishingHookWeakRefSupplierOwner)player.fishing).opentc4$getFishingHookWeakRefSupplier());
        }
    }

    public static void updateFishingHookForPlayer(Player player,FishingHook hook) {
        player.fishing = hook;
    }

    public static void onEntityRemoved(Entity self, Entity.RemovalReason removalReason){
        convertTaintMobOnRemoved(self,removalReason);
        scheduleAvoidMemoryLeakOnRemoved(self);
    }
    public static void onEntityUnsetRemoved(Entity self){
        rebuildGoal(self);
    }

    public static void scheduleAvoidMemoryLeakOnRemoved(Entity self){
        if (self.level() instanceof AvoidEntityMemoryLeakLevel level){
            level.opentc4$scheduleClearNextTick(self);
        }
    }
    public static void avoidMemoryLeakOnRemoved(Entity self){

        if (self instanceof IClearGoalOnRemovedEntity){
            if (self instanceof Mob mob){
                ((MobAccessor)mob).getGoalSelector().removeAllGoals(_whatever -> true);
                ((MobAccessor)mob).getTargetSelector().removeAllGoals(_whatever -> true);
            }
        }
        if (self instanceof Mob mob){
            var currentTarget = mob.getTarget();
            if (currentTarget == null || currentTarget.isRemoved()){
                mob.setTarget(null);
            }
        }
        if (self instanceof PathfinderMob pathFinder){
            pathFinder.getNavigation().stop();
        }
        if (self instanceof FishingHookOwner fishingHookOwner){
            fishingHookOwner.opentc4$maybeClearFishingHooksOnRemoved();
        }
    }
    public static void rebuildGoal(Entity self){
        if (self instanceof IClearGoalOnRemovedEntity){
            if (self instanceof Mob mob){
                ((MobAccessor)mob).invokeRegisterGoals();
            }
        }

    }
    public static void convertTaintMobOnRemoved(Entity self, Entity.RemovalReason removalReason) {
        if (self instanceof LivingEntity livingEntity){
            if (removalReason == Entity.RemovalReason.KILLED
                    && livingEntity.hasEffect(ThaumcraftEffects.Registry.SUPPLIER_FLUX_TAINT.get())
            ){
                var level = self.level();
                if (self instanceof ITaintConvertableEntity taintConvertable && taintConvertable.opentc4$canConvertToTaintedMob() && !level.isClientSide) {
                    taintConvertable.opentc4$convertToTaintedMob();
                } else {
                    if (!level.isClientSide){
                        var entity = new ThaumicSlimeEntity(level);
                        entity.setSize((int) (1.0F + Math.min(self instanceof LivingEntity living ? living.getMaxHealth() : 0 / 10.0F, 6.0F)), true);
                        entity.setPos(self.position());
                        level.addFreshEntity(entity);
                    }
                }
            }
        }
    }

    public static class DropEvents {

        public static void onDropAllDeathLoot(LivingEntity living, DamageSource damageSource) {
            onDropCrystalEssence(living, damageSource);//changed:will still drop default loot
            onDropVisOrb(living, damageSource);
        }

        public static void onDropCrystalEssence(LivingEntity living, DamageSource damageSource) {
            if (damageSource.is(
                    DROPS_CRYSTAL_ESSENCE
            )) {
                var aspectOwning = EntityBasicAspectGetters.getBasicAspectsForEntityType(living.getType());
                if (!aspectOwning.isEmpty()) {
                    var random = living.getRandom();
                    IAspectReducibleToPrimal.reduceToPrimalsAndCast(aspectOwning).forEach(
                            (aspect, amount) -> {
                                if (random.nextBoolean()) {
                                    int size = 1 + random.nextInt(amount);
                                    size = Math.max(1, size / 2);
                                    var stack = new ItemStack(CRYSTAL_ESSENCE(),size);
                                    CRYSTAL_ESSENCE().setOwningAspect(stack, aspect);
                                    living.spawnAtLocation(
                                            stack
                                    );
                                }
                            }
                    );
                }
            }
        }

        public static void onDropVisOrb(LivingEntity living, DamageSource damageSource) {
            if (damageSource.is(NO_ASPECT_ORB_DROP)){
                return;
            }
            var aspectOwning = EntityBasicAspectGetters.getBasicAspectsForEntityType(living.getType());
            if (!aspectOwning.isEmpty()){
                var level = living.level();
                var pos = living.position();
                var aspects = IAspectReducibleToPrimal.reduceToPrimalsAndCast(aspectOwning);
                var orb = new AspectOrbEntity(level,pos.x,pos.y,pos.z,aspects);
                level.addFreshEntity(orb);
            }
        }
    }
    public static class DamageEvents {

        public static float getDamageAfterArmorAbsorb(LivingEntity living,float originalOut,DamageSource damageSource,float originalIn) {
            AtomicReference<Float> modifiedOut = new AtomicReference<>(originalOut);
            living.getArmorSlots().forEach(stack -> {
                if (stack.getItem() instanceof ISpecialDamageCalculationEquipmentItem equipment) {
                    modifiedOut.updateAndGet(out -> equipment.modifyDamageAfterCalculatedArmorAbsorb(living,stack,out,damageSource,originalIn));

                }
            });
            forEachBauble(living, ISpecialDamageCalculationEquipmentItem.class,((slot, stack, equipment) -> {
                modifiedOut.updateAndGet(out -> equipment.modifyDamageAfterCalculatedArmorAbsorb(living,stack,out,damageSource,originalIn));
                return false;
            }));
            return modifiedOut.get();
        }
        public static float getDamageAfterMagicAbsorb(LivingEntity living,float originalOut,DamageSource damageSource,float originalIn) {

            AtomicReference<Float> modifiedOut = new AtomicReference<>(originalOut);
            living.getArmorSlots().forEach(stack -> {
                if (stack.getItem() instanceof ISpecialDamageCalculationEquipmentItem equipment) {
                    modifiedOut.updateAndGet(out -> equipment.modifyDamageAfterCalculatedMagicAbsorb(living,stack,out,damageSource,originalIn));

                }
            });
            forEachBauble(living, ISpecialDamageCalculationEquipmentItem.class,((slot, stack, equipment) -> {
                modifiedOut.updateAndGet(out -> equipment.modifyDamageAfterCalculatedMagicAbsorb(living,stack,out,damageSource,originalIn));
                return false;
            }));

            return IDamageModifierChampionModifier.modifyDamageForChampionModifier(
                    living,damageSource,modifiedOut.get()
            );
        }

        public static void onBeingDamaged(LivingEntity living,DamageSource damageSource, float damageCausedNoArmorReduce,float damageCausedReduced) {
            var entityCausedDamage = damageSource.getEntity();
            if (entityCausedDamage != null) {
                if (entityCausedDamage instanceof BaseGolemEntity golem) {
                    for (var listenerPair:golem.golemUpgradesCacheView.get(IGolemCauseDamageListenerItem.class)){
                        listenerPair.getUpgradeType().onGolemCausedDamage(golem,listenerPair.getUpgradeStack(),living,damageSource,damageCausedNoArmorReduce);
                    }
                }
                for (var stack : entityCausedDamage.getArmorSlots()) {
                    if (stack.getItem() instanceof IAttackOthersListenerArmor armor) {
                        armor.onAttackOtherEntity(
                                stack,
                                entityCausedDamage,
                                living,
                                damageSource,
                                damageCausedNoArmorReduce,
                                damageCausedReduced
                        );
                    }
                }
            }
            for (var stack:living.getArmorSlots()) {
                if (stack.getItem() instanceof IBeingAttackedListenerArmor armor) {
                    armor.onBeingAttackedByOtherEntity(
                            stack,
                            living,
                            damageSource,
                            damageCausedNoArmorReduce,
                            damageCausedReduced
                    );
                }
            }
            if (living instanceof IChampionModifierOwnerLivingEntity owner) {
                for (var modifier:owner.opentc4$getChampionModifiersForChecker(
                        (ignoredA,ignoredB) -> true,
                        IDamageListenerChampionModifier.class
                )){
                    modifier.championModifierOnDamage(living,damageSource,damageCausedNoArmorReduce,damageCausedReduced);
                }
            }
            if (damageSource.getEntity() instanceof LivingEntity attacker && attacker instanceof IChampionModifierOwnerLivingEntity owner) {
                for (var modifier:owner.opentc4$getChampionModifiersForChecker(
                        (ignoredA,ignoredB) -> true,
                        IAttackListenerChampionModifier.class
                )){
                    modifier.championModifierOnAttack(living,attacker,damageSource,damageCausedNoArmorReduce,damageCausedReduced);
                }
            }
            if (living.getType().is(ELDRITCH)){
                WardedChampionModifier.performEldritchRunicEffectIfAbsorptionExists(living,damageSource);
            }
        }
    }
    public static class TickEvents {
        public static void onLivingTickAfter(LivingEntity living) {
            if (living instanceof IChampionModifierOwnerLivingEntity owner) {
                owner.opentc4$getChampionModifiersForChecker(
                        (ignoredA, ignoredB) -> true,
                        ITickableChampionModifier.class
                ).forEach(
                        modifier -> modifier.onTick(living)
                );
            }
        }
    }

    public static List<Attribute> attributesToAddForLiving = new ArrayList<>();
    static {
        initAttributesToAdd();
    }

    private static void initAttributesToAdd() {
        attributesToAddForLiving.add(JUMP_Y_VELOCITY_ADDITION_NOT_SNEAKING());
        attributesToAddForLiving.add(STEP_HEIGHT_ADDITION_NOT_SNEAKING());
        attributesToAddForLiving.add(FLYING_SPEED_CONTROL_OVERRIDE());
        attributesToAddForLiving.add(HARNESS_FLYING_SPEED_ADD_PERCENT());
        attributesToAddForLiving.add(HARNESS_FUEL_DURATION_ADD_PERCENT());
        attributesToAddForLiving.add(CHAMPION_MOD());
    }

    public static AttributeSupplier.Builder injectLivingAttributes(AttributeSupplier.Builder builder) {
        attributesToAddForLiving.forEach(builder::add);
        return builder;
    }

    private static long packInt(int x, int z) {
        return ((long) x << 32) | (z & 0xFFFFFFFFL);
    }
    //int x = (int)(l >> 32);
    //int z = (int)l;

    //inline supplier might be faster but i want to reduce code.
    public static  <T> T wrapMethodForModifyInvulnerableTime(
            DamageSource damageSource, Supplier<T> wrappedMethod, LivingEntity thiz, Supplier<Object2LongMap<InvulnerableTimeCategory>> invulnerableTimeProvider) {
        var keyOptional = damageSource.typeHolder().unwrapKey();
        var category = DamageTypeCategories.InvulnerableTime.DEFAULT;
        if (keyOptional.isPresent()) {
            category = INVULNERABLE_TIME_CATEGORIES_REGISTERED.getOrDefault(keyOptional.get().location(),DamageTypeCategories.InvulnerableTime.DEFAULT);
        }
        if (category != DamageTypeCategories.InvulnerableTime.DEFAULT) {
            var invTimeStored = thiz.invulnerableTime;//store default state
            //load state
            var invTimeAndRecordAtTickCountForCategory = invulnerableTimeProvider.get().getLong(category);
            int recordAtTickCount = (int)(invTimeAndRecordAtTickCountForCategory >> 32);
            int cooldownTickCountRemaining = (int)invTimeAndRecordAtTickCountForCategory;
            int ticksPassed = thiz.tickCount - recordAtTickCount;
            recordAtTickCount = thiz.tickCount;
            cooldownTickCountRemaining = Math.max(0, cooldownTickCountRemaining - ticksPassed);

            thiz.invulnerableTime = cooldownTickCountRemaining;
            //end load state
            var result = wrappedMethod.get();
            //save state for category
            int subtractedTime = (thiz.invulnerableTime - cooldownTickCountRemaining);
            if (subtractedTime > 0){
                cooldownTickCountRemaining = (int) (cooldownTickCountRemaining + (subtractedTime * category.timeChangeScale));
            }
            invulnerableTimeProvider.get().put(category, packInt(recordAtTickCount, cooldownTickCountRemaining));
            //end save state for category
            thiz.invulnerableTime = invTimeStored;//recover default state
            return result;
        }

        return wrappedMethod.get();
    }

    public static void onHandlingUnnaturalHungerForEating(LivingEntity living,ItemStack itemStack) {
        if (living.level().isClientSide){
            return;
        }
        Item item = itemStack.getItem();
        var unnaturalHungerInstance = living.getEffect(ThaumcraftEffects.ThaumcraftEffectTypeInstances.UNNATURAL_HUNGER());
        if (unnaturalHungerInstance != null){
            if (itemStack.is(UNNATURAL_HUNGER_NEEDED)){
                int amp = unnaturalHungerInstance.getAmplifier() - 1;
                int duration = unnaturalHungerInstance.getDuration() - 600;
                living.removeEffect(ThaumcraftEffects.ThaumcraftEffectTypeInstances.UNNATURAL_HUNGER());
                if (duration > 0 && amp >= 0) {
                    living.addEffect(new MobEffectInstance(ThaumcraftEffects.ThaumcraftEffectTypeInstances.UNNATURAL_HUNGER(), duration, amp, true,true));
                }

                living.sendSystemMessage((Component.translatable("warp.text.hunger.2")
                        .withStyle(ChatFormatting.ITALIC)
                        .withStyle(ChatFormatting.DARK_GREEN)));
            }
            else if (item.getFoodProperties() != null) {
                living.sendSystemMessage(
                        Component.translatable("warp.text.hunger.1")
                                .withStyle(ChatFormatting.ITALIC)
                                .withStyle(ChatFormatting.DARK_RED)
                );
            }
        }
    }
    public static class EntitySpawnEvents {
        public static final Map<EntityType<?>, TriConsumer<MobSpawnSettings.Builder,MobCategory, MobSpawnSettings.SpawnerData>> ADD_SPAWN_HOOK_MAP = getAddSpawnHookMap();
        //leave as a mixin point
        public static Map<EntityType<?>, TriConsumer<MobSpawnSettings.Builder,MobCategory, MobSpawnSettings.SpawnerData>> getAddSpawnHookMap() {
            Map<EntityType<?>, TriConsumer<MobSpawnSettings.Builder,MobCategory, MobSpawnSettings.SpawnerData>> result = new IdentityHashMap<>();
            result.put(EntityType.ZOMBIE,(builder,mobCategory,spawnerData)->builder.addSpawn(
                    mobCategory,
                    new MobSpawnSettings.SpawnerData(
                            ThaumcraftEntities.ThaumcraftEntityTypeInstances.BRAINY_ZOMBIE(),
                            8,
                            1,
                            1
                    )
            ));result.put(EntityType.ZOMBIFIED_PIGLIN,(builder,mobCategory,spawnerData)->builder.addSpawn(
                    mobCategory,
                    new MobSpawnSettings.SpawnerData(
                            ThaumcraftEntities.ThaumcraftEntityTypeInstances.FIRE_BAT(),
                            10,
                            1,
                            2
                    )
            ));
            return result;
        }
        public static void onAddSpawn(MobSpawnSettings.Builder builder,
                                      MobCategory mobCategory,
                                      MobSpawnSettings.SpawnerData spawnerData){
            var consumer = ADD_SPAWN_HOOK_MAP.get(spawnerData.type);
            if (consumer != null){
                consumer.accept(builder, mobCategory, spawnerData);
            }
        }
    }
}
