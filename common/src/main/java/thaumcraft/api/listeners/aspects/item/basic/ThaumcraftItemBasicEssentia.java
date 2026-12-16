package thaumcraft.api.listeners.aspects.item.basic;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.recipeclean.itemmatch.ItemMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.ItemSetMatcher;
import com.linearity.opentc4.recipeclean.itemmatch.TagItemMatcher;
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

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectCalculator.registerCalculatedAspectAdditions;
import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectRegistration.*;
import static thaumcraft.common.items.ThaumcraftItemInstances.*;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.*;

public class ThaumcraftItemBasicEssentia {
    //note that i didnt read TC5 and TC6 source so i may forget some aspects?just filled some as my wish
    //TODO:[maybe wont finished]fill aspects for new vanilla items
    public static void registerBasicEssentiaForItem() {
        registerEssentiaForBlockTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 2),
                BlockTags.BASE_STONE_OVERWORLD
        );
        registerEssentiaForItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.ENTROPY, 1),
                ItemTags.STONE_CRAFTING_MATERIALS, ItemTags.STONE_TOOL_MATERIALS
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.TREE, 4),
                List.of(BlockTags.LOGS, BlockTags.LOGS_THAT_BURN, BlockTags.OVERWORLD_NATURAL_LOGS),
                List.of(ItemTags.LOGS, ItemTags.LOGS_THAT_BURN)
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
                List.of(
                        TagKey.create(Registries.ITEM, new ResourceLocation("c", "rods/wooden")),
                        TagKey.create(Registries.ITEM, new ResourceLocation("forge", "rods/wooden"))
                ),
                List.of(Items.STICK)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.TREE, 1, Aspects.PLANT, 2),
                List.of(BlockTags.SAPLINGS),
                List.of(ItemTags.SAPLINGS)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.PLANT, 1),
                List.of(BlockTags.LEAVES),
                List.of(ItemTags.LEAVES)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.SENSES, 1),
                List.of(),
                List.of(
                        TagKey.create(Registries.ITEM, new ResourceLocation("c", "dyes")),
                        TagKey.create(Registries.ITEM, new ResourceLocation("forge", "dyes"))
                ),
                List.of(Items.LAPIS_LAZULI, Items.BONE_MEAL)/*keep feature as before*/
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.SENSES, 1),
                List.of(BlockTags.WOOL),
                List.of(ItemTags.WOOL),
                List.of()/*keep feature as before*/
        );
        registerItemBasicAspects(
                (Items.SNOWBALL),
                UnmodifiableAspectList.of(Aspects.COLD, 1)
        );

        registerItemBasicAspects(
                (Items.POTION),
                UnmodifiableAspectList.of(Aspects.WATER, 1, Aspects.CRYSTAL, 1)
        );
        registerItemBasicAspects(
                (Items.SPLASH_POTION),
                UnmodifiableAspectList.of(Aspects.WATER, 1, Aspects.CRYSTAL, 1, Aspects.ENTROPY, 1)
        );
        registerItemBasicAspects(
                (Items.LINGERING_POTION),
                UnmodifiableAspectList.of(Aspects.WATER, 1, Aspects.CRYSTAL, 1, Aspects.ENTROPY, 1, Aspects.MAGIC, 1)
        );

        registerItemBasicAspects(
                (Items.TORCH),
                UnmodifiableAspectList.of(Aspects.LIGHT, 1)
        );
        registerItemBasicAspects(
                (Items.EGG),
                UnmodifiableAspectList.of(Aspects.SLIME, 1, Aspects.LIFE, 1, Aspects.BEAST, 1)
        );
        registerItemBasicAspects(
                (Items.COBWEB),
                UnmodifiableAspectList.of(Aspects.TRAP, 2, Aspects.CLOTH, 1)
        );
        registerItemBasicAspects(
                (Items.FLINT),
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.TOOL, 1)
        );


        registerEssentiaForOres();//TODO:[maybe wont finished]essentia for raw ores
        registerEssentiaForGems();
        registerEssentiaForNuggets();
        registerEssentiaForDusts();
        registerEssentiaForIngots();
        registerEssentiaForClusters();
        registerEssentiaForPlants();
        registerEssentiaForHorseArmors();
        registerEssentiaForIce();
        registerEssentiaForMeat();
        registerEssentiaForHeads();
        registerEssentiaForUnbreakable();
        registerEssentiaForDiscs();
        registerEssentiaForArmors();
        registerEssentiaForBuckets();
        registerEssentiaForTaints();
        registerEssentiaForLootBags();
        registerEssentiaForMobDrop();
        registerEssentiaForShards();

        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.BREWING_STAND),
                UnmodifiableAspectList.of(Aspects.CRAFT, 2, Aspects.WATER, 2)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.STONE_BUTTON),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.RAIL),
                UnmodifiableAspectList.of(Aspects.METAL, 1, Aspects.TRAVEL, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.DETECTOR_RAIL),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1, Aspects.SENSES, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.POWERED_RAIL),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1, Aspects.ENERGY, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.ACTIVATOR_RAIL),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 2)
        );
        registerCalculatedAspectAdditions(
                TagItemMatcher.of(ItemTags.FENCE_GATES),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1, Aspects.TRAVEL, 1)
        );
        registerCalculatedAspectAdditions(
                TagItemMatcher.of(ItemTags.WOODEN_PRESSURE_PLATES),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1, Aspects.SENSES, 1)
        );

        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.STONE_PRESSURE_PLATE),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1, Aspects.SENSES, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.LIGHT_WEIGHTED_PRESSURE_PLATE),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1, Aspects.SENSES, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.HEAVY_WEIGHTED_PRESSURE_PLATE),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1, Aspects.SENSES, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.LEVER),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.REDSTONE_TORCH),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 2)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.PISTON),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 2, Aspects.MOTION, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.STICKY_PISTON),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 2, Aspects.MOTION, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.JUKEBOX),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.MECHANISM, 2, Aspects.AIR, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.NOTE_BLOCK),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.MECHANISM, 1, Aspects.AIR, 4)
        );
        registerCalculatedAspectAdditions(
                TagItemMatcher.of(ItemTags.WOODEN_TRAPDOORS),
                UnmodifiableAspectList.of(Aspects.MOTION, 1)
        );

        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.BEACON),
                UnmodifiableAspectList.of(Aspects.AURA, 2, Aspects.MAGIC, 2, Aspects.EXCHANGE, 2)
        );
        registerCalculatedAspectAdditions(
                TagItemMatcher.of(ItemTags.WOODEN_BUTTONS),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.CARROT_ON_A_STICK),
                UnmodifiableAspectList.of(Aspects.TRAVEL, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.FLOWER_POT),
                UnmodifiableAspectList.of(Aspects.VOID, 1, Aspects.PLANT, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.ENDER_CHEST), UnmodifiableAspectList.of(
                        Aspects.EXCHANGE, 2, Aspects.TRAVEL, 2, Aspects.VOID, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.HOPPER), UnmodifiableAspectList.of(
                        Aspects.MECHANISM, 1,
                        Aspects.EXCHANGE, 1, Aspects.VOID, 1
                )
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.DROPPER), UnmodifiableAspectList.of(
                        Aspects.MECHANISM, 1,
                        Aspects.EXCHANGE, 1, Aspects.VOID, 1
                )
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.DISPENSER), UnmodifiableAspectList.of(
                        Aspects.MECHANISM, 1,
                        Aspects.EXCHANGE, 1, Aspects.VOID, 1
                )
        );
        registerItemBasicAspects(
                (Items.TRIPWIRE_HOOK),
                UnmodifiableAspectList.of(Aspects.SENSES, 1, Aspects.MECHANISM, 1, Aspects.TRAP, 1)
        );
        registerItemBasicAspects(
                TABLE(),
                UnmodifiableAspectList.of(Aspects.TOOL, 1, Aspects.TREE, 3)
        );
        registerItemBasicAspects(
                (ARCANE_WORKBENCH()),
                UnmodifiableAspectList.of(Aspects.CRAFT, 4, Aspects.TOOL, 1, Aspects.TREE, 3)
        );
        registerItemBasicAspects(
                (DECONSTRUCTION_TABLE()),
                UnmodifiableAspectList.of(Aspects.MIND, 4, Aspects.TOOL, 1, Aspects.TREE, 3)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.DAYLIGHT_DETECTOR), UnmodifiableAspectList.of(
                        Aspects.SENSES, 2,
                        Aspects.LIGHT, 3, Aspects.MECHANISM, 3
                )
        );

        registerItemBasicAspects(
                (Items.ANVIL),
                UnmodifiableAspectList.of(Aspects.METAL, 64, Aspects.CRAFT, 2, Aspects.TOOL, 2)
        );
        registerItemBasicAspects(
                (Items.CHIPPED_ANVIL),
                UnmodifiableAspectList.of(Aspects.METAL, 64, Aspects.CRAFT, 2, Aspects.TOOL, 2)
        );
        registerItemBasicAspects(
                (Items.DAMAGED_ANVIL),
                UnmodifiableAspectList.of(Aspects.METAL, 64, Aspects.CRAFT, 2, Aspects.TOOL, 2)
        );

        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.FURNACE),
                UnmodifiableAspectList.of(Aspects.FIRE, 2)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.ENCHANTING_TABLE),
                UnmodifiableAspectList.of(Aspects.MAGIC, 8, Aspects.CRAFT, 4)
        );
        registerItemBasicAspects(
                (Items.CRAFTING_TABLE),
                UnmodifiableAspectList.of(Aspects.CRAFT, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.CLOCK),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 2)
        );

        registerItemBasicAspects(
                (Items.CAKE),
                UnmodifiableAspectList.of(Aspects.WATER, 4, Aspects.HUNGER, 4, Aspects.LIFE, 4)
        );
        {
            registerItemBasicAspects(
                    (Items.NETHER_STAR),
                    UnmodifiableAspectList.of(Aspects.ELDRITCH, 8, Aspects.MAGIC, 8, Aspects.ORDER, 8, Aspects.LIGHT, 8)
            );
            registerItemBasicAspects(
                    (Items.BLAZE_ROD),
                    UnmodifiableAspectList.of(Aspects.FIRE, 4, Aspects.MAGIC, 2)
            );
            registerItemBasicAspects(
                    (Items.SADDLE),
                    UnmodifiableAspectList.of(Aspects.BEAST, 2, Aspects.CLOTH, 3, Aspects.TRAVEL, 3)
            );
            registerItemBasicAspects(
                    (Items.ENDER_PEARL),
                    UnmodifiableAspectList.of(Aspects.ELDRITCH, 4, Aspects.MAGIC, 2, Aspects.TRAVEL, 4)
            );
            registerItemBasicAspects(
                    (Items.GHAST_TEAR),
                    UnmodifiableAspectList.of(Aspects.WATER, 1, Aspects.UNDEAD, 4, Aspects.SOUL, 4)
            );
        }

        registerItemBasicAspects(
                Items.GLOWSTONE,
                UnmodifiableAspectList.of(Aspects.SENSES, 3, Aspects.LIGHT, 10)
        );
        registerItemBasicAspects(QUICKSILVER_DROP(), UnmodifiableAspectList.of(Aspects.METAL, 1));

        {
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 2),
                    List.of(BlockTags.DIRT),
                    List.of(ItemTags.DIRT),
                    List.of(Items.DIRT, Items.DIRT_PATH)
            );
            registerItemBasicAspects(Items.GRASS_BLOCK, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.PLANT, 1));
            registerItemBasicAspects(Items.PODZOL, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.PLANT, 1));
            registerItemBasicAspects(Items.MYCELIUM, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.PLANT, 1));
            registerItemBasicAspects(Items.FARMLAND, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.HARVEST, 2));
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.ENTROPY, 1),
                    List.of(BlockTags.SAND),
                    List.of(ItemTags.SAND)
            );
            registerItemBasicAspects(Items.CLAY_BALL, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.WATER, 1));
            registerItemBasicAspects(Items.CLAY, UnmodifiableAspectList.of(Aspects.EARTH, 3, Aspects.WATER, 3));
            registerItemBasicAspects(Items.END_STONE, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.DARKNESS, 1));
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 2),
                    List.of(TagKey.create(Registries.BLOCK, new ResourceLocation("c", "gravels"))),
                    List.of(TagKey.create(Registries.ITEM, new ResourceLocation("c", "gravels"))),
                    List.of(Items.GRAVEL, Items.SUSPICIOUS_GRAVEL)
            );
            registerItemBasicAspects(Items.TERRACOTTA, UnmodifiableAspectList.of(Aspects.EARTH, 3, Aspects.FIRE, 1));
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 3, Aspects.FIRE, 1, Aspects.SENSES, 1),
                    List.of(BlockTags.TERRACOTTA),
                    List.of(ItemTags.TERRACOTTA)
            );
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 2, Aspects.FIRE, 2, Aspects.SENSES, 1),
                    List.of(TagKey.create(Registries.BLOCK, new ResourceLocation("minecraft", "glazed_terracotta"))),
                    List.of(TagKey.create(Registries.ITEM, new ResourceLocation("minecraft", "glazed_terracotta")))
            );
            registerItemBasicAspects(Items.SOUL_SAND, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.SOUL, 1, Aspects.TRAP, 1));
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.SOUL, 1),
                    List.of(BlockTags.SOUL_SPEED_BLOCKS, BlockTags.WITHER_SUMMON_BASE_BLOCKS, BlockTags.SOUL_FIRE_BASE_BLOCKS),
                    List.of(ItemTags.SOUL_FIRE_BASE_BLOCKS)
            );
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.FIRE, 1),
                    List.of(BlockTags.BASE_STONE_NETHER, BlockTags.INFINIBURN_OVERWORLD),
                    List.of()
            );
            registerItemBasicAspects(Items.NETHER_BRICKS, UnmodifiableAspectList.of(Aspects.EARTH, 2, Aspects.FIRE, 1));
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.CRYSTAL, 1),
                    List.of(),
                    List.of(TagKey.create(Registries.ITEM, new ResourceLocation("c", "glass_blocks")))
            );
            registerItemBasicAspects(Items.MOSSY_COBBLESTONE, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.PLANT, 1, Aspects.MAGIC, 1));
            registerItemBasicAspects(Items.OBSIDIAN, UnmodifiableAspectList.of(Aspects.EARTH, 2, Aspects.FIRE, 2, Aspects.DARKNESS, 1));
            registerItemBasicAspects(Items.CRYING_OBSIDIAN, UnmodifiableAspectList.of(Aspects.EARTH, 2, Aspects.FIRE, 2, Aspects.DARKNESS, 1, Aspects.MAGIC, 1));

            registerItemBasicAspects(
                    (OBSIDIAN_TOTEM()),
                    UnmodifiableAspectList.of(Aspects.EARTH, 4, Aspects.DARKNESS, 2, Aspects.ELDRITCH, 2)
            );
            registerItemBasicAspects(
                    ARCANE_STONE_BLOCK(),
                    UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.MAGIC, 1)
            );
            registerItemBasicAspects(
                    ARCANE_STONE_BRICKS(),
                    UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.MAGIC, 1)
            );

            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 2, Aspects.BEAST, 1, Aspects.TRAP, 1),
                    List.of(TagKey.create(Registries.BLOCK, new ResourceLocation("minecraft", "infested_stones"))),
                    List.of(TagKey.create(Registries.ITEM, new ResourceLocation("minecraft", "infested_stones")))
            );
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 2),
                    List.of(BlockTags.STONE_BRICKS),
                    List.of(ItemTags.STONE_BRICKS)
            );
            registerItemBasicAspects(Items.MOSSY_STONE_BRICKS, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.PLANT, 1));
            registerItemBasicAspects(Items.CRACKED_STONE_BRICKS, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.ENTROPY, 1));
            registerItemBasicAspects(Items.CHISELED_STONE_BRICKS, UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.ORDER, 1));
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 3),
                    List.of(TagKey.create(Registries.BLOCK, new ResourceLocation("minecraft", "sandstones"))),
                    List.of(TagKey.create(Registries.ITEM, new ResourceLocation("minecraft", "sandstones")))
            );
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 2, Aspects.MAGIC, 1),/*but wait we have stone cutter now...almost free magic essentia?*/
                    List.of(TagKey.create(Registries.BLOCK, new ResourceLocation("minecraft", "chiseled_sandstones"))),
                    List.of(TagKey.create(Registries.ITEM, new ResourceLocation("minecraft", "chiseled_sandstones")))
            );
            registerEssentiaForBlockAndItemTags(
                    UnmodifiableAspectList.of(Aspects.EARTH, 2, Aspects.ORDER, 1),
                    List.of(TagKey.create(Registries.BLOCK, new ResourceLocation("minecraft", "cut_sandstones"))),
                    List.of(TagKey.create(Registries.ITEM, new ResourceLocation("minecraft", "cut_sandstones")))
            );
        }
        registerItemBasicAspects(Items.NAME_TAG, UnmodifiableAspectList.of(Aspects.MIND, 2, Aspects.BEAST, 2));
        registerItemBasicAspects(Items.ANCIENT_DEBRIS, UnmodifiableAspectList.of(Aspects.FIRE, 4, Aspects.METAL, 4, Aspects.EARTH, 2));/*we need forbidden magic?*/

        registerItemBasicAspects(
                (GOLD_COIN()),
                UnmodifiableAspectList.of(Aspects.GREED, 1)
        );
        registerItemBasicAspects(
                (QUICKSILVER()),
                UnmodifiableAspectList.of(Aspects.METAL, 3,Aspects.POISON, 1, Aspects.EXCHANGE, 2)
        );
        registerItemBasicAspects(
                (KNOWLEDGE_FRAGMENT()),
                UnmodifiableAspectList.of(Aspects.MIND, 8)
        );
        registerItemBasicAspects(
                SALIS_MUNDUS(),
                UnmodifiableAspectList.of(
                        Aspects.MAGIC,Aspects.MAGIC,
                        Aspects.AIR,Aspects.EARTH,Aspects.FIRE,Aspects.WATER,Aspects.ORDER,Aspects.ENTROPY
                )
        );
        registerItemBasicAspects(
                CRUCIBLE(),
                UnmodifiableAspectList.of(
                        Aspects.CRAFT, 4, Aspects.MAGIC, 4,Aspects.METAL,25
                )
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.LIGHT, 2,Aspects.FLESH, 1, Aspects.MAGIC, 1),
                List.of(TagKey.create(Registries.BLOCK,new ResourceLocation(OpenTC4.MOD_ID,"tallow_candles"))),
                List.of(TagKey.create(Registries.ITEM,new ResourceLocation(OpenTC4.MOD_ID,"tallow_candles")))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.LIGHT, 2),
                List.of(BlockTags.CANDLES),
                List.of(ItemTags.CANDLES)
        );
        registerItemBasicAspects(
                THAUMONOMICON(),
                UnmodifiableAspectList.of(Aspects.MIND, 8,
                        Aspects.TREE, 4,
                        Aspects.MAGIC, 2,
                        Aspects.MIND, 2)
        );
        registerItemBasicAspects(
                ESSENTIA_PHIAL(),
                UnmodifiableAspectList.of(Aspects.VOID, 1)
        );
        registerItemBasicAspects(
                WISP_ESSENCE(),
                UnmodifiableAspectList.of(Aspects.AURA, 2)
        );
        registerItemBasicAspects(
                CRYSTAL_ESSENCE(),
                UnmodifiableAspectList.of()
        );
        registerCalculatedAspectAdditions(
                TagItemMatcher.of(TagKey.create(Registries.ITEM,new ResourceLocation(OpenTC4.MOD_ID,"aspect_arrows"))),
                UnmodifiableAspectList.of(Aspects.WEAPON, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(GOGGLES_OF_REVEALING()),
                UnmodifiableAspectList.of(Aspects.SENSES, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(ARCANE_EAR()),
                UnmodifiableAspectList.of(Aspects.SENSES, 4)
        );
        registerEssentiaForApprenticesRing();
        registerItemBasicAspects(
                (FOCUS_POUCH()),
                UnmodifiableAspectList.of(Aspects.MAGIC, 5,Aspects.POISON, 5, Aspects.ENTROPY, 5, Aspects.ELDRITCH, 5, Aspects.WEAPON, 5)
        );

        registerItemBasicAspects(
                (ELDRITCH_EYE()),
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 5,Aspects.AURA, 3, Aspects.MAGIC, 3, Aspects.SENSES, 3,Aspects.SOUL, 3)
        );
        registerItemBasicAspects(
                (CRIMSON_RITES()),
                UnmodifiableAspectList.of(Aspects.MIND, 5,Aspects.MAGIC, 3,Aspects.ELDRITCH, 3, Aspects.SOUL, 3)
        );
        registerItemBasicAspects(
                (RUNED_TABLET()),
                UnmodifiableAspectList.of(Aspects.TRAP, 4,Aspects.MIND, 4, Aspects.MECHANISM, 4)
        );
        registerItemBasicAspects(
                (PRIME_PEARL()),
                UnmodifiableAspectList.of(Aspects.AIR, 16,Aspects.EARTH, 16, Aspects.FIRE, 16, Aspects.WATER, 16, Aspects.ORDER, 16,Aspects.ENTROPY, 16)
        );

        registerItemBasicAspects(
                GLOWING_CRUSTED_STONE(),
                UnmodifiableAspectList.of(Aspects.LIGHT, 1, Aspects.EARTH, 1, Aspects.ELDRITCH, 1)
        );
        registerItemBasicAspects(
                GLYPHED_STONE(),
                UnmodifiableAspectList.of(Aspects.MIND, 2,Aspects.EARTH, 1, Aspects.ELDRITCH, 1)
        );
//        registerItemBasicAspects(
//                (BLOCKELDRITCH(), 1, 6),
//                UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.MECHANISM, 2, Aspects.ELDRITCH, 1)
//        );
        registerItemBasicAspects(
                ANCIENT_STONE(),
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.ELDRITCH, 1)
        );
        registerItemBasicAspects(
                ANCIENT_ROCK(),
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.ELDRITCH, 1)
        );
        registerItemBasicAspects(
                (Items.BUCKET),
                UnmodifiableAspectList.of(Aspects.METAL, 8,Aspects.VOID, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.ENDER_EYE),
                UnmodifiableAspectList.of(Aspects.SENSES, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.ARROW),
                UnmodifiableAspectList.of(Aspects.WEAPON, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.GLASS_BOTTLE),
                UnmodifiableAspectList.of(Aspects.VOID, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.CHEST),
                UnmodifiableAspectList.of(Aspects.VOID, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.GOLDEN_APPLE),
                UnmodifiableAspectList.of(Aspects.MAGIC, 2,Aspects.HEAL, 4)
        );
        registerItemBasicAspects(
                Items.ENCHANTED_GOLDEN_APPLE,
                UnmodifiableAspectList.of(Aspects.MAGIC, 4,Aspects.HEAL, 8,Aspects.METAL, 64,Aspects.GREED, 64)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.BOWL),
                UnmodifiableAspectList.of(Aspects.VOID, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.MUSHROOM_STEW),
                UnmodifiableAspectList.of(Aspects.HUNGER, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.MINECART),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 2,Aspects.TRAVEL, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.IRON_DOOR),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 2,Aspects.MOTION, 1)
        );
        registerCalculatedAspectAdditions(
                TagItemMatcher.of(ItemTags.WOODEN_DOORS),
                UnmodifiableAspectList.of(Aspects.MECHANISM, 1,Aspects.MOTION, 1)
        );
        registerCalculatedAspectAdditions(
                TagItemMatcher.of(ItemTags.BOATS),
                UnmodifiableAspectList.of(Aspects.WATER, 4,Aspects.TRAVEL, 4)
        );
        registerCalculatedAspectAdditions(
                TagItemMatcher.of(ItemTags.CHEST_BOATS),
                UnmodifiableAspectList.of(Aspects.WATER, 4,Aspects.TRAVEL, 4,Aspects.VOID,4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.FLINT_AND_STEEL),
                UnmodifiableAspectList.of(Aspects.FIRE, 4)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.FISHING_ROD),
                UnmodifiableAspectList.of(Aspects.WATER, 1, Aspects.TOOL, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.PAPER),
                UnmodifiableAspectList.of(Aspects.MIND, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.BOOK),
                UnmodifiableAspectList.of(Aspects.MIND, 3)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.ENCHANTED_BOOK),
                UnmodifiableAspectList.of(Aspects.MIND, 3)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.BOOKSHELF),
                UnmodifiableAspectList.of(Aspects.MIND, 8)
        );
        registerItemBasicAspects(
                (Items.SPAWNER),
                UnmodifiableAspectList.of(Aspects.BEAST, 4,Aspects.TRAVEL, 4, Aspects.UNDEAD, 4, Aspects.MAGIC, 4)
        );
        registerItemBasicAspects(
                Items.END_CRYSTAL,
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 3, Aspects.MAGIC, 3,Aspects.HEAL, 3)
        );

        for (var i : BuiltInRegistries.ITEM) {
            if (ITEMS_WITH_REGISTERED_BASIC_ASPECTS.contains(i)) {
                continue;
            }
            var foodProp = i.getFoodProperties();
            if (foodProp != null && foodProp.getNutrition() > 0) {
                registerCalculatedAspectAdditions(ItemMatcher.of(i), UnmodifiableAspectList.of(Aspects.HUNGER, foodProp.getNutrition()));
            }
        }
    }

    private static void registerEssentiaForApprenticesRing() {
        registerItemBasicAspects(
                AIR_APPRENTICES_RING(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 5)
        );
        registerItemBasicAspects(
                WATER_APPRENTICES_RING(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 5)
        );
        registerItemBasicAspects(
                FIRE_APPRENTICES_RING(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 5)
        );
        registerItemBasicAspects(
                EARTH_APPRENTICES_RING(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 5)
        );
        registerItemBasicAspects(
                ORDER_APPRENTICES_RING(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 5)
        );
        registerItemBasicAspects(
                ENTROPY_APPRENTICES_RING(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 5)
        );
    }

    private static void registerEssentiaForShards() {
        registerItemBasicAspects(
                AIR_SHARD(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 1,Aspects.AIR, 2, Aspects.CRYSTAL, 1)
        );
        registerItemBasicAspects(
                FIRE_SHARD(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 1,Aspects.FIRE, 2, Aspects.CRYSTAL, 1)
        );
        registerItemBasicAspects(
                WATER_SHARD(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 1,Aspects.WATER, 2, Aspects.CRYSTAL, 1)
        );
        registerItemBasicAspects(
                EARTH_SHARD(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 1,Aspects.EARTH, 2, Aspects.CRYSTAL, 1)
        );
        registerItemBasicAspects(
                ORDER_SHARD(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 1,Aspects.ORDER, 2, Aspects.CRYSTAL, 1)
        );
        registerItemBasicAspects(
                ENTROPY_SHARD(),
                UnmodifiableAspectList.of(Aspects.MAGIC, 1,Aspects.ENTROPY, 2, Aspects.CRYSTAL, 1)
        );
        registerItemBasicAspects(
                BALANCE_SHARD(),
                UnmodifiableAspectList.of(
                        Aspects.MAGIC,  Aspects.CRYSTAL,
                        Aspects.AIR,Aspects.EARTH,Aspects.FIRE,Aspects.WATER,Aspects.ORDER,Aspects.ENTROPY
                )
        );
    }

    private static void registerEssentiaForMobDrop() {
        registerItemBasicAspects(
                (Items.STRING),
                UnmodifiableAspectList.of(Aspects.BEAST, 1, Aspects.CLOTH, 1)
        );
        registerItemBasicAspects(
                (Items.SLIME_BALL),
                UnmodifiableAspectList.of(Aspects.SLIME, 2)
        );
        registerItemBasicAspects(
                (Items.LEATHER),
                UnmodifiableAspectList.of(Aspects.CLOTH, 2, Aspects.BEAST, 1, Aspects.ARMOR, 1)
        );
        registerItemBasicAspects(
                (Items.ROTTEN_FLESH),
                UnmodifiableAspectList.of(Aspects.MAN, 1, Aspects.FLESH, 2)
        );
        registerItemBasicAspects(
                (Items.FEATHER),
                UnmodifiableAspectList.of(Aspects.FLIGHT, 2, Aspects.AIR, 1)
        );
        registerItemBasicAspects(
                (Items.BONE),
                UnmodifiableAspectList.of(Aspects.DEATH, 2, Aspects.FLESH, 1)
        );
        registerItemBasicAspects(
                (Items.SPIDER_EYE),
                UnmodifiableAspectList.of(Aspects.SENSES, 2, Aspects.BEAST, 2, Aspects.POISON, 2)
        );
        registerItemBasicAspects(
                (ZOMBIE_BRAIN()),
                UnmodifiableAspectList.of(Aspects.FLESH, 2,Aspects.MIND, 4, Aspects.UNDEAD, 2)
        );
        registerItemBasicAspects(
                (Items.GUNPOWDER),
                UnmodifiableAspectList.of(Aspects.FIRE, 4, Aspects.ENTROPY, 4)
        );
    }

    private static void registerEssentiaForLootBags() {
        registerItemBasicAspects(
                COMMON_LOOT_BAG(),
                UnmodifiableAspectList.of(Aspects.GREED, 8)
        );
        registerItemBasicAspects(
                UNCOMMON_LOOT_BAG(),
                UnmodifiableAspectList.of(Aspects.GREED, 16)
        );
        registerItemBasicAspects(
                RARE_LOOT_BAG(),
                UnmodifiableAspectList.of(Aspects.GREED, 32)
        );
    }

    private static void registerEssentiaForTaints() {
        registerItemBasicAspects(
                CRUSTED_TAINT(),
                UnmodifiableAspectList.of(Aspects.TREE, 1, Aspects.TAINT, 3)
        );
        registerItemBasicAspects(
                TAINTED_SOIL(),
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.TAINT, 3)
        );
        registerItemBasicAspects(
                FIBROUS_TAINT(),
                UnmodifiableAspectList.of(Aspects.LIFE, 1, Aspects.TAINT, 2)
        );
        registerItemBasicAspects(
                TAINTED_GRASS(),
                UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.TAINT, 1)
        );
        registerItemBasicAspects(
                TAINTED_PLANT(),
                UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.TAINT, 1)
        );
        registerItemBasicAspects(
                SPORE_STALK(),
                UnmodifiableAspectList.of(Aspects.BEAST, 1, Aspects.PLANT, 1, Aspects.TAINT, 2)
        );
        registerItemBasicAspects(
                MATURE_SPORE_STALK(),
                UnmodifiableAspectList.of(Aspects.BEAST, 1, Aspects.PLANT, 1, Aspects.TAINT, 2)
        );

        registerItemBasicAspects(
                (TAINTED_GOO()),
                UnmodifiableAspectList.of(Aspects.TAINT, 3, Aspects.SLIME, 1)
        );
        registerItemBasicAspects(
                (TAINT_TENDRIL()),
                UnmodifiableAspectList.of(Aspects.TAINT, 2, Aspects.GREED, 1, Aspects.HUNGER, 1)
        );
    }

    private static void registerEssentiaForBuckets() {
        registerItemBasicAspects(
                (Items.WATER_BUCKET),
                UnmodifiableAspectList.of(Aspects.METAL, 10, Aspects.WATER, 4)
        );
        registerItemBasicAspects(
                (Items.LAVA_BUCKET),
                UnmodifiableAspectList.of(Aspects.METAL, 10, Aspects.FIRE, 3, Aspects.EARTH, 1)
        );
        registerItemBasicAspects(
                (Items.MILK_BUCKET),
                UnmodifiableAspectList.of(Aspects.METAL, 10, Aspects.HUNGER, 2, Aspects.HEAL, 2, Aspects.WATER, 2)
        );
    }

    private static void registerEssentiaForArmors() {
        registerItemBasicAspects(
                (Items.CHAINMAIL_HELMET),
                UnmodifiableAspectList.of(Aspects.METAL, 8)
        );
        registerItemBasicAspects(
                (Items.CHAINMAIL_CHESTPLATE),
                UnmodifiableAspectList.of(Aspects.METAL, 12)
        );
        registerItemBasicAspects(
                (Items.CHAINMAIL_LEGGINGS),
                UnmodifiableAspectList.of(Aspects.METAL, 11)
        );
        registerItemBasicAspects(
                (Items.CHAINMAIL_BOOTS),
                UnmodifiableAspectList.of(Aspects.METAL, 7)
        );

        registerItemBasicAspects(
                (CULTIST_PLATE_CHESTPLATE()),
                UnmodifiableAspectList.of(Aspects.METAL, 5, Aspects.ELDRITCH, 1)
        );
        registerItemBasicAspects(
                (CULTIST_PLATE_HELMET()),
                UnmodifiableAspectList.of(Aspects.METAL, 5, Aspects.ELDRITCH, 1)
        );
        registerItemBasicAspects(
                (CULTIST_PLATE_LEGGINGS()),
                UnmodifiableAspectList.of(Aspects.METAL, 5, Aspects.ELDRITCH, 1)
        );
        registerItemBasicAspects(
                (CULTIST_ROBE_CHESTPLATE()),
                UnmodifiableAspectList.of(Aspects.METAL, 3, Aspects.CLOTH, 2, Aspects.ELDRITCH, 1)
        );
        registerItemBasicAspects(
                (CULTIST_ROBE_HELMET()),
                UnmodifiableAspectList.of(Aspects.METAL, 3, Aspects.CLOTH, 2, Aspects.ELDRITCH, 1)
        );
        registerItemBasicAspects(
                (CULTIST_ROBE_LEGGINGS()),
                UnmodifiableAspectList.of(Aspects.METAL, 3, Aspects.CLOTH, 2, Aspects.ELDRITCH, 1)
        );
        registerItemBasicAspects(
                (CULTIST_LEADER_PLATE_CHESTPLATE()),
                UnmodifiableAspectList.of(Aspects.METAL, 5, Aspects.ELDRITCH, 2)
        );
        registerItemBasicAspects(
                (CULTIST_LEADER_PLATE_LEGGINGS()),
                UnmodifiableAspectList.of(Aspects.METAL, 5, Aspects.ELDRITCH, 2)
        );
        registerItemBasicAspects(
                (CULTIST_LEADER_PLATE_HELMET()),
                UnmodifiableAspectList.of(Aspects.METAL, 5, Aspects.ELDRITCH, 2)
        );
        registerItemBasicAspects(
                (CULTIST_BOOTS()),
                UnmodifiableAspectList.of(Aspects.METAL, 4, Aspects.ELDRITCH, 1)
        );
    }

    private static void registerEssentiaForDiscs() {

        registerItemBasicAspects(
                (Items.MUSIC_DISC_11),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_13),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.WATER, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_CAT),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.BEAST, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_CHIRP),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.EARTH, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_FAR),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.ELDRITCH, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_MALL),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.MAN, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_MELLOHI),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.CRAFT, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_STAL),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.DARKNESS, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_STRAD),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.MECHANISM, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_WARD),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.MAGIC, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_BLOCKS),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.TOOL, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_WAIT),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.TRAP, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_PIGSTEP),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.FIRE, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_OTHERSIDE),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.VOID, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_RELIC),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.MAGIC, 4, Aspects.GREED, 4)
        );
        registerItemBasicAspects(
                (Items.MUSIC_DISC_5),
                UnmodifiableAspectList.of(Aspects.SENSES, 4, Aspects.AIR, 4, Aspects.MAGIC, 4, Aspects.ELDRITCH, 8, Aspects.GREED, 4)
        );
    }

    private static void registerEssentiaForUnbreakable() {
        registerItemBasicAspects(
                Items.BEDROCK,
                UnmodifiableAspectList.of(Aspects.VOID, 16, Aspects.ENTROPY, 16, Aspects.EARTH, 16, Aspects.DARKNESS, 16)
        );
        registerItemBasicAspects(
                (Items.END_PORTAL_FRAME),
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 4, Aspects.MECHANISM, 4, Aspects.TRAVEL, 4)
        );
        registerItemBasicAspects(
                (Items.DRAGON_EGG),
                UnmodifiableAspectList.of(Aspects.ELDRITCH, 8, Aspects.BEAST, 8, Aspects.MAGIC, 8)
        );
        registerItemBasicAspects(
                Items.COMMAND_BLOCK,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 16, Aspects.ELDRITCH, 16, Aspects.MAGIC, 16, Aspects.ORDER, 16)
        );
        registerItemBasicAspects(
                Items.CHAIN_COMMAND_BLOCK,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 16, Aspects.ELDRITCH, 16, Aspects.MAGIC, 16, Aspects.EXCHANGE, 16)
        );
        registerItemBasicAspects(
                Items.REPEATING_COMMAND_BLOCK,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 16, Aspects.ELDRITCH, 16, Aspects.MAGIC, 16, Aspects.VOID, 16)
        );
        registerItemBasicAspects(
                Items.COMMAND_BLOCK_MINECART,
                UnmodifiableAspectList.of(Aspects.MECHANISM, 16, Aspects.ELDRITCH, 16, Aspects.MAGIC, 16, Aspects.MOTION, 16)
        );
    }

    private static void registerEssentiaForHeads() {
        registerItemBasicAspects(
                Items.SKELETON_SKULL,
                UnmodifiableAspectList.of(Aspects.DEATH, 4, Aspects.SOUL, 4, Aspects.UNDEAD, 4)
        );
        registerItemBasicAspects(
                Items.WITHER_SKELETON_SKULL,
                UnmodifiableAspectList.of(Aspects.DEATH, 4, Aspects.SOUL, 4, Aspects.UNDEAD, 4, Aspects.POISON, 4)
        );
        registerItemBasicAspects(
                Items.ZOMBIE_HEAD,
                UnmodifiableAspectList.of(Aspects.DEATH, 4, Aspects.SOUL, 4, Aspects.FLESH, 4)
        );
        registerItemBasicAspects(
                Items.PLAYER_HEAD,
                UnmodifiableAspectList.of(Aspects.DEATH, 4, Aspects.SOUL, 4, Aspects.MAN, 4)
        );
        registerItemBasicAspects(
                Items.CREEPER_HEAD,
                UnmodifiableAspectList.of(Aspects.DEATH, 4, Aspects.SOUL, 4, Aspects.ENTROPY, 2, Aspects.FIRE, 2)
        );
    }

    private static void registerEssentiaForMeat() {
        registerItemBasicAspects(
                (Items.COD),
                UnmodifiableAspectList.of(Aspects.FLESH, 3, Aspects.LIFE, 1, Aspects.WATER, 1)
        );
        registerItemBasicAspects(
                (Items.TROPICAL_FISH),
                UnmodifiableAspectList.of(Aspects.FLESH, 3, Aspects.LIFE, 1, Aspects.WATER, 1)
        );
        registerItemBasicAspects(
                (Items.COOKED_COD),
                UnmodifiableAspectList.of(Aspects.CRAFT, 1, Aspects.FLESH, 4, Aspects.HUNGER, 3)
        );
        registerItemBasicAspects(
                (Items.CHICKEN),
                UnmodifiableAspectList.of(Aspects.FLESH, 3, Aspects.LIFE, 2, Aspects.BEAST, 1)
        );
        registerItemBasicAspects(
                (Items.COOKED_CHICKEN),
                UnmodifiableAspectList.of(Aspects.CRAFT, 1, Aspects.FLESH, 4, Aspects.HUNGER, 3)
        );
        registerItemBasicAspects(
                (Items.PORKCHOP),
                UnmodifiableAspectList.of(Aspects.FLESH, 3, Aspects.LIFE, 1, Aspects.BEAST, 1)
        );
        registerItemBasicAspects(
                (Items.COOKED_PORKCHOP),
                UnmodifiableAspectList.of(Aspects.CRAFT, 1, Aspects.FLESH, 3, Aspects.HUNGER, 3)
        );
        registerItemBasicAspects(
                (Items.BEEF),
                UnmodifiableAspectList.of(Aspects.FLESH, 4, Aspects.LIFE, 2, Aspects.BEAST, 1)
        );
        registerItemBasicAspects(
                (Items.COOKED_BEEF),
                UnmodifiableAspectList.of(Aspects.CRAFT, 1, Aspects.FLESH, 4, Aspects.HUNGER, 4)
        );
        registerItemBasicAspects(
                (BEEF_NUGGET()),
                UnmodifiableAspectList.of(Aspects.HUNGER, 1)
        );
        registerItemBasicAspects(
                (CHICKEN_NUGGET()),
                UnmodifiableAspectList.of(Aspects.HUNGER, 1)
        );
        registerItemBasicAspects(
                (PORK_NUGGET()),
                UnmodifiableAspectList.of(Aspects.HUNGER, 1)
        );
        registerItemBasicAspects(
                (COD_NUGGET()),
                UnmodifiableAspectList.of(Aspects.HUNGER, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(TRIPLE_MEAT()),
                UnmodifiableAspectList.of(Aspects.HEAL, 1)
        );
    }

    private static void registerEssentiaForIce() {
        registerItemBasicAspects(
                (Items.ICE),
                UnmodifiableAspectList.of(Aspects.COLD, 4)
        );
        registerItemBasicAspects(
                (Items.PACKED_ICE),
                UnmodifiableAspectList.of(Aspects.COLD, 3, Aspects.EARTH, 1)
        );
        registerItemBasicAspects(
                (Items.BLUE_ICE),
                UnmodifiableAspectList.of(Aspects.COLD, 3, Aspects.EARTH, 2, Aspects.WEATHER/*since we need this source...?*/, 1)
        );
    }

    private static void registerEssentiaForHorseArmors() {
        registerItemBasicAspects(
                (Items.LEATHER_HORSE_ARMOR),
                UnmodifiableAspectList.of(Aspects.ARMOR, 1, Aspects.BEAST, 2, Aspects.CLOTH, 2)
        );
        registerItemBasicAspects(
                (Items.IRON_HORSE_ARMOR),
                UnmodifiableAspectList.of(Aspects.ARMOR, 2, Aspects.BEAST, 2)
        );
        registerItemBasicAspects(
                (Items.GOLDEN_HORSE_ARMOR),
                UnmodifiableAspectList.of(Aspects.ARMOR, 4, Aspects.BEAST, 2)
        );
        registerItemBasicAspects(
                (Items.DIAMOND_HORSE_ARMOR),
                UnmodifiableAspectList.of(Aspects.ARMOR, 6, Aspects.BEAST, 2)
        );
    }

    private static void registerEssentiaForClusters() {
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1, Aspects.METAL, 5, Aspects.EARTH, 1, Aspects.EXCHANGE, 2),
                List.of(),
                getClusterTags("copper")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1, Aspects.METAL, 5, Aspects.EARTH, 1, Aspects.CRYSTAL, 2),
                List.of(),
                getClusterTags("tin")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1, Aspects.METAL, 5, Aspects.EARTH, 1, Aspects.GREED, 2),
                List.of(),
                getClusterTags("silver")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 3/*1+2*/, Aspects.METAL, 5, Aspects.EARTH, 1),
                List.of(),
                getClusterTags("lead")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1, Aspects.METAL, 4, Aspects.EARTH, 1, Aspects.EXCHANGE, 4, Aspects.POISON, 2),
                List.of(),
                getClusterTags("cinnabar")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1, Aspects.METAL, 4, Aspects.EARTH, 1, Aspects.GREED, 2/*even less than silver...*/),
                List.of(),
                getClusterTags("gold")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ORDER, 1, Aspects.METAL, 6, Aspects.EARTH, 1),
                List.of(),
                getClusterTags("iron")
        );

    }

    private static void registerEssentiaForIngots() {

        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 4),
                List.of(),
                getIngotTags("iron"),
                List.of(Items.IRON_INGOT)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 3, Aspects.GREED, 2),
                List.of(),
                getIngotTags("gold"),
                List.of(Items.GOLD_INGOT)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 3, Aspects.EXCHANGE, 1),
                List.of(),
                getIngotTags("copper"),
                List.of(Items.COPPER_INGOT)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 3, Aspects.CRYSTAL, 1),
                List.of(),
                getIngotTags("tin")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 3, Aspects.GREED, 1),
                List.of(),
                getIngotTags("silver")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 3, Aspects.ORDER, 1),
                List.of(),
                getIngotTags("lead")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.FIRE, 1),
                List.of(),
                getIngotTags("brick"),
                List.of(Items.BRICK)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.FIRE, 1),
                List.of(),
                getIngotTags("nether_brick"),
                List.of(Items.NETHER_BRICK)
        );
    }

    private static void registerEssentiaForDusts() {
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 3, Aspects.ENTROPY, 1),
                List.of(),
                getDustTags("iron")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.ENTROPY, 1, Aspects.ENTROPY, 1),
                List.of(),
                getDustTags("gold")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ENERGY, 2, Aspects.MECHANISM, 1),
                List.of(),
                getDustTags("redstone"),
                List.of(Items.REDSTONE)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.LIGHT, 2, Aspects.SENSES, 1),
                List.of(),
                getDustTags("glowstone"),
                List.of(Items.GLOWSTONE_DUST)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.ENTROPY, 1, Aspects.EXCHANGE, 1),
                List.of(),
                getDustTags("copper")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.ENTROPY, 1, Aspects.CRYSTAL, 1),
                List.of(),
                getDustTags("tin")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.ENTROPY, 1, Aspects.GREED, 1),
                List.of(),
                getDustTags("silver")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 2, Aspects.ENTROPY, 1, Aspects.ORDER, 1),
                List.of(),
                getDustTags("lead")
        );
    }

    private static void registerEssentiaForNuggets() {
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 1),
                List.of(),
                getNuggetTags("gold"),
                List.of(Items.GOLD_NUGGET)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 1),
                List.of(),
                getNuggetTags("iron"),
                List.of(Items.IRON_NUGGET)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 1),
                List.of(),
                getNuggetTags("copper"),
                List.of(COPPER_NUGGET())
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 1),
                List.of(),
                getNuggetTags("tin")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 1),
                List.of(),
                getNuggetTags("silver")
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.METAL, 1),
                List.of(),
                getNuggetTags("lead")
        );
