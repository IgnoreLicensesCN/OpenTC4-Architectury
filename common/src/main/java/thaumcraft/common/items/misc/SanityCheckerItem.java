package thaumcraft.common.items.misc;

import com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.level.Level;
import thaumcraft.api.warp.WarpInfo;

import static com.linearity.opentc4.Consts.CompassStoneAccessor.COMPASS_STONE_NEAR_NODE;
import static com.linearity.opentc4.Consts.SanityCheckerAccessor.SANITY_CHECKER_WARP_INDEX;
import static com.linearity.opentc4.mixinattachments.IObjectCacheableFakeFieldOwner.opentc4$getOrCreateCachedObjectFrom;

//when you see someone handling this with purple bar,you should keep them away from your base
// --only when warp spawns Wither(Boss)
//TODO:[maybe wont finished]Render detailed on left top when handing
public class SanityCheckerItem extends Item {
    public SanityCheckerItem(Properties properties) {
        super(properties);
    }
    public SanityCheckerItem() {
        this(new Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    }

    @Override
    public void inventoryTick(ItemStack itemStack, Level level, Entity entity, int i, boolean bl) {
        super.inventoryTick(itemStack, level, entity, i, bl);
        if (!level.isClientSide) {
            return;
        }
        float calculated = 0;
        if (entity instanceof LivingEntity livingEntity) {
            calculated = calculateWarpProgressKindStateForLiving(livingEntity);
        }
        writeOrRemove(itemStack,calculated);
    }
    protected void writeOrRemove(ItemStack stack,float index){
        if (index == 0){
            var tag = stack.getTag();
            if (tag != null){
                SANITY_CHECKER_WARP_INDEX.writeFloatToCompoundTag(tag,0);
                if (tag.isEmpty()){
                    stack.setTag(null);
                }
            }
        } else {
            var tag = stack.getOrCreateTag();
            if (SANITY_CHECKER_WARP_INDEX.readFloatFromCompoundTag(tag) != index){
                SANITY_CHECKER_WARP_INDEX.writeFloatToCompoundTag(tag, index);
            }
        }
    }

    public static class LivingEntityWarpForSanityCheckerFakeFields implements IObjectCacheableFakeFieldOwner.FakeFieldAttachable<LivingEntity> {
        public int lastCheckTickCount = 0;
        public float lastResultIndex = 0;
    }


    public float/*0~1*/ calculateWarpProgressKindStateForLiving(LivingEntity livingEntity) {
        var info = WarpInfo.getFromLivingEntity(livingEntity);
        if (info == null) return 0;
        var checkedTickField = opentc4$getOrCreateCachedObjectFrom(livingEntity, LivingEntityWarpForSanityCheckerFakeFields.class, LivingEntityWarpForSanityCheckerFakeFields::new);
        if (livingEntity.tickCount-checkedTickField.lastCheckTickCount < 20){
            return checkedTickField.lastResultIndex;
        }

        int[] infoNotScaled = new int[4];
        infoNotScaled[0] = info.getPermWarp();
        infoNotScaled[1] = info.getStickyWarp();
        infoNotScaled[2] = info.getTempWarp();
        infoNotScaled[3] = Math.clamp(100 - infoNotScaled[0] - infoNotScaled[1] - infoNotScaled[2], 0, 100);//remaining space
        int total = infoNotScaled[0] + infoNotScaled[1] + infoNotScaled[2] + infoNotScaled[3];
        double[] allScaledDouble = {infoNotScaled[0] * 8. / total, infoNotScaled[1] * 8. / total, infoNotScaled[2] * 8. / total, infoNotScaled[3] * 8. / total};

        int[] totalScaled = new int[4];
        double maxReminder = -1;
        int maxReminderIndex = -1;
        for (int i = 0; i < 4; i++) {
            totalScaled[i] = (int) allScaledDouble[i];
            double remaining = allScaledDouble[i] - totalScaled[i];
            if (remaining > maxReminder) {
                maxReminder = remaining;
                maxReminderIndex = i;
            }
        }
        if (maxReminderIndex != -1) {
            totalScaled[maxReminderIndex] += 1;
        }
        var resultIndex = arrayToWarpIndex(totalScaled)/164F;
        checkedTickField.lastCheckTickCount = livingEntity.tickCount;
        checkedTickField.lastResultIndex = resultIndex;
        return resultIndex;
    }

    protected int arrayToWarpIndex(int[] arr) {/*max 164 min 0*/
        // 假设 arr 长度为 4 且总和为 8
        int a = arr[0];
        int b = arr[1];
        int c = arr[2];

        int index = 0;

        // 1. perm warp (a) 之前的组合数：总组合 165 减去剩余 (11 - a) 的 C(11 - a, 3)
        if (a > 0) {
            int remA = 11 - a;
            index += 165 - (remA * (remA - 1) * (remA - 2)) / 6;
        }

        // 2. sticky warp (b) 的偏移
        if (b > 0) {
            int rem1 = 8 - a;
            index += b * (2 * rem1 - b + 3) / 2;
        }

        // 3. temp warp (c) 的偏移
        index += c;

        return index;
    }
    public float getWarpIndexFrom(ItemStack stack){
        var tag = stack.getTag();
        if (tag == null){return 0;}
        return SANITY_CHECKER_WARP_INDEX.readFloatFromCompoundTag(tag);
    }
}
