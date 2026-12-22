package thaumcraft.common.items;

import com.linearity.opentc4.OpenTC4;
import dev.architectury.registry.fuel.FuelRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerPattern;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.Set;
import java.util.function.Supplier;

import static net.minecraft.world.item.Items.RED_BANNER;

public class ThaumcraftItems {

    public static class ItemTags {
        //TODO:Tag for forge and fabric,im lazy to write tag json :(
        // maybe i need even several issue/PR to realize where(recipe or st.) i didn't notice this part.

        public static final TagKey<Item> REFLECTS_SELF = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "reflects_self")
        );
        public static final TagKey<Item> FORTRESS_HELMET_MASK_TAG = TagKey.create(
                Registries.ITEM, new ResourceLocation("thaumcraft","fortress_helmet_mask")
        );
        public static final TagKey<Item> VOID_INGOT_TAG = TagKey.create(
                Registries.ITEM, new ResourceLocation("thaumcraft","void_ingot"));
        public static final TagKey<Item> THAUMIUM_INGOT_TAG = TagKey.create(
                Registries.ITEM, new ResourceLocation("thaumcraft","thaumium_ingot"));
        public static final TagKey<Item> PRIME_PEARL_TAG = TagKey.create(
                Registries.ITEM, new ResourceLocation("thaumcraft","prime_pearl"));

        public static final TagKey<Item> NUGGET = TagKey.create(
                Registries.ITEM, new ResourceLocation("minecraft","nuggets")
        );

        public static Set<TagKey<Item>> getNuggetTags(String oreName){
            return Set.of(
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("forge","nuggets/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c","nuggets/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c",oreName+"_nuggets"))
            );
        }
        public static Set<TagKey<Item>> getIngotTags(String oreName){
            return Set.of(
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("forge","ingots/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c","ingots/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c",oreName+"_ingots"))
            );
        }
        public static Set<TagKey<Item>> getClusterTags(String oreName){
            return Set.of(
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("thaumcraft","clusters/"+oreName))
            );
        }
        public static Set<TagKey<Block>> getOreBlockTags(String oreName){
            return Set.of(
                    TagKey.create(
                            Registries.BLOCK, new ResourceLocation("forge","ores/"+oreName)),
                    TagKey.create(
                            Registries.BLOCK, new ResourceLocation("c","ores/"+oreName)),
                    TagKey.create(
                            Registries.BLOCK, new ResourceLocation("c",oreName+"_ores"))
            );
        }
        public static Set<TagKey<Item>> getOreTags(String oreName){
            return Set.of(
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("forge","ores/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c","ores/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c",oreName+"_ores"))
            );
        }
        public static Set<TagKey<Item>> getGemTags(String oreName){
            return Set.of(
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("forge","gems/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c","gems/"+oreName))
            );
        }
        public static Set<TagKey<Item>> getDustTags(String oreName){
            return Set.of(
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("forge","dusts/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c","dusts/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c",oreName+"_dusts"))
            );
        }
        public static Set<TagKey<Item>> getRawOreTags(String oreName){
            return Set.of(
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("forge","raw_materials/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c","raw_materials/"+oreName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c","raw_"+oreName+"_ores"))
            );
        }
        public static Set<TagKey<Item>> getDyeTags(String dyeColorName){
            return Set.of(
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("forge","dyes/"+dyeColorName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c","dyes/"+dyeColorName)),
                    TagKey.create(
                            Registries.ITEM, new ResourceLocation("c",dyeColorName+"_dyes"))
            );
        }
        public static final Set<TagKey<Item>> BLACK_DYE_TAGS = getDyeTags("black");

        public static long DATAPACK_RELOAD_TIMESTAMP = -1;
        public static void onDatapackReload(){
            DATAPACK_RELOAD_TIMESTAMP = System.currentTimeMillis();
        }
        public static Supplier<ItemStack> itemStackSupplierForTags(Set<TagKey<Item>> tags){
            return itemStackSupplierForTags(tags,1);
        }
        public static Supplier<ItemStack> itemStackSupplierForTags(Set<TagKey<Item>> tags,int amount){
            return new Supplier<>() {
                private long lastMeetStamp = 0;
                private ItemStack cached = ItemStack.EMPTY;
                @Override
                public ItemStack get() {
                    if (lastMeetStamp != DATAPACK_RELOAD_TIMESTAMP){
                        lastMeetStamp = DATAPACK_RELOAD_TIMESTAMP;
                        cached = new ItemStack(
                                BuiltInRegistries.ITEM.stream()
                                        .filter(i -> i.builtInRegistryHolder().tags().anyMatch(tags::contains))
                                        .findFirst()
                                        .orElse(Items.AIR),
                                amount
                        );
                    }
                    return cached.copy();
                }
            };
        }

        public static final String[] ORE_NAMES = new String[]{//TODO:[maybe wont finished]More ore tags
                "iron","gold","copper","silver","osmium","tin","lead","nickel","uranium"
        };
        public static final TagKey<Item> REPAIR_ENCHANTMENT_CAN_APPLY = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "repair_enchantment_can_apply")
        );
        public static final TagKey<Item> RECHARGE_PEDESTAL_CANNOT_APPLY = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "recharge_pedestal_cannot_apply")
        );
        public static final TagKey<Item> CINNABAR_ORES = TagKey.create(Registries.ITEM,
                new ResourceLocation("c", "cinnabar_ores")
        );
        public static final TagKey<Item> UNNATURAL_HUNGER_NEEDED = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "unnatural_hunger_needed")
        );
        public static final TagKey<Item> WAND_CAP = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "wand_cap")
        );
        public static final TagKey<Item> WAND_ROD = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "wand_rod")
        );
        public static final TagKey<Item> STAFF_ROD = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "staff_rod")
        );
        public static final TagKey<Item> NODE_HARMFUL = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "node_harmful_component")
        );
        public static final TagKey<Item> RANGED_FOCUS_FOR_AI = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "ranged_focus_for_ai")
        );
        public static final TagKey<Item> SHARDS = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "shards")
        );
        public static final TagKey<Item> PRIMAL_SHARDS = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "primal_shards")
        );
        public static final TagKey<Item> CRYSTAL_CLUSTERS = TagKey.create(
                Registries.ITEM, new ResourceLocation(OpenTC4.MOD_ID, "primal_crystals")
        );

    }

    public static class BannerPatternTags {
        //TODO:(maybe)all aspect banner patterns,maybe we will need a map to store.Wont finished even first-time compile?
        public static final TagKey<BannerPattern> CULTIST_TAG = TagKey.create(Registries.BANNER_PATTERN, new ResourceLocation(OpenTC4.MOD_ID, "cultist"));
    }

    public static class BannerPatternsRegistry {
        public static final DeferredRegister<BannerPattern> BANNER_PATTERNS =
                DeferredRegister.create(OpenTC4.MOD_ID, Registries.BANNER_PATTERN);
        public static final RegistrySupplier<BannerPattern> SUPPLIER_CULTIST_PATTERN
                = BANNER_PATTERNS.register("cultist", () -> new BannerPattern("cultist"));
    }

    public static void init() {
        ThaumcraftItemsRegistry.init();

        FuelRegistry.register(6400, ThaumcraftItemInstances.ALUMENTUM());
        FuelRegistry.register(400, ThaumcraftItemInstances.GREATWOOD_LOG(), ThaumcraftItemInstances.SILVERWOOD_LOG());//azanor's idea
        FuelRegistry.register(300, ThaumcraftItemInstances.GREATWOOD_PLANKS(), ThaumcraftItemInstances.SILVERWOOD_PLANKS());
        BannerPatternsRegistry.BANNER_PATTERNS.register();
    }

    public static ItemStack getCultistBannerStack(){
        ItemStack stack = new ItemStack(RED_BANNER);

        CompoundTag compoundTag = new CompoundTag();
        ListTag listTag = new BannerPattern.Builder()
                .addPattern(BannerPatternsRegistry.SUPPLIER_CULTIST_PATTERN.getKey(),DyeColor.YELLOW)
                .toListTag();
        compoundTag.put("Patterns", listTag);

        BlockItem.setBlockEntityData(stack, BlockEntityType.BANNER, compoundTag);
        stack.hideTooltipPart(ItemStack.TooltipPart.ADDITIONAL);
        stack.setHoverName(Component.translatable("tile.blockWoodenDevice.8.name").withStyle(ChatFormatting.GOLD));
        return stack;
    }
}