//        registerEssentiaForBlockAndItemTags(
//                UnmodifiableAspectList.of(Aspects.METAL, 1),
//                List.of(),
//                getNuggetTags("thaumium"),
//                List.of(THAUMIUM_NUGGET())
//        );
//        registerEssentiaForBlockAndItemTags(
//                UnmodifiableAspectList.of(Aspects.METAL, 1),
//                List.of(),
//                getNuggetTags("void"),
//                List.of(VOID_NUGGET())
//        );
    }

    private static void registerEssentiaForGems() {
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.GREED, 4, Aspects.CRYSTAL, 4),
                List.of(),
                combineCollections(
                        getGemTags("diamond"),
                        List.of(TagKey.create(Registries.ITEM, new ResourceLocation("c", "diamonds")))
                ),
                List.of(Items.DIAMOND)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.TRAP, 2,Aspects.CRYSTAL, 2),
                List.of(),
                combineCollections(
                        getGemTags("amber"),
                        List.of(TagKey.create(Registries.ITEM, new ResourceLocation("c", "ambers")))
                ),
                List.of(AMBER_GEM())
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.GREED, 5, Aspects.CRYSTAL, 4),
                List.of(),
                combineCollections(
                        getGemTags("emerald"),
                        List.of(TagKey.create(Registries.ITEM, new ResourceLocation("c", "emeralds")))
                ),
                List.of(Items.EMERALD)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ENERGY, 1, Aspects.CRYSTAL, 1),
                List.of(),
                combineCollections(
                        getGemTags("quartz"),
                        List.of(TagKey.create(Registries.ITEM, new ResourceLocation("c", "quartz")))
                ),
                List.of(Items.QUARTZ)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.ENERGY, 2, Aspects.FIRE, 2),
                List.of(),
                combineCollections(
                        getGemTags("coal"),
                        List.of(TagKey.create(Registries.ITEM, new ResourceLocation("c", "coal")), ItemTags.COALS)
                ),
                List.of(Items.COAL)
        );
    }

    private static void registerEssentiaForOres() {
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.ENERGY, 2, Aspects.FIRE, 1),
                combineCollections(getOreBlockTags("coal"), List.of(BlockTags.COAL_ORES)),
                combineCollections(getOreTags("coal"), List.of(ItemTags.COAL_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.SENSES, 3),
                combineCollections(getOreBlockTags("lapis"), List.of(BlockTags.LAPIS_ORES)),
                combineCollections(getOreTags("lapis"), List.of(ItemTags.LAPIS_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.GREED, 3, Aspects.CRYSTAL, 3),
                combineCollections(getOreBlockTags("diamond"), List.of(BlockTags.DIAMOND_ORES)),
                combineCollections(getOreTags("diamond"), List.of(ItemTags.DIAMOND_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.ENERGY, 2, Aspects.MECHANISM, 2),
                combineCollections(getOreBlockTags("redstone"), List.of(BlockTags.REDSTONE_ORES)),
                combineCollections(getOreTags("redstone"), List.of(ItemTags.REDSTONE_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.GREED, 4, Aspects.CRYSTAL, 3),
                combineCollections(getOreBlockTags("emerald"), List.of(BlockTags.EMERALD_ORES)),
                combineCollections(getOreTags("emerald"), List.of(ItemTags.EMERALD_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.CRYSTAL, 3),
                combineCollections(getOreBlockTags("quartz"), getOreBlockTags("nether_quartz")),
                combineCollections(getOreTags("quartz"), getOreTags("nether_quartz")),
                List.of(Items.NETHER_QUARTZ_ORE)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.METAL, 3),
                combineCollections(getOreBlockTags("iron"), List.of(BlockTags.IRON_ORES)),
                combineCollections(getOreTags("iron"), List.of(ItemTags.IRON_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.METAL, 2, Aspects.GREED, 1),
                combineCollections(getOreBlockTags("gold"), List.of(BlockTags.GOLD_ORES)),
                combineCollections(getOreTags("gold"), List.of(ItemTags.GOLD_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.METAL, 2, Aspects.EXCHANGE, 1),
                combineCollections(getOreBlockTags("copper"), List.of(BlockTags.COPPER_ORES)),
                combineCollections(getOreTags("copper"), List.of(ItemTags.COPPER_ORES))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.METAL, 2, Aspects.CRYSTAL, 1),//changed--just i think this is correct(there's still stone so EARTH
                combineCollections(getOreBlockTags("tin")),
                combineCollections(getOreTags("tin"))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.METAL, 2, Aspects.GREED, 1),//changed--just i think this is correct(there's still stone so EARTH
                combineCollections(getOreBlockTags("silver")),
                combineCollections(getOreTags("silver"))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.METAL, 2, Aspects.ORDER, 1),//changed--just i think this is correct(there's still stone so EARTH
                combineCollections(getOreBlockTags("lead")),
                combineCollections(getOreTags("lead"))
        );


        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.METAL, 2, Aspects.EXCHANGE, 2, Aspects.POISON, 1),
                combineCollections(getOreBlockTags("cinnabar")),
                combineCollections(getOreTags("cinnabar")),
                List.of(CINNABAR_ORE())
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.AIR, 3, Aspects.CRYSTAL, 2),
                List.of(TagKey.create(Registries.BLOCK, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/air"))),
                List.of(TagKey.create(Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/air")))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.FIRE, 3, Aspects.CRYSTAL, 2),
                List.of(TagKey.create(Registries.BLOCK, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/fire"))),
                List.of(TagKey.create(Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/fire")))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.WATER, 3, Aspects.CRYSTAL, 2),
                List.of(TagKey.create(Registries.BLOCK, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/water"))),
                List.of(TagKey.create(Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/water")))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.EARTH, 3, Aspects.CRYSTAL, 2),
                List.of(TagKey.create(Registries.BLOCK, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/earth"))),
                List.of(TagKey.create(Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/earth")))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.ORDER, 3, Aspects.CRYSTAL, 2),
                List.of(TagKey.create(Registries.BLOCK, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/order"))),
                List.of(TagKey.create(Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/order")))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.ENTROPY, 3, Aspects.CRYSTAL, 2),
                List.of(TagKey.create(Registries.BLOCK, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/entropy"))),
                List.of(TagKey.create(Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "infused_stones/entropy")))
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.EARTH, 1, Aspects.TRAP, 3, Aspects.CRYSTAL, 2),
                combineCollections(getOreBlockTags("amber")),
                combineCollections(getOreTags("amber")),
                List.of(AMBER_ORE())
        );
    }

    private static void registerEssentiaForPlants() {
        registerItemBasicAspects(Items.TALL_GRASS, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.AIR, 1));
        registerItemBasicAspects(Items.WHEAT_SEEDS, UnmodifiableAspectList.of(Aspects.PLANT, 1));
        registerItemBasicAspects(Items.MELON_SEEDS, UnmodifiableAspectList.of(Aspects.PLANT, 1));
        registerItemBasicAspects(Items.PUMPKIN_SEEDS, UnmodifiableAspectList.of(Aspects.PLANT, 1));
        registerItemBasicAspects(Items.BEETROOT_SEEDS, UnmodifiableAspectList.of(Aspects.PLANT, 1));
        registerItemBasicAspects(Items.CACTUS, UnmodifiableAspectList.of(Aspects.PLANT, 3, Aspects.WATER, 1, Aspects.ENTROPY, 1));
        registerItemBasicAspects(Items.NETHER_WART, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.MAGIC, 1));
        registerItemBasicAspects(Items.MELON, UnmodifiableAspectList.of(Aspects.HUNGER, 1));
        registerItemBasicAspects(Items.TORCHFLOWER_SEEDS, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.ELDRITCH, 1));
        registerItemBasicAspects(Items.TORCHFLOWER, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.ELDRITCH, 1, Aspects.CROP, 2));
        registerItemBasicAspects(Items.PITCHER_POD, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.ELDRITCH, 1));
        registerItemBasicAspects(Items.PITCHER_PLANT, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.ELDRITCH, 1, Aspects.CROP, 2));
        registerItemBasicAspects(Items.VINE, UnmodifiableAspectList.of(Aspects.PLANT, 1));
        registerItemBasicAspects(Items.DEAD_BUSH, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.ENTROPY, 1));
        registerItemBasicAspects(Items.LILY_PAD, UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.WATER, 1));
        registerItemBasicAspects(Items.SEAGRASS, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.WATER, 1));
        registerItemBasicAspects(Items.KELP, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.WATER, 1));
        registerItemBasicAspects(Items.DRIED_KELP, UnmodifiableAspectList.of(Aspects.HUNGER, 1, Aspects.PLANT, 1));
        registerItemBasicAspects(Items.SEA_PICKLE, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.WATER, 1, Aspects.LIFE, 1));
        registerItemBasicAspects(Items.SUGAR_CANE, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.WATER, 1, Aspects.AIR, 1));
        registerItemBasicAspects(Items.BROWN_MUSHROOM, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.DARKNESS, 1, Aspects.EARTH, 1));
        registerItemBasicAspects(Items.RED_MUSHROOM, UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.DARKNESS, 1, Aspects.FIRE, 1));
        registerItemBasicAspects(Items.BROWN_MUSHROOM_BLOCK, UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.DARKNESS, 1, Aspects.EARTH, 1));
        registerItemBasicAspects(Items.RED_MUSHROOM_BLOCK, UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.DARKNESS, 1, Aspects.FIRE, 1));
        registerItemBasicAspects(Items.MUSHROOM_STEM, UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.DARKNESS, 1));
        registerItemBasicAspects(Items.MUSHROOM_STEW, UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.DARKNESS, 1));
        registerItemBasicAspects(Items.WHEAT, UnmodifiableAspectList.of(Aspects.CROP, 2, Aspects.HUNGER, 1));
        registerItemBasicAspects(Items.BEETROOT, UnmodifiableAspectList.of(Aspects.CROP, 1, Aspects.HUNGER, 1));
        registerItemBasicAspects(Items.APPLE, UnmodifiableAspectList.of(Aspects.CROP, 2, Aspects.HUNGER, 1));
        registerItemBasicAspects(Items.CARROT, UnmodifiableAspectList.of(Aspects.CROP, 1, Aspects.HUNGER, 1, Aspects.SENSES, 1));/*well it may good for your eyes...night vision?*/
        registerItemBasicAspects(Items.POTATO, UnmodifiableAspectList.of(Aspects.CROP, 1, Aspects.HUNGER, 1, Aspects.EARTH, 1));
        registerItemBasicAspects(Items.BAKED_POTATO, UnmodifiableAspectList.of(Aspects.CROP, 1, Aspects.HUNGER, 2));
        registerItemBasicAspects(Items.POISONOUS_POTATO, UnmodifiableAspectList.of(Aspects.CROP, 1, Aspects.POISON, 2));
        registerItemBasicAspects(Items.PUMPKIN, UnmodifiableAspectList.of(Aspects.CROP, 2));
        registerItemBasicAspects(Items.CARVED_PUMPKIN, UnmodifiableAspectList.of(Aspects.CROP, 2));
        registerItemBasicAspects(Items.MELON, UnmodifiableAspectList.of(Aspects.CROP, 2, Aspects.HUNGER, 4));
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.LIFE, 1, Aspects.SENSES, 1),
                List.of(BlockTags.TALL_FLOWERS, BlockTags.SMALL_FLOWERS, BlockTags.FLOWERS),
                List.of(ItemTags.TALL_FLOWERS, ItemTags.SMALL_FLOWERS, ItemTags.FLOWERS)
        );
        registerEssentiaForBlockAndItemTags(
                UnmodifiableAspectList.of(Aspects.PLANT, 1, Aspects.LIFE, 1, Aspects.SENSES, 1),
                List.of(BlockTags.TALL_FLOWERS, BlockTags.SMALL_FLOWERS, BlockTags.FLOWERS),
                List.of(ItemTags.TALL_FLOWERS, ItemTags.SMALL_FLOWERS, ItemTags.FLOWERS)
        );
        registerItemBasicAspects(
                (Items.COOKIE),
                UnmodifiableAspectList.of(Aspects.HUNGER, 1)
        );
        registerCalculatedAspectAdditions(
                ItemMatcher.of(Items.GOLDEN_CARROT),
                UnmodifiableAspectList.of(Aspects.SENSES, 2)
        );

        registerItemBasicAspects(
                GREATWOOD_SAPLING(),
                UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.TREE, 1, Aspects.MAGIC, 1)
        );
        registerItemBasicAspects(
                SILVERWOOD_SAPLING(),
                UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.TREE, 1, Aspects.MAGIC, 1)
        );
        registerItemBasicAspects(
                SHIMMER_LEAF(),
                UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.EXCHANGE, 2, Aspects.MAGIC, 2)
        );
        registerItemBasicAspects(
                CINDER_PEARL(),
                UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.FIRE, 2, Aspects.MAGIC, 2)
        );
        registerItemBasicAspects(
                MANA_SHROOM(),
                UnmodifiableAspectList.of(Aspects.PLANT, 2, Aspects.POISON, 1, Aspects.MAGIC, 2)
        );
        registerItemBasicAspects(
                (GREATWOOD_LOG()),
                UnmodifiableAspectList.of(Aspects.TREE, 3, Aspects.MAGIC, 1)
        );
        registerItemBasicAspects(
                (SILVERWOOD_LOG()),
                UnmodifiableAspectList.of(Aspects.TREE, 3, Aspects.MAGIC, 1, Aspects.ORDER, 1)
        );
    }

    @SafeVarargs
    private static <T> Collection<T> combineCollections(Collection<T>... collections) {
        var totalLength = 0;
        for (var c : collections) {
            totalLength += c.size();
        }
        Collection<T> result = new HashSet<>(totalLength);
        for (var c : collections) {
            result.addAll(c);
        }
        return result;
    }

    private static List<Item> itemsFromBlockTag(TagKey<Block> tag) {
        return BuiltInRegistries.BLOCK.getTag(tag)
                .map(n -> n.stream().map(h -> h.value().asItem()).filter(i -> i != Items.AIR).toList())
                .orElse(List.of());
    }

    @SafeVarargs
    public static void registerEssentiaForBlockTags(AspectList<Aspect> aspects, TagKey<Block>... tags) {
        Set<Item> items = new HashSet<>();
        for (var tag : tags) {
            items.addAll(itemsFromBlockTag(tag));
        }
        registerBasicAspectsForSomeItems(new ItemSetMatcher(items), aspects, items);
    }

    private static List<Item> itemsForItemTag(TagKey<Item> tag) {
        return BuiltInRegistries.ITEM.getTag(tag)
                .map(n -> n.stream().map(Holder::value).toList())
                .orElse(List.of());
    }

    @SafeVarargs
    public static void registerEssentiaForItemTags(AspectList<Aspect> aspects, TagKey<Item>... tags) {
        Set<Item> items = new HashSet<>();
        for (var tag : tags) {
            items.addAll(itemsForItemTag(tag));
        }
        registerBasicAspectsForSomeItems(new ItemSetMatcher(items), aspects, items);
    }

    public static void registerEssentiaForBlockAndItemTags(AspectList<Aspect> aspects, Collection<TagKey<Block>> blockTags, Collection<TagKey<Item>> itemTags) {
        registerEssentiaForBlockAndItemTags(aspects, blockTags, itemTags, List.of());
    }

    public static void registerEssentiaForBlockAndItemTags(AspectList<Aspect> aspects, Collection<TagKey<Block>> blockTags, Collection<TagKey<Item>> itemTags, Collection<Item> itemsAdditional) {
        Set<Item> items = new HashSet<>();
        for (var tag : blockTags) {
            items.addAll(itemsFromBlockTag(tag));
        }
        for (var tag : itemTags) {
            items.addAll(itemsForItemTag(tag));
        }
        items.addAll(itemsAdditional);
        registerBasicAspectsForSomeItems(new ItemSetMatcher(items), aspects, items);
    }

}
