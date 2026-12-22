package thaumcraft.api.scan;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import thaumcraft.api.aspects.aspect.IScanDiscoverableAspect;
import thaumcraft.api.aspects.aspectlists.AspectList;
import thaumcraft.api.nodes.NodeInfo;
import thaumcraft.api.scan.block.BlockPosScanManager;
import thaumcraft.api.scan.entity.EntityScanManager;
import thaumcraft.api.scan.itemstack.ItemStackScanManager;
import thaumcraft.api.scan.node.NodeScanManager;
import thaumcraft.common.lib.resourcelocations.AspectResourceLocation;
import thaumcraft.common.lib.resourcelocations.ScannedTypeResourceLocation;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;

import static thaumcraft.api.scan.ScanEvents.LIVING_SCANNED_PRIME_PEARL_EVENT;
import static thaumcraft.common.items.ThaumcraftItemInstances.PRIME_PEARL;

//TODO:[maybe wont finished]listener for unlock aspect
public class ScanManager {


    public static List<ScanThingsResult> onScanEntity(LivingEntity living, Entity entity){
        return ScanManager.onScanEntity(living,entity,true);
    }
    public static List<ScanThingsResult> onScanEntity(LivingEntity living, Entity entity,boolean recursive) {
        return EntityScanManager.onScanEntity(living, entity,recursive);
    }

    public static List<ScanThingsResult> onScanBlockPos(LivingEntity living, BlockPos pos) {
        return BlockPosScanManager.onScanBlockPos(living, pos);
    }

    public static List<ScanThingsResult> onScanItemStack(LivingEntity living, ItemStack stack) {
        return ItemStackScanManager.onScanItemStack(living, stack);
    }

    public static List<ScanThingsResult> onScanAuraNode(LivingEntity living, NodeInfo info) {
        return NodeScanManager.onScanAuraNode(living, info);
    }

    //warning:may not always work
    //for pearl research it checks if player scanned pearl not gain this event instead
    public static final Map<ScannedTypeResourceLocation, Map<ResourceLocation, Consumer<LivingEntity>>>
            SCANNED_EVENTS = new ConcurrentHashMap<>();

    static {
        SCANNED_EVENTS.computeIfAbsent(
                ThaumcraftScannedTypes.ITEM,
                (_ignored) -> new ConcurrentHashMap<>()
        ).computeIfAbsent(
                PRIME_PEARL().arch$registryName(),
                r -> LIVING_SCANNED_PRIME_PEARL_EVENT
        );
    }

    public static @Nullable AspectResourceLocation getOneOfAspectNeedToDiscover(
            LivingEntity living,
            AspectList<?> aspectsToDiscover
    ) {
        for (var aspect : aspectsToDiscover.keySet()) {
            if (aspect instanceof IScanDiscoverableAspect discoverableAspect) {
                var toDiscover = discoverableAspect.getOneOfAspectRequiredToDiscover(living);
                if (toDiscover != null) {
                    return toDiscover;
                }
            }
        }
        return null;
    }
}
