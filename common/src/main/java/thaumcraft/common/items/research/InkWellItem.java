package thaumcraft.common.items.research;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import thaumcraft.api.aspects.Aspect;
import thaumcraft.api.listeners.researchtable.RemoveAspectContext;
import thaumcraft.api.listeners.researchtable.WriteAspectContext;
import thaumcraft.api.research.ResearchItem;
import thaumcraft.api.research.interfaces.IResearchNoteCreatableResearch;
import thaumcraft.api.researchtable.IResearchTableAspectEditToolItem;
import thaumcraft.api.researchtable.ResearchCreateReason;
import thaumcraft.common.items.abstracts.IItemStackRepairableItem;
import thaumcraft.common.lib.research.ResearchNoteData;
import thaumcraft.common.lib.utils.HexCoord;

import java.util.Set;

import static thaumcraft.api.researchtable.ResearchCreateReasons.*;
import static thaumcraft.common.items.ThaumcraftItems.ItemTags.getDyeTags;

public class InkWellItem extends Item implements IResearchTableAspectEditToolItem, IItemStackRepairableItem {
    public static final int INK_WELL_MAX_DURABILITY = 100;
    public InkWellItem(Properties properties) {
        super(properties);
    }
    public InkWellItem() {
        this(new Properties().durability(INK_WELL_MAX_DURABILITY));
    }

    public boolean durabilityEnough(ItemStack stack) {
        var dmgValue = stack.getDamageValue();
        var maxDmg = stack.getMaxDamage();
        return maxDmg - dmgValue > 0;
    }
    @Override
    public boolean canWriteAspect(Level atLevel, BlockPos researchTableBEPos, ItemStack writeToolStack, ItemStack researchNoteStack, Player player, Aspect aspect, HexCoord placedAt) {
        return durabilityEnough(writeToolStack);
    }

    @Override
    public void beforeWriteAspect(WriteAspectContext context) {

    }

    @Override
    public void afterWriteAspect(WriteAspectContext context) {
        if (context.writeToolStack.getItem() == this){
            context.writeToolStack.hurt(1,context.atLevel.random,context.player);
        }
    }

    @Override
    public void beforeRemoveAspect(RemoveAspectContext context) {

    }

    @Override
    public void afterRemoveAspect(RemoveAspectContext context) {
        if (context.writeToolStack.getItem() == this){
            context.writeToolStack.hurt(1,context.atLevel.random,context.player);
        }
    }

    @Override
    public ResearchCreateReason canCreateResearchNote(
            Level atLevel,
            Player player,
            ItemStack writeToolStack,
            ResearchItem researchItem) {
        if (!(researchItem instanceof IResearchNoteCreatableResearch noteCreatable)) {
            return SUSPICIOUS_CALL;
        }
        if (!noteCreatable.canLivingCreateResearchNote(player)){
            return NO_PREREQUISITES;
        }
        if (researchItem.isLivingEntityCompletedResearch(player)){
            return SUSPICIOUS_CALL;
        }
        if (!durabilityEnough(writeToolStack) || !player.getInventory().hasAnyOf(Set.of(Items.PAPER))){
            return NO_INK_OR_PAPER;
        }
        return CAN_CREATE;
    }

    @Override
    public void createResearchNote(
            Level atLevel,
            ServerPlayer player,
            ItemStack writeToolStack,
            ResearchItem researchItem
    ) {
        if (!(researchItem instanceof IResearchNoteCreatableResearch)) {
            return;
        }
        var inv = player.getInventory();
        var paperSlot = inv.findSlotMatchingItem(Items.PAPER.getDefaultInstance());
        writeToolStack.hurt(1,atLevel.random,player);
        inv.getItem(paperSlot).shrink(1);
        if (inv.getItem(paperSlot).isEmpty()) {
            inv.setItem(paperSlot, ItemStack.EMPTY);
        }
        var noteStack = ResearchNoteData.createResearchNote(atLevel.random,researchItem);
        if (inv.getFreeSlot() >= 0){
            inv.add(noteStack);
        }else {
            player.drop(noteStack, false);
        }
    }

    private static final Set<TagKey<Item>> BLACK_DYES = getDyeTags("black");
    @Override
    public @NotNull ItemStack getRepairedResult(ItemStack original, ItemStack repairWith) {
        for (var tag:BLACK_DYES){
            if (repairWith.is(tag)){
                var result = original.copy();
                result.setDamageValue(0);
                result.setCount(1);
                return result;
            }
        }

        return ItemStack.EMPTY;
    }
}
