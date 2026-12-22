package thaumcraft.api.scan.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import thaumcraft.api.scan.ScanThingsResult;

import java.util.ArrayList;
import java.util.List;

import static thaumcraft.api.scan.entity.EntityScanManager.ENTITY_SCAN_LISTENERS;

public class EntityScanContext {
    public final LivingEntity livingScanning;
    public final Entity entity;
    public final boolean recursive;
    public final List<ScanThingsResult> scanThingsResultList = new ArrayList<>(ENTITY_SCAN_LISTENERS.getListeners().size());

    public EntityScanContext(LivingEntity livingScanning, Entity entity,boolean recursive) {
        this.livingScanning = livingScanning;
        this.entity = entity;
        this.recursive = recursive;
    }

    @Override
    public String toString() {
        return "EntityScanContext{" +
                "livingScanning=" + livingScanning +
                ", entity=" + entity +
                ", recursive=" + recursive +
                ", scanThingsResultList=" + scanThingsResultList +
                '}';
    }
}
