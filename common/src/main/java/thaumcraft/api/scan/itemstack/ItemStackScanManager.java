package thaumcraft.api.scan.itemstack;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.research.ResearchAndScannedInfo;
import thaumcraft.api.scan.ScanThingsResult;

import java.util.List;

public class ItemStackScanManager {
    public static final ListenerManager<ItemStackScanListener> ITEM_STACK_SCAN_LISTENERS = new ListenerManager<>();
    static {
        for (var listenerEnum:ItemStackScanListeners.values()){
            ITEM_STACK_SCAN_LISTENERS.registerListener(listenerEnum.listener);
        }
    }

    public static List<ScanThingsResult> onScanItemStack(LivingEntity living, ItemStack itemStack) {
        var context = new ItemStackScanContext(living,itemStack);
        try {
            for (var listener:ITEM_STACK_SCAN_LISTENERS.getListeners()){
                listener.onItemStackScan(context);
            }
        }catch (Exception e){
            OpenTC4.LOGGER.error("Error while trying to scan itemStack for living {} {} {}", living.getName(), living.getUUID(), living.position(), e);
        }
        return context.scanThingsResultList;
    }
}
