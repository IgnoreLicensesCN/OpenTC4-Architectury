package thaumcraft.api.scan.itemstack;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import thaumcraft.api.scan.ScanThingsResult;

import java.util.ArrayList;
import java.util.List;

public class ItemStackScanContext{
    public final LivingEntity livingScanning;
    public final ItemStack stack;
    public final List<ScanThingsResult> scanThingsResultList = new ArrayList<>();

    protected ItemStackScanContext(LivingEntity livingScanning, ItemStack stack) {
        this.livingScanning = livingScanning;
        this.stack = stack;
    }

    @Override
    public String toString() {
        return "ItemStackScanContext{" +
                "livingScanning=" + livingScanning +
                ", stack=" + stack +
                ", scanThingsResultList=" + scanThingsResultList +
                '}';
    }
}
