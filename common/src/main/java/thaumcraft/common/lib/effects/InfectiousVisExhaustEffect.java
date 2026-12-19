package thaumcraft.common.lib.effects;

import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.effects.IPreventMilkRemoveEffect;

import java.util.List;

import static com.linearity.opentc4.utils.consts.EntityTypeTests.LIVING_TEST;

public class InfectiousVisExhaustEffect extends VisExhaustEffect implements IPreventMilkRemoveEffect {
    public InfectiousVisExhaustEffect() {
        super(MobEffectCategory.HARMFUL,0x665577);
    }

    @Override
    public void applyEffectTick(LivingEntity target, int amplifier) {
        var box = target.getBoundingBox().inflate(4.f);
        List<LivingEntity> targets = target.level().getEntities(
                LIVING_TEST,
                box,livingEntity -> !livingEntity.hasEffect(this));
        for(LivingEntity e : targets) {
            if (amplifier > 0) {
                e.addEffect(new MobEffectInstance(this, 6000, amplifier - 1, false,true));
            } else {
                e.addEffect(new MobEffectInstance(ThaumcraftEffects.ThaumcraftEffectTypeInstances.VIS_EXHAUST(), 6000, 0, false,true));
            }
        }
    }
    @Override
    public void applyInstantenousEffect(@Nullable Entity entity, @Nullable Entity entity2, LivingEntity livingEntity, int i, double d) {
        applyEffectTick(livingEntity, i);
    }
    @Override
    public boolean isDurationEffectTick(int duration, int amplifier) {
        return duration % 40 == 0;
    }
}
