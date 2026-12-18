package thaumcraft.common.blocks.technique;

import dev.architectury.platform.Platform;
import dev.architectury.utils.Env;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import thaumcraft.client.fx.migrated.particles.FXSpark;
import thaumcraft.common.ThaumcraftSounds;
import thaumcraft.common.blocks.abstracts.SuppressedWarningBlock;
import thaumcraft.common.entities.projectile.shockfocus.ShockOrbEntity;

//tile.blockAiry.10
public class StaticFieldBlock extends SuppressedWarningBlock {
    public StaticFieldBlock(Properties properties) {
        super(properties);
    }
    public StaticFieldBlock(){
        this(
                BlockBehaviour.Properties.of()
                        .noCollission()
                        .replaceable()
                        .randomTicks()
                        .strength(100.0F,50)
                        .lightLevel(s -> 8)
        );
    }
    public static final VoxelShape SHAPE = Shapes.empty();

    @Override
    public @NotNull VoxelShape getVisualShape(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos, CollisionContext collisionContext) {
        return SHAPE;
    }

    public static final Vec3 SPEED_MULTIPLIER = new Vec3(0.8,1,0.8);
    @Override
    public void entityInside(BlockState blockState, Level level, BlockPos blockPos, Entity entity) {
        if (level.isClientSide) {
            return;
        }
        entity.makeStuckInBlock(blockState,SPEED_MULTIPLIER);
        if (entity instanceof LivingEntity living && ShockOrbEntity.canEarthShockHurt(living)) {
            living.hurt(level.damageSources().magic(),1 + level.random.nextInt(2));
            if (level.random.nextInt(100) == 0) {
                level.setBlockAndUpdate(blockPos, Blocks.AIR.defaultBlockState());
            }
        }
    }

    @Override
    public void tick(BlockState blockState, ServerLevel serverLevel, BlockPos blockPos, RandomSource randomSource) {
        serverLevel.setBlockAndUpdate(blockPos, Blocks.AIR.defaultBlockState());
    }
}
