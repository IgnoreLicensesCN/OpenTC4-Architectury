package thaumcraft.common.lib.world.biomes;

import com.linearity.opentc4.utils.vanilla1710.BiomeType;
import dev.architectury.registry.level.biome.BiomeModifications;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.biome.Biome;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import static com.linearity.opentc4.OpenTC4.platformUtils;
import static com.linearity.opentc4.utils.vanilla1710.BiomeWithTypes.*;

public class BiomeHandler {

   
   public static final Map<BiomeType, BiomeInfo> biomeInfo = new ConcurrentHashMap<>();

   static {
        BiomeHandler.registerBiomeInfo(BiomeType.WATER, 100, Aspects.WATER, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.OCEAN, 120, Aspects.WATER, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.RIVER, 100, Aspects.WATER, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.WET, 80, Aspects.WATER, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.HOT, 100, Aspects.FIRE, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.DESERT, 100, Aspects.FIRE, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.NETHER, 120, Aspects.FIRE, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.MESA, 80, Aspects.FIRE, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.DENSE, 100, Aspects.ORDER, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.SNOWY, 80, Aspects.ORDER, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.COLD, 80, Aspects.ORDER, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.FROZEN, 100, Aspects.ORDER, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.MUSHROOM, 140, Aspects.ORDER, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.CONIFEROUS, 100, Aspects.EARTH, true, 0.2F);
        BiomeHandler.registerBiomeInfo(BiomeType.FOREST, 120, Aspects.EARTH, true, 1.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.SANDY, 80, Aspects.EARTH, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.BEACH, 80, Aspects.EARTH, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.SAVANNA, 80, Aspects.AIR, true, 0.2F);
        BiomeHandler.registerBiomeInfo(BiomeType.MOUNTAIN, 100, Aspects.AIR, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.HILLS, 120, Aspects.AIR, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.PLAINS, 80, Aspects.AIR, true, 0.2F);
        BiomeHandler.registerBiomeInfo(BiomeType.DRY, 80, Aspects.ENTROPY, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.SPARSE, 80, Aspects.ENTROPY, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.SWAMP, 120, Aspects.ENTROPY, true, 0.2F);
        BiomeHandler.registerBiomeInfo(BiomeType.WASTELAND, 80, Aspects.ENTROPY, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.JUNGLE, 100, Aspects.PLANT, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.LUSH, 100, Aspects.PLANT, true, 0.5F);
        BiomeHandler.registerBiomeInfo(BiomeType.MAGICAL, 100, null, true, 1.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.END, 80, Aspects.VOID, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.SPOOKY, 80, Aspects.SOUL, false, 0.0F);
        BiomeHandler.registerBiomeInfo(BiomeType.DEAD, 50, Aspects.DEATH, false, 0.0F);
   }
   public static void registerBiomeInfo(BiomeType type, int auraLevel, Aspect tag, boolean greatwood, float greatwoodchance) {
      biomeInfo.put(type, new BiomeInfo(auraLevel, tag, greatwood, greatwoodchance));
   }

   public static void registerBiomeInfo(BiomeType type, BiomeInfo info) {
      biomeInfo.put(type, info);
   }

   public static int getBiomeAura(Holder<Biome> biome) {
      BiomeType[] types = getBiomeTypes(biome).toArray(new BiomeType[0]);
      int average = 0;
      int count = 0;

      for(BiomeType type : types) {
         BiomeInfo info = biomeInfo.get(type);
         if (info == null) {
            continue;
         }
         average += info.getAuraLevel();
         ++count;
      }
      if (count == 0){return 100;}
      return average / count;
   }

   public static @Nullable Aspect getRandomBiomeTag(Holder<Biome> biome, RandomSource random) {
      BiomeType[] types = getBiomeTypes(biome).toArray(new BiomeType[0]);
      BiomeType type = types[random.nextInt(types.length)];
      BiomeInfo info = biomeInfo.get(type);
      if (info == null) {
         return null;
      }
      return info.getAspect();
   }

   public static @Nullable Aspect getRandomBiomeTag(BiomeModifications.BiomeContext biomeContext, RandomSource random) {
      BiomeType[] types = getBiomeTypes(biomeContext).toArray(new BiomeType[0]);
      BiomeType type = types[random.nextInt(types.length)];
      BiomeInfo info = biomeInfo.get(type);
      if (info == null) {
         return null;
      }
      return info.getAspect();
   }


   public static float getBiomeSupportsGreatwood(BiomeModifications.BiomeContext biomeContext) {
      BiomeType[] types = getBiomeTypes(biomeContext).toArray(new BiomeType[0]);

      for(BiomeType type : types) {
         BiomeInfo info = biomeInfo.get(type);
         if (info == null) {
            continue;
         }
         if (info.isGreatwood()) {
            return info.getGreatwoodchance();
         }
      }

      return 0.0F;
   }
}
