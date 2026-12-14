package thaumcraft.common.entities.monster.tainted;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.mixinattachments.IClearGoalOnRemovedEntity;
import com.linearity.opentc4.mixinattachments.SlimeAttackGoalAccessorGetter;
import com.linearity.opentc4.mixinattachments.SlimeMoveControlAccessorGetter;
import com.linearity.opentc4.utils.vanilla1710.MathHelper;
import net.minecraft.commands.arguments.EntityAnchorArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.entities.ThaumcraftEntities;
import thaumcraft.common.entities.abstracts.ITaintConvertableEntity;

import java.util.EnumSet;

import static thaumcraft.common.entities.ThaumcraftEntities.ThaumcraftEntityTypeInstances.THAUMIC_SLIME;

public class ThaumicSlimeEntity extends Slime implements IClearGoalOnRemovedEntity, ITaintConvertableEntity {

    public ThaumicSlimeEntity(Level level) {
        this(THAUMIC_SLIME(), level);
    }
    public ThaumicSlimeEntity(EntityType<? extends Slime> entityType, Level level) {
        super(entityType, level);
//        OpenTC4.LOGGER.error("spawning slime",new Exception(""));
    }

    public ThaumicSlimeEntity(Level level, LivingEntity thaumicSlimeFrom, LivingEntity victim) {
        this(level);
//        OpenTC4.LOGGER.error("spawning slime",new Exception(""));
        this.setSize(1,true);
        var prevSlimeBoundingBox = thaumicSlimeFrom.getBoundingBox();
        var victimBoundingBox = victim.getBoundingBox();

        var selfY = (prevSlimeBoundingBox.minY + prevSlimeBoundingBox.maxY) / (double)2.0F;
        double headingX = victim.getX() - thaumicSlimeFrom.getX();
        double headingY = victimBoundingBox.minY + (double)(victim.getBbHeight() / 3.0F) - this.getY();
        double headingZ = victim.getZ() - thaumicSlimeFrom.getZ();
        double var12 = MathHelper.sqrt_double(headingX * headingX + headingZ * headingZ);
        if (var12 >= 1.0E-7) {
            this.setPos(thaumicSlimeFrom.getX(),selfY,thaumicSlimeFrom.getZ());
//            this.eyeHeight = 0.0F;
            float var20 = (float)var12 * 0.2F;
            this.setThrowableHeading(
                    new Vec3(headingX,headingY + var20,headingZ),
                    1.5F,
                    1.0F
            );
        }
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes();
    }
    protected int spitCounter = 100;

    protected void dealDamage(LivingEntity livingEntity) {
        if (this.isAlive()) {
            int i =(int) Math.clamp(0.25F * Math.sqrt(this.getSize()) + 0.25F,1,127);
            if (this.distanceToSqr(livingEntity) < i * i
                    && this.hasLineOfSight(livingEntity)
                    && livingEntity.hurt(this.damageSources().mobAttack(this), this.getAttackDamage())
            ) {
                this.playSound(SoundEvents.SLIME_ATTACK, 1.0F, (this.random.nextFloat() - this.random.nextFloat()) * 0.2F + 1.0F);
                this.doEnchantDamageEffects(this, livingEntity);
            }
        }
    }

    public void setThrowableHeading(Vec3 throwingVec, float throwStrengthMultiplier, float offsetMultiplier) {
        this.lookAt(EntityAnchorArgument.Anchor.EYES,throwingVec);
        this.setDeltaMovement(this.getDeltaMovement()
                .scale(1./throwingVec.length())
                .offsetRandom(this.random,0.015f * offsetMultiplier)
                .scale(throwStrengthMultiplier));
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        var defaultAttackGoalAccessor = ((SlimeAttackGoalAccessorGetter)this).opentc4$getSlimeAttackGoal();
        if (defaultAttackGoalAccessor instanceof Goal attackGoal) {
            this.goalSelector.removeGoal(attackGoal);
        }
        this.goalSelector.addGoal(2,new ThaumicSlimeAttackGoal(this));
        this.targetSelector.addGoal(4, new NearestAttackableTargetGoal<>(this, ThaumicSlimeEntity.class, true));
    }

    @Override
    public void remove(RemovalReason removalReason) {
        int i = (int) Math.sqrt(this.getSize());
        if (!this.level().isClientSide && i > 1 && this.isDeadOrDying() && removalReason == RemovalReason.KILLED) {
            Component component = this.getCustomName();
            boolean bl = this.isNoAi();
            float f = i / 4.0F;

            for (int l = 0; l < i; l++) {
                float g = (l % 2 - 0.5F) * f;
                float h = (l / 2.F - 0.5F) * f;
                var slime = getType().create(this.level());
                if (slime != null) {
                    if (this.isPersistenceRequired()) {
                        slime.setPersistenceRequired();
                    }

                    slime.setCustomName(component);
                    slime.setNoAi(bl);
                    slime.setInvulnerable(this.isInvulnerable());
                    slime.setSize(1, true);
                    slime.moveTo(this.getX() + g, this.getY() + 0.5, this.getZ() + h, this.random.nextFloat() * 360.0F, 0.0F);
//                    if (this.level() instanceof ServerLevelAccessor serverLevelAccessor) {
//                        slime.finalizeSpawn(serverLevelAccessor, serverLevelAccessor.getCurrentDifficultyAt(slime.blockPosition()), MobSpawnType.TRIGGERED, null, null);
//                    }
                    this.level().addFreshEntity(slime);
                }
            }
        }
        this.setRemoved(removalReason);
        this.brain.clearMemories();
    }

