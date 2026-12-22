package thaumcraft.api.scan.entity;

import com.linearity.opentc4.OpenTC4;
import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.scan.ScanThingsResult;

import java.util.List;

public class EntityScanManager {
    public static final ListenerManager<EntityScanListener> ENTITY_SCAN_LISTENERS = new ListenerManager<>();
    static {
        for (var listenerEnum: EntityScanListeners.values()){
            ENTITY_SCAN_LISTENERS.registerListener(listenerEnum.listener);
        }
    }

    public static List<ScanThingsResult> onScanEntity(LivingEntity living, Entity entity,boolean recursive) {
        var context = new EntityScanContext(living,entity,recursive);
        try {
            for (var listener: ENTITY_SCAN_LISTENERS.getListeners()){
                listener.onEntityScan(context);
            }
        }catch (Exception e){
            OpenTC4.LOGGER.error("Error while trying to scan entity for {} {} {}", living.getName(), living.getUUID(), living.position(), e);
        }
        return context.scanThingsResultList;
    }
}
