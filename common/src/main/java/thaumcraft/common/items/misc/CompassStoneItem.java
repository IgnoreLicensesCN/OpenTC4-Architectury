package thaumcraft.common.items.misc;

import com.linearity.opentc4.mixinattachments.CoordLookupOwnerLevel;
import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.IWarpingGear;
import thaumcraft.api.nodes.NodeType;
import thaumcraft.common.items.abstracts.IGoggles;
import thaumcraft.common.lib.utils.EntityUtils;

import java.util.concurrent.atomic.AtomicBoolean;

import static com.linearity.opentc4.Consts.CompassStoneAccessor.COMPASS_STONE_NEAR_NODE;
import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;
import static thaumcraft.common.tiles.abstracts.AbstractNodeBlockEntity.COORD_LOOKUP_KEY_FOR_NODE;

//renderer only
public class CompassStoneItem extends Item implements IWarpingGear {
    public CompassStoneItem(Properties properties) {
        super(properties);
    }
    public CompassStoneItem() {
        this(new Properties().rarity(Rarity.RARE));
    }

    @Override
    public int getWarp(ItemStack itemstack, @Nullable Entity entityEquipped) {
        return 1;
    }

    public static class CompassStoneItemFakeField implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<Entity> {
        public int lastCalculateTickCount = 0;
        public float lastCalculateResult = 0;
    }

    public float getNearNode(ItemStack stack){
        var tag = stack.getTag();
        if (tag == null){
            return 0;
        }
        return COMPASS_STONE_NEAR_NODE.readFloatFromCompoundTag(tag);
    }

    @Override
    public void inventoryTick(ItemStack itemStack, Level level, Entity entity, int i, boolean bl) {
        super.inventoryTick(itemStack, level, entity, i, bl);
        var fakeField = opentc4$getOrCreateCachedObjectFrom(entity,CompassStoneItemFakeField.class,CompassStoneItemFakeField::new);
        if (entity.tickCount - fakeField.lastCalculateTickCount >= 20){
            fakeField.lastCalculateTickCount = entity.tickCount;
            fakeField.lastCalculateResult = calculateNearNodeIndex(level,entity);
        }
        writeOrRemove(itemStack,fakeField.lastCalculateResult);
    }
    protected void writeOrRemove(ItemStack stack,float index){
        if (index == 0){
            var tag = stack.getTag();
            if (tag != null){
                COMPASS_STONE_NEAR_NODE.writeFloatToCompoundTag(tag,0);
                if (tag.isEmpty()){
                    stack.setTag(null);
                }
            }
        } else {
            var tag = stack.getOrCreateTag();
            if (COMPASS_STONE_NEAR_NODE.readFloatFromCompoundTag(tag) != index){
                COMPASS_STONE_NEAR_NODE.writeFloatToCompoundTag(tag, index);
            }
        }
    }

    private static int RANGE = 256;
    public float calculateNearNodeIndex(Level level,Entity entity){

        var hasGoggles = false;
        if (entity instanceof LivingEntity livingEntity) {
            for (var stack : livingEntity.getArmorSlots()) {
                if (stack.getItem() instanceof IGoggles goggles && goggles.showAsWearingGogglesOfRevealing(
                        stack, livingEntity
                )) {
                    hasGoggles = true;
                    break;
                }
            }
        }
        boolean finalHasGoggles = hasGoggles;
        for (var lookup : ((CoordLookupOwnerLevel) level).opentc4$getCoordLookupsForType(COORD_LOOKUP_KEY_FOR_NODE)) {
            var iter = lookup.forItemsNearPosWithRangeIterator(entity.blockPosition(), RANGE);

            while (iter.hasNext()) {
                var nodeBEs = iter.next();
                for (var nodeBE : nodeBEs) {
                    if (nodeBE.getNodeType() == NodeType.DARK) {
                        var nodePos = nodeBE.getBlockPos();

                        if (EntityUtils.isVisibleTo(
                                finalHasGoggles ? (float) Math.PI / 2 //added to avoid players' anger
                                        : 0.66F,
                                entity,
                                nodePos.getCenter(),
                                RANGE
                        )
                        ) {
                            return 1;//TODO:[maybe wont finished]"vote in democracy" to remove this "isVisible" condition needed
                        }
                    }
                }
            }
        }
        return 0.0F;
    }
}
