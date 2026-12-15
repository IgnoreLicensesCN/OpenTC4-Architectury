package thaumcraft.client.renderers.item;

import com.linearity.opentc4.utils.collectionlike.ListenerManager;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.*;

import static com.linearity.opentc4.OpenTC4.platformUtils;
import static thaumcraft.api.aspects.Aspects.ASPECT_RESOURCE_LOCATION_TO_ITEM_SUPPLIER_MAP;
import static thaumcraft.client.fx.migrated.Particles.LIGHTING_BOLT_LARGE;
import static thaumcraft.client.fx.migrated.Particles.LIGHTING_BOLT_SMALL;
import static thaumcraft.common.items.ThaumcraftItemInstances.THAUMOMETER;

public class RenderUtils {

    public static final Map<Item, ListenerManager<ItemRenderListener>> ITEM_RENDERERS = new HashMap<>();

    private static boolean inited = false;

    public static void init() {
        if (inited) {
            return;
        }
        inited = true;
        ITEM_RENDERERS.computeIfAbsent(THAUMOMETER(), item -> new ListenerManager<>()).registerListener(ThaumometerItemRenderer.INSTANCE);
        ASPECT_RESOURCE_LOCATION_TO_ITEM_SUPPLIER_MAP.values().forEach((itemSupplier) -> {
            ITEM_RENDERERS.computeIfAbsent(itemSupplier.get(), i -> new ListenerManager<>()).registerListener(AspectItemRenderer.INSTANCE);
        });

        platformUtils.registerModelForItem(THAUMOMETER(), ResourceLocation.tryParse("thaumcraft:models/item/scanner.left"));
        platformUtils.registerModel(ResourceLocation.tryParse("thaumcraft:models/special/hemis.left"));

        FORCE_LOAD_PARTICLES.addAll(
                List.of(
                        LIGHTING_BOLT_LARGE,
                        LIGHTING_BOLT_SMALL
                )
        );
    }

    public static Set<ResourceLocation> FORCE_LOAD_PARTICLES = new HashSet<>();
}
