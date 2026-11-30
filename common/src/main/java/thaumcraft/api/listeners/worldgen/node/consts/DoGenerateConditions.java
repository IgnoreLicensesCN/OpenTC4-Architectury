package thaumcraft.api.listeners.worldgen.node.consts;

import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import thaumcraft.api.listeners.worldgen.node.listeners.DoGenerateCondition;
import thaumcraft.common.config.Config;

public class DoGenerateConditions {
    public static final DoGenerateCondition ConfigCondition = new DoGenerateCondition(0) {
        @Override
        public boolean check(LevelAccessor world, RandomSource random, int chunkX, int chunkZ, boolean auraGen, boolean newGen) {
            return Config.genAura;
        }
    };
    public static final DoGenerateCondition ConfigRandomCondition = new DoGenerateCondition(100) {
        @Override
        public boolean check(LevelAccessor world, RandomSource random, int chunkX, int chunkZ, boolean auraGen, boolean newGen) {
            return random.nextInt(Config.nodeRarity) == 0;
        }
    };
    public static final DoGenerateCondition AuraGenChecker = new DoGenerateCondition(200) {
        @Override
        public boolean check(LevelAccessor world, RandomSource random, int chunkX, int chunkZ, boolean auraGen, boolean newGen) {
            return !auraGen;
        }
    };
}
