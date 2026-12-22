package thaumcraft.client.renderers.material;

import com.linearity.opentc4.OpenTC4;
import net.minecraft.client.resources.model.Material;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.HashMap;
import java.util.Map;

import static net.minecraft.client.renderer.Sheets.CHEST_SHEET;

public class BlockEntityMaterialInject {
    public static final Map<BlockEntityType<?>, Material> BLOCK_ENTITIES_TO_MATERIALS = new HashMap<>();
    public static final Material HUNGRY_CHEST_MATERIAL = new Material(
            CHEST_SHEET, new ResourceLocation(OpenTC4.MOD_ID, "entity/chest/hungry_chest")
    );
}
