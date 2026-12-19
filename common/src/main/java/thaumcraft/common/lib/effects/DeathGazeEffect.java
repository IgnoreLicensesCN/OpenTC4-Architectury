package thaumcraft.common.lib.effects;

import com.linearity.colorannotation.annotation.RGBColor;
import com.linearity.opentc4.OpenTC4;
import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.effects.IPreventMilkRemoveEffect;
import thaumcraft.common.lib.utils.EntityUtils;

import java.util.List;

import static com.linearity.opentc4.utils.consts.EntityTypeTests.LIVING_TEST;

public class DeathGazeEffect extends MobEffect implements IPreventMilkRemoveEffect {

    public static final @RGBColor int DEATH_GAZE_EFFECT_COLOR = 0x664433;
    public static int warpVignette = 0;
    protected DeathGazeEffect() {
        super(MobEffectCategory.HARMFUL, DEATH_GAZE_EFFECT_COLOR);
    }

    @Override
    public boolean isDurationEffectTick(int i, int j) {
        return i%20==0;
    }

    @Override
    public void applyEffectTick(LivingEntity livingWatcher, int level) {
        if (!livingWatcher.level().isClientSide) {
            if (TEST_EFFECT_FLAG) {
                OpenTC4.LOGGER.warn("start check (watcher {})", livingWatcher);
            }
            int range = Math.min(8 + level * 3, 24);

            var box = livingWatcher.getBoundingBox().inflate(range);

            List<LivingEntity> list = livingWatcher.level().getEntities(
                    LIVING_TEST,
                    box,
                    entity -> {
                        if (entity == null || entity == livingWatcher){
                            return false;
                        }
                        if (entity instanceof ServerPlayer beenSeenPlayer
                                && livingWatcher instanceof ServerPlayer playerWatchingEntity
                        ){
                            var server = beenSeenPlayer.getServer();
                            if (server == null){
                                server = playerWatchingEntity.getServer();
                            }
                            if (server != null){
                                if (!server.isPvpAllowed()){
                                    return false;
                                }
                            }
                        }
                        if (entity.hasEffect(MobEffects.WITHER)) {
                            if (TEST_EFFECT_FLAG){
                                OpenTC4.LOGGER.warn("has wither effect for {}",entity);
                            }
                            return false;
                        }
//                        if (!entity.canBeCollidedWith()){
//                            if (TEST_EFFECT_FLAG){
//                                OpenTC4.LOGGER.warn("canBeCollidedWith not met for {}",entity);
//                            }
//                            return false;
//                        }
                        if (!entity.isAlive()){
                            if (TEST_EFFECT_FLAG){
                                OpenTC4.LOGGER.warn("isAlive not met for {}",entity);
                            }
                            return false;
                        }
                        if (!livingWatcher.hasLineOfSight(entity)){
                            if (TEST_EFFECT_FLAG){
                                OpenTC4.LOGGER.warn("hasLineOfSight not met for {} (watcher {})",entity,livingWatcher);
                            }
                            return false;
                        }
                        return true;
//                                    && EntityUtils.isVisibleTo(0.75F, livingWatcher, entity, (float) range)

                    }
            );

            for (var livingVictim : list) {
                livingVictim.setLastHurtByMob(livingWatcher);
                if (livingWatcher instanceof Player player) {
                    livingVictim.setLastHurtByPlayer(player);
                }

                if (livingVictim instanceof Mob mob) {
                    mob.setTarget(livingWatcher);
                }

                livingVictim.addEffect(new MobEffectInstance(MobEffects.WITHER, 80));
            }
        }
    }

    @Override
    public void applyInstantenousEffect(@Nullable Entity entity, @Nullable Entity entity2, LivingEntity livingEntity, int i, double d) {
        applyEffectTick(livingEntity, i);
    }

    private static final boolean TEST_EFFECT_FLAG = false;
}
