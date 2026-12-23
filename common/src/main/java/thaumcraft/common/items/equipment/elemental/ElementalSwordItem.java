package thaumcraft.common.items.equipment.elemental;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.OwnableEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.items.ThaumcraftToolAndArmorMaterial;
import thaumcraft.common.lib.utils.Utils;

public class ElementalSwordItem extends SwordItem {
    public ElementalSwordItem(Tier tier, int i, float f, Properties properties) {
        super(tier, i, f, properties);
    }

    public ElementalSwordItem() {
        this(
                ThaumcraftToolAndArmorMaterial.TOOL_THAUMIUM_ELEMENTAL,
                3, -2.4F, new Item.Properties().stacksTo(1).rarity(Rarity.RARE)
        );
    }

    protected boolean canAttackNearEntity(ItemStack stack, LivingEntity victim, LivingEntity user) {
        return !victim.isDeadOrDying() && victim.isAlive()
                && (!(victim instanceof OwnableEntity ownableEntity && ownableEntity.getOwner() == user));
    }

    public static final ThreadLocal<Boolean> AREA_ATTACKING = ThreadLocal.withInitial(() -> Boolean.FALSE);
    @Override
    public boolean hurtEnemy(ItemStack itemStack, LivingEntity victim, LivingEntity user) {
        if (user.attackStrengthTicker != 0 && /*victim.isAlive()&& !user.level().isClientSide &&*/ user instanceof Player player && !AREA_ATTACKING.get()) {
            AREA_ATTACKING.set(Boolean.TRUE);
            var targets = victim.level().getEntitiesOfClass(
                    LivingEntity.class,
                    victim.getBoundingBox().inflate(1.2, 1.1, 1.2),
                    e -> e != user && e != victim
            );
            int count = 0;
            if (!targets.isEmpty()) {
                var tickerPre = user.attackStrengthTicker;
                for (var target : targets) {
                    if (canAttackNearEntity(itemStack, target, user)) {
                        user.attackStrengthTicker = 100;//may kill the all?
//                        System.out.println("attacking " + target.getHealth() + target);
                        var storedInvTime = target.invulnerableTime;
                        target.invulnerableTime = 0;
                        player.attack(target);
                        target.invulnerableTime = storedInvTime;
//                        System.out.println("attacked " + target.getHealth() + target);
                        ++count;
                    }
                }
                user.attackStrengthTicker = tickerPre;
                if (count > 0) {
                    user.playSound(ThaumcraftSounds.SWING, 1.0F, 0.9F + user.level().random.nextFloat() * 0.2F);
                }
            }
            AREA_ATTACKING.set(Boolean.FALSE);
        }


        return super.hurtEnemy(itemStack, victim, user);
    }

    @Override
    public int getUseDuration(ItemStack itemStack) {
        return 72000;
    }

    @Override
    public @NotNull InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand interactionHand) {
        if (!player.isUsingItem()){
            player.startUsingItem(interactionHand);
        }
        return InteractionResultHolder.sidedSuccess(player.getItemInHand(interactionHand), level.isClientSide);
    }

    protected boolean canPushEntity(ItemStack stack, Entity victim, LivingEntity user) {
        return !(victim instanceof Player)
                && !(victim instanceof LivingEntity living && living.isDeadOrDying())
                && (user.getControllingPassenger() != victim);
    }

    @Override
    public void onUseTick(Level level, LivingEntity user, ItemStack itemStack, int i) {
        super.onUseTick(level, user, itemStack, i);


        int ticksPassed = this.getUseDuration(itemStack) - i;
        var selfSpeed = user.getDeltaMovement();
        double selfSpeedY = selfSpeed.y;
        if (selfSpeedY < (double) 0.0F) {
            selfSpeedY /= 1.2F;
            user.fallDistance /= 1.2F;
        }
        selfSpeedY += 0.08F;
        if (selfSpeedY > 0.5F) {
            selfSpeedY = 0.2F;
        }
        selfSpeed = new Vec3(selfSpeed.x,selfSpeedY,selfSpeed.z);
        user.setDeltaMovement(selfSpeed);

        if (user instanceof ServerPlayer serverPlayer) {
            Utils.resetAboveGroundCounter(serverPlayer);
        }

        var targets = user.level().getEntities(user, user.getBoundingBox().inflate(2.5F, 2.5F, 2.5F));
        if (!targets.isEmpty()) {
            for (var target : targets) {
                if (canPushEntity(itemStack,target,user)
                ) {
                    var userPos = user.position();
                    var targetPos = target.position();
                    var vecUserToTarget = targetPos.subtract(userPos);
                    var distance = vecUserToTarget.length();
                    target.addDeltaMovement(vecUserToTarget.multiply(
                            1./(2.5*vecUserToTarget.x*distance),
                            1./(2.5*vecUserToTarget.y*distance),
                            1./(2.5*vecUserToTarget.z*distance)
                            )
                    );
                }
            }
        }

        if (level.isClientSide) {
            elementalSwordPlayEffect(level, user);
        }
        if (ticksPassed % 20 == 0) {
            user.playSound(ThaumcraftSounds.WIND, 0.5F, 0.9F + user.getRandom().nextFloat() * 0.2F);
        }

        if (!level.isClientSide) {
            if (ticksPassed%20==0){
                itemStack.hurtAndBreak(1, user, living -> living.broadcastBreakEvent(living.getUsedItemHand()));
            }
        }

    }

    private void elementalSwordPlayEffect(Level level, LivingEntity user) {
    }
}
