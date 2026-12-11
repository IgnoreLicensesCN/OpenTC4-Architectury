package thaumcraft.common.config;

import com.linearity.opentc4.recipeclean.itemmatch.ItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.TagItemMatcher;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionHelper;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.baseimpl.LinkedHashAspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;
import thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectRegistration;


import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectCalculator.registerCalculatedAspectAdditions;
import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectRegistration.registerItemBasicAspects;

public class ConfigAspects {
    private static final int[] ALLMETA = new int[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
    public static String[] dyes = new String[]{"dyeBlack", "dyeRed", "dyeGreen", "dyeBrown",
            "dyeBlue", "dyePurple", "dyeCyan", "dyeLightGray",
            "dyeGray", "dyePink", "dyeLime", "dyeYellow",
            "dyeLightBlue", "dyeMagenta", "dyeOrange", "dyeWhite"};

    public static void init() {
//        registerItemAspects();
        registerEntityAspects();
    }

    private static void registerEntityAspects() {
        ThaumcraftApi.registerEntityTag(
                "Zombie", (
                        new LinkedHashAspectList<>(), Aspects.UNDEAD, 2, Aspects.MAN, 1,
                Aspects.EARTH, 1
        ))
        ThaumcraftApi.registerEntityTag(
                "Giant",
                UnmodifiableAspectList.of(Aspects.UNDEAD, 4, Aspects.MAN, 3,Aspects.EARTH, 3)
        );
        ThaumcraftApi.registerEntityTag(
                "Skeleton",
                UnmodifiableAspectList.of(Aspects.UNDEAD, 3, Aspects.MAN, 1,Aspects.EARTH, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Skeleton",
                UnmodifiableAspectList.of(Aspects.UNDEAD, 4, Aspects.MAN, 1,Aspects.FIRE, 2), new ThaumcraftApi.EntityTagsNBT("SkeletonType", (byte) 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Creeper",
                UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.FIRE, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Creeper",
                UnmodifiableAspectList.of(Aspects.PLANT, 3, Aspects.FIRE, 3,Aspects.ENERGY, 3), new ThaumcraftApi.EntityTagsNBT("powered", (byte) 1)
        );
        ThaumcraftApi.registerEntityTag(
                "EntityHorse",
                UnmodifiableAspectList.of(Aspects.BEAST, 4, Aspects.EARTH, 1,Aspects.AIR, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Pig",
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.EARTH, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "XPOrb",
                UnmodifiableAspectList.of(Aspects.MIND, 5)
        );
        ThaumcraftApi.registerEntityTag(
                "Sheep",
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.EARTH, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Cow",
                UnmodifiableAspectList.of(Aspects.BEAST, 3, Aspects.EARTH, 3)
        );
        ThaumcraftApi.registerEntityTag(
                "MushroomCow",
                UnmodifiableAspectList.of(Aspects.BEAST, 3, Aspects.PLANT, 1,Aspects.EARTH, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "SnowMan",
                UnmodifiableAspectList.of(Aspects.COLD, 3, Aspects.WATER, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Ozelot",
                UnmodifiableAspectList.of(Aspects.BEAST, 3, Aspects.ENTROPY, 3)
        );
        ThaumcraftApi.registerEntityTag(
                "Chicken",
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.FLIGHT, 2,Aspects.AIR, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Squid",
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.WATER, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Wolf",
                UnmodifiableAspectList.of(Aspects.BEAST, 3, Aspects.EARTH, 3)
        );
        ThaumcraftApi.registerEntityTag(
                "Bat",
                UnmodifiableAspectList.of(Aspects.BEAST, 1, Aspects.FLIGHT, 1,Aspects.AIR, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Boat",
                UnmodifiableAspectList.of(Aspects.MECHANISM, 2, Aspects.WATER, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Spider",
                UnmodifiableAspectList.of(Aspects.BEAST, 3, Aspects.ENTROPY, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Slime",
                UnmodifiableAspectList.of(Aspects.SLIME, 2, Aspects.WATER, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Ghast",
                UnmodifiableAspectList.of(Aspects.UNDEAD, 3, Aspects.FIRE, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "PigZombie",
                UnmodifiableAspectList.of(Aspects.UNDEAD, 4, Aspects.FIRE, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Enderman",
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 4, Aspects.TRAVEL, 2,Aspects.AIR, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "CaveSpider",
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.POISON, 2,Aspects.EARTH, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Silverfish",
                UnmodifiableAspectList.of(Aspects.BEAST, 1, Aspects.EARTH, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Blaze",
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 4, Aspects.FIRE, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "LavaSlime",
                UnmodifiableAspectList.of(Aspects.SLIME, 3, Aspects.FIRE, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "EnderDragon",
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 20, Aspects.BEAST, 20,Aspects.ENTROPY, 20)
        );
        ThaumcraftApi.registerEntityTag(
                "WitherBoss",
                UnmodifiableAspectList.of(Aspects.UNDEAD, 20, Aspects.ENTROPY, 20,Aspects.FIRE, 15)
        );
        ThaumcraftApi.registerEntityTag(
                "Witch",
                UnmodifiableAspectList.of(Aspects.MAN, 3, Aspects.MAGIC, 2,Aspects.FIRE, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Villager",
                UnmodifiableAspectList.of(Aspects.MAN, 3, Aspects.AIR, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "VillagerGolem",
                UnmodifiableAspectList.of(Aspects.METAL, 4, Aspects.EARTH, 3)
        );
        ThaumcraftApi.registerEntityTag(
                "MinecartRideable",
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "MinecartChest",
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 1,Aspects.VOID, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "MinecartFurnace",
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 1,Aspects.FIRE, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "MinecartTNT",
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 1,Aspects.FIRE, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "MinecartHopper",
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 1,Aspects.EXCHANGE, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "MinecartSpawner",
                UnmodifiableAspectList.of(Aspects.MECHANISM, 3, Aspects.AIR, 1,Aspects.MAGIC, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "EnderCrystal",
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 3, Aspects.MAGIC, 3,Aspects.HEAL, 3)
        );
        ThaumcraftApi.registerEntityTag(
                "ItemFrame",
                UnmodifiableAspectList.of(Aspects.SENSES, 3, Aspects.CLOTH, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Painting",
                UnmodifiableAspectList.of(Aspects.SENSES, 5, Aspects.CLOTH, 3)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.PrimalOrb",
                UnmodifiableAspectList.of(Aspects.AIR, 5, Aspects.ENTROPY, 10,Aspects.MAGIC, 10, Aspects.ENERGY, 10)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.Firebat",
                UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.FLIGHT, 1,Aspects.FIRE, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.Pech",
                UnmodifiableAspectList.of(Aspects.MAN, 2, Aspects.MAGIC, 2,Aspects.EXCHANGE, 2, Aspects.GREED, 2), new ThaumcraftApi.EntityTagsNBT("PechType", (byte) 0)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.Pech",
                UnmodifiableAspectList.of(Aspects.MAN, 2, Aspects.MAGIC, 2,Aspects.EXCHANGE, 2, Aspects.WEAPON, 2), new ThaumcraftApi.EntityTagsNBT("PechType", (byte) 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.Pech",
                UnmodifiableAspectList.of(Aspects.MAN, 2, Aspects.MAGIC, 4,Aspects.EXCHANGE, 2), new ThaumcraftApi.EntityTagsNBT("PechType", (byte) 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.ThaumSlime",
                UnmodifiableAspectList.of(Aspects.SLIME, 2,Aspects.MAGIC, 1, Aspects.WATER, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.BrainyZombie",
                UnmodifiableAspectList.of(Aspects.UNDEAD, 3,Aspects.MAN, 1, Aspects.MIND, 1,Aspects.EARTH, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.GiantBrainyZombie",
                UnmodifiableAspectList.of(Aspects.UNDEAD, 4,Aspects.MAN, 2, Aspects.MIND, 1,Aspects.EARTH, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.Taintacle",
                UnmodifiableAspectList.of(Aspects.TAINT, 3, Aspects.WATER, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintacleTiny",
                UnmodifiableAspectList.of(Aspects.TAINT, 1,Aspects.WATER, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintSpider",
                UnmodifiableAspectList.of(Aspects.TAINT, 1,Aspects.EARTH, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintSpore",
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.AIR, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintSwarmer",
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.AIR, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintSwarm",
                UnmodifiableAspectList.of(Aspects.TAINT, 3,Aspects.AIR, 3)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintedPig",
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.EARTH, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintedSheep",
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.EARTH, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintedCow",
                UnmodifiableAspectList.of(Aspects.TAINT, 3,Aspects.EARTH, 3)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintedChicken",
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.FLIGHT, 2, Aspects.AIR, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintedVillager",
                UnmodifiableAspectList.of(Aspects.TAINT, 3,Aspects.AIR, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.TaintedCreeper",
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.FIRE, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.MindSpider",
                UnmodifiableAspectList.of(Aspects.TAINT, 2,Aspects.FIRE, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.EldritchGuardian",
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 4,Aspects.DEATH, 2, Aspects.UNDEAD, 4)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.EldritchOrb",
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 2,Aspects.DEATH, 2)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.CultistKnight",
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 1,Aspects.MAN, 2,Aspects.ENTROPY, 1)
        );
        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.CultistCleric",
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 1,Aspects.MAN, 2,Aspects.ENTROPY, 1)
        );

        for (Aspect tag : Aspects.ALL_ASPECTS.values()) {
            ThaumcraftApi.registerEntityTag(
                    "Thaumcraft.Wisp",
                    UnmodifiableAspectList.of(tag, 2, Aspects.MAGIC, 1,
                            Aspects.AIR, 1
                    ), new ThaumcraftApi.EntityTagsNBT("Type", tag.getAspectKey())
            );
        }

        ThaumcraftApi.registerEntityTag(
                "Thaumcraft.Golem",
                UnmodifiableAspectList.of(Aspects.AIR, 2, Aspects.EARTH, 2,Aspects.MAGIC, 2)
        );
    }

}
