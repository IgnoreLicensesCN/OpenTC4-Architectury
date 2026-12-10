package thaumcraft.api.listeners.aspects.item.basic;

import com.linearity.opentc4.recipeclean.itemmatch.ItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.ItemSetMatcher;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.aspects.Aspects;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.aspects.aspectlists.unmodifiable.UnmodifiableAspectList;

import java.util.*;

import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectCalculator.registerCalculatedAspectAdditions;
import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectRegistration.registerBasicAspectsForSomeItems;
import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectRegistration.registerItemBasicAspects;
import static thaumcraft.common.items.ThaumcraftItemInstances.*;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.*;

public class ThaumcraftBasicEssentia {
    public static void registerBasicEssentiaForThings(){
        registerBasicEssentiaForItem();
    }

    //note that i didnt read TC5 and TC6 source so i may forget some aspects?just filled some as my wish
    //TODO:[maybe wont finished]fill aspects for new vanilla items
    private static void registerBasicEssentiaForItem(){
        registerEssentiaForBlockTags(
                UnmodifiableAspectList.of(Aspects.EARTH,2),
                BlockTags.BASE_STONE_OVERWORLD
        );
        registerEssentiaForItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.ENTROPY,1),
                ItemTags.STONE_CRAFTING_MATERIALS,ItemTags.STONE_TOOL_MATERIALS
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.TREE, 4),
                List.of(BlockTags.LOGS,BlockTags.LOGS_THAT_BURN,BlockTags.OVERWORLD_NATURAL_LOGS),
                List.of(ItemTags.LOGS,ItemTags.LOGS_THAT_BURN)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.TREE, 1),
                List.of(BlockTags.PLANKS),
                List.of(ItemTags.PLANKS)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.TREE, 1),
                List.of(BlockTags.WOODEN_SLABS),
                List.of(ItemTags.WOODEN_SLABS)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.TREE, 1),
                List.of(BlockTags.WOODEN_STAIRS),
                List.of(ItemTags.WOODEN_STAIRS)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.TREE, 1),
                List.of(BlockTags.WOODEN_STAIRS),
                List.of(ItemTags.WOODEN_STAIRS)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.TREE, 1),
                List.of(),
                List.of(TagKey.create(Registries.ITEM,new ResourceLocation("c","rods/wooden")),
                        TagKey.create(Registries.ITEM,new ResourceLocation("forge","rods/wooden"))),
                List.of(Items.STICK)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.TREE, 1,Aspects.PLANT,2),
                List.of(BlockTags.SAPLINGS),
                List.of(ItemTags.SAPLINGS)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.PLANT,1),
                List.of(BlockTags.LEAVES),
                List.of(ItemTags.LEAVES)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.SENSES,1),
                List.of(),
                List.of(TagKey.create(Registries.ITEM,new ResourceLocation("c","dyes")),
                        TagKey.create(Registries.ITEM,new ResourceLocation("forge","dyes"))),
                List.of(Items.LAPIS_LAZULI,Items.BONE_MEAL)/*keep feature as before*/
        );

        registerEssentiaForOres();//TODO:[maybe wont finished]essentia for raw ores
        registerEssentiaForGems();
        registerEssentiaForNuggets();
        registerEssentiaForDusts();
        registerEssentiaForIngots();
        registerEssentiaForClusters();
        registerEssentiaForPlants();

        registerItemBasicAspects(Items.GLOWSTONE,
                UnmodifiableAspectList.of(Aspects.SENSES,3,Aspects.LIGHT,10)
        );
        registerItemBasicAspects(QUICKSILVER_DROP(), UnmodifiableAspectList.of(Aspects.METAL,1));
        registerItemBasicAspects(Items.BEDROCK, UnmodifiableAspectList.of(Aspects.VOID, 16, Aspects.ENTROPY, 16,Aspects.EARTH, 16,Aspects.DARKNESS, 16));
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,2),
                List.of(BlockTags.DIRT),
                List.of(ItemTags.DIRT),
                List.of(Items.DIRT,Items.DIRT_PATH)
        );
        registerItemBasicAspects(Items.GRASS_BLOCK, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.PLANT,1));
        registerItemBasicAspects(Items.PODZOL, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.PLANT,1));
        registerItemBasicAspects(Items.MYCELIUM, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.PLANT,1));
        registerItemBasicAspects(Items.FARMLAND, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.HARVEST,2));
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.ENTROPY,1),
                List.of(BlockTags.SAND),
                List.of(ItemTags.SAND)
        );
        registerItemBasicAspects(Items.CLAY_BALL, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.WATER,1));
        registerItemBasicAspects(Items.CLAY, UnmodifiableAspectList.of(Aspects.EARTH,3,Aspects.WATER,3));
        registerItemBasicAspects(Items.END_STONE, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.DARKNESS,1));
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,2),
                List.of(TagKey.create(Registries.BLOCK,new ResourceLocation("c","gravels"))),
                List.of(TagKey.create(Registries.ITEM,new ResourceLocation("c","gravels"))),
                List.of(Items.GRAVEL,Items.SUSPICIOUS_GRAVEL)
        );
        registerItemBasicAspects(Items.TERRACOTTA, UnmodifiableAspectList.of(Aspects.EARTH,3,Aspects.FIRE,1));
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,3,Aspects.FIRE,1,Aspects.SENSES,1),
                List.of(BlockTags.TERRACOTTA),
                List.of(ItemTags.TERRACOTTA)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,2,Aspects.FIRE,2,Aspects.SENSES,1),
                List.of(TagKey.create(Registries.BLOCK,new ResourceLocation("minecraft","glazed_terracotta"))),
                List.of(TagKey.create(Registries.ITEM,new ResourceLocation("minecraft","glazed_terracotta")))
        );
        registerItemBasicAspects(Items.SOUL_SAND, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.SOUL,1,Aspects.TRAP,1));
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.SOUL,1),
                List.of(BlockTags.SOUL_SPEED_BLOCKS,BlockTags.WITHER_SUMMON_BASE_BLOCKS,BlockTags.SOUL_FIRE_BASE_BLOCKS),
                List.of(ItemTags.SOUL_FIRE_BASE_BLOCKS)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.FIRE,1),
                List.of(BlockTags.BASE_STONE_NETHER,BlockTags.INFINIBURN_OVERWORLD),
                List.of()
        );
        registerItemBasicAspects(Items.NETHER_BRICKS, UnmodifiableAspectList.of(Aspects.EARTH,2,Aspects.FIRE,1));
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.CRYSTAL,1),
                List.of(),
                List.of(TagKey.create(Registries.ITEM,new ResourceLocation("c","glass_blocks")))
        );
        registerItemBasicAspects(Items.MOSSY_COBBLESTONE, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.PLANT,1,Aspects.MAGIC,1));
        registerItemBasicAspects(Items.ANCIENT_DEBRIS, UnmodifiableAspectList.of(Aspects.FIRE,4,Aspects.METAL,4,Aspects.EARTH,2));/*we need forbidden magic?*/

        registerItemBasicAspects(Items.OBSIDIAN, UnmodifiableAspectList.of(Aspects.EARTH,2,Aspects.FIRE,2,Aspects.DARKNESS,1));
        registerItemBasicAspects(Items.CRYING_OBSIDIAN, UnmodifiableAspectList.of(Aspects.EARTH,2,Aspects.FIRE,2,Aspects.DARKNESS,1,Aspects.MAGIC,1));

        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,2,Aspects.BEAST,1,Aspects.TRAP,1),
                List.of(TagKey.create(Registries.BLOCK,new ResourceLocation("minecraft","infested_stones"))),
                List.of(TagKey.create(Registries.ITEM,new ResourceLocation("minecraft","infested_stones")))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,2),
                List.of(BlockTags.STONE_BRICKS),
                List.of(ItemTags.STONE_BRICKS)
        );
        registerItemBasicAspects(Items.MOSSY_STONE_BRICKS, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.PLANT,1));
        registerItemBasicAspects(Items.CRACKED_STONE_BRICKS, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.ENTROPY,1));
        registerItemBasicAspects(Items.CHISELED_STONE_BRICKS, UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.ORDER,1));
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,3),
                List.of(TagKey.create(Registries.BLOCK,new ResourceLocation("minecraft","sandstones"))),
                List.of(TagKey.create(Registries.ITEM,new ResourceLocation("minecraft","sandstones")))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,2,Aspects.MAGIC,1),/*but wait we have stone cutter now...almost free magic essentia?*/
                List.of(TagKey.create(Registries.BLOCK,new ResourceLocation("minecraft","chiseled_sandstones"))),
                List.of(TagKey.create(Registries.ITEM,new ResourceLocation("minecraft","chiseled_sandstones")))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,2,Aspects.ORDER,1),
                List.of(TagKey.create(Registries.BLOCK,new ResourceLocation("minecraft","cut_sandstones"))),
                List.of(TagKey.create(Registries.ITEM,new ResourceLocation("minecraft","cut_sandstones")))
        );
        for (var i:BuiltInRegistries.ITEM){
            var foodProp = i.getFoodProperties();
            if (foodProp != null && foodProp.getNutrition() > 0){
                registerCalculatedAspectAdditions(ItemMatcher.of(i),UnmodifiableAspectList.of(Aspects.HUNGER,foodProp.getNutrition()));
            }
        }
        registerItemBasicAspects(Items.NAME_TAG, UnmodifiableAspectList.of(Aspects.MIND,2,Aspects.BEAST,2));

    }

    private static void registerEssentiaForClusters(){
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1,Aspects.METAL, 5,Aspects.EARTH, 1,Aspects.EXCHANGE, 2),
                List.of(),
                getClusterTags("copper")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1,Aspects.METAL, 5,Aspects.EARTH, 1,Aspects.CRYSTAL, 2),
                List.of(),
                getClusterTags("tin")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1,Aspects.METAL, 5,Aspects.EARTH, 1,Aspects.GREED, 2),
                List.of(),
                getClusterTags("silver")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 3/*1+2*/,Aspects.METAL, 5,Aspects.EARTH, 1),
                List.of(),
                getClusterTags("lead")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1,Aspects.METAL, 4,Aspects.EARTH, 1,Aspects.EXCHANGE, 4,Aspects.POISON, 2),
                List.of(),
                getClusterTags("cinnabar")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1,Aspects.METAL, 4,Aspects.EARTH, 1,Aspects.GREED, 2/*even less than silver...*/),
                List.of(),
                getClusterTags("gold")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1,Aspects.METAL, 6,Aspects.EARTH, 1),
                List.of(),
                getClusterTags("iron")
        );

    }
    private static void registerEssentiaForIngots(){

        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,4),
                List.of(),
                getIngotTags("iron"),
                List.of(Items.IRON_INGOT)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,3,Aspects.GREED,2),
                List.of(),
                getIngotTags("gold"),
                List.of(Items.GOLD_INGOT)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,3,Aspects.EXCHANGE,1),
                List.of(),
                getIngotTags("copper"),
                List.of(Items.COPPER_INGOT)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,3,Aspects.CRYSTAL,1),
                List.of(),
                getIngotTags("tin")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,3,Aspects.GREED,1),
                List.of(),
                getIngotTags("silver")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,3,Aspects.ORDER,1),
                List.of(),
                getIngotTags("lead")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.FIRE,1),
                List.of(),
                getIngotTags("brick"),
                List.of(Items.BRICK)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.FIRE,1),
                List.of(),
                getIngotTags("nether_brick"),
                List.of(Items.NETHER_BRICK)
        );
    }
    private static void registerEssentiaForDusts(){
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,3,Aspects.ENTROPY,1),
                List.of(),
                getDustTags("iron")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,2,Aspects.ENTROPY,1,Aspects.ENTROPY,1),
                List.of(),
                getDustTags("gold")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ENERGY,2,Aspects.MECHANISM,1),
                List.of(),
                getDustTags("redstone"),
                List.of(Items.REDSTONE)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.LIGHT,2,Aspects.SENSES,1),
                List.of(),
                getDustTags("glowstone"),
                List.of(Items.GLOWSTONE_DUST)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,2,Aspects.ENTROPY,1,Aspects.EXCHANGE,1),
                List.of(),
                getDustTags("copper")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,2,Aspects.ENTROPY,1,Aspects.CRYSTAL,1),
                List.of(),
                getDustTags("tin")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,2,Aspects.ENTROPY,1,Aspects.GREED,1),
                List.of(),
                getDustTags("silver")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,2,Aspects.ENTROPY,1,Aspects.ORDER,1),
                List.of(),
                getDustTags("lead")
        );
    }
    private static void registerEssentiaForNuggets() {
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,1),
                List.of(),
                getNuggetTags("gold"),
                List.of(Items.GOLD_NUGGET)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,1),
                List.of(),
                getNuggetTags("iron"),
                List.of(Items.IRON_NUGGET)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,1),
                List.of(),
                getNuggetTags("copper"),
                List.of(COPPER_NUGGET())
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,1),
                List.of(),
                getNuggetTags("tin")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,1),
                List.of(),
                getNuggetTags("silver")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,1),
                List.of(),
                getNuggetTags("lead")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,1),
                List.of(),
                getNuggetTags("thaumium"),
                List.of(THAUMIUM_NUGGET())
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL,1),
                List.of(),
                getNuggetTags("void"),
                List.of(VOID_NUGGET())
        );
    }
    private static void registerEssentiaForGems() {
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.GREED,4,Aspects.CRYSTAL,4),
                List.of(),
                combineCollections(
                        getGemTags("diamond"),
                        List.of(TagKey.create(Registries.ITEM,new ResourceLocation("c","diamonds")))
                ),
                List.of(Items.DIAMOND)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.GREED,5,Aspects.CRYSTAL,4),
                List.of(),
                combineCollections(
                        getGemTags("emerald"),
                        List.of(TagKey.create(Registries.ITEM,new ResourceLocation("c","emeralds")))
                ),
                List.of(Items.EMERALD)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ENERGY,1,Aspects.CRYSTAL,1),
                List.of(),
                combineCollections(
                        getGemTags("quartz"),
                        List.of(TagKey.create(Registries.ITEM,new ResourceLocation("c","quartz")))
                ),
                List.of(Items.QUARTZ)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ENERGY,2,Aspects.FIRE,2),
                List.of(),
                combineCollections(
                        getGemTags("coal"),
                        List.of(TagKey.create(Registries.ITEM,new ResourceLocation("c","coal")),ItemTags.COALS)
                ),
                List.of(Items.COAL)
        );
    }
    private static void registerEssentiaForOres() {
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.ENERGY,2,Aspects.FIRE,1),
                combineCollections(getOreBlockTags("coal"), List.of(BlockTags.COAL_ORES)),
                combineCollections(getOreTags("coal"), List.of(ItemTags.COAL_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.SENSES,3),
                combineCollections(getOreBlockTags("lapis"), List.of(BlockTags.LAPIS_ORES)),
                combineCollections(getOreTags("lapis"), List.of(ItemTags.LAPIS_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.GREED,3,Aspects.CRYSTAL,3),
                combineCollections(getOreBlockTags("diamond"), List.of(BlockTags.DIAMOND_ORES)),
                combineCollections(getOreTags("diamond"), List.of(ItemTags.DIAMOND_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.ENERGY,2,Aspects.MECHANISM,2),
                combineCollections(getOreBlockTags("redstone"), List.of(BlockTags.REDSTONE_ORES)),
                combineCollections(getOreTags("redstone"), List.of(ItemTags.REDSTONE_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.GREED,4,Aspects.CRYSTAL,3),
                combineCollections(getOreBlockTags("emerald"), List.of(BlockTags.EMERALD_ORES)),
                combineCollections(getOreTags("emerald"), List.of(ItemTags.EMERALD_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.CRYSTAL,3),
                combineCollections(getOreBlockTags("quartz"),getOreBlockTags("nether_quartz")),
                combineCollections(getOreTags("quartz"),getOreTags("nether_quartz")),
                List.of(Items.NETHER_QUARTZ_ORE)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.METAL,3),
                combineCollections(getOreBlockTags("iron"), List.of(BlockTags.IRON_ORES)),
                combineCollections(getOreTags("iron"), List.of(ItemTags.IRON_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.METAL,2,Aspects.GREED,1),
                combineCollections(getOreBlockTags("gold"), List.of(BlockTags.GOLD_ORES)),
                combineCollections(getOreTags("gold"), List.of(ItemTags.GOLD_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.METAL,2,Aspects.EXCHANGE,1),
                combineCollections(getOreBlockTags("copper"), List.of(BlockTags.COPPER_ORES)),
                combineCollections(getOreTags("copper"), List.of(ItemTags.COPPER_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.METAL,2,Aspects.CRYSTAL,1),//changed--just i think this is correct(there's still stone so EARTH
                combineCollections(getOreBlockTags("tin")),
                combineCollections(getOreTags("tin"))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.METAL,2,Aspects.GREED,1),//changed--just i think this is correct(there's still stone so EARTH
                combineCollections(getOreBlockTags("silver")),
                combineCollections(getOreTags("silver"))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH,1,Aspects.METAL,2,Aspects.ORDER,1),//changed--just i think this is correct(there's still stone so EARTH
                combineCollections(getOreBlockTags("lead")),
                combineCollections(getOreTags("lead"))
        );
    }
    private static void registerEssentiaForPlants(){
        registerItemBasicAspects(Items.TALL_GRASS, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.AIR,1));
        registerItemBasicAspects(Items.WHEAT_SEEDS, UnmodifiableAspectList.of(Aspects.PLANT,1));
        registerItemBasicAspects(Items.MELON_SEEDS, UnmodifiableAspectList.of(Aspects.PLANT,1));
        registerItemBasicAspects(Items.PUMPKIN_SEEDS, UnmodifiableAspectList.of(Aspects.PLANT,1));
        registerItemBasicAspects(Items.BEETROOT_SEEDS, UnmodifiableAspectList.of(Aspects.PLANT,1));
        registerItemBasicAspects(Items.CACTUS, UnmodifiableAspectList.of(Aspects.PLANT,3,Aspects.WATER,1,Aspects.ENTROPY,1));
        registerItemBasicAspects(Items.NETHER_WART, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.MAGIC,1));
        registerItemBasicAspects(Items.MELON, UnmodifiableAspectList.of(Aspects.HUNGER,1));
        registerItemBasicAspects(Items.TORCHFLOWER_SEEDS, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.ELDRITCH,1));
        registerItemBasicAspects(Items.TORCHFLOWER, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.ELDRITCH,1,Aspects.CROP,2));
        registerItemBasicAspects(Items.PITCHER_POD, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.ELDRITCH,1));
        registerItemBasicAspects(Items.PITCHER_PLANT, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.ELDRITCH,1,Aspects.CROP,2));
        registerItemBasicAspects(Items.VINE, UnmodifiableAspectList.of(Aspects.PLANT,1));
        registerItemBasicAspects(Items.DEAD_BUSH, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.ENTROPY,1));
        registerItemBasicAspects(Items.LILY_PAD, UnmodifiableAspectList.of(Aspects.PLANT,2,Aspects.WATER,1));
        registerItemBasicAspects(Items.SEAGRASS, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.WATER,1));
        registerItemBasicAspects(Items.KELP, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.WATER,1));
        registerItemBasicAspects(Items.DRIED_KELP, UnmodifiableAspectList.of(Aspects.HUNGER,1,Aspects.PLANT,1));
        registerItemBasicAspects(Items.SEA_PICKLE, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.WATER,1,Aspects.LIFE,1));
        registerItemBasicAspects(Items.SUGAR_CANE, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.WATER,1,Aspects.AIR,1));
        registerItemBasicAspects(Items.BROWN_MUSHROOM, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.DARKNESS,1,Aspects.EARTH,1));
        registerItemBasicAspects(Items.RED_MUSHROOM, UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.DARKNESS,1,Aspects.FIRE,1));
        registerItemBasicAspects(Items.BROWN_MUSHROOM_BLOCK, UnmodifiableAspectList.of(Aspects.PLANT,2,Aspects.DARKNESS,1,Aspects.EARTH,1));
        registerItemBasicAspects(Items.RED_MUSHROOM_BLOCK, UnmodifiableAspectList.of(Aspects.PLANT,2,Aspects.DARKNESS,1,Aspects.FIRE,1));
        registerItemBasicAspects(Items.MUSHROOM_STEM, UnmodifiableAspectList.of(Aspects.PLANT,2,Aspects.DARKNESS,1));
        registerItemBasicAspects(Items.MUSHROOM_STEW, UnmodifiableAspectList.of(Aspects.PLANT,2,Aspects.DARKNESS,1));
        registerItemBasicAspects(Items.WHEAT, UnmodifiableAspectList.of(Aspects.CROP,2,Aspects.HUNGER,1));
        registerItemBasicAspects(Items.APPLE, UnmodifiableAspectList.of(Aspects.CROP,2,Aspects.HUNGER,1));
        registerItemBasicAspects(Items.CARROT, UnmodifiableAspectList.of(Aspects.CROP,1,Aspects.HUNGER,1,Aspects.SENSES,1));/*well it may good for your eyes...night vision?*/
        registerItemBasicAspects(Items.POTATO, UnmodifiableAspectList.of(Aspects.CROP,1,Aspects.HUNGER,1,Aspects.EARTH,1));
        registerItemBasicAspects(Items.BAKED_POTATO, UnmodifiableAspectList.of(Aspects.CROP,1,Aspects.HUNGER,2));
        registerItemBasicAspects(Items.POISONOUS_POTATO, UnmodifiableAspectList.of(Aspects.CROP,1,Aspects.POISON,2));
        registerItemBasicAspects(Items.PUMPKIN, UnmodifiableAspectList.of(Aspects.CROP,2));
        registerItemBasicAspects(Items.CARVED_PUMPKIN, UnmodifiableAspectList.of(Aspects.CROP,2));
        registerItemBasicAspects(Items.MELON, UnmodifiableAspectList.of(Aspects.CROP,2,Aspects.HUNGER,4));
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.LIFE,1,Aspects.SENSES,1),
                List.of(BlockTags.TALL_FLOWERS,BlockTags.SMALL_FLOWERS,BlockTags.FLOWERS),
                List.of(ItemTags.TALL_FLOWERS,ItemTags.SMALL_FLOWERS,ItemTags.FLOWERS)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.PLANT,1,Aspects.LIFE,1,Aspects.SENSES,1),
                List.of(BlockTags.TALL_FLOWERS,BlockTags.SMALL_FLOWERS,BlockTags.FLOWERS),
                List.of(ItemTags.TALL_FLOWERS,ItemTags.SMALL_FLOWERS,ItemTags.FLOWERS)
        );
    }
    
    @SafeVarargs
    private static <T> Collection<T> combineCollections(Collection<T>... collections){
        var totalLength = 0;
        for (var c: collections){
            totalLength += c.size();
        }
        Collection<T> result = new HashSet<>(totalLength);
        for (var c: collections){
            result.addAll(c);
        }
        return result;
    }

    private static List<Item> itemsFromBlockTag(TagKey<Block> tag){
        return BuiltInRegistries.BLOCK.getTag(tag)
                .map(n -> n.stream().map(h -> h.value().asItem()).filter(i -> i != Items.AIR).toList())
                .orElse(List.of());
    }
    @SafeVarargs
    public static void registerEssentiaForBlockTags(AspectList<Aspect> aspects, TagKey<Block>... tags){
        Set<Item> items = new HashSet<>();
        for(var tag : tags){
            items.addAll(itemsFromBlockTag(tag));
        }
        registerBasicAspectsForSomeItems(new ItemSetMatcher(items),aspects,items);
    }
    private static List<Item> itemsForItemTag(TagKey<Item> tag){
        return BuiltInRegistries.ITEM.getTag(tag)
                .map(n -> n.stream().map(Holder::value).toList())
                .orElse(List.of());
    }
    @SafeVarargs
    public static void registerEssentiaForItemTags(AspectList<Aspect> aspects, TagKey<Item>... tags){
        Set<Item> items = new HashSet<>();
        for(var tag : tags){
            items.addAll(itemsForItemTag(tag));
        }
        registerBasicAspectsForSomeItems(new ItemSetMatcher(items),aspects,items);
    }
    public static void registerEssentiaForBlockAndItemTags(AspectList<Aspect> aspects, Collection<TagKey<Block>> blockTags, Collection<TagKey<Item>> itemTags){
        registerEssentiaForBlockAndItemTags(aspects, blockTags, itemTags, List.of());
    }
    public static void registerEssentiaForBlockAndItemTags(AspectList<Aspect> aspects, Collection<TagKey<Block>> blockTags, Collection<TagKey<Item>> itemTags,Collection<Item> itemsAdditional){
        Set<Item> items = new HashSet<>();
        for(var tag : blockTags){
            items.addAll(itemsFromBlockTag(tag));
        }
        for (var  tag : itemTags){
            items.addAll(itemsForItemTag(tag));
        }
        items.addAll(itemsAdditional);
        registerBasicAspectsForSomeItems(new ItemSetMatcher(items),aspects,items);
    }

}
