package thaumcraft.common.items.clusters;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import thaumcraft.common.blocks.multipartcomponent.infernalfurnace.InfernalFurnaceLavaBlock;

import java.util.Set;
import java.util.function.Supplier;

import static thaumcraft.common.items.ThaumcraftItems.ItemTags.*;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.getNuggetTags;
import static thaumcraft.common.items.abstracts.IDowsingTool.addDowsingResultForTag;

public class ClusterItem extends Item implements InfernalFurnaceLavaBlock.IInfernalFurnaceBonusOwnerItem {
    public final Set<TagKey<Item>> forTags;
    public final Supplier<@NotNull ItemStack> willBurnInto;
    public final Supplier<@NotNull ItemStack> infernalFurnaceBonus;
    public ClusterItem(Properties properties, Set<TagKey<Item>> forTags, Supplier<@NotNull ItemStack> willBurnInto, Supplier<@NotNull ItemStack> infernalFurnaceBonus) {
        super(properties);
        this.forTags = forTags;
        this.willBurnInto = willBurnInto;
        this.infernalFurnaceBonus = infernalFurnaceBonus;
    }
    public ClusterItem(Set<TagKey<Item>> forTags, Supplier<@NotNull ItemStack> willBurnInto, Supplier<@NotNull ItemStack> infernalFurnaceBonus) {
        this(new Properties(), forTags, willBurnInto,infernalFurnaceBonus);
    }
    public ClusterItem(Set<TagKey<Item>> forTags, Set<TagKey<Item>> willBurnInto, Set<TagKey<Item>> infernalFurnaceBonus) {
        this(new Properties(), forTags, itemStackSupplierForTags(willBurnInto,2), itemStackSupplierForTags(infernalFurnaceBonus));
    }
    public ClusterItem(String orePrefix){
        this(getRawOreTags(orePrefix), getIngotTags(orePrefix),getNuggetTags(orePrefix));
    }
    public void registerDowsing(){
        forTags.forEach(tag -> addDowsingResultForTag(tag,this.getDefaultInstance(),1));
    }

    @Override
    public @NotNull("but could be empty") ItemStack getInfernalFurnaceBonus(ItemStack stack) {
        return infernalFurnaceBonus.get();
    }
}