    @Override
    protected int getJumpDelay() {
        return this.random.nextInt(16) + 8;
    }
    @Override
    public void setSize(int i, boolean bl) {
        super.setSize(i, bl);
        int j = Mth.clamp(i, 1, 127);
        this.getAttribute(Attributes.MAX_HEALTH).setBaseValue(j);
        reapplyPosition();
        refreshDimensions();
        this.xpReward = (int) Mth.clamp(Mth.sqrt(i), 1, 127);
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        var size = 0.25F * Mth.sqrt(this.getSize()) + 0.25F;
        return new EntityDimensions(size,size,false);
    }

    public static class ThaumicSlimeAttackGoal extends Goal {
        private final ThaumicSlimeEntity slime;
        private int growTiredTimer;

        public ThaumicSlimeAttackGoal(ThaumicSlimeEntity slime) {
            this.slime = slime;
            this.setFlags(EnumSet.of(Goal.Flag.LOOK));
        }

        @Override
        public boolean canUse() {
            LivingEntity livingEntity = this.slime.getTarget();
            if (livingEntity == null) {
                return false;
            } else {
                return this.slime.canAttack(livingEntity) && ((SlimeMoveControlAccessorGetter) this.slime).opentc4$getSlimeMoveControl() != null;
            }
        }

        @Override
        public void start() {
            this.growTiredTimer = reducedTickDelay(300);
            super.start();
        }

        @Override
        public boolean canContinueToUse() {
            LivingEntity livingEntity = this.slime.getTarget();
            if (livingEntity == null) {
                return false;
            } else {
                return this.slime.canAttack(livingEntity) && --this.growTiredTimer > 0;
            }
        }

        @Override
        public boolean requiresUpdateEveryTick() {
            return true;
        }

        @Override
        public void tick() {
            LivingEntity livingEntity = this.slime.getTarget();
            if (livingEntity != null) {
                this.slime.lookAt(livingEntity, 10.0F, 10.0F);
                int thisSlimeSize = slime.getSize();
                var level = slime.level();
                if (livingEntity instanceof ThaumicSlimeEntity anotherSlime
                        && anotherSlime.isMergeableSlime(this.slime)
                        && this.slime.isMergeableSlime(anotherSlime)
                ){

                    int anotherSlimeSize = anotherSlime.getSize();
                    if (thisSlimeSize >= anotherSlimeSize) {
                        this.slime.mergeSlime(anotherSlime);
                    }else {
                        anotherSlime.mergeSlime(this.slime);
                    }
                }
                else{
                    if (this.slime.spitCounter > 0) {
                        --this.slime.spitCounter;
                    }
                    if (slime.distanceToSqr(livingEntity.position()) > 16.0F && slime.spitCounter <= 0 && thisSlimeSize > 3) {
                        slime.spitCounter = 101;
                        if (!level.isClientSide) {
                            var slimeThrown = new ThaumicSlimeEntity(level, slime, livingEntity);
                            slimeThrown.setSize(1,true);
//                            if (level instanceof ServerLevelAccessor serverLevelAccessor) {
//                                slimeThrown.finalizeSpawn(serverLevelAccessor, serverLevelAccessor.getCurrentDifficultyAt(slime.blockPosition()), MobSpawnType.TRIGGERED, null, null);
//                            }
                            level.addFreshEntity(slimeThrown);
                        }

                        level.playSound(slime, slime.blockPosition(), ThaumcraftSounds.GORE, SoundSource.HOSTILE, 1.0F, (level.random.nextFloat() * 0.4F + 0.8F) * 0.8F);
                        slime.setSize(thisSlimeSize - 1,true);
                    }
                }

            }
            var moveControlExpected = ((SlimeMoveControlAccessorGetter)this.slime).opentc4$getSlimeMoveControl();
            if (moveControlExpected != null) {
                moveControlExpected.opentc4$setDirection(this.slime.getYRot(), this.slime.isDealsDamage());
            }
        }
    }

    protected boolean isMergeableSlime(ThaumicSlimeEntity anotherSlime) {
        return anotherSlime.getSize() < 100 && anotherSlime.tickCount > 100 && anotherSlime != this;
    }

    protected void mergeSlime(ThaumicSlimeEntity anotherSlime) {
        int thisSlimeSize = getSize();
        var widthTotal = anotherSlime.getBbWidth() + this.getBbWidth();
        if (anotherSlime.position().distanceToSqr(this.position()) < widthTotal*widthTotal) {
            this.setSize(Math.min(100, thisSlimeSize + anotherSlime.getSize()),true);
            anotherSlime.discard();
        }
    }

    @Override
    public boolean opentc4$canConvertToTaintedMob() {
        return false;
    }

    @Override
    public void opentc4$convertToTaintedMob() {

    }
}
