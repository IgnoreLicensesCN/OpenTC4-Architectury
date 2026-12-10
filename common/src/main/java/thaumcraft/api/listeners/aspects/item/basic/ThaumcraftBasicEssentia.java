package thaumcraft.api.listeners.aspects.item.basic;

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
import java.util.stream.Stream;

import static thaumcraft.api.listeners.aspects.item.basic.ItemBasicAspectRegistration.registerBasicAspectsForSomeItems;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.*;

public class ThaumcraftBasicEssentia {
    public static void registerBasicEssentiaForThings(){
        registerBasicEssentiaForItem();
    }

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
    }

    private static void registerEssentiaForOres() {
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
    
    @SafeVarargs
    private static <T> Collection<T> combineCollections(Collection<T>... collections){
        var totalLength = 0;
        for (var c: collections){
            totalLength += c.size();
        }
        Collection<T> result = new ArrayList<>(totalLength);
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
